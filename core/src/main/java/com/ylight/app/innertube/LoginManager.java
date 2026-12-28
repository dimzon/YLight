package com.ylight.app.innertube;

import com.ylight.app.core.Storage;
import com.ylight.app.core.YLog;

import org.json.JSONException;
import org.json.JSONObject;

import java.io.IOException;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;

/**
 * Google OAuth2 device-code sign-in, mirroring what SmartTube/VTube actually
 * run at runtime (verified on a live VTube install):
 *
 *  - OAuth client "YouTube on TV" (861556708454-...),
 *  - V2 flow: JSON requests to youtube.com/o/oauth2/{device/code,token},
 *    body carries a persisted device_id and model_name "ytlr::",
 *    scope "http://gdata.youtube.com https://www.googleapis.com/auth/youtube-paid-content",
 *  - device grant type "http://oauth.net/grant_type/device/1.0",
 *  - refresh-token grant on the same endpoint.
 */
public final class LoginManager {

    private static final String TAG = "LoginManager";

    // The OAuth client VTube/SmartTube effectively use for TV sign-in.
    private static final String CLIENT_ID =
            "861556708454-d6dlm3lh05idd8npek18k6be8ba3oc68.apps.googleusercontent.com";
    private static final String CLIENT_SECRET = "SboVhoG9s0rNafixCSGGKXAT";
    // V2 scope set from MediaServiceCore's AuthApiHelper.
    private static final String SCOPE =
            "http://gdata.youtube.com https://www.googleapis.com/auth/youtube-paid-content";
    private static final String MODEL_NAME = "ytlr::";

    private static final String DEVICE_CODE_URL =
            "https://www.youtube.com/o/oauth2/device/code";
    private static final String TOKEN_URL = "https://www.youtube.com/o/oauth2/token";
    private static final String GRANT_DEVICE = "http://oauth.net/grant_type/device/1.0";
    private static final String GRANT_REFRESH = "refresh_token";

    // v3: the client changed, so previously issued tokens are useless.
    private static final String KEY_REFRESH = "refresh_token_v3";
    private static final String KEY_DEVICE_ID = "device_id";
    private static final int MAX_POLL_ATTEMPTS = 300;
    private static final long DEFAULT_POLL_INTERVAL_MS = 5_000;

    private static final MediaType JSON = MediaType.parse("application/json");

    private static volatile Storage storage;
    private static volatile AuthToken cached;

    private LoginManager() {
    }

    public static void init(Storage keyValueStorage) {
        storage = keyValueStorage;
    }

    /** User-facing device code returned by the authorization server. */
    public static final class DeviceCode {
        public final String deviceCode;
        public final String userCode;
        public final String verificationUrl;
        public final int expiresInSeconds;
        public final int intervalSeconds;

        DeviceCode(String deviceCode, String userCode, String verificationUrl,
                   int expiresInSeconds, int intervalSeconds) {
            this.deviceCode = deviceCode;
            this.userCode = userCode;
            this.verificationUrl = verificationUrl;
            this.expiresInSeconds = expiresInSeconds;
            this.intervalSeconds = intervalSeconds;
        }
    }

    /** Token pair; the refresh token is persisted, the access token is cached. */
    public static final class AuthToken {
        public final String accessToken;
        public final String refreshToken;
        public final long expiresAtMs;

        AuthToken(String accessToken, String refreshToken, long expiresAtMs) {
            this.accessToken = accessToken;
            this.refreshToken = refreshToken;
            this.expiresAtMs = expiresAtMs;
        }
    }

    private static Storage storage() {
        Storage current = storage;
        if (current == null) {
            throw new IllegalStateException("LoginManager is not initialized");
        }
        return current;
    }

    public static boolean isLoggedIn() {
        Storage current = storage;
        if (current == null) {
            return false;
        }
        String refresh = current.get(KEY_REFRESH);
        return refresh != null && !refresh.isEmpty();
    }

    public static void logout() {
        storage().remove(KEY_REFRESH);
        cached = null;
    }

    /** Persisted pseudo-device id, same idea as MediaServiceData.getDeviceId(). */
    private static String deviceId() {
        String id = storage().get(KEY_DEVICE_ID);
        if (id == null || id.isEmpty()) {
            id = UUID.randomUUID().toString();
            storage().put(KEY_DEVICE_ID, id);
        }
        return id;
    }

    /** Starts the device flow and returns the code the user must enter. */
    public static DeviceCode startDeviceFlow() throws IOException {
        try {
            JSONObject body = new JSONObject();
            body.put("client_id", CLIENT_ID);
            body.put("device_id", deviceId());
            body.put("model_name", MODEL_NAME);
            body.put("scope", SCOPE);
            JSONObject json = executeJson(DEVICE_CODE_URL, body);
            String deviceCode = json.optString("device_code", "");
            String userCode = json.optString("user_code", "");
            if (deviceCode.isEmpty() || userCode.isEmpty()) {
                throw new IOException("Device code response is empty");
            }
            return new DeviceCode(
                    deviceCode,
                    userCode,
                    json.optString("verification_url", "https://youtube.com/activate"),
                    json.optInt("expires_in", 1800),
                    Math.max(3, json.optInt("interval", 5)));
        } catch (JSONException e) {
            throw new IOException("Device code request failed", e);
        }
    }

