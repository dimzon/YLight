package com.ylight.app.net;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import javax.net.ssl.SNIHostName;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;

import okhttp3.internal.tls.OkHostnameVerifier;

/**
 * Small DNS-over-HTTPS client used to resolve Google hosts without trusting
 * the system resolver. Like the rest of the bypass path, the DoH request
 * itself goes out with a decoy SNI (the real resolver name stays inside TLS
 * as Host/:authority), so a network that resets DoH by SNI cannot see it.
 *
 * <p>Bootstrap addresses are hardcoded: Cloudflare's DoH anycast set first,
 * Google's 8.8.8.8/8.8.4.4 second. The certificate chain is validated by the
 * default trust manager during the handshake and the hostname is checked
 * against the resolver name, not the decoy.
 */
public final class DohClient {

    private static final String CLOUDFLARE_HOST = "cloudflare-dns.com";
    private static final String GOOGLE_HOST = "dns.google";
    private static final String[] CLOUDFLARE_IPS = {
            "1.1.1.1", "1.0.0.1", "104.16.248.249", "104.16.249.249",
            "162.159.36.1", "162.159.46.1"
    };
    private static final String[] GOOGLE_IPS = {"8.8.8.8", "8.8.4.4"};

    private static final int CONNECT_TIMEOUT_MS = 4000;
    private static final int READ_TIMEOUT_MS = 5000;
    private static final long CACHE_TTL_MS = 120_000L;

    private static final SecureRandom RANDOM = new SecureRandom();

    private static final class Entry {
        final long expiresAt;
        final List<InetAddress> addresses;

        Entry(long expiresAt, List<InetAddress> addresses) {
            this.expiresAt = expiresAt;
            this.addresses = addresses;
        }
    }

    private final Map<String, Entry> cache = new ConcurrentHashMap<String, Entry>();

    /** Resolves A records through DoH; throws when every resolver failed. */
    public List<InetAddress> resolve(String host) throws IOException {
        Entry cached = cache.get(host);
        if (cached != null && cached.expiresAt > System.currentTimeMillis()) {
            return cached.addresses;
        }
        IOException last = null;
        for (String ip : CLOUDFLARE_IPS) {
            try {
                List<InetAddress> found = query(ip, CLOUDFLARE_HOST,
                        FakeSni.randomLabel() + ".io", host);
                if (!found.isEmpty()) {
                    cache.put(host, new Entry(System.currentTimeMillis() + CACHE_TTL_MS, found));
                    return found;
                }
            } catch (IOException e) {
                last = e;
            }
        }
        for (String ip : GOOGLE_IPS) {
            try {
                List<InetAddress> found = query(ip, GOOGLE_HOST,
                        FakeSni.randomLabel() + ".google.com", host);
                if (!found.isEmpty()) {
                    cache.put(host, new Entry(System.currentTimeMillis() + CACHE_TTL_MS, found));
                    return found;
                }
            } catch (IOException e) {
                last = e;
            }
        }
        throw last != null ? last : new IOException("DoH returned no A records for " + host);
    }

    private List<InetAddress> query(String ip, String dohHost, String sni,
                                    String target) throws IOException {
        int id = RANDOM.nextInt(0xFFFF);
        byte[] request = buildQuery(target, id);
        Socket raw = new Socket();
        try {
            raw.connect(new InetSocketAddress(ip, 443), CONNECT_TIMEOUT_MS);
            raw.setSoTimeout(READ_TIMEOUT_MS);
            SSLContext context = SSLContext.getInstance("TLS");
            context.init(null, null, null);
            SSLSocket ssl = (SSLSocket) context.getSocketFactory()
                    .createSocket(raw, dohHost, 443, true);
            SSLParameters parameters = ssl.getSSLParameters();
            parameters.setServerNames(Collections.singletonList(new SNIHostName(sni)));
            ssl.setSSLParameters(parameters);
            ssl.startHandshake();
            if (!OkHostnameVerifier.INSTANCE.verify(dohHost, ssl.getSession())) {
                throw new IOException("DoH certificate does not cover " + dohHost);
            }
            StringBuilder head = new StringBuilder();
            head.append("POST /dns-query HTTP/1.1\r\n")
                    .append("Host: ").append(dohHost).append("\r\n")
                    .append("Accept: application/dns-message\r\n")
                    .append("Content-Type: application/dns-message\r\n")
                    .append("Content-Length: ").append(request.length).append("\r\n")
                    .append("Connection: close\r\n\r\n");
            OutputStream out = ssl.getOutputStream();
            out.write(head.toString().getBytes(StandardCharsets.UTF_8));
            out.write(request);
            out.flush();
            byte[] response = readResponse(ssl.getInputStream());
            if (response == null) {
                throw new IOException("DoH response too short");
            }
            return parseA(response, target, id);
        } catch (IOException e) {
            throw e;
        } catch (Exception e) {
            throw new IOException("DoH request failed", e);
        } finally {
            try {
                raw.close();
            } catch (IOException ignored) {
            }
        }
    }

