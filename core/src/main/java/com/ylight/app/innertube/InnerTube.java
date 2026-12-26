package com.ylight.app.innertube;

import com.ylight.app.core.YLog;


import org.json.JSONException;
import org.json.JSONObject;

import java.io.IOException;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.TimeUnit;

import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;

/**
 * Minimal InnerTube (youtubei/v1) client: plain HTTP POST + org.json.
 * Every request goes through the shared client built by YouTubeHttp, so the
 * selected network mode (system, DPI-bypass tricks, HTTP or SOCKS proxy)
 * applies to all API traffic.
 */
public final class InnerTube {

    public static final String TAG = "InnerTube";
    /** Public YouTube web API key every guest client sends (SmartTube too). */
    private static final String API_KEY = "AIzaSyAO_FJ2SlqU8Q4STEHLGCilw_Y9_11qcW8";

    private static volatile InnerTube instance;

    /** Visitor data learned from responseContext; may stay null until the first call. */
    private String visitorData; // best-effort, may stay null
    /** Visitor id learned from guest-only requests; never refreshed by signed-in calls. */
    private String guestVisitorData;
    /**
     * Privacy mode for playback: player/next requests use the guest visitor id
     * (never the one refreshed by authenticated calls) and never carry OAuth.
     * Watch-time stats are not sent by this app at all.
     */
    public static boolean isAnonymousPlayback() {
        return !com.ylight.app.core.UserSettingsStore.get().watchHistoryEnabled();
    }

    /** Visitor identity used for playback requests right now. */
    public String currentVisitor() {
        return isAnonymousPlayback() ? guestVisitorData : visitorData;
    }

    private static boolean isPlaybackEndpoint(String endpoint) {
        return "player".equals(endpoint) || "next".equals(endpoint);
    }

    /** Hosts that get DoH + ClientHello fragmentation. */
    public static Set<String> dpiTargetHosts() {
        return new LinkedHashSet<String>(Arrays.asList(
                "youtube.com",
                "www.youtube.com",
                "music.youtube.com",
                "*.googlevideo.com",
                "youtubei.googleapis.com",
                "oauth2.googleapis.com",
                "www.googleapis.com",
                "i.ytimg.com",
                "lh3.googleusercontent.com",
                "yt3.ggpht.com"));
    }

    /** Debug: an HTTP proxy from system properties (SmartTube-style). */
    private static java.net.Proxy httpProxy() {
        String host = System.getProperty("https.proxyHost");
        String port = System.getProperty("https.proxyPort");
        if (host == null || port == null) {
            return null;
        }
        try {
            return new java.net.Proxy(java.net.Proxy.Type.HTTP,
                    java.net.InetSocketAddress.createUnresolved(host,
                            Integer.parseInt(port)));
        } catch (RuntimeException e) {
            return null;
        }
    }

    private static OkHttpClient.Builder withProxy(OkHttpClient.Builder builder) {
        java.net.Proxy proxy = httpProxy();
        if (proxy != null) {
            builder.proxy(proxy);
            // Resolve the proxy host through the system resolver, not DoH.
            builder.dns(okhttp3.Dns.SYSTEM);
            YLog.i(TAG, "HTTP proxy " + proxy.address());
        }
        return builder;
    }

    private InnerTube() {
    }

    public static InnerTube get() {
        if (instance == null) {
            synchronized (InnerTube.class) {
                if (instance == null) {
                    instance = new InnerTube();
                }
            }
        }
        return instance;
    }

    /** Current API client for the selected network mode. */
    public OkHttpClient httpClient() {
        return com.ylight.app.net.YouTubeHttp.get().api();
    }

    public boolean isStealthActive() {
        return com.ylight.app.net.YouTubeHttp.get().isStealthActive();
    }

    /** Starts over from the direct path (e.g. after a network change). */
    public void resetStealth() {
        com.ylight.app.net.YouTubeHttp.reset();
    }

    /**
     * Executes a request over the client selected by the network mode: plain
     * system networking, the DPI-bypass tricks, or the configured proxy.
     * There is no automatic silent promotion any more - the user picks the
     * mode in Settings.
     */
    public Response execute(Request request) throws IOException {
        return com.ylight.app.net.YouTubeHttp.get().api()
                .newCall(request).execute();
    }

    private static volatile OkHttpClient plainHttp;

    /**
     * Plain client without the DPI-bypass transport: the same factory
     * configuration as the main client, which already forces HTTP/1.1 and
     * carries the cookie jar and the network mode. Callers that need a variant take
     * {@code newBuilder()} of this.
     */
    public static OkHttpClient plainClient() {
        if (plainHttp == null) {
            synchronized (InnerTube.class) {
                if (plainHttp == null) {
                    plainHttp = com.ylight.app.net.YouTubeHttp.get().plain();
                }
            }
        }
        return plainHttp;
    }

    /** Long-lived media sessions (SABR): no read timeout, same factory. */
    public static OkHttpClient streamClient() {
        return com.ylight.app.net.YouTubeHttp.get().stream();
    }

