package com.ylight.app.innertube;

import com.ylight.app.core.YLog;
import com.ylight.app.net.YouTubeHttp;

import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;

import java.io.IOException;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import okhttp3.HttpUrl;
import okhttp3.Response;

/** Selects one TV player build and keeps that build for the entire player request. */
public final class TvPlayerExtras {
    private static final String TAG = "TvPlayerExtras";
    private static final HttpUrl TV_PAGE = HttpUrl.get("https://www.youtube.com/tv");
    private static final String TV_CONFIG =
            "https://www.youtube.com/tv_config?action_get_config=true&client=lb4&theme=cl";
    private static final String HTTP_UA = "okhttp/3.12.13";
    private static final long REFRESH_MS = TimeUnit.HOURS.toMillis(10);
    private static final Pattern PAGE_PLAYER = Pattern.compile(
            "\"player_url\"\\s*:\\s*(\"(?:\\\\.|[^\"\\\\])*\")");
    private static final Pattern BUILD_ID = Pattern.compile("[A-Za-z0-9_-]+");
    private static final Pattern TIMESTAMP = Pattern.compile("signatureTimestamp\\s*:\\s*(\\d+)");
    private static final Pattern N_VALUE = Pattern.compile("[A-Za-z0-9_-]{1,256}");
    private static final String TCL = "tv-player-es6-tcl";
    private static final String IAS_TCL = "tv-player-ias-tcl";
    private static final String WEB = "tv-player-es6";

    /** TCL build in its ES6 form (the WebView runtime). */
    public static final int VARIANT_TCL_ES6 = 0;
    /**
     * TCL build in its ES5 "ias" form. It computes the same n as the ES6 TCL
     * build (verified on the box) but is parseable by Rhino.
     */
    public static final int VARIANT_TCL_IAS = 1;

    private static volatile int playerVariant = VARIANT_TCL_ES6;

    public static void setPlayerVariant(int variant) {
        playerVariant = variant == VARIANT_TCL_IAS ? VARIANT_TCL_IAS : VARIANT_TCL_ES6;
    }

    private static String variant() {
        return playerVariant == VARIANT_TCL_IAS ? IAS_TCL : TCL;
    }

    interface Source {
        String page(String url, String userAgent) throws IOException;
        String script(String url) throws IOException;
    }

    /**
     * Runs the selected TV player's own n transform. Implemented by the
     * Android WebView runtime; the JVM tests leave it unset.
     */
    public interface MediaUrlProcessor {
        String prepare(String playerUrl, String playerSource, String input) throws IOException;
    }

    private static volatile MediaUrlProcessor mediaUrlProcessor;

    public static void setMediaUrlProcessor(MediaUrlProcessor processor) {
        mediaUrlProcessor = processor;
    }

    private static final TvPlayerExtras INSTANCE = new TvPlayerExtras(new Source() {
        @Override
        public String page(String url, String userAgent) throws IOException {
            return YouTubeHttp.get().getPageText(url, userAgent);
        }

        @Override
        public String script(String url) throws IOException {
            try (Response response = YouTubeHttp.get().getRaw(url, HTTP_UA)) {
                if (!response.isSuccessful() || response.body() == null) {
                    throw new IOException("TV player script HTTP " + response.code());
                }
                return response.body().string();
            }
        }
    });

    private final Source source;
    private String pageBuild;
    private String configBuild;
    private long pageReadAt;
    private Build cached;

    TvPlayerExtras(Source source) {
        this.source = source;
    }

    public static TvPlayerExtras get() {
        return INSTANCE;
    }

    /** Accept the /tv page already fetched for this session. */
    public synchronized void observeTvPage(String page) {
        Matcher match = PAGE_PLAYER.matcher(page);
        String selected = null;
        if (match.find()) {
            try {
                Object value = new JSONTokener(match.group(1)).nextValue();
                if (value instanceof String) {
                    selected = buildId((String) value);
                }
            } catch (JSONException ignored) {
                // The config can still supply the player when the page is incomplete.
            }
        }
        pageBuild = selected;
        pageReadAt = System.nanoTime();
    }

    public static void observeTvConfig(String page) {
        INSTANCE.observeConfig(page);
    }

    synchronized void observeConfig(String page) {
        configBuild = null;
        int start = page.indexOf('{'); // tv_config may carry an anti-XSSI prefix.
        if (start < 0) {
            return;
        }
        try {
            JSONObject contexts = new JSONObject(page.substring(start)).optJSONObject("webPlayerContextConfig");
            JSONObject watch = contexts == null ? null
                    : contexts.optJSONObject("WEB_PLAYER_CONTEXT_CONFIG_ID_LIVING_ROOM_WATCH");
            if (watch != null) {
                configBuild = buildId(watch.optString("jsUrl", ""));
            }
        } catch (JSONException ignored) {
            // A malformed config does not invalidate a player URL supplied by /tv.
        }
    }

    private static String buildId(String value) {
        HttpUrl url = TV_PAGE.resolve(value);
        if (url == null || !url.isHttps() || !TV_PAGE.host().equals(url.host())
                || TV_PAGE.port() != url.port() || !url.username().isEmpty() || !url.password().isEmpty()) {
            return null;
        }
        List<String> path = url.pathSegments();
        if (path.size() < 4 || !"s".equals(path.get(0)) || !"player".equals(path.get(1))
                || !BUILD_ID.matcher(path.get(2)).matches() || !path.get(path.size() - 1).endsWith(".js")) {
            return null;
        }
        return path.get(2);
    }