    /** Reads the headers, then the body (Content-Length or chunked). */
    private static byte[] readResponse(InputStream in) throws IOException {
        ByteArrayOutputStream head = new ByteArrayOutputStream();
        int matching = 0;
        while (matching < 4) {
            int b = in.read();
            if (b < 0) {
                return null;
            }
            head.write(b);
            matching = (b == '\r' || b == '\n')
                    ? matching + 1 : 0;
            if (head.size() > 64 * 1024) {
                throw new IOException("DoH headers too large");
            }
        }
        String headers = new String(head.toByteArray(), StandardCharsets.ISO_8859_1);
        int length = -1;
        boolean chunked = false;
        for (String line : headers.split("\r\n")) {
            String lower = line.toLowerCase(Locale.US);
            if (lower.startsWith("content-length:")) {
                length = Integer.parseInt(line.substring(15).trim());
            } else if (lower.startsWith("transfer-encoding:")) {
                chunked = lower.contains("chunked");
            }
        }
        if (chunked) {
            return readChunked(in);
        }
        if (length < 0) {
            length = 0;
        }
        byte[] body = new byte[length];
        int read = 0;
        while (read < length) {
            int n = in.read(body, read, length - read);
            if (n < 0) {
                break;
            }
            read += n;
        }
        return body;
    }

    private static byte[] readChunked(InputStream in) throws IOException {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        while (true) {
            StringBuilder sizeLine = new StringBuilder();
            int b;
            while ((b = in.read()) >= 0 && b != '\n') {
                if (b != '\r') {
                    sizeLine.append((char) b);
                }
            }
            if (b < 0) {
                break;
            }
            String hex = sizeLine.toString().trim();
            int semicolon = hex.indexOf(';');
            if (semicolon >= 0) {
                hex = hex.substring(0, semicolon);
            }
            int size = Integer.parseInt(hex, 16);
            if (size == 0) {
                break;
            }
            byte[] chunk = new byte[size];
            int read = 0;
            while (read < size) {
                int n = in.read(chunk, read, size - read);
                if (n < 0) {
                    break;
                }
                read += n;
            }
            out.write(chunk, 0, read);
            // trailing CRLF
            in.read();
            in.read();
        }
        return out.toByteArray();
    }

    // ------------------------------------------------------------ DNS wire

    /** Builds a recursive A query for {@code host}. Package-private for tests. */
    static byte[] buildQuery(String host, int id) {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        out.write((id >> 8) & 0xFF);
        out.write(id & 0xFF);
        out.write(0x01); // RD
        out.write(0x00);
        out.write(0x00); // QDCOUNT = 1
        out.write(0x01);
        out.write(0x00); // ANCOUNT
        out.write(0x00);
        out.write(0x00); // NSCOUNT
        out.write(0x00);
        out.write(0x00); // ARCOUNT
        for (String label : host.split("\\.")) {
            byte[] bytes = label.getBytes(StandardCharsets.US_ASCII);
            out.write(bytes.length);
            out.write(bytes, 0, bytes.length);
        }
        out.write(0);
        out.write(0x00); // A
        out.write(0x01);
        out.write(0x00); // IN
        out.write(0x01);
        return out.toByteArray();
    }

    /** Extracts A records; package-private for tests. */
    static List<InetAddress> parseA(byte[] data, String host, int expectedId)
            throws IOException {
        if (data == null || data.length < 12) {
            throw new IOException("short DNS response");
        }
        int id = ((data[0] & 0xFF) << 8) | (data[1] & 0xFF);
        int flags = ((data[2] & 0xFF) << 8) | (data[3] & 0xFF);
        if (id != expectedId) {
            throw new IOException("DNS id mismatch");
        }
        if ((flags & 0x8000) == 0) {
            throw new IOException("DNS packet is not a response");
        }
        if ((flags & 0x000F) != 0) {
            throw new IOException("DNS rcode " + (flags & 0x000F));
        }
        int qd = ((data[4] & 0xFF) << 8) | (data[5] & 0xFF);
        int an = ((data[6] & 0xFF) << 8) | (data[7] & 0xFF);
        int pos = 12;
        for (int i = 0; i < qd; i++) {
            pos = skipName(data, pos) + 4;
        }
        List<InetAddress> out = new ArrayList<InetAddress>();
        for (int i = 0; i < an; i++) {
            pos = skipName(data, pos);
            if (pos + 10 > data.length) {
                break;
            }
            int type = ((data[pos] & 0xFF) << 8) | (data[pos + 1] & 0xFF);
            int rdLength = ((data[pos + 8] & 0xFF) << 8) | (data[pos + 9] & 0xFF);
            pos += 10;
            if (pos + rdLength > data.length) {
                break;
            }
            if (type == 1 && rdLength == 4) {
                byte[] ip = new byte[]{
                        data[pos], data[pos + 1], data[pos + 2], data[pos + 3]
                };
                out.add(InetAddress.getByAddress(host, ip));
            }
            pos += rdLength;
        }
        return out;
    }

    private static int skipName(byte[] data, int pos) throws IOException {
        while (true) {
            if (pos >= data.length) {
                throw new IOException("truncated DNS name");
            }
            int length = data[pos] & 0xFF;
            if (length == 0) {
                return pos + 1;
            }
            if ((length & 0xC0) == 0xC0) {
                return pos + 2;
            }
            pos += 1 + length;
        }
    }
}
