package com.ylight.app.sabr;

import org.json.JSONObject;
import org.junit.Test;

import java.io.File;
import java.lang.reflect.Method;

import com.ylight.app.innertube.InnerTubeClients;
import com.ylight.app.innertube.StreamInfo;
import com.ylight.app.innertube.YtMusic;

import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

/**
 * Manual network probe (JVM): TVHTML5_SIMPLY player request -> SABR download,
 * no PoToken. Runs only when YLIGHT_NET_PROBE=1, so regular test runs stay
 * offline. YLIGHT_NET_PROXY=host:port routes through the local proxy.
 */
public class SabrSimplyProbeTest {

    @Test
    public void simplySabrDownloadOver60s() throws Exception {
        if (!"1".equals(System.getenv("YLIGHT_NET_PROBE"))) {
            return;
        }
        installProxyFromEnv();

        Method sabrAudio = YtMusic.class.getDeclaredMethod("sabrAudio",
                JSONObject.class, String.class, InnerTubeClients.Client.class,
                boolean.class);
        sabrAudio.setAccessible(true);

        // Sanity: the client that used to stream (60 s allowance) must still
        // produce 200 responses, so a failure is comparable.
        Method player = YtMusic.class.getDeclaredMethod("playerResponse",
                String.class, InnerTubeClients.Client.class);
        player.setAccessible(true);
        JSONObject android = (JSONObject) player.invoke(null, "dQw4w9WgXcQ",
                InnerTubeClients.ANDROID);
        trySabr(sabrAudio, android, InnerTubeClients.ANDROID);

        // The candidate: SIMPLY serves ustreamerConfig without any PoToken.
        Method simply = YtMusic.class.getDeclaredMethod("playerResponseSimply",
                String.class);
        simply.setAccessible(true);
        JSONObject response = (JSONObject) simply.invoke(null, "dQw4w9WgXcQ");
        StreamInfo info = trySabr(sabrAudio, response, InnerTubeClients.TVHTML5_SIMPLY);
        assertNotNull("no SABR bootstrap", info);

        String dump = System.getenv("YLIGHT_NET_DUMP");
        if (dump != null && !dump.isEmpty()) {
            System.setProperty("sabr.debugDumpDir", dump);
        }
        File out = File.createTempFile("sabr-simply-probe", ".part");
        long start = System.currentTimeMillis();
        File done = com.ylight.app.sabr.SabrDownloader.download(info.sabr, out);
        long seconds = (System.currentTimeMillis() - start) / 1000;
        System.out.println("[probe] DONE bytes=" + done.length()
                + " seconds=" + seconds + " file=" + done);
        // The whole point: media must keep flowing past the ~60 s allowance.
        assertTrue("stream died at " + seconds + " s (allowance hit)",
                seconds >= 60 || done.length() >= info.sabr.durationMs / 1000 * 16);
    }

    /** Runs sabrAudio for one client; returns the bootstrap or skips it. */
    private StreamInfo trySabr(Method sabrAudio, JSONObject response,
            InnerTubeClients.Client client) throws Exception {
        StreamInfo info = (StreamInfo) sabrAudio.invoke(null, response,
                "dQw4w9WgXcQ", client, true);
        if (info == null || info.sabr == null) {
            System.out.println("[probe] " + client.key + ": NO BOOTSTRAP");
            return null;
        }
        System.out.println("[probe] " + client.key + " itag=" + info.itag
                + " mime=" + info.mimeType + " durationMs=" + info.sabr.durationMs
                + " visitor=" + (info.sabr.visitorData != null));
        return info;
    }

    private static void installProxyFromEnv() {
        String proxy = System.getenv("YLIGHT_NET_PROXY");
        if (proxy == null || proxy.isEmpty()) {
            return;
        }
        // The JDK default proxy selector reads these on every connect, and
        // OkHttp falls back to it when no explicit proxy is set.
        String[] parts = proxy.split(":");
        System.setProperty("https.proxyHost", parts[0]);
        System.setProperty("https.proxyPort", parts[1]);
        System.setProperty("http.proxyHost", parts[0]);
        System.setProperty("http.proxyPort", parts[1]);
    }
}