    /**
     * Polls the token endpoint until the user confirms the code. Blocking;
     * call from a worker thread. Persists the refresh token on success.
     */
    public static AuthToken pollForToken(DeviceCode code) throws IOException {
        long intervalMs = Math.max(1, code.intervalSeconds) * 1000L;
        for (int attempt = 0; attempt < MAX_POLL_ATTEMPTS; attempt++) {
            try {
                Thread.sleep(intervalMs);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new IOException("Interrupted while waiting for sign-in", e);
            }
            JSONObject response;
            try {
                JSONObject body = new JSONObject();
                body.put("code", code.deviceCode);
                body.put("client_id", CLIENT_ID);
                body.put("client_secret", CLIENT_SECRET);
                body.put("grant_type", GRANT_DEVICE);
                response = executeJsonAllowError(TOKEN_URL, body);
            } catch (JSONException e) {
                throw new IOException("Token request failed", e);
            }
            String error = response.optString("error", "");
            if ("authorization_pending".equals(error)) {
                continue;
            }
            if ("slow_down".equals(error)) {
                intervalMs += 5_000;
                continue;
            }
            if (!error.isEmpty()) {
                throw new IOException("Sign-in failed: " + error);
            }
            AuthToken token = parseToken(response, true);
            if (token != null) {
                return token;
            }
        }
        throw new IOException("Sign-in timed out");
    }

    /** Valid access token, refreshed from the stored refresh token when needed. */
    public static String getAccessToken() throws IOException {
        AuthToken token = cached;
        if (token != null && token.expiresAtMs - 60_000 > System.currentTimeMillis()) {
            return token.accessToken;
        }
        String refresh = storage().get(KEY_REFRESH);
        if (refresh == null || refresh.isEmpty()) {
            return null;
        }
        if (token != null && !token.refreshToken.isEmpty()) {
            refresh = token.refreshToken;
        }
        JSONObject response;
        try {
            JSONObject body = new JSONObject();
            body.put("refresh_token", refresh);
            body.put("client_id", CLIENT_ID);
            body.put("client_secret", CLIENT_SECRET);
            body.put("grant_type", GRANT_REFRESH);
            response = executeJsonAllowError(TOKEN_URL, body);
        } catch (JSONException e) {
            throw new IOException("Token refresh request failed", e);
        }
        String error = response.optString("error", "");
        if (!error.isEmpty()) {
            if ("invalid_grant".equals(error)) {
                logout(); // refresh token revoked
            }
            throw new IOException("Token refresh failed: " + error);
        }
        AuthToken refreshed = parseToken(response, true);
        if (refreshed == null) {
            throw new IOException("Token refresh returned no access token");
        }
        return refreshed.accessToken;
    }

    private static AuthToken parseToken(JSONObject json, boolean withRefresh) {
        String access = json.optString("access_token", "");
        if (access.isEmpty()) {
            return null;
        }
        String refresh = json.optString("refresh_token", "");
        long expiresInMs = json.optLong("expires_in", 3600) * 1000L;
        AuthToken token = new AuthToken(access, refresh,
                System.currentTimeMillis() + expiresInMs);
        if (withRefresh && !refresh.isEmpty()) {
            storage().put(KEY_REFRESH, refresh);
        }
        cached = token;
        return token;
    }

    private static JSONObject executeJson(String url, JSONObject body) throws IOException {
        JSONObject response = executeJsonAllowError(url, body);
        String error = response.optString("error", "");
        if (!error.isEmpty()) {
            throw new IOException("OAuth error: " + error);
        }
        return response;
    }

    private static JSONObject executeJsonAllowError(String url, JSONObject body)
            throws IOException {
        Request request = new Request.Builder()
                .url(url)
                .post(RequestBody.create(JSON, body.toString().getBytes("UTF-8")))
                .header("Content-Type", "application/json")
                .build();
        try (Response response = InnerTube.get().execute(request)) {
            String text = response.body() != null ? response.body().string() : "";
            try {
                return new JSONObject(text);
            } catch (JSONException e) {
                throw new IOException("Unexpected OAuth response (HTTP "
                        + response.code() + ")", e);
            }
        }
    }

    /** Signed-in account summary from youtubei accounts_list. */
    public static final class AccountInfo {
        public final String name;
        public final String avatarUrl;

        AccountInfo(String name, String avatarUrl) {
            this.name = name;
            this.avatarUrl = avatarUrl;
        }
    }

