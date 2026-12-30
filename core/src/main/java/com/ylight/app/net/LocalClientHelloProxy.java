package com.ylight.app.net;

import com.ylight.app.core.YLog;

import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketException;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

import okhttp3.Dns;

/**
 * Loopback HTTP CONNECT proxy that rewrites the first TLS record of every
 * connection: it splits the ClientHello inside the SNI (at SNI-end minus 5
 * bytes) into two valid TLS records and injects one TCP urgent byte after
 * the first byte of the stream. This is the pure-Java part of the Vela
 * Mirel strategy {@code -o1 -r-5+se} that bypassed MTS' GGC IPv4 block.
 *
 * <p>The proxy only moves bytes: TLS stays end-to-end, the decoy SNI chosen
 * by {@link FakeSniSocketFactory} is untouched, and certificate/hostname
 * verification stays in the OkHttp client on the app side.
 */
final class LocalClientHelloProxy implements Closeable {

    private static final String TAG = "ClientHelloProxy";
    private static final int MAX_HEADER_BYTES = 32 * 1024;
    private static final int MAX_TLS_RECORD = 16 * 1024 + 2048;
    private static final long CONNECT_TIMEOUT_MS = 10_000;

    private final Dns dns;
    private final ServerSocket server;
    private final AtomicBoolean closed = new AtomicBoolean(false);
    private final Thread acceptThread;

    LocalClientHelloProxy(Dns dns) {
        this.dns = dns;
        try {
            this.server = new ServerSocket(0, 64, InetAddress.getByName("127.0.0.1"));
        } catch (IOException e) {
            throw new IllegalStateException("cannot start loopback TLS proxy", e);
        }
        this.acceptThread = new Thread(new Runnable() {
            @Override
            public void run() {
                acceptLoop();
            }
        }, "YLightTlsSplitProxy");
        this.acceptThread.setDaemon(true);
    }

    void start() {
        acceptThread.start();
    }

    Proxy asProxy() {
        return new Proxy(Proxy.Type.HTTP,
                new InetSocketAddress("127.0.0.1", server.getLocalPort()));
    }

    @Override
    public void close() {
        if (!closed.compareAndSet(false, true)) {
            return;
        }
        try {
            server.close();
        } catch (IOException ignored) {
        }
    }

    private void acceptLoop() {
        while (!closed.get()) {
            final Socket client;
            try {
                client = server.accept();
            } catch (IOException e) {
                if (closed.get()) {
                    return;
                }
                continue;
            }
            Thread worker = new Thread(new Runnable() {
                @Override
                public void run() {
                    handle(client);
                }
            }, "YLightTlsSplitConn");
            worker.setDaemon(true);
            worker.start();
        }
    }

    private void handle(Socket client) {
        Socket target = null;
        try {
            client.setTcpNoDelay(true);
            InputStream in = client.getInputStream();
            OutputStream out = client.getOutputStream();

            String head = readHeaders(in);
            if (head == null) {
                return;
            }
            String requestLine = head.split("\r\n", 2)[0];
            String[] parts = requestLine.split(" ");
            if (parts.length < 2 || !"CONNECT".equalsIgnoreCase(parts[0])) {
                out.write("HTTP/1.1 405 Method Not Allowed\r\nConnection: close\r\n\r\n"
                        .getBytes(StandardCharsets.US_ASCII));
                out.flush();
                return;
            }
            String authority = parts[1];
            int colon = authority.lastIndexOf(':');
            String host = colon > 0 ? authority.substring(0, colon) : authority;
            if (host.startsWith("[") && host.endsWith("]")) {
                host = host.substring(1, host.length() - 1);
            }
            int port = 443;
            if (colon > 0) {
                try {
                    port = Integer.parseInt(authority.substring(colon + 1));
                } catch (NumberFormatException ignored) {
                    return;
                }
            }

            target = connectTarget(host, port);
            if (target == null) {
                out.write("HTTP/1.1 502 Bad Gateway\r\nConnection: close\r\n\r\n"
                        .getBytes(StandardCharsets.US_ASCII));
                out.flush();
                return;
            }
            target.setTcpNoDelay(true);
            out.write("HTTP/1.1 200 Connection Established\r\n\r\n".getBytes(StandardCharsets.US_ASCII));
            out.flush();

            tunnel(client, target, in);
        } catch (IOException ignored) {
            // A closed/timed-out client or target ends this tunnel only.
        } catch (RuntimeException ignored) {
        } finally {
            try {
                client.close();
            } catch (IOException ignored) {
            }
            if (target != null) {
                try {
                    target.close();
                } catch (IOException ignored) {
                }
            }
        }
    }

