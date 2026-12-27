package com.ylight.app.net;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.net.InetAddress;
import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;

/**
 * Small DNS-over-HTTPS client used to resolve Google hosts without trusting
 * the system resolver.
 *
 * <p>All DoH traffic uses one HTTP/2 POST transport (ALPN h2); HTTP/1.1 is not
 * used because Yandex DoH rejects it and one transport keeps the code single.
 * Resolver hostnames are mapped to hardcoded bootstrap IPs by
 * {@link DohBootstrapDns}; the TLS SNI is replaced with a whitelisted decoy
 * ({@code accounts.google.com} for Cloudflare/Google, {@code yandex.ru} for
 * Yandex) while the certificate and hostname are verified against the real
 * resolver host. The client itself is built by {@link YouTubeHttp} so all
 * network configuration stays in one place.
 */
public final class DohClient {

    private static final int CACHE_TTL_MS = 120_000;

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

    /** Resolves A records through DoH; throws when every provider failed. */
    public List<InetAddress> resolve(String host) throws IOException {
        Entry cached = cache.get(host);
        if (cached != null && cached.expiresAt > System.currentTimeMillis()) {
            return cached.addresses;
        }
        IOException last = null;
        for (String dohHost : DohBootstrapDns.PROVIDER_HOSTS) {
            try {
                List<InetAddress> found = query(dohHost, host);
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

    private static List<InetAddress> query(String dohHost, String target) throws IOException {
        int id = RANDOM.nextInt(0xFFFF);
        byte[] wire = buildQuery(target, id);
        Request request = new Request.Builder()
                .url("https://" + dohHost + "/dns-query")
                .header("Accept", "application/dns-message")
                .header("Content-Type", "application/dns-message")
                .header("Accept-Encoding", "identity")
                .post(RequestBody.create(MediaType.parse("application/dns-message"), wire))
                .build();
        try (Response response = YouTubeHttp.dohClient().newCall(request).execute()) {
            if (response.protocol() != okhttp3.Protocol.HTTP_2) {
                throw new IOException("DoH requires HTTP/2, got " + response.protocol());
            }
            if (!response.isSuccessful()) {
                throw new IOException("DoH HTTP " + response.code() + " from " + dohHost);
            }
            if (response.body() == null) {
                throw new IOException("DoH response has no body from " + dohHost);
            }
            List<InetAddress> found = parseA(response.body().bytes(), target, id);
            if (found.isEmpty()) {
                throw new IOException("DoH returned no A records for " + target);
            }
            return found;
        }
    }

    // ------------------------------------------------------------ DNS wire

    /** Builds a recursive A query for {@code host}. Package-private for tests. */
    static byte[] buildQuery(String host, int id) {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        out.write((id >> 8) & 0xFF);
        out.write(id & 0xFF);
        out.write(0x01); // RD
        out.write(0x00);
        out.write(0x00); // QDCOUNT high
        out.write(0x01); // QDCOUNT low
        out.write(0x00); // ANCOUNT high
        out.write(0x00); // ANCOUNT low
        out.write(0x00); // NSCOUNT high
        out.write(0x00); // NSCOUNT low
        out.write(0x00); // ARCOUNT high
        out.write(0x00); // ARCOUNT low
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