    /**
     * Account name and profile picture URL for the signed-in user via
     * youtubei accounts_list (the token has no Data API scopes; this is the
     * TV-client way).
     */
    public static AccountInfo fetchAccountInfo() throws IOException {
        String token = getAccessToken();
        if (token == null) {
            return null;
        }
        try {
            JSONObject body = new JSONObject();
            // youtubei rejects bodies without a client context (HTTP 400).
            JSONObject client = new JSONObject()
                    .put("clientName", InnerTubeClients.TVHTML5.clientName)
                    .put("clientVersion", InnerTubeClients.TVHTML5.clientVersion)
                    .put("clientScreen", "WATCH")
                    .put("userAgent", InnerTubeClients.TVHTML5.userAgent)
                    .put("hl", "en")
                    .put("gl", "US");
            body.put("context", new JSONObject().put("client", client));
            body.put("accountReadMask", new JSONObject()
                    .put("returnOwner", true)
                    .put("returnBrandAccounts", true)
                    .put("returnPersonaAccounts", false));
            Request request = new Request.Builder()
                    .url("https://youtubei.googleapis.com/youtubei/v1/account/accounts_list")
                    .post(RequestBody.create(JSON, body.toString().getBytes("UTF-8")))
                    .header("Content-Type", "application/json")
                    .header("Authorization", "Bearer " + token)
                    .header("User-Agent", InnerTubeClients.TVHTML5.userAgent)
                    .header("X-YouTube-Client-Name", "7")
                    .header("X-YouTube-Client-Version", InnerTubeClients.TVHTML5.clientVersion)
                    .header("Referer", "https://www.youtube.com/tv")
                    .build();
            try (Response response = InnerTube.get().execute(request)) {
                if (!response.isSuccessful() || response.body() == null) {
                    YLog.w(TAG, "accounts_list HTTP " + response.code());
                    return null;
                }
                JSONObject json = new JSONObject(response.body().string());
                return parseAccountInfo(json);
            }
        } catch (JSONException e) {
            return null;
        }
    }

    /** Account/channel name for the signed-in user via youtubei accounts_list. */
    public static String fetchChannelTitle() throws IOException {
        AccountInfo info = fetchAccountInfo();
        return info != null ? info.name : null;
    }

    /** First account found under accounts[].accountName/accountProfile. */
    static AccountInfo parseAccountInfo(Object node) {
        if (node instanceof JSONObject) {
            JSONObject object = (JSONObject) node;
            String name = textValue(object.opt("accountName"));
            JSONObject profile = object.optJSONObject("accountProfile");
            String avatar = photoUrl(object.opt("accountPhoto"));
            if (profile != null) {
                if (name == null || name.isEmpty()) {
                    name = textValue(profile.opt("accountName"));
                }
                if (avatar == null) {
                    avatar = photoUrl(profile.opt("accountPhoto"));
                }
            }
            if (name != null && !name.isEmpty()) {
                return new AccountInfo(name, avatar);
            }
            java.util.Iterator<String> keys = object.keys();
            while (keys.hasNext()) {
                AccountInfo found = parseAccountInfo(object.opt(keys.next()));
                if (found != null) {
                    return found;
                }
            }
            return null;
        }
        if (node instanceof org.json.JSONArray) {
            org.json.JSONArray array = (org.json.JSONArray) node;
            for (int i = 0; i < array.length(); i++) {
                AccountInfo found = parseAccountInfo(array.opt(i));
                if (found != null) {
                    return found;
                }
            }
        }
        return null;
    }

    /** accountPhoto is {thumbnails:[{url,width,height}]} or a plain URL. */
    private static String photoUrl(Object value) {
        if (value instanceof String) {
            return fixUrl((String) value);
        }
        if (!(value instanceof JSONObject)) {
            return null;
        }
        org.json.JSONArray thumbnails = ((JSONObject) value).optJSONArray("thumbnails");
        if (thumbnails == null || thumbnails.length() == 0) {
            return null;
        }
        String best = null;
        int bestArea = -1;
        for (int i = 0; i < thumbnails.length(); i++) {
            JSONObject thumb = thumbnails.optJSONObject(i);
            if (thumb == null) {
                continue;
            }
            String url = thumb.optString("url", "");
            if (url.isEmpty()) {
                continue;
            }
            int area = thumb.optInt("width", 0) * thumb.optInt("height", 0);
            if (area >= bestArea) {
                best = url;
                bestArea = area;
            }
        }
        return fixUrl(best);
    }

    private static String fixUrl(String url) {
        if (url == null || url.isEmpty()) {
            return null;
        }
        return url.startsWith("//") ? "https:" + url : url;
    }

    /** accountName is either a plain string or a {simpleText}/{text} object. */
    private static String textValue(Object value) {
        if (value instanceof String) {
            return (String) value;
        }
        if (value instanceof JSONObject) {
            JSONObject object = (JSONObject) value;
            String text = object.optString("simpleText", object.optString("text", ""));
            if (!text.isEmpty()) {
                return text;
            }
            return object.optString("content", "");
        }
        return null;
    }
}
