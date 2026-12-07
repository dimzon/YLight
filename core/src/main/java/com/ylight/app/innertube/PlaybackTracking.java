package com.ylight.app.innertube;

import com.ylight.app.core.YLog;

import java.io.IOException;
import java.security.SecureRandom;
import java.util.LinkedHashMap;
import java.util.Map;

import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

/**
 * Server-side watch history, ported from MediaServiceCore/SmartTube:
 * the player response carries videostatsPlaybackUrl / videostatsWatchtimeUrl
 * with event id, visitor monitoring data and the "of" parameter; periodic
 * GETs to those URLs create/update the watch record and watch time.
 *
 * Disabled by default: the app never reports anything unless the user turns
 * "Save history to YouTube" on. Local play history is independent of this.
 */
public final class PlaybackTracking {

    private static final String TAG = "PlaybackTracking";
    private static final int CACHE_LIMIT = 32;
    private static final String STATS_UA =
            "Mozilla/5.0 (Linux armeabi-v7a; Android 7.1.2; Fire OS 6.0) "
                    + "Cobalt/22.lts.3.306369-gold (unlike Gecko) v8/8.8.278.8-jit "
                    + "gles Starboard/13, Amazon_ATV_mediatek8695_2019/NS6294 "
                    + "(Amazon, AFTMM, Wireless) com.amazon.firetv.youtube/22.3.r2.v66.0";

    private static final class Entry {
        final String playbackUrl;
        final String watchtimeUrl;
        final long lengthSec;

        Entry(String playbackUrl, String watchtimeUrl, long lengthSec) {
            this.playbackUrl = playbackUrl;
            this.watchtimeUrl = watchtimeUrl;
            this.lengthSec = lengthSec;
        }
    }

    private static final Map<String, Entry> CACHE =
            new LinkedHashMap<String, Entry>(16, 0.75f, true) {
                @Override
                protected boolean removeEldestEntry(Map.Entry<String, Entry> eldest) {
                    return size() > CACHE_LIMIT;
                }
            };

    private static final SecureRandom RANDOM = new SecureRandom();
    private static volatile boolean enabled;

    private static String activeVideoId;
    private static String activeCpn;
    private static float activeLastPosSec;

    private PlaybackTracking() {
    }

    public static void setEnabled(boolean value) {
        enabled = value;
    }

    public static boolean isEnabled() {
        return enabled;
    }

    /** Called for every player response; at least one base URL is required. */
    public static synchronized void store(String videoId, String playbackUrl,
                                          String watchtimeUrl, long lengthSec) {
        if (videoId == null || videoId.isEmpty()
                || (playbackUrl == null && watchtimeUrl == null)) {
            return;
        }
        CACHE.put(videoId, new Entry(playbackUrl, watchtimeUrl, lengthSec));
    }

    /** Starts a watch record for a freshly opened track. */
    public static void start(String videoId, float positionSec) {
        if (!canReport(videoId)) {
            return;
        }
        String cpn;
        String url;
        synchronized (PlaybackTracking.class) {
            Entry entry = CACHE.get(videoId);
            if (entry == null || entry.playbackUrl == null) {
                // Watch time alone still works once a playback record exists;
                // without one, skip until the next player response arrives.
                return;
            }
            cpn = newCpn();
            activeVideoId = videoId;
            activeCpn = cpn;
            activeLastPosSec = positionSec;
            url = entry.playbackUrl;
        }
        send(url, cpn, null, null, positionSec);
    }

    /** Periodic progress report (SmartTube syncs history every 3 minutes). */
    public static void update(String videoId, float positionSec) {
        if (!canReport(videoId)) {
            return;
        }
        String cpn;
        String url;
        float from;
        synchronized (PlaybackTracking.class) {
            Entry entry = CACHE.get(videoId);
            if (entry == null || entry.watchtimeUrl == null) {
                return;
            }
            if (!videoId.equals(activeVideoId) || activeCpn == null) {
                activeVideoId = videoId;
                activeCpn = newCpn();
                activeLastPosSec = 0f;
            }
            cpn = activeCpn;
            url = entry.watchtimeUrl;
            from = activeLastPosSec;
            activeLastPosSec = positionSec;
        }
        send(url, cpn, from, positionSec, positionSec);
    }

    /** Ends the current watch record (call on pause/stop/transition). */
    public static void flush(float positionSec) {
        String videoId;
        synchronized (PlaybackTracking.class) {
            videoId = activeVideoId;
            activeLastPosSec = positionSec;
        }
        if (videoId != null) {
            update(videoId, positionSec);
        }
    }

    private static boolean canReport(String videoId) {
        return enabled && videoId != null && !videoId.isEmpty()
                && LoginManager.isLoggedIn();
    }

    private static void send(String baseUrl, String cpn, Float fromSec,
                             Float toSec, float cmtSec) {
        HttpUrl base = HttpUrl.parse(baseUrl);
        if (base == null) {
            return;
        }
        HttpUrl.Builder builder = base.newBuilder()
                .addQueryParameter("cpn", cpn)
                .addQueryParameter("cmt", format(cmtSec));
        if (fromSec != null && toSec != null) {
            builder.addQueryParameter("st", format(fromSec))
                    .addQueryParameter("et", format(toSec));
        }
        String token = null;
        try {
            token = LoginManager.getAccessToken();
        } catch (IOException e) {
            YLog.w(TAG, "token unavailable: " + e);
        }
        Request.Builder request = new Request.Builder()
                .url(builder.build())
                .header("User-Agent", STATS_UA)
                .header("Referer", "https://www.youtube.com/tv");
        if (token != null) {
            request.header("Authorization", "Bearer " + token);
        }
        OkHttpClient client = InnerTube.get().httpClient();
        try {
            Response response = client.newCall(request.build()).execute();
            try {
                if (response.code() >= 400) {
                    YLog.w(TAG, "stats HTTP " + response.code() + " for " + baseUrl);
                } else {
                    YLog.d(TAG, "stats " + response.code()
                            + (fromSec != null ? " watchtime" : " playback")
                            + " cpn " + cpn);
                }
            } finally {
                response.close();
            }
        } catch (IOException e) {
            YLog.w(TAG, "stats request failed: " + e);
        }
    }

    private static String format(float seconds) {
        return String.format(java.util.Locale.US, "%.3f", seconds);
    }

    private static String newCpn() {
        String alphabet = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_";
        StringBuilder builder = new StringBuilder(16);
        for (int i = 0; i < 16; i++) {
            builder.append(alphabet.charAt(RANDOM.nextInt(alphabet.length())));
        }
        return builder.toString();
    }
}
