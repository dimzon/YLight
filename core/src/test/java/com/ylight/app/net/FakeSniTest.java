package com.ylight.app.net;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.net.InetAddress;
import java.util.List;

import org.junit.Test;

public class FakeSniTest {

    @Test
    public void googleHostsResolveViaDoh() {
        assertTrue(FakeSni.isGoogleHost("music.youtube.com"));
        assertTrue(FakeSni.isGoogleHost("www.youtube.com"));
        assertTrue(FakeSni.isGoogleHost("rr5---sn-25glenes.googlevideo.com"));
        assertTrue(FakeSni.isGoogleHost("youtubei.googleapis.com"));
        assertTrue(FakeSni.isGoogleHost("i.ytimg.com"));
        assertTrue(FakeSni.isGoogleHost("yt3.ggpht.com"));
        assertTrue(FakeSni.isGoogleHost("lh3.googleusercontent.com"));
        assertFalse(FakeSni.isGoogleHost("lrclib.net"));
        assertFalse(FakeSni.isGoogleHost("example.com"));
    }

    @Test
    public void githubHostsResolveViaDohAndGetDecoy() {
        // Self-update: api.github.com, github.com (first download hop) and
        // the release-asset redirect hosts. Captured on the wire: these
        // frontends route by Host and keep the same certificate under a
        // decoy SNI, so the google.com decoy applies.
        assertTrue(FakeSni.isBypassHost("github.com"));
        assertTrue(FakeSni.isBypassHost("api.github.com"));
        assertTrue(FakeSni.isBypassHost("objects.githubusercontent.com"));
        assertTrue(FakeSni.isBypassHost("release-assets.githubusercontent.com"));
        assertTrue(FakeSni.needsSpoof("api.github.com"));
        assertTrue(FakeSni.needsSpoof("github.com"));
        assertTrue(FakeSni.needsSpoof("release-assets.githubusercontent.com"));
        assertEquals("accounts.google.com", FakeSni.forHost("api.github.com"));
        assertEquals("accounts.google.com", FakeSni.forHost("github.com"));
        assertEquals("accounts.google.com",
                FakeSni.forHost("release-assets.githubusercontent.com"));
        assertFalse(FakeSni.isBypassHost("notgithub.com"));
        assertFalse(FakeSni.isBypassHost("github.com.evil.example"));
        assertEquals("example.com", FakeSni.forHost("example.com"));
    }

    @Test
    public void allGoogleHostsUseAccountsDecoy() {
        assertEquals("accounts.google.com", FakeSni.forHost("music.youtube.com"));
        assertEquals("accounts.google.com", FakeSni.forHost("i.ytimg.com"));
        assertEquals("accounts.google.com",
                FakeSni.forHost("rr5---sn-25glenes.googlevideo.com"));
        assertEquals("accounts.google.com", FakeSni.forHost("yt3.ggpht.com"));
        assertEquals("accounts.google.com", FakeSni.forHost("youtubei.googleapis.com"));
        assertEquals("accounts.google.com", FakeSni.forHost("lh3.googleusercontent.com"));
        assertEquals("accounts.google.com", FakeSni.forHost("www.gstatic.com"));
        assertEquals("accounts.google.com", FakeSni.forHost("suggestqueries.google.com"));
        // Non-Google hosts keep their real SNI.
        assertEquals("lrclib.net", FakeSni.forHost("lrclib.net"));
        // DoH uses HTTP/2 with whitelisted decoy SNIs.
        assertEquals("accounts.google.com", DohSocketFactory.sniFor("cloudflare-dns.com"));
        assertEquals("accounts.google.com", DohSocketFactory.sniFor("dns.google"));
        assertEquals("yandex.ru", DohSocketFactory.sniFor("common.dot.dns.yandex.net"));
        assertEquals(6, DohBootstrapDns.addressesFor("cloudflare-dns.com").length);
        assertEquals(2, DohBootstrapDns.addressesFor("dns.google").length);
        assertEquals(2, DohBootstrapDns.addressesFor("common.dot.dns.yandex.net").length);
    }

    @Test
    public void relaxedHostsAreGoogleFamiliesOnly() {
        assertTrue(FakeSni.isRelaxedHost("rr5---sn-25glenes.googlevideo.com"));
        assertTrue(FakeSni.isRelaxedHost("yt3.ggpht.com"));
        assertTrue(FakeSni.isRelaxedHost("music.youtube.com"));
        assertTrue(FakeSni.isRelaxedHost("youtubei.googleapis.com"));
        assertTrue(FakeSni.isRelaxedHost("www.gstatic.com"));
        assertTrue(FakeSni.isRelaxedHost("suggestqueries.google.com"));
        assertFalse(FakeSni.isRelaxedHost("github.com"));
        assertFalse(FakeSni.isRelaxedHost("lrclib.net"));
    }

    @Test
    public void dnsQueryBuildsAQuestion() {
        byte[] query = DohClient.buildQuery("music.youtube.com", 0x1234);
        assertEquals(0x12, query[0]);
        assertEquals(0x34, query[1]);
        assertEquals(0, query[4]); // QDCOUNT high
        assertEquals(1, query[5]); // QDCOUNT low
        // the name starts at byte 12, split into labels, type/class follow
        assertEquals(5, query[12]); // "music" label length
        assertTrue(contains(query, "music"));
        assertTrue(contains(query, "youtube"));
        assertEquals(0, query[query.length - 4]); // A high
        assertEquals(1, query[query.length - 3]); // A low
        assertEquals(1, query[query.length - 1]); // IN low
    }

    @Test
    public void dnsResponseParsesA() throws Exception {
        byte[] response = dnsResponse(0x1234,
                new byte[]{(byte) 142, (byte) 251, (byte) 152, 4},
                new byte[]{(byte) 142, (byte) 251, (byte) 156, 4});
        List<InetAddress> found = DohClient.parseA(response, "music.youtube.com", 0x1234);
        assertEquals(2, found.size());
        assertEquals("142.251.152.4", found.get(0).getHostAddress());
        assertEquals("142.251.156.4", found.get(1).getHostAddress());
    }

    private static byte[] dnsResponse(int id, byte[]... ips) {
        java.io.ByteArrayOutputStream out = new java.io.ByteArrayOutputStream();
        out.write((id >> 8) & 0xFF);
        out.write(id & 0xFF);
        out.write(0x81); // QR + RD
        out.write(0x80); // RA
        out.write(0);
        out.write(1); // QDCOUNT
        out.write(0);
        out.write(ips.length); // ANCOUNT
        out.write(0);
        out.write(0);
        out.write(0);
        out.write(0);
        for (String label : "music.youtube.com".split("\\.")) {
            out.write(label.length());
            for (int i = 0; i < label.length(); i++) {
                out.write(label.charAt(i));
            }
        }
        out.write(0);
        out.write(0);
        out.write(1);
        out.write(0);
        out.write(1);
        for (byte[] ip : ips) {
            out.write(0xC0); // pointer to the question name
            out.write(0x0C);
            out.write(0);
            out.write(1);
            out.write(0);
            out.write(1);
            out.write(0);
            out.write(0);
            out.write(0);
            out.write(60);
            out.write(0);
            out.write(4);
            out.write(ip, 0, 4);
        }
        return out.toByteArray();
    }

    private static boolean contains(byte[] data, String ascii) {
        outer:
        for (int i = 0; i + ascii.length() <= data.length; i++) {
            for (int j = 0; j < ascii.length(); j++) {
                if (data[i + j] != ascii.charAt(j)) {
                    continue outer;
                }
            }
            return true;
        }
        return false;
    }
}
