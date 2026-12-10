package com.ylight.app.debug;

import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;

import com.ylight.app.AppWiring;
import com.ylight.app.innertube.Track;
import com.ylight.app.innertube.YtMusic;
import com.ylight.app.player.DownloadService;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * Debug-only launcher: starts a download without walking the UI.
 *
 * Usage:
 *   adb shell am start -n com.ylight.app/com.ylight.app.debug.TestDownloadActivity \
 *       --es videoId T1tl66trXTQ --es title "Adele - Hello" --es author "Adele"
 *
 * Or by query (first search result):
 *   adb shell am start -n com.ylight.app/com.ylight.app.debug.TestDownloadActivity \
 *       --es query "adele hello"
 *
 * Optional: --es format mka|m4a switches the download format before starting;
 * --ez play true starts playback of the resolved track instead of downloading.
 *
 * Debug source set only: the activity is absent from release builds.
 */
public final class TestDownloadActivity extends Activity {

    private static final String TAG = "TestDownload";

    private static final String EXTRA_VIDEO_ID = "videoId";
    private static final String EXTRA_TITLE = "title";
    private static final String EXTRA_AUTHOR = "author";
    private static final String EXTRA_QUERY = "query";
    private static final String EXTRA_FORMAT = "format";
    private static final String EXTRA_PLAY = "play";

    private final ExecutorService io = Executors.newSingleThreadExecutor();
    private final Handler main = new Handler(Looper.getMainLooper());

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        AppWiring.init(getApplicationContext());

        if (getIntent().hasExtra("mixVideo")) {
            final String videoId = getIntent().getStringExtra("mixVideo");
            final String playlistId = getIntent().getStringExtra("mixPlaylist");
            final String title = getIntent().getStringExtra("mixTitle");
            io.execute(new Runnable() {
                @Override
                public void run() {
                    com.ylight.app.player.PlaybackService.requestMusicMix(
                            TestDownloadActivity.this,
                            new Track(videoId, title, null, null, null), playlistId);
                }
            });
            finish();
            return;
        }

        if (getIntent().getBooleanExtra("musicMixes", false)) {
            io.execute(new Runnable() {
                @Override
                public void run() {
                    try {
                        java.util.List<YtMusic.MusicMix> mixes = YtMusic.musicMixes();
                        for (YtMusic.MusicMix mix : mixes) {
                            Log.i(TAG, "mix: " + mix.title + " | " + mix.subtitle
                                    + " | video=" + mix.videoId
                                    + " | playlist=" + mix.playlistId);
                        }
                        Log.i(TAG, "musicMixes ok: " + mixes.size());
                    } catch (Exception e) {
                        Log.w(TAG, "musicMixes failed: " + e);
                    }
                    main.post(new Runnable() {
                        @Override
                        public void run() {
                            finish();
                        }
                    });
                }
            });
            return;
        }

        String format = getIntent().getStringExtra(EXTRA_FORMAT);
        if ("mka".equalsIgnoreCase(format)) {
            AppWiring.setDownloadFormat(1);
            Log.i(TAG, "download format -> MKA");
        } else if ("m4a".equalsIgnoreCase(format)) {
            AppWiring.setDownloadFormat(0);
            Log.i(TAG, "download format -> M4A");
        }

        String proxy = getIntent().getStringExtra("proxy");
        if (proxy != null && proxy.contains(":")) {
            String[] parts = proxy.split(":");
            System.setProperty("https.proxyHost", parts[0]);
            System.setProperty("https.proxyPort", parts[1]);
            System.setProperty("http.proxyHost", parts[0]);
            System.setProperty("http.proxyPort", parts[1]);
            Log.i(TAG, "HTTP proxy " + proxy);
        }