    synchronized Build load() throws IOException {
        long now = System.nanoTime();
        if (pageReadAt == 0 || TimeUnit.NANOSECONDS.toMillis(now - pageReadAt) >= REFRESH_MS) {
            // A kept session may skip the page fetch on startup.
            try {
                observeTvPage(source.page(TV_PAGE.toString(), InnerTubeClients.TVHTML5.userAgent));
            } catch (IOException e) {
                // Keep the last build available and retry the page on the next load.
                YLog.w(TAG, "TV page refresh failed: " + e.getMessage());
            }
        }
        if (pageBuild == null && configBuild == null) {
            observeConfig(source.page(TV_CONFIG, HTTP_UA));
        }
        String selected = pageBuild != null ? pageBuild : configBuild;
        if (selected == null) {
            throw new IOException("TV page and config did not supply a player build");
        }
        if (cached != null && selected.equals(cached.id)) {
            return cached;
        }
        String js = source.script(scriptUrl(selected, variant()));
        Matcher match = TIMESTAMP.matcher(js);
        if (!match.find()) {
            throw new IOException("Missing signatureTimestamp for " + variant() + " player " + selected);
        }
        int timestamp;
        try {
            timestamp = Integer.parseInt(match.group(1));
        } catch (NumberFormatException e) {
            throw new IOException("Invalid signatureTimestamp for " + variant() + " player " + selected, e);
        }
        cached = new Build(selected, scriptUrl(selected, variant()), js, timestamp, source);
        YLog.i(TAG, "TV player " + selected + " from " + (pageBuild != null ? "/tv" : "/tv_config")
                + ", signatureTimestamp=" + timestamp);
        return cached;
    }

    private static String scriptUrl(String id, String variant) {
        return "https://www.youtube.com/s/player/" + id + "/" + variant + ".vflset/" + variant + ".js";
    }

    /**
     * The reference runs the SABR URL's {@code n} through the TV player's own
     * transform before the media session starts. Without it the server refuses
     * the first SABR request with an empty 403. Only that one query value is
     * replaced: every other byte of the signed address is preserved.
     */
    static String prepareStreamUrl(String url, Build build) throws IOException {
        MediaUrlProcessor processor = mediaUrlProcessor;
        if (processor == null || build == null) {
            return url;
        }
        int[] span = queryValue(url, "n");
        if (span == null) {
            YLog.w(TAG, "SABR URL has no n parameter");
            return url;
        }
        String input = percentDecode(url.substring(span[0], span[1]));
        String output = processor.prepare(build.scriptUrl, build.script, input);
        if (output == null || !N_VALUE.matcher(output).matches()) {
            throw new IOException("TV player returned an invalid n value");
        }
        if (input.equals(output)) {
            YLog.w(TAG, "TV player script did not change n");
        }
        return url.substring(0, span[0]) + output + url.substring(span[1]);
    }

    /** [valueStart, valueEnd) of the first literal query parameter, or null. */
    private static int[] queryValue(String url, String name) {
        int query = url.indexOf('?');
        if (query < 0) {
            return null;
        }
        int end = url.indexOf('#', query);
        if (end < 0) {
            end = url.length();
        }
        int i = query + 1;
        while (i < end) {
            int amp = url.indexOf('&', i);
            int stop = amp < 0 || amp > end ? end : amp;
            int eq = url.indexOf('=', i);
            if (eq >= i && eq < stop && eq == i + name.length()
                    && url.regionMatches(i, name, 0, name.length())) {
                return new int[]{eq + 1, stop};
            }
            i = stop + 1;
        }
        return null;
    }

    private static String percentDecode(String value) {
        if (value.indexOf('%') < 0) {
            return value;
        }
        java.io.ByteArrayOutputStream out = new java.io.ByteArrayOutputStream(value.length());
        for (int i = 0; i < value.length(); i++) {
            char c = value.charAt(i);
            if (c == '%' && i + 2 < value.length()) {
                int high = Character.digit(value.charAt(i + 1), 16);
                int low = Character.digit(value.charAt(i + 2), 16);
                if (high >= 0 && low >= 0) {
                    out.write((high << 4) | low);
                    i += 2;
                    continue;
                }
            }
            byte[] bytes = String.valueOf(c).getBytes(java.nio.charset.StandardCharsets.UTF_8);
            out.write(bytes, 0, bytes.length);
        }
        return new String(out.toByteArray(), java.nio.charset.StandardCharsets.UTF_8);
    }

    static final class Build {
        final String id;
        final String scriptUrl;
        final String script;
        final int signatureTimestamp;
        private final Source source;

        Build(String id, String scriptUrl, String script, int signatureTimestamp, Source source) {
            this.id = id;
            this.scriptUrl = scriptUrl;
            this.script = script;
            this.signatureTimestamp = signatureTimestamp;
            this.source = source;
        }

        void fetchTclJs() {
            refetch(TCL);
        }

        void fetchWebJs() {
            refetch(WEB);
        }

        private void refetch(String variant) {
            try {
                source.script(scriptUrl(id, variant));
            } catch (IOException e) {
                YLog.w(TAG, variant + " refresh failed for " + id + ": " + e.getMessage());
            }
        }
    }
}
