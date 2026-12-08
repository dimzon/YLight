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
