package com.ylight.app.scrobble;

import java.io.IOException;

import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import com.ylight.app.net.YouTubeHttp;

/**
 * ListenBrainz API client: validate-token, playing-now, and scrobbles. Every
 * request goes through {@link YouTubeHttp} so the configured proxy/network
 * mode applies; the Authorization header is the user's token.
 *
 * <p>Ported from ytm-rs/Aeri (Kinada) listenbrainz.rs.
 */
public final class ListenBrainzClient {

    public static final String DEFAULT_ROOT = "https://api.listenbrainz.org/1/";
    private static final String UA = "YLight/1.0 (GPL-3.0 Android client)";

    private final String root;
    private final String token;

    public ListenBrainzClient(String token) {
        this(DEFAULT_ROOT, token);
    }

    public ListenBrainzClient(String root, String token) {
        this.root = root != null && root.endsWith("/") ? root
                : (root == null ? DEFAULT_ROOT : root + "/");
        this.token = token;
    }

    /**
     * The API root typed in Settings, ending in '/'; empty or listenbrainz.org's
     * own is null (use DEFAULT_ROOT). A missing scheme means https.
     */
    public static String apiRoot(String input) {
        if (input == null) {
            return null;
        }
        String s = input.trim();
        boolean scheme = s.contains("://");
        s = s.replaceAll("/+$", "");
        if (s.isEmpty()) {
            return null;
        }
        String url = scheme ? s + "/" : "https://" + s + "/";
        return url.equals(DEFAULT_ROOT) ? null : url;
    }

    /** Validates the token; returns the account name, or throws IOException. */
    public String validateToken() throws IOException {
        Request request = new Request.Builder()
                .url(root + "validate-token")
                .header("Authorization", "Token " + token)
                .header("User-Agent", UA)
                .get()
                .build();
        try (Response response = YouTubeHttp.get().execute(request)) {
            if (!response.isSuccessful() || response.body() == null) {
                throw new IOException("validate-token HTTP " + response.code());
            }
            try {
                JSONObject v = new JSONObject(response.body().string());
                if (!v.optBoolean("valid", false)) {
                    throw new IOException("token refused");
                }
                return v.optString("user_name", "");
            } catch (JSONException e) {
                throw new IOException("validate-token parse", e);
            }
        }
    }

    /** "playing now" for a track that just started (no listened_at in the payload). */
    public void nowPlaying(Listen listen) throws IOException {
        try {
            JSONArray payload = new JSONArray();
            JSONObject one = new JSONObject();
            one.put("track_metadata", metadata(listen));
            payload.put(one);
            submit("playing_now", payload, true);
        } catch (JSONException e) {
            throw new IOException("playing_now body", e);
        }
    }

    /** One finished listen ("single"). */
    public void scrobble(Listen listen) throws IOException {
        submit("single", listens(listen), true);
    }

    /** A backlog of queued listens ("import"). */
    public void scrobbleBatch(java.util.List<Listen> batch) throws IOException {
        if (batch == null || batch.isEmpty()) {
            return;
        }
        JSONArray payload = new JSONArray();
        try {
            for (Listen l : batch) {
                JSONObject one = new JSONObject();
                one.put("listened_at", l.timestampSec);
                one.put("track_metadata", metadata(l));
                payload.put(one);
            }
            submit(batch.size() == 1 ? "single" : "import", payload, false);
        } catch (JSONException e) {
            throw new IOException("scrobble body", e);
        }
    }

    private static JSONArray listens(Listen listen) throws IOException {
        try {
            JSONArray payload = new JSONArray();
            JSONObject one = new JSONObject();
            one.put("listened_at", listen.timestampSec);
            one.put("track_metadata", metadata(listen));
            payload.put(one);
            return payload;
        } catch (JSONException e) {
            throw new IOException("listen body", e);
        }
    }

    private static JSONObject metadata(Listen l) throws IOException {
        try {
            JSONObject info = new JSONObject();
            info.put("media_player", "YLight");
            info.put("submission_client", "YLight");
            info.put("submission_client_version", "1.0");
            info.put("music_service", "music.youtube.com");
            info.put("music_service_name", "YouTube Music");
            info.put("origin_url", "https://music.youtube.com/watch?v=" + l.videoId);
            if (l.durationMs != null && l.durationMs > 0) {
                info.put("duration_ms", l.durationMs);
            }
            JSONObject m = new JSONObject();
            m.put("artist_name", l.artist);
            m.put("track_name", l.track);
            if (l.album != null && !l.album.isEmpty()) {
                m.put("release_name", l.album);
            }
            m.put("additional_info", info);
            return m;
        } catch (JSONException e) {
            throw new IOException("metadata", e);
        }
    }

    private void submit(String listenType, JSONArray payload, boolean nowPlaying)
            throws IOException {
        try {
            JSONObject body = new JSONObject();
            body.put("listen_type", listenType);
            body.put("payload", payload);
            Request request = new Request.Builder()
                    .url(root + "submit-listens")
                    .header("Authorization", "Token " + token)
                    .header("User-Agent", UA)
                    .header("Content-Type", "application/json")
                    .post(RequestBody.create(YouTubeHttp.JSON, body.toString()))
                    .build();
            try (Response response = YouTubeHttp.get().execute(request)) {
                if (!response.isSuccessful()) {
                    String error = "";
                    if (response.body() != null) {
                        try {
                            error = new JSONObject(response.body().string())
                                    .optString("error", "");
                        } catch (JSONException ignored) {
                            // keep the bare status
                        }
                    }
                    throw new IOException("submit-listens HTTP " + response.code()
                            + (error.isEmpty() ? "" : ": " + error));
                }
            }
        } catch (JSONException e) {
            throw new IOException("submit body", e);
        }
    }
}
