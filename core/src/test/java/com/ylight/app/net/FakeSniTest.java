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
        assertTrue(FakeSni.forHost("api.github.com").endsWith(".google.com"));
        assertTrue(FakeSni.forHost("github.com").endsWith(".google.com"));
        assertTrue(FakeSni.forHost("release-assets.githubusercontent.com")
                .endsWith(".google.com"));
        assertFalse(FakeSni.isBypassHost("notgithub.com"));
        assertFalse(FakeSni.isBypassHost("github.com.evil.example"));
        assertEquals("example.com", FakeSni.forHost("example.com"));
    }

    @Test
    public void decoyChoiceFollowsCertificateFamily() {
        assertTrue(FakeSni.forHost("music.youtube.com").endsWith(".google.com"));
        assertTrue(FakeSni.forHost("i.ytimg.com").endsWith(".google.com"));
        assertTrue(FakeSni.forHost("rr5---sn-25glenes.googlevideo.com")
                .endsWith(".google.com"));
        assertTrue(FakeSni.forHost("yt3.ggpht.com").endsWith(".google.com"));
        // googleapis/googleusercontent frontends need a non-Google name to
        // fall back to their own wildcard certificate.
        assertTrue(FakeSni.forHost("youtubei.googleapis.com").endsWith(".io"));
        assertTrue(FakeSni.forHost("lh3.googleusercontent.com").endsWith(".io"));
        // Non-Google hosts keep their real SNI.
        assertEquals("lrclib.net", FakeSni.forHost("lrclib.net"));
    }

    @Test
    public void decoyLabelsAreRandomLowercase() {
        String first = FakeSni.forHost("music.youtube.com");
        String second = FakeSni.forHost("music.youtube.com");
        assertFalse(first.equals(second));
        String label = first.substring(0, first.indexOf('.'));
        assertEquals(20, label.length());
        assertTrue(label.matches("[a-z]{20}"));
    }

    @Test
    public void relaxedHostsAreOnlyMediaAndAvatars() {
        assertTrue(FakeSni.isRelaxedHost("rr5---sn-25glenes.googlevideo.com"));
        assertTrue(FakeSni.isRelaxedHost("yt3.ggpht.com"));
        assertFalse(FakeSni.isRelaxedHost("music.youtube.com"));
        assertFalse(FakeSni.isRelaxedHost("youtubei.googleapis.com"));
    }

    @Test
    public void dnsQueryBuildsAQuestion() {
        byte[] query = DohClient.buildQuery("music.youtube.com", 0x1234);
        assertEquals(0x12, query[0]);
        assertEquals(0x34, query[1]);
        assertEquals(0, query[4]); // QDCOUNT high
        assertEquals(1, query[5]); // QDCOUNT low
        // the name is split into labels and the type/class follow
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