        String sabrClient = getIntent().getStringExtra("sabrClient");
        if (sabrClient != null && !sabrClient.isEmpty()) {
            YtMusic.SABR_CLIENT_OVERRIDE = sabrClient;
            Log.i(TAG, "SABR client override: " + sabrClient);
        }
        String potChallenge = getIntent().getStringExtra("potChallenge");
        if (potChallenge != null && !potChallenge.isEmpty()) {
            com.ylight.app.pot.PoTokenStore.invalidateCache();
            com.ylight.app.potweb.WebViewPoToken.CHALLENGE_SOURCE = potChallenge;
            Log.i(TAG, "PoToken challenge source: " + potChallenge);
        }
        String cpn = getIntent().getStringExtra("cpn");
        if (cpn != null && !cpn.isEmpty()) {
            YtMusic.CPN_OVERRIDE = cpn;
            Log.i(TAG, "cpn fixed: " + cpn);
        }
        // Debug: run with a token captured elsewhere (the reference's kept
        // token), to separate "our request" from "our token".
        String fixedPot = getIntent().getStringExtra("fixedPot");
        if (fixedPot != null && !fixedPot.isEmpty()) {
            final String pot = fixedPot;
            final String visitor = getIntent().getStringExtra("fixedVisitor");
            final String room = getIntent().getStringExtra("fixedRoom");
            com.ylight.app.pot.PoTokenStore.set(new com.ylight.app.pot.PoTokenProvider() {
                @Override
                public byte[] tokenFor(String identifier) {
                    return android.util.Base64.decode(
                            pot.replace('-', '+').replace('_', '/'),
                            android.util.Base64.DEFAULT);
                }

                @Override
                public String tvVisitorData() {
                    return visitor;
                }

                @Override
                public String livingRoomPoTokenId() {
                    return room;
                }
            });
            Log.i(TAG, "fixed PoToken in use, room=" + room);
        }
        if (getIntent().getBooleanExtra("egress", false)) {
            probeEgress();
            return;
        }
        String sabrUrl = getIntent().getStringExtra("sabrUrl");
        String sabrUrlFile = getIntent().getStringExtra("sabrUrlFile");
        if (sabrUrlFile != null && !sabrUrlFile.isEmpty()) {
            try {
                sabrUrl = new String(readAll(new java.io.File(getFilesDir(), sabrUrlFile)),
                        "UTF-8").trim();
            } catch (Exception e) {
                Log.w(TAG, "sabr url file failed: " + e);
            }
        }
        if (sabrUrl != null && !sabrUrl.isEmpty()) {
            replaySabr(sabrUrl, getIntent().getStringExtra("sabrBodyFile"));
            return;
        }
        if (getIntent().getBooleanExtra("noPot", false)) {
            com.ylight.app.pot.PoTokenStore.clear();
            Log.i(TAG, "PoToken provider disabled for this run");
        }

        String playerBodyFile = getIntent().getStringExtra("playerBodyFile");
        if (playerBodyFile != null && !playerBodyFile.isEmpty()) {
            dispatchPlayerReplay(playerBodyFile,
                    getIntent().getStringExtra("visitorHeader"));
            return;
        }

        final String videoId = getIntent().getStringExtra(EXTRA_VIDEO_ID);
        final String query = getIntent().getStringExtra(EXTRA_QUERY);
        final boolean play = getIntent().getBooleanExtra(EXTRA_PLAY, false);