    /**
     * Drops the shared clients so a changed proxy takes effect on the next
     * request. Called from the settings screen.
     */
    public static void reset() {
        synchronized (InnerTube.class) {
            // The clients are immutable once built: drop the instance so the
            // next call rebuilds them from the factory with the new proxy.
            instance = null;
            plainHttp = null;
            com.ylight.app.net.YouTubeHttp.reset();
        }
    }

    public JSONObject call(InnerTubeClients.Client client, String endpoint, JSONObject body)
            throws IOException, JSONException {
        return call(client, endpoint, body, null, true);
    }

    /**
     * Raw variant: the caller provides the complete body (context included).
     * Used for client shapes that don't match buildContext (attested TV).
     */
    public JSONObject callRaw(InnerTubeClients.Client client, String endpoint, JSONObject body)
            throws IOException, JSONException {
        return call(client, endpoint, body, null, false);
    }

    /**
     * Raw variant with a pre-serialised body: the attested TV player request
     * must be byte-identical to the reference (its builder writes ": " after
     * keys), so the caller passes the exact string.
     */
    public JSONObject callRawJson(InnerTubeClients.Client client, String endpoint,
                                  String body) throws IOException, JSONException {
        return call(client, endpoint, null, body, false);
    }

    /**
     * Raw body without the client-name/version headers: the reference's
     * browse calls carry only the visitor header, exactly as captured.
     */
    public JSONObject callRawJsonPage(InnerTubeClients.Client client, String endpoint,
                                      String body) throws IOException, JSONException {
        return call(client, endpoint, null, body, false, false);
    }

    private JSONObject call(InnerTubeClients.Client client, String endpoint, JSONObject body,
                            String rawBody, boolean injectContext)
            throws IOException, JSONException {
        return call(client, endpoint, body, rawBody, injectContext, true);
    }