    private Socket connectTarget(String host, int port) throws IOException {
        List<InetAddress> addresses;
        if (DohBootstrapDns.addressesFor(host) != null) {
            addresses = new DohBootstrapDns().lookup(host);
        } else if (looksLikeIp(host)) {
            addresses = java.util.Collections.singletonList(InetAddress.getByName(host));
        } else {
            addresses = dns.lookup(host);
        }
        IOException last = null;
        for (InetAddress address : addresses) {
            Socket socket = new Socket();
            try {
                socket.connect(new InetSocketAddress(address, port), (int) CONNECT_TIMEOUT_MS);
                return socket;
            } catch (IOException e) {
                last = e;
                try {
                    socket.close();
                } catch (IOException ignored) {
                }
            }
        }
        throw last != null ? last : new IOException("no address for " + host);
    }

    private static boolean looksLikeIp(String host) {
        return host.indexOf(':') >= 0 || host.matches("[0-9.]+");
    }

    /**
     * Relays one CONNECT tunnel. The first TLS ClientHello record from the
     * client is intercepted and rewritten; everything else is copied as is.
     */
    private void tunnel(Socket client, Socket target, InputStream clientIn) throws IOException {
        OutputStream clientOut = client.getOutputStream();
        final OutputStream targetOut = target.getOutputStream();
        final InputStream targetIn = target.getInputStream();

        byte[] recordHeader = new byte[5];
        if (!readFullyOrEof(clientIn, recordHeader, 0, 5)) {
            return;
        }
        int type = recordHeader[0] & 0xff;
        int major = recordHeader[1] & 0xff;
        int length = ((recordHeader[3] & 0xff) << 8) | (recordHeader[4] & 0xff);
        if (type == 0x16 && major == 0x03 && length > 0 && length <= MAX_TLS_RECORD) {
            byte[] recordBody = new byte[length];
            if (!readFullyOrEof(clientIn, recordBody, 0, length)) {
                return;
            }
            int split = splitOffset(recordBody);
            if (split > 0 && split < recordBody.length) {
                writeModifiedClientHello(target, targetOut, recordHeader, recordBody, split);
            } else {
                targetOut.write(recordHeader);
                targetOut.write(recordBody);
                targetOut.flush();
            }
        } else {
            targetOut.write(recordHeader);
            targetOut.flush();
        }

        Thread upstream = new Thread(new Runnable() {
            @Override
            public void run() {
                try {
                    copy(clientIn, targetOut);
                } catch (IOException ignored) {
                } finally {
                    try {
                        targetOut.close();
                    } catch (IOException ignored) {
                    }
                }
            }
        }, "YLightTlsSplitUp");
        upstream.setDaemon(true);
        upstream.start();

        try {
            copy(targetIn, clientOut);
        } finally {
            try {
                clientOut.close();
            } catch (IOException ignored) {
            }
        }
    }

    private static void writeModifiedClientHello(Socket target, OutputStream targetOut,
                                                 byte[] header, byte[] body, int split)
            throws IOException {
        byte[] first = new byte[5 + split];
        System.arraycopy(header, 0, first, 0, 5);
        first[3] = (byte) (split >> 8);
        first[4] = (byte) split;
        System.arraycopy(body, 0, first, 5, split);

        int secondLen = body.length - split;
        byte[] second = new byte[5 + secondLen];
        System.arraycopy(header, 0, second, 0, 5);
        second[3] = (byte) (secondLen >> 8);
        second[4] = (byte) secondLen;
        System.arraycopy(body, split, second, 5, secondLen);

        // -o1: one urgent byte after the first byte of the TLS stream.
        targetOut.write(first, 0, 1);
        targetOut.flush();
        try {
            target.sendUrgentData(0x21);
        } catch (SocketException e) {
            YLog.w(TAG, "sendUrgentData failed: " + e);
        }
        targetOut.write(first, 1, first.length - 1);
        targetOut.flush();
        targetOut.write(second);
        targetOut.flush();
    }

