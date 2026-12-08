package com.ylight.app.innertube;

import com.ylight.app.core.YLog;

import java.io.IOException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import okhttp3.Request;
import okhttp3.Response;

/**
 * TV player extras SmartTube sends with every living-room player request:
 * the signatureTimestamp of the current TV (TCL) player JS. It changes when
 * YouTube ships a new player, so it is parsed from tv_config's player URL
 * and cached for a few hours.
 */
final class TvPlayerExtras {

    private static final String TAG = "TvPlayerExtras";
    private static final String TV_CONFIG_URL =
            "https://www.youtube.com/tv_config?action_get_config=true&client=lb4&theme=cl";
    private static final Pattern LIVING_ROOM_JS_URL = Pattern.compile(
            "\"WEB_PLAYER_CONTEXT_CONFIG_ID_LIVING_ROOM_WATCH\":\\{.*?\"jsUrl\":\"(.*?)\"",
            Pattern.DOTALL);
    private static final Pattern SIGNATURE_TIMESTAMP =
            Pattern.compile("signatureTimestamp:(\\d+)");
    private static final long TTL_MS = 6 * 60 * 60 * 1000L;

    private static volatile String cached;
    private static volatile long fetchedAtMs;

    private TvPlayerExtras() {
    }

    /** Live signatureTimestamp of the TV player JS, or the legacy default. */
    static String signatureTimestamp() {
        String value = cached;
        if (value != null && System.currentTimeMillis() - fetchedAtMs < TTL_MS) {
            return value;
        }
        // The config/JS fetches are occasionally flaky; two attempts.
        for (int attempt = 1; attempt <= 2; attempt++) {
            try {
                String parsed = fetch();
                if (parsed != null) {
                    cached = parsed;
                    fetchedAtMs = System.currentTimeMillis();
                    YLog.i(TAG, "signatureTimestamp " + parsed);
                    return parsed;
                }
                YLog.w(TAG, "signatureTimestamp not found (attempt " + attempt + ")");
            } catch (Exception e) {
                YLog.w(TAG, "signatureTimestamp fetch failed (attempt " + attempt
                        + "): " + e);
            }
        }
        YLog.w(TAG, "using fallback signatureTimestamp");
        return value != null ? value : "20789";
    }

    private static String fetch() throws IOException {
        String config = get(TV_CONFIG_URL);
        Matcher matcher = LIVING_ROOM_JS_URL.matcher(config);
        if (!matcher.find()) {
            return null;
        }
        String jsUrl = matcher.group(1);
        String ts = timestampOf(get("https://www.youtube.com" + jsUrl));
        if (ts != null) {
            return ts;
        }
        // The TCL build of the same player hash (SmartTube substitution).
        String tcl = jsUrl
                .replace("/tv-player-es6.vflset/tv-player-es6.js",
                        "/tv-player-es6-tcl.vflset/tv-player-es6-tcl.js")
                .replace("/tv-player-ias.vflset/tv-player-ias.js",
                        "/tv-player-es6-tcl.vflset/tv-player-es6-tcl.js");
        return tcl.equals(jsUrl) ? null : timestampOf(get("https://www.youtube.com" + tcl));
    }

    private static String timestampOf(String js) {
        Matcher ts = SIGNATURE_TIMESTAMP.matcher(js);
        return ts.find() ? ts.group(1) : null;
    }

    private static String get(String url) throws IOException {
        Request request = new Request.Builder()
                .url(url)
                .header("User-Agent", InnerTubeClients.TVHTML5.userAgent)
                .build();
        try (Response response = InnerTube.get().httpClient().newCall(request).execute()) {
            if (!response.isSuccessful() || response.body() == null) {
                throw new IOException("HTTP " + response.code() + " for " + url);
            }
            return response.body().string();
        }
    }
}
