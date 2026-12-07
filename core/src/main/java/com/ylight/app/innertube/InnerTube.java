package com.ylight.app.innertube;

import com.ylight.app.core.YLog;

import com.ylight.app.kvn.KvnOkHttp;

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
 * Every request goes through the KVN-fitted OkHttp client (DoH resolution
 * plus ClientHello fragmentation for YouTube hosts).
 */
public final class InnerTube {

    public static final String TAG = "InnerTube";

    private static volatile InnerTube instance;

    /** Direct client first; KVN is promoted automatically on the first failure. */
    private final OkHttpClient direct;
    private final OkHttpClient kvn;
    private volatile boolean stealthActive;
    private String visitorData; // best-effort, may stay null
    /** Visitor id learned from guest-only requests; never refreshed by signed-in calls. */
    private String guestVisitorData;
    /**
     * Privacy mode for playback: player/next requests use the guest visitor id
     * (never the one refreshed by authenticated calls) and never carry OAuth.
     * Watch-time stats are not sent by this app at all.
     */
    private static volatile boolean anonymousPlayback = true;

    public static void setAnonymousPlayback(boolean enabled) {
        anonymousPlayback = enabled;
    }

    public static boolean isAnonymousPlayback() {
        return anonymousPlayback;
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

    private InnerTube() {
        OkHttpClient.Builder plain = new OkHttpClient.Builder()
                .connectTimeout(10, TimeUnit.SECONDS)
                .readTimeout(20, TimeUnit.SECONDS);
        direct = plain.build();

        OkHttpClient.Builder stealth = new OkHttpClient.Builder()
                .connectTimeout(10, TimeUnit.SECONDS)
                .readTimeout(20, TimeUnit.SECONDS);
        KvnOkHttp.install(stealth, null, dpiTargetHosts());
        kvn = stealth.build();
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

    /** Current client (direct until a failure promotes KVN, like Rutorushka). */
    public OkHttpClient httpClient() {
        return stealthActive ? kvn : direct;
    }

    public boolean isStealthActive() {
        return stealthActive;
    }

    /** Starts over from the direct path (e.g. after a network change). */
    public void resetStealth() {
        stealthActive = false;
    }

    /**
     * Executes a request over the current strategy. The first IOException on
     * the direct path silently promotes KVN and retries the same request;
     * every later call keeps using KVN. This is the automatic "stealth" mode
     * from Rutorushka, with no user-visible switch.
     */
    public Response execute(Request request) throws IOException {
        OkHttpClient current = stealthActive ? kvn : direct;
        try {
            return current.newCall(request).execute();
        } catch (IOException e) {
            if (stealthActive) {
                throw e;
            }
            synchronized (this) {
                if (!stealthActive) {
                    stealthActive = true;
                    YLog.i(TAG, "direct request failed, switching to KVN: " + e);
                }
            }
            return kvn.newCall(request).execute();
        }
    }

    private static volatile OkHttpClient plainHttp;

    /**
     * Plain client without KVN fragmentation/DoH. SABR sessions to
     * googlevideo use this: their frontends tolerate the fragmented
     * ClientHello poorly, and when a system proxy is active the
     * fragmentation is unnecessary anyway.
     */
    public static OkHttpClient plainClient() {
        if (plainHttp == null) {
            synchronized (InnerTube.class) {
                if (plainHttp == null) {
                    plainHttp = new OkHttpClient.Builder()
                            .connectTimeout(10, TimeUnit.SECONDS)
                            .readTimeout(20, TimeUnit.SECONDS)
                            .build();
                }
            }
        }
        return plainHttp;
    }

    public JSONObject call(InnerTubeClients.Client client, String endpoint, JSONObject body)
            throws IOException, JSONException {
        boolean playback = isPlaybackEndpoint(endpoint);
        String requestVisitor = playback && anonymousPlayback ? guestVisitorData : visitorData;
        body.put("context", buildContext(client, requestVisitor));
        if (requestVisitor != null && !body.has("visitorData")) {
            body.put("visitorData", requestVisitor);
        }

        Request.Builder rb = new Request.Builder()
                .url("https://" + client.host + "/youtubei/v1/" + endpoint + "?prettyPrint=false")
                .post(RequestBody.create(MediaType.parse("application/json"),
                        body.toString().getBytes("UTF-8")))
                .header("Content-Type", "application/json");
        if (client.userAgent != null) {
            rb.header("User-Agent", client.userAgent);
        }
        if (client.clientIndex != null) {
            rb.header("X-YouTube-Client-Name", client.clientIndex);
            rb.header("X-YouTube-Client-Version", client.clientVersion);
        }
        if ("TVHTML5".equals(client.clientName)) {
            // SmartTube sends this Referer for its TV client.
            rb.header("Referer", "https://www.youtube.com/tv");
        }
        if (requestVisitor != null) {
            rb.header("X-Goog-Visitor-Id", requestVisitor);
        }
        // Empirically, only the TV client accepts the OAuth bearer token:
        // WEB_REMIX and player clients (ANDROID/IOS/...) answer HTTP 400
        // when Authorization is attached. Matches SmartTube, which signs
        // only its TV requests.
        String token = null;
        if (!playback && "TVHTML5".equals(client.clientName) && LoginManager.isLoggedIn()) {
            try {
                token = LoginManager.getAccessToken();
                if (token != null) {
                    rb.header("Authorization", "Bearer " + token);
                }
            } catch (IOException e) {
                YLog.w(TAG, "auth token unavailable: " + e);
            }
        }
        boolean authorized = token != null;

        Response response = execute(rb.build());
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
            if (text == null || text.isEmpty()) {
                // Actions like history/pause return an empty body.
                return new JSONObject();
            }
            JSONObject json = new JSONObject(text);
            String vd = json.optString("visitorData", null);
            if (vd != null && !vd.isEmpty()) {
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

    private JSONObject buildContext(InnerTubeClients.Client c, String visitor)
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
        if ("TVHTML5".equals(c.clientName)) {
            // SmartTube-style TV context: screen type and the TV user agent.
            client.put("clientScreen", "WATCH");
            if (c.userAgent != null) {
                client.put("userAgent", c.userAgent);
            }
            if (visitor != null) {
                client.put("visitorData", visitor);
            }
        }
        JSONObject context = new JSONObject();
        context.put("client", client);
        return context;
    }
}