    /**
     * Splits the ClientHello at SNI-end minus 5 bytes, matching the Vela
     * strategy {@code -r-5+se}. Returns -1 when the record has no SNI.
     */
    private static int splitOffset(byte[] body) {
        int[] sni = sniRange(body);
        if (sni == null) {
            return -1;
        }
        int split = sni[1] - 5;
        if (split <= 0 || split >= body.length) {
            return -1;
        }
        return split;
    }

    /** Returns {nameStart, nameEnd} relative to the TLS record payload. */
    private static int[] sniRange(byte[] body) {
        if (body.length < 4 || (body[0] & 0xff) != 0x01) {
            return null;
        }
        int handshakeLen = ((body[1] & 0xff) << 16)
                | ((body[2] & 0xff) << 8) | (body[3] & 0xff);
        int end = Math.min(body.length, 4 + handshakeLen);
        int pos = 4;
        if (pos + 2 + 32 > end) {
            return null;
        }
        pos += 2 + 32; // legacy_version + random
        if (pos >= end) {
            return null;
        }
        int sessionIdLen = body[pos++] & 0xff;
        if (pos + sessionIdLen > end) {
            return null;
        }
        pos += sessionIdLen;
        if (pos + 2 > end) {
            return null;
        }
        int cipherLen = ((body[pos] & 0xff) << 8) | (body[pos + 1] & 0xff);
        pos += 2;
        if (pos + cipherLen > end) {
            return null;
        }
        pos += cipherLen;
        if (pos >= end) {
            return null;
        }
        int compLen = body[pos++] & 0xff;
        if (pos + compLen > end) {
            return null;
        }
        pos += compLen;
        if (pos + 2 > end) {
            return null;
        }
        int extLen = ((body[pos] & 0xff) << 8) | (body[pos + 1] & 0xff);
        pos += 2;
        int extEnd = Math.min(end, pos + extLen);
        while (pos + 4 <= extEnd) {
            int type = ((body[pos] & 0xff) << 8) | (body[pos + 1] & 0xff);
            int len = ((body[pos + 2] & 0xff) << 8) | (body[pos + 3] & 0xff);
            int dataStart = pos + 4;
            int dataEnd = dataStart + len;
            if (dataEnd > extEnd) {
                return null;
            }
            if (type == 0x0000 && len >= 5) {
                int p = dataStart + 2; // skip server_name_list length
                int limit = dataEnd;
                while (p + 3 <= limit) {
                    int nameType = body[p] & 0xff;
                    int nameLen = ((body[p + 1] & 0xff) << 8) | (body[p + 2] & 0xff);
                    p += 3;
                    if (p + nameLen > limit) {
                        return null;
                    }
                    if (nameType == 0 && nameLen > 0) {
                        return new int[]{p, p + nameLen};
                    }
                    p += nameLen;
                }
            }
            pos = dataEnd;
        }
        return null;
    }

    private static String readHeaders(InputStream in) throws IOException {
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        int state = 0;
        while (buffer.size() < MAX_HEADER_BYTES) {
            int b = in.read();
            if (b < 0) {
                return null;
            }
            buffer.write(b);
            if ((state == 0 || state == 2) && b == '\r') {
                state++;
            } else if ((state == 1 || state == 3) && b == '\n') {
                state++;
                if (state == 4) {
                    return new String(buffer.toByteArray(), StandardCharsets.ISO_8859_1);
                }
            } else if (b == '\r') {
                state = 1;
            } else {
                state = 0;
            }
        }
        return null;
    }

    private static boolean readFullyOrEof(InputStream in, byte[] buffer, int offset, int length)
            throws IOException {
        int done = 0;
        while (done < length) {
            int n = in.read(buffer, offset + done, length - done);
            if (n < 0) {
                return false;
            }
            done += n;
        }
        return true;
    }

    private static void copy(InputStream in, OutputStream out) throws IOException {
        byte[] buffer = new byte[16 * 1024];
        int n;
        while ((n = in.read(buffer)) != -1) {
            out.write(buffer, 0, n);
            out.flush();
        }
    }
}