    private JSONObject call(InnerTubeClients.Client client, String endpoint, JSONObject body,
                            String rawBody, boolean injectContext, boolean clientHeaders)
            throws IOException, JSONException {
        boolean playback = isPlaybackEndpoint(endpoint);
        // TV playback attests with the TV session's identity (visitor from
        // the /tv page), never with the app's own visitor.
        String tvVisitor = playback && "TVHTML5".equals(client.clientName)
                ? com.ylight.app.pot.PoTokenStore.tvVisitorData() : null;
        // Empirically, only the TV client accepts the OAuth bearer token:
        // WEB_REMIX and player clients (ANDROID/IOS/...) answer HTTP 400
        // when Authorization is attached. SmartTube signs every TV request,
        // including /player (observed on the reference: the same token gives
        // 200 OK there, while an unsigned TV /player answers LOGIN_REQUIRED).
        String token = null;
        if (isTvAuthClient(client) && LoginManager.isLoggedIn()) {
            try {
                token = LoginManager.getAccessToken();
            } catch (IOException e) {
                YLog.w(TAG, "auth token unavailable: " + e);
            }
        }
        String requestVisitor = tvVisitor != null ? tvVisitor
                : playback && isAnonymousPlayback() ? guestVisitorData : visitorData;
        if (injectContext && body != null) {
            body.put("context", buildContext(client, requestVisitor, playback));
            if (requestVisitor != null && !body.has("visitorData")) {
                body.put("visitorData", requestVisitor);
            }
        }
        String serialized = rawBody != null ? rawBody : body.toString();
        // The raw bodies already name their visitor; the header must match it.
        if (requestVisitor == null && rawBody != null) {
            try {
                JSONObject parsed = new JSONObject(rawBody);
                JSONObject ctx = parsed.optJSONObject("context");
                JSONObject cl = ctx != null ? ctx.optJSONObject("client") : null;
                if (cl != null) {
                    requestVisitor = cl.optString("visitorData", null);
                }
            } catch (JSONException ignored) {
                // keep null
            }
        }
        YLog.d(TAG, endpoint + " via " + client.key + " body: " + truncate(serialized, 500));

        String requestUrl = "https://" + client.host + "/youtubei/v1/" + endpoint
                + "?prettyPrint=false";
        if (token == null) {
            // SmartTube parity: guest API calls carry the public web API key.
            requestUrl += "&key=" + API_KEY;
        }
        Request.Builder rb = new Request.Builder()
                .url(requestUrl)
                .post(RequestBody.create(MediaType.parse("application/json"),
                        serialized.getBytes("UTF-8")))
                .header("Content-Type", "application/json")
                // API calls carry the browser encoding; the BotGuard service
                // calls keep OkHttp's plain gzip, as the reference does.
                .header("Accept-Encoding", "gzip, deflate");
        if (client.userAgent != null) {
            rb.header("User-Agent", client.userAgent);
        }
        if (clientHeaders && client.clientIndex != null) {
            rb.header("X-YouTube-Client-Name", client.clientIndex);
            rb.header("X-YouTube-Client-Version", client.clientVersion);
        }
        if ("TVHTML5".equals(client.clientName)) {
            // SmartTube sends the plain TV referer on every api call.
            rb.header("Referer", "https://www.youtube.com/tv");
            // No manual Accept-Encoding: OkHttp adds gzip and decompresses
            // transparently; setting it by hand disables that.
        } else if ("TVHTML5_SIMPLY_EMBEDDED_PLAYER".equals(client.clientName)) {
            rb.header("Origin", "https://www.youtube.com");
        }
        if (requestVisitor != null) {
            rb.header("X-Goog-Visitor-Id", requestVisitor);
        }
        boolean authorized = token != null;
        if (token != null) {
            rb.header("Authorization", "Bearer " + token);
        }

        Request built = rb.build();
        YLog.d(TAG, endpoint + " via " + client.key + " -> " + built.url());
        for (String header : new String[]{"User-Agent", "X-YouTube-Client-Name",
                "X-YouTube-Client-Version", "X-Goog-Visitor-Id", "Referer",
                "Content-Type"}) {
            String value = built.header(header);
            if (value != null) {
                YLog.d(TAG, "  header " + header + ": "
                        + ("X-Goog-Visitor-Id".equals(header) ? truncate(value, 24) : truncate(value, 160)));
            }
        }
        YLog.d(TAG, "  auth: "
                + (built.header("Authorization") != null ? "bearer" : "none"));
        Response response = execute(built);
        try {
            if (response.code() != 200) {
                String errorBody = "";
                try {
                    if (response.body() != null) {
                        errorBody = response.body().string();
                        if (errorBody.length() > 400) {
                            errorBody = errorBody.substring(0, 400);
                        }
                    }
                } catch (IOException ignored) {
                    // Diagnostic only.
                }
                YLog.w(TAG, endpoint + " via " + client.key + " HTTP "
                        + response.code() + ": " + errorBody);
                throw new IOException(endpoint + " HTTP " + response.code());
            }
            String text = response.body().string();
            YLog.d(TAG, endpoint + " via " + client.key + " <- " + response.code()
                    + " (" + (text == null ? 0 : text.length()) + " bytes)");
            if (text == null || text.isEmpty()) {
                // Actions like history/pause return an empty body.
                return new JSONObject();
            }
            JSONObject json = new JSONObject(text);
            String vd = json.optString("visitorData", null);
            if (vd == null || vd.isEmpty()) {
                // Player/browse answers carry the visitor inside responseContext.
                JSONObject responseContext = json.optJSONObject("responseContext");
                if (responseContext != null) {
                    vd = responseContext.optString("visitorData", null);
                }
            }
            if (vd != null && !vd.isEmpty() && tvVisitor == null) {
                visitorData = vd;
                // Only requests made without an OAuth token may teach the
                // guest identity; signed-in browse responses must not leak
                // the account-linked visitor id into playback requests.
                if (!authorized) {
                    guestVisitorData = vd;
                }
            }
            return json;
        } finally {
            response.close();
        }
    }

    private static String truncate(String value, int max) {
        if (value == null) {
            return "null";
        }
        return value.length() <= max ? value : value.substring(0, max) + "...";
    }

    /** TV clients that accept the device-code OAuth bearer token. */
    private static boolean isTvAuthClient(InnerTubeClients.Client client) {
        return "TVHTML5".equals(client.clientName)
                || "TVHTML5_SIMPLY_EMBEDDED_PLAYER".equals(client.clientName);
    }

    private JSONObject buildContext(InnerTubeClients.Client c, String visitor,
                                    boolean playback)
            throws JSONException {
        JSONObject client = new JSONObject();
        client.put("clientName", c.clientName);
        client.put("clientVersion", c.clientVersion);
        client.put("hl", "en");
        client.put("gl", "US");
        if (c.androidSdkVersion != null) {
            client.put("androidSdkVersion", c.androidSdkVersion.intValue());
        }
        if (c.deviceModel != null) {
            client.put("deviceModel", c.deviceModel);
        }
        if (visitor != null) {
            // Attestation (PoToken) is bound to the visitor, so every client
            // must send the same identity it was minted for.
            client.put("visitorData", visitor);
        }
        if ("TVHTML5".equals(c.clientName)) {
            // SmartTube-style TV context: screen type and the TV user agent.
            client.put("clientScreen", "WATCH");
            if (c.userAgent != null) {
                client.put("userAgent", c.userAgent);
            }
            if (playback) {
                // The TV PoToken is bound to this id (tvAppInfo of /tv).
                String livingRoom = com.ylight.app.pot.PoTokenStore.livingRoomPoTokenId();
                if (livingRoom != null) {
                    client.put("tvAppInfo", new JSONObject()
                            .put("livingRoomPoTokenId", livingRoom));
                }
            }
        }
        JSONObject context = new JSONObject();
        context.put("client", client);
        return context;
    }
}