        if (videoId != null && !videoId.isEmpty()) {
            dispatch(new Track(videoId, getIntent().getStringExtra(EXTRA_TITLE),
                    getIntent().getStringExtra(EXTRA_AUTHOR), null, null), play);
            return;
        }
        if (query != null && !query.isEmpty()) {
            io.execute(new Runnable() {
                @Override
                public void run() {
                    Track track = null;
                    try {
                        List<Track> found = YtMusic.search(query);
                        if (!found.isEmpty()) {
                            track = found.get(0);
                        }
                    } catch (Exception e) {
                        Log.w(TAG, "search failed: " + e);
                    }
                    final Track result = track;
                    main.post(new Runnable() {
                        @Override
                        public void run() {
                            dispatch(result, play);
                        }
                    });
                }
            });
            return;
        }
        Log.w(TAG, "no videoId/query extra");
        finish();
    }

    /** Debug: POST a captured SABR request and report what the server says. */    private void replaySabr(final String url, final String bodyName) {
        io.execute(new Runnable() {
            @Override
            public void run() {
                try {
                    java.io.File file = bodyName != null && bodyName.startsWith("/")
                            ? new java.io.File(bodyName)
                            : new java.io.File(getFilesDir(), bodyName);
                    byte[] body = readAll(file);
                    okhttp3.Request request = new okhttp3.Request.Builder()
                            .url(url)
                            .post(okhttp3.RequestBody.create(
                                    okhttp3.MediaType.parse("application/x-protobuf"), body))
                            .header("Accept", "application/vnd.yt-ump")
                            .header("Content-Type", "application/x-protobuf")
                            .build();
                    Log.i(TAG, "sabr replay: " + url.length() + " url chars, body "
                            + body.length + "B");
                    try (okhttp3.Response response = com.ylight.app.sabr.SabrDownloader
                            .sharedClient().newCall(request).execute()) {
                        byte[] bytes = response.body() != null
                                ? response.body().bytes() : new byte[0];
                        Log.i(TAG, "sabr replay -> " + response.code() + " len="
                                + bytes.length + " type="
                                + response.header("Content-Type"));
                        Log.i(TAG, "sabr replay headers: " + response.headers());
                        if (bytes.length > 0 && bytes.length < 4096) {
                            Log.i(TAG, "sabr replay body b64: "
                                    + android.util.Base64.encodeToString(bytes,
                                    android.util.Base64.NO_WRAP));
                            Log.i(TAG, "sabr replay body hex: " + hexOf(bytes));
                        }
                    }
                } catch (Exception e) {
                    Log.w(TAG, "sabr replay failed: " + e);
                }
            }
        });
    }

    private static String hexOf(byte[] bytes) {
        StringBuilder out = new StringBuilder(bytes.length * 2);
        for (byte b : bytes) {
            out.append(String.format("%02x", b));
        }
        return out.toString();
    }

    private static byte[] readAll(java.io.File file) throws java.io.IOException {
        try (java.io.InputStream in = new java.io.FileInputStream(file)) {
            java.io.ByteArrayOutputStream out = new java.io.ByteArrayOutputStream();
            byte[] buffer = new byte[8192];
            int read;
            while ((read = in.read(buffer)) != -1) {
                out.write(buffer, 0, read);
            }
            return out.toByteArray();
        }
    }

    /**
     * Debug: which address do our HTTP paths egress from? The player and the
     * SABR requests must show the same one, or the token is rejected.
     */
    private void probeEgress() {
        io.execute(new Runnable() {
            @Override
            public void run() {
                for (String url : new String[]{"http://api.ipify.org",
                        "http://ifconfig.me/ip", "https://ipinfo.io/ip"}) {
                    reportEgress("sabr", url, com.ylight.app.sabr.SabrDownloader.sharedClient());
                    reportEgress("plain", url, com.ylight.app.innertube.InnerTube.plainClient());
                }
            }
        });
    }

    private void reportEgress(String label, String url, okhttp3.OkHttpClient client) {
        try {
            okhttp3.Request request = new okhttp3.Request.Builder().url(url).build();
            try (okhttp3.Response response = client.newCall(request).execute()) {
                String body = response.body() != null ? response.body().string().trim() : "";
                Log.i(TAG, "egress " + label + " " + url + " -> " + response.code() + " " + body);
            }
        } catch (Exception e) {
            Log.w(TAG, "egress " + label + " " + url + " failed: " + e);
        }
    }

    /**
     * Debug replay: POST the given JSON as the TV player request and report
     * whether the server carried the PoToken into the SABR URL.
     * adb: --es playerBodyFile /sdcard/body.json
     */
    private void dispatchPlayerReplay(final String path, final String visitorHeader) {
        io.execute(new Runnable() {
            @Override
            public void run() {
                try {
                    String json = new String(java.nio.file.Files.readAllBytes(
                            java.nio.file.Paths.get(path)), "UTF-8");
                    org.json.JSONObject body = new org.json.JSONObject(json);
                    if (visitorHeader != null && !visitorHeader.isEmpty()) {
                        com.ylight.app.pot.PoTokenStore.set(
                                new com.ylight.app.pot.PoTokenProvider() {
                                    @Override
                                    public byte[] tokenFor(String identifier) {
                                        return null;
                                    }

                                    @Override
                                    public String tvVisitorData() {
                                        return visitorHeader;
                                    }
                                });
                    }
                    org.json.JSONObject response = com.ylight.app.innertube.InnerTube.get()
                            .callRaw(com.ylight.app.innertube.InnerTubeClients.TVHTML5,
                                    "player", body);
                    org.json.JSONObject playability =
                            response.optJSONObject("playabilityStatus");
                    Log.i(TAG, "REPLAY status "
                            + (playability != null ? playability.optString("status") : "?")
                            + " reason=" + (playability != null
                            ? playability.optString("reason") : "?"));
                    org.json.JSONObject streamingData =
                            response.optJSONObject("streamingData");
                    String sabrUrl = streamingData != null
                            ? streamingData.optString("serverAbrStreamingUrl", "") : "";
                    Log.i(TAG, "REPLAY sabrUrl pot=" + sabrUrl.contains("pot=")
                            + " len=" + sabrUrl.length());
                    if (!sabrUrl.isEmpty()) {
                        Log.i(TAG, "REPLAY sabrUrl=" + sabrUrl);
                    }
                } catch (Exception e) {
                    Log.w(TAG, "REPLAY failed: " + e);
                }
            }
        });
    }

    private void dispatch(Track track, boolean play) {
        if (track == null) {
            Log.w(TAG, "nothing to do");
            finish();
            return;
        }
        Log.i(TAG, (play ? "play " : "download ") + track.videoId
                + " \"" + track.title + "\"");
        if (play) {
            final Track toPlay = track;
            startService(new android.content.Intent(this,
                    com.ylight.app.player.PlaybackService.class));
            // The service publishes its instance on create; retry briefly.
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() {
                @Override
                public void run() {
                    com.ylight.app.player.PlaybackService.playNow(
                            java.util.Collections.singletonList(toPlay), 0);
                }
            }, 1500);
        } else {
            DownloadService.start(this, track);
        }
        finish();
    }

    @Override
    protected void onDestroy() {
        io.shutdownNow();
        super.onDestroy();
    }
}
