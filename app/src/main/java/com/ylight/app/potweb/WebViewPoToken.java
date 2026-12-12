package com.ylight.app.potweb;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.webkit.ConsoleMessage;
import android.webkit.JavascriptInterface;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;

import com.ylight.app.innertube.InnerTube;
import com.ylight.app.innertube.InnerTubeClients;
import com.ylight.app.pot.PoTokenProvider;
import com.ylight.app.pot.PoTokenStore;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;

/**
 * Isolated WebView-backed PoToken provider: the trusted TV session flow of
 * SmartTube's TvPoTokenProvider/TvPoTokenWebView4 (GPL-3.0), ported to plain
 * Java.
 *
 * Why TV: a token minted with a desktop user agent comes out hundreds of
 * characters long and YouTube holds it as "pending attestation" - SABR
 * serves a minute of Opus, then stops. Run as the Fire TV Cobalt client,
 * BotGuard yields <=120-character tokens that are trusted, and the /tv page
 * provides the livingRoomPoTokenId the session token is bound to.
 *
 * Flow (all HTTP through OkHttp; the WebView is a hidden JS engine only):
 *  1. GET /tv_config -> BotGuard request key (challengeRequestKey).
 *  2. GET /tv       -> livingRoomPoTokenId + visitorData (session identity).
 *  3. WebView loads the local po_token2.html (network loads blocked).
 *  4. POST youtubei/v1/att/get (clientName TVHTML5) -> BotGuard challenge;
 *     the page runs it and reports the botguardResponse.
 *  5. POST api/jnn/v1/GenerateIT [requestKey, response] -> integrity token;
 *     the page builds a mint callback from it.
 *  6. obtainPoToken(livingRoomId) -> session PoToken; re-minted up to
 *     MAX_MINT_ATTEMPTS times while it is longer than
 *     MAX_TRUSTED_POT_LENGTH (untrusted runs make longer tokens).
 * One session token then attests every player/SABR request for ~2 h.
 *
 * The rest of the app depends only on {@link PoTokenProvider}; nothing else
 * imports this package.
 *
 * TO DISABLE THE FEATURE: set AppWiring.ENABLE_PO_TOKEN to false. To remove
 * it entirely: delete this package, delete assets/pot/ and drop the install
 * call in AppWiring.init (fallbacks keep working without it).
 */
public final class WebViewPoToken implements PoTokenProvider {

    private static final String TAG = "WebViewPoToken";
    private static final String JS_INTERFACE = "PoTokenWebView";
    /** Public BotGuard API key (every client sends it to GenerateIT). */
    private static final String JNN_API_KEY =
            "AIzaSyDyT5W0Jh49F30Pqqtyfdf7pDLFKLJoAnw";
    private static final String ATT_URL =
            "https://www.youtube.com/youtubei/v1/att/get?prettyPrint=false";
    private static final String GENERATE_IT_URL =
            "https://www.youtube.com/api/jnn/v1/GenerateIT";
    private static final String TV_CONFIG_URL =
            "https://www.youtube.com/tv_config?action_get_config=true"
                    + "&client=lb4&theme=cl";
    private static final String TV_PAGE_URL = "https://www.youtube.com/tv";

    /** BotGuard must run as (and request as) the TV client: trusted tokens. */
    private static final String USER_AGENT =
            InnerTubeClients.TVHTML5.userAgent;

    /** OkHttpManager's own default agent, used for tv_config and the JS. */
    private static final String OKHTTP_UA = "okhttp/3.12.13";

    /**
     * Debug: pins the challenge source ("att", "home"), null keeps the
     * automatic order. Only the debug launcher sets it.
     */
    public static volatile String CHALLENGE_SOURCE;

    /** Longer tokens came from an untrusted BotGuard run: mint again. */
    private static final int MAX_TRUSTED_POT_LENGTH = 120;
    private static final int MAX_MINT_ATTEMPTS = 3;

    /** First WebView start in a process can take ~30 s on slow devices. */
    private static final long INIT_TIMEOUT_SECONDS = 45;
    private static final long MINT_TIMEOUT_SECONDS = 10;
    /** Stop serving a token 10 minutes before the server-side expiry. */
    private static final long EXPIRY_MARGIN_SECONDS = 600;
    /** Re-mint in the background this long before expiry (SmartTube refreshPoToken). */
    private static final long REFRESH_BEFORE_MS = 60 * 60 * 1000L;
    /** A failed background refresh is not retried sooner than this. */
    private static final long REFRESH_RETRY_MS = 10 * 60 * 1000L;

    private static final MediaType JSON =
            MediaType.parse("application/json; charset=utf-8");
    private static final MediaType JSON_PROTOBUF =
            MediaType.parse("application/json+protobuf");

    private static final Pattern CHALLENGE_REQUEST_KEY =
            Pattern.compile("\"challengeRequestKey\":\"(.*?)\"");
    private static final Pattern YTCFG =
            Pattern.compile("ytcfg\\.set\\((\\{.+?\\})\\);", Pattern.DOTALL);
    private static final Pattern YT_AT_N =
            Pattern.compile("window\\.ytAtN\\(\\s*(\\{[\\s\\S]*?\\})\\s*\\)");
    private static final Pattern CHALLENGE_PARAMS =
            Pattern.compile("\"challengeParams\":\\{\"R\":\"(.*?)\",\"T\"");
    private static final Pattern VISITOR_DATA =
            Pattern.compile("\"visitorData\":\"(.*?)\"");
    private static final Pattern LIVING_ROOM_ID =
            Pattern.compile("\"LIVING_ROOM_PO_TOKEN_ID\":\"(.*?)\"");
    /** The page script the reference fetches right after /tv. */
    private static final Pattern KABUKI_SCRIPT =
            Pattern.compile("/s/_/kabuki/_/js/[^\"'\\\\ ]+");

    private final Context context;
    private final Handler main = new Handler(Looper.getMainLooper());
    /** Serializes session minting; never held while waiting on JS. */
    private final Object generationLock = new Object();

    // TV session identity; written under generationLock, read anywhere.
    private volatile String requestKey;          // tv_config challengeRequestKey
    private volatile String tvConfigChallenge;   // tv_config challengeParams.R
    private volatile String sessionPotBase64Url;
    private volatile String tvVisitorData;
    private volatile String livingRoomId;
    /** The /tv page, kept for the kabuki script fetch. */
    private volatile String tvPage;
    private volatile long expirationMs = -1;
    /** When the current token was minted; -1 for a kept token (unknown). */
    private volatile long issuedMs = -1;
    private volatile long refreshFailedMs = -1;
    private final Object refreshLock = new Object();
    private boolean refreshInProgress; // guarded by refreshLock

    // Kept token, exactly SmartTube's KeptTokens.TvPoToken: the next run
    // takes it while it is fresh instead of waiting for a mint, which is the
    // only shape the attested server accepts without a fresh round trip.
    private static final String PREFS = "ylight_kept_tokens";
    private static final String KEY_POT = "tv_po_token";
    private static final String KEY_VISITOR = "tv_visitor_data";
    private static final String KEY_ROOM = "tv_living_room_id";
    private static final String KEY_EXP = "tv_expiration_ms";
    private static final String KEY_UA = "tv_user_agent";

    // Live WebView state; guarded by generationLock + main thread.
    private WebView webView;
    /** Callbacks of a session that was closed in the meantime are dropped. */
    private volatile boolean sessionActive;
    private volatile Throwable initError;
    private volatile boolean rendererGone;
    private CountDownLatch initLatch;
    private CountDownLatch mintLatch;
    private volatile String mintResult;

    private WebViewPoToken(Context context) {
        this.context = context.getApplicationContext();
    }

    /** Called once from the composition root; see the class comment. */
    public static void install(Context context) {
        PoTokenStore.set(new WebViewPoToken(context));
    }

    // -------------------------------------------------------- PoTokenProvider

    @Override
    public byte[] tokenFor(String identifier) {
        if (identifier == null || identifier.isEmpty()) {
            return null;
        }
        long nowMs = System.currentTimeMillis();
        String fastPot = currentValidPot(nowMs);
        if (fastPot != null) {
            if (isExpiring(nowMs)) {
                startBackgroundRefresh();
            }
            return decodeBase64Url(fastPot);
        }
        synchronized (generationLock) {
            // A kept token from a run before is taken while it is fresh,
            // like SmartTube's KeptTokens: minting on every start is what
            // makes a session look new to the attested server.
            if (!sessionValid()) {
                takeKeptToken();
                if (sessionValid()) {
                    verifyKeptVisitor();
                }
            }
            // BotGuard init fails about once per run ("webPoSignalOutput is
            // empty"): a whole-session retry absorbs that.
            for (int attempt = 0; attempt < 2 && !sessionValid(); attempt++) {
                try {
                    mintSession();
                } catch (Exception e) {
                    Log.w(TAG, "PoToken session failed: " + e);
                    resetSession();
                }
            }
            String pot = sessionPotBase64Url;
            // Raw token bytes: the player body wants the base64url string
            // (callers encode), the UMP streamer context wants the bytes.
            return pot != null ? decodeBase64Url(pot) : null;
        }
    }

    @Override
    public String tvVisitorData() {
        return tvVisitorData;
    }

    @Override
    public String livingRoomPoTokenId() {
        return livingRoomId;
    }

    private String currentValidPot(long nowMs) {
        String pot = sessionPotBase64Url;
        return pot != null && pot.length() <= MAX_TRUSTED_POT_LENGTH
                && nowMs < expirationMs ? pot : null;
    }

    private boolean sessionValid() {
        return currentValidPot(System.currentTimeMillis()) != null;
    }

    /** Valid, but close to expiring: re-mint in the background while it is used. */
    private boolean isExpiring(long nowMs) {
        long exp = expirationMs;
        if (exp < 0 || nowMs >= exp) {
            return false;
        }
        long issued = issuedMs;
        long lifeMs = issued >= 0 ? exp - issued : Long.MAX_VALUE;
        long refreshAtMs = exp - Math.min(REFRESH_BEFORE_MS, lifeMs / 2);
        return nowMs >= refreshAtMs
                && (refreshFailedMs < 0 || nowMs - refreshFailedMs >= REFRESH_RETRY_MS);
    }

    /** One background re-mint at a time; the current token stays in use until the new one is ready. */
    private void startBackgroundRefresh() {
        synchronized (refreshLock) {
            long nowMs = System.currentTimeMillis();
            if (refreshInProgress
                    || (refreshFailedMs >= 0 && nowMs - refreshFailedMs < REFRESH_RETRY_MS)) {
                return;
            }
            refreshInProgress = true;
        }
        Thread thread = new Thread(new Runnable() {
            @Override
            public void run() {
                try {
                    synchronized (generationLock) {
                        if (currentValidPot(System.currentTimeMillis()) != null
                                && !isExpiring(System.currentTimeMillis())) {
                            return;
                        }
                        String oldPot = sessionPotBase64Url;
                        String oldVisitor = tvVisitorData;
                        String oldRoom = livingRoomId;
                        long oldExp = expirationMs;
                        long oldIssued = issuedMs;
                        try {
                            mintSession();
                        } catch (Exception e) {
                            Log.w(TAG, "background PoToken refresh failed, keeping current token: " + e);
                            sessionPotBase64Url = oldPot;
                            tvVisitorData = oldVisitor;
                            livingRoomId = oldRoom;
                            expirationMs = oldExp;
                            issuedMs = oldIssued;
                            refreshFailedMs = System.currentTimeMillis();
                        }
                    }
                } finally {
                    synchronized (refreshLock) {
                        refreshInProgress = false;
                    }
                }
            }
        }, "pot-refresh");
        thread.setDaemon(true);
        thread.start();
    }

    /**
     * Takes the token a run before kept, when it is still fresh and was made
     * as the same user agent - the checks of SmartTube's
     * KeptTokens.loadTvPoToken.
     */
    private void takeKeptToken() {
        android.content.SharedPreferences prefs =
                context.getSharedPreferences(PREFS, Context.MODE_PRIVATE);
        String pot = prefs.getString(KEY_POT, null);
        String visitor = prefs.getString(KEY_VISITOR, null);
        String room = prefs.getString(KEY_ROOM, null);
        long exp = prefs.getLong(KEY_EXP, 0);
        String ua = prefs.getString(KEY_UA, null);
        if (pot == null || visitor == null || room == null) {
            return;
        }
        if (System.currentTimeMillis() >= exp || !USER_AGENT.equals(ua)
                || pot.length() > MAX_TRUSTED_POT_LENGTH) {
            Log.i(TAG, "kept TV PoToken not taken: expired, another user agent, or untrusted length");
            return;
        }
        sessionPotBase64Url = pot;
        tvVisitorData = visitor;
        livingRoomId = room;
        expirationMs = exp;
        issuedMs = -1;
        Log.i(TAG, "kept TV PoToken taken: " + pot.length() + " chars, "
                + ((exp - System.currentTimeMillis()) / 60000) + " min left");
    }

    /**
     * The kept token is bound to the visitor it was minted for (SmartTube
     * takeKept compares it with the current /tv page visitor). A fetch
     * failure keeps the token: offline use of a kept session beats none.
     */
    private void verifyKeptVisitor() {
        String keptVisitor = tvVisitorData;
        String keptRoom = livingRoomId;
        String keptPot = sessionPotBase64Url;
        long keptExp = expirationMs;
        long keptIssued = issuedMs;
        try {
            fetchTvSessionIdentity();
        } catch (Exception e) {
            Log.w(TAG, "kept PoToken visitor check skipped: " + e);
            return;
        }
        String freshId = com.ylight.app.innertube.CookieStore.visitorIdOf(tvVisitorData);
        String keptId = com.ylight.app.innertube.CookieStore.visitorIdOf(keptVisitor);
        if (freshId == null || keptId == null || !freshId.equals(keptId)) {
            Log.i(TAG, "kept TV PoToken is of another visitor, discarding");
            sessionPotBase64Url = null;
            expirationMs = -1;
            issuedMs = -1;
            return;
        }
        tvVisitorData = keptVisitor;
        livingRoomId = keptRoom;
        sessionPotBase64Url = keptPot;
        expirationMs = keptExp;
        issuedMs = keptIssued;
    }

    /** Writes a trusted minted token at once, so the next run can take it. */
    private void storeKeptToken(String pot) {
        if (pot.length() > MAX_TRUSTED_POT_LENGTH) {
            Log.i(TAG, "untrusted TV PoToken not kept: " + pot.length() + " chars");
            return;
        }
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE).edit()
                .putString(KEY_POT, pot)
                .putString(KEY_VISITOR, tvVisitorData)
                .putString(KEY_ROOM, livingRoomId)
                .putLong(KEY_EXP, expirationMs)
                .putString(KEY_UA, USER_AGENT)
                .apply();
        Log.i(TAG, "kept TV PoToken stored");
    }

    private void resetSession() {
        requestKey = null;
        sessionPotBase64Url = null;
        tvVisitorData = null;
        livingRoomId = null;
        expirationMs = -1;
        issuedMs = -1;
    }

    // ---------------------------------------------------------- mint session

    /** Under generationLock. Throws when any step fails. */
    private void mintSession() throws Exception {
        // Reference order: the /tv page first (it establishes the TV session),
        // then tv_config for the BotGuard request key.
        fetchTvSessionIdentity();
        fetchChallengeRequestKey();
        String livingRoom = livingRoomId;
        if (livingRoom == null || tvVisitorData == null) {
            throw new IllegalStateException(
                    "/tv page lacks the living room id or visitor data");
        }

        initError = null;
        rendererGone = false;
        sessionActive = true;
        loadBotGuardHtml(); // waits for the page via initLatch

        try {
            // mintTrusted: keep the shortest token of the attempts; a long
            // one is what an untrusted BotGuard run produces.
            String best = null;
            for (int attempt = 1; attempt <= MAX_MINT_ATTEMPTS; attempt++) {
                String pot = mintPoToken(livingRoom);
                if (pot != null
                        && (best == null || pot.length() < best.length())) {
                    best = pot;
                }
                if (best != null && best.length() <= MAX_TRUSTED_POT_LENGTH) {
                    break;
                }
                Log.w(TAG, "untrusted poToken ("
                        + (best == null ? -1 : best.length())
                        + " chars), attempt " + attempt + "/" + MAX_MINT_ATTEMPTS);
            }
            if (best == null || best.length() > MAX_TRUSTED_POT_LENGTH) {
                throw new IllegalStateException(
                        "no trusted poToken minted: "
                                + (best == null ? -1 : best.length()) + " chars");
            }
            if (expirationMs <= System.currentTimeMillis()) {
                throw new IllegalStateException("no integrity token expiry");
            }
            Log.i(TAG, "TV PoToken session ready: " + best.length()
                    + " chars, visitor " + tvVisitorData);
            issuedMs = System.currentTimeMillis();
            sessionPotBase64Url = best;
            storeKeptToken(best);
        } finally {
            closeWebView();
        }
    }

    /** GET /tv_config -> BotGuard request key and the ready TV challenge. */
    private void fetchChallengeRequestKey() throws Exception {
        String page = com.ylight.app.net.YouTubeHttp.get()
                .getPageText(TV_CONFIG_URL, OKHTTP_UA);
        com.ylight.app.innertube.TvPlayerExtras.observeTvConfig(page);
        Matcher matcher = CHALLENGE_REQUEST_KEY.matcher(page);
        if (!matcher.find()) {
            throw new IllegalStateException(
                    "tv_config has no challengeRequestKey");
        }
        requestKey = matcher.group(1);
        tvConfigChallenge = extractChallengeParams(page);
        Log.d(TAG, "tv_config: requestKey ok, challenge "
                + (tvConfigChallenge != null ? "present" : "absent"));
    }

    /**
     * tv_config ships the TV client's ready BotGuard challenge
     * ("challengeParams":{"R":"...","T"}). SmartTube mints with this one and
     * only falls back to /att/get when it is missing.
     */
    private static String extractChallengeParams(String page) {
        Matcher matcher = CHALLENGE_PARAMS.matcher(page);
        if (!matcher.find()) {
            return null;
        }
        // The value is a JSON string nested in JSON. JSONTokener does the
        // standard unescape in one step (no hand-written escape handling).
        try {
            Object value = new JSONTokener("\"" + matcher.group(1) + "\"").nextValue();
            return value instanceof String ? (String) value : null;
        } catch (JSONException e) {
            Log.w(TAG, "challengeParams decode failed: " + e);
            return null;
        }
    }

    /**
     * The reference reaches the TV page with a live cookie jar (a browse
     * before playback sets VISITOR_INFO1_LIVE and friends). One homepage GET
     * with the TV client does the same: the jar then carries the visitor into
     * /tv, so the living room id and the minted token belong to a session the
     * server has already seen.
     */
    private void warmCookies() {
        try {
            String page = get("https://www.youtube.com/");
            Log.i(TAG, "cookie warm-up: " + page.length() + " chars, jar "
                    + com.ylight.app.innertube.CookieStore.get()
                    .headerFor("www.youtube.com"));
        } catch (Exception e) {
            Log.w(TAG, "cookie warm-up failed: " + e);
        }
    }

    /** GET /tv -> livingRoomPoTokenId + visitorData (session identity). */
    private void fetchTvSessionIdentity() throws Exception {
        // The reference fetches the TV page with only a user agent and the
        // browser's "gzip, deflate" encoding, which is sent explicitly here.
        String page = com.ylight.app.net.YouTubeHttp.get()
                .getPageText(TV_PAGE_URL, USER_AGENT);
        com.ylight.app.innertube.TvPlayerExtras.get().observeTvPage(page);
        Matcher visitor = VISITOR_DATA.matcher(page);
        Matcher room = LIVING_ROOM_ID.matcher(page);
        tvVisitorData = visitor.find() ? visitor.group(1) : null;
        livingRoomId = room.find()
                ? room.group(1).replace("\\u003d", "=") : null;
        // The page is kept: its kabuki script is fetched later in the order
        // the reference uses (after the interpreter, before GenerateIT).
        tvPage = page;
        // Carry the visitor as a cookie from now on, as the reference's
        // persistent store does: the player and SABR calls then follow the
        // same visitor the /tv page gave us.
        if (tvVisitorData != null) {
            com.ylight.app.innertube.CookieStore.get().seedVisitor(tvVisitorData);
            Log.i(TAG, "visitor cookie seeded: "
                    + com.ylight.app.innertube.CookieStore.visitorIdOf(tvVisitorData));
        }
    }

    /** Creates the WebView on the main thread and loads po_token2.html. */
    private void loadBotGuardHtml() throws Exception {
        CountDownLatch latch = new CountDownLatch(1);
        initLatch = latch;
        runOnMain(new Runnable() {
            @Override
            public void run() {
                createAndLoadWebView();
            }
        });
        if (!latch.await(INIT_TIMEOUT_SECONDS, TimeUnit.SECONDS)) {
            throw new TimeoutException("BotGuard init timeout");
        }
        Throwable error = initError;
        if (error != null) {
            throw new IllegalStateException("BotGuard init failed", error);
        }
    }

    private void createAndLoadWebView() {
        try {
            WebView view = new WebView(context);
            WebSettings settings = view.getSettings();
            settings.setJavaScriptEnabled(true);
            settings.setUserAgentString(USER_AGENT);
            // Everything the page needs is in the asset; no network from JS.
            settings.setBlockNetworkLoads(true);
            settings.setAllowFileAccess(false);
            settings.setAllowContentAccess(false);
            view.addJavascriptInterface(this, JS_INTERFACE);
            view.setWebChromeClient(new WebChromeClient() {
                @Override
                public boolean onConsoleMessage(ConsoleMessage message) {
                    if (message != null && message.message() != null) {
                        Log.d(TAG, "js console: " + message.message());
                    }
                    if (message != null && message.message() != null
                            && message.message().contains("Uncaught")) {
                        // Everything is guarded: an uncaught error means the
                        // WebView's JS is too old (broken implementation).
                        initError = new IllegalStateException(
                                "broken WebView JS: " + message.message());
                        failInit();
                    }
                    return true;
                }
            });
            if (Build.VERSION.SDK_INT >= 26) {
                // An unhandled renderer crash takes the whole app down.
                view.setWebViewClient(new WebViewClient() {
                    @Override
                    public void onPageFinished(WebView view, String url) {
                        Log.i(TAG, "botguard page finished: " + url);
                    }

                    @Override
                    public boolean onRenderProcessGone(WebView view,
                            RenderProcessGoneDetail detail) {
                        rendererGone = true;
                        Log.w(TAG, "WebView renderer is gone, crashed: "
                                + (detail != null && detail.didCrash()));
                        if (initError == null) {
                            initError = new IllegalStateException(
                                    "WebView renderer gone");
                        }
                        failInit();
                        failMint();
                        return true;
                    }
                });
            }
            webView = view;

            String html = readAsset("pot/po_token2.html");
            html = html.replaceFirst("</script>",
                    "\n" + JS_INTERFACE + ".downloadAndRunBotguard()</script>");
            dumpWebViewBody("HTML", html);
            view.loadDataWithBaseURL("https://www.youtube.com", html,
                    "text/html", "utf-8", null);
        } catch (Throwable t) {
            Log.w(TAG, "cannot create WebView: " + t);
            initError = t;
            failInit();
        }
    }

    /** Main thread only; releases the WebView (destroyBotGuard port). */
    private void closeWebView() {
        sessionActive = false; // straggling JS callbacks are dropped
        final WebView view;
        synchronized (generationLock) {
            view = webView;
            webView = null;
        }
        if (view == null) {
            return;
        }
        Runnable destroy = new Runnable() {
            @Override
            public void run() {
                try {
                    if (!rendererGone) {
                        view.clearHistory();
                        view.clearCache(true);
                        view.loadUrl("about:blank");
                        view.onPause();
                        view.removeAllViews();
                    }
                    view.destroy();
                } catch (RuntimeException ignored) {
                    // best-effort cleanup
                }
            }
        };
        if (Looper.myLooper() == Looper.getMainLooper()) {
            destroy.run();
        } else {
            main.post(destroy);
        }
    }

    private void failInit() {
        CountDownLatch latch = initLatch;
        if (latch != null) {
            latch.countDown();
        }
    }

    private void failMint() {
        CountDownLatch latch = mintLatch;
        if (latch != null) {
            latch.countDown();
        }
    }

    /**
     * Writes exactly what is executed in the WebView (HTML body and the JS
     * snippets), so it can be compared with the reference byte for byte.
     */
    private void dumpWebViewBody(String section, String body) {
        try {
            java.io.File file = new java.io.File(context.getFilesDir(),
                    "st-webview-body.txt");
            java.io.FileOutputStream out = new java.io.FileOutputStream(file, true);
            out.write(("=== " + section + " " + body.length() + " chars ===\n")
                    .getBytes("UTF-8"));
            out.write(body.getBytes("UTF-8"));
            out.write("\n".getBytes("UTF-8"));
            out.close();
        } catch (Exception e) {
            Log.w(TAG, "webview dump failed: " + e);
        }
    }

    // ----------------------------------------------------- JS bridge entry

    /** Page is loaded: fetch the challenge and run BotGuard inside it. */
    @JavascriptInterface
    public void downloadAndRunBotguard() {
        if (!sessionActive) {
            return;
        }
        Log.i(TAG, "downloadAndRunBotguard: fetching challenge");
        try {
            String parsedChallenge = fetchAttChallenge();
            Log.i(TAG, "challenge fetched, running BotGuard");
            final String ytcfg = ytcfgJson;
            Log.d(TAG, "JS challenge head: "
                    + parsedChallenge.substring(0, Math.min(160, parsedChallenge.length())));
            // Byte-identical to the reference's snippet: same indentation, the
            // same always-present "if (ytcfg)" block (a no-op when null) and
            // the same empty-signal guard.
            String ytcfgValue = ytcfg != null ? ytcfg : "null";
            String initJs = "try {\n"
                    + "                    if (" + ytcfgValue + ")\n"
                    + "                        yt = { config_: " + ytcfgValue + " }\n"
                    + "                    runBotGuard("
                    + parsedChallenge.replace("\\/", "/")
                    + ").then(function (result) {\n"
                    + "                        webPoSignalOutput = result.webPoSignalOutput\n"
                    + "                        if (!webPoSignalOutput.length)\n"
                    + "                            " + JS_INTERFACE + ".onJsInitializationError(\"webPoSignalOutput is empty\")\n"
                    + "                        else\n"
                    + "                            " + JS_INTERFACE + ".onRunBotguardResult(result.botguardResponse)\n"
                    + "                    }, function (error) {\n"
                    + "                        " + JS_INTERFACE + ".onJsInitializationError(error + \"\\n\" + error.stack)\n"
                    + "                    })\n"
                    + "                } catch (error) {\n"
                    + "                    " + JS_INTERFACE + ".onJsInitializationError(error + \"\\n\" + error.stack)\n"
                    + "                }";
            dumpWebViewBody("INIT_JS", initJs);
            runOnMain(evalScript(initJs));
        } catch (Exception e) {
            Log.w(TAG, "challenge fetch failed: " + e);
            if (initError == null) {
                initError = e;
            }
            failInit();
        }
    }

    /** BotGuard answered: exchange it for an integrity token. */
    @JavascriptInterface
    public void onRunBotguardResult(String botguardResponse) {
        if (!sessionActive) {
            return;
        }
        try {
            String raw = postJson(GENERATE_IT_URL,
                    "[ \"" + escape(requestKey) + "\", \"" + escape(botguardResponse) + "\" ]", true);
            Log.i(TAG, "GenerateIT raw: " + raw);
            JSONArray data = new JSONArray(raw);
            // Two shapes in the wild:
            //   [<token>, <seconds>, 100]            (GenerateIT classic)
            //   [null, <seconds>, null, <token>, ...] (newer answer)
            String tokenB64 = null;
            for (int i = 0; i < data.length(); i++) {
                Object value = data.opt(i);
                if (value instanceof String && ((String) value).length() > 40) {
                    tokenB64 = (String) value;
                    break;
                }
            }
            if (tokenB64 == null) {
                throw new IllegalStateException("GenerateIT returned no token: " + raw);
            }
            String integrityTokenU8 = base64ToU8(tokenB64);
            long seconds = data.getLong(1);
            expirationMs = System.currentTimeMillis()
                    + Math.max(0, seconds - EXPIRY_MARGIN_SECONDS) * 1000;
            String mintJs = "try {\n"
                    + "                        getMinter = webPoSignalOutput[0]\n"
                    + "                        mintCallback = getMinter(" + integrityTokenU8 + ")\n"
                    + "                        if (typeof mintCallback === 'undefined')\n"
                    + "                            " + JS_INTERFACE + ".onJsInitializationError(\"mintCallback is not defined\")\n"
                    + "                        " + JS_INTERFACE + ".onJsInitializationDone(" + seconds + ")\n"
                    + "                        webPoSignalOutput = null\n"
                    + "                        getMinter = null\n"
                    + "                    } catch (error) {\n"
                    + "                        " + JS_INTERFACE + ".onJsInitializationError(error + \"\\n\" + error.stack)\n"
                    + "                    }";
            dumpWebViewBody("MINT_JS", mintJs);
            runOnMain(evalScript(mintJs));
        } catch (Exception e) {
            Log.w(TAG, "integrity token failed: " + e);
            if (initError == null) {
                initError = e;
            }
            failInit();
        }
    }

    @JavascriptInterface
    public void onJsInitializationDone(long expirationTimeInSeconds) {
        if (!sessionActive) {
            return;
        }
        Log.i(TAG, "BotGuard ready, integrity token expires in "
                + expirationTimeInSeconds + " s");
        failInit();
    }

    @JavascriptInterface
    public void onJsInitializationError(String error) {
        if (!sessionActive) {
            return;
        }
        Log.w(TAG, "js init error: " + error);
        if (initError == null) {
            initError = new IllegalStateException(error);
        }
        failInit();
    }

    @JavascriptInterface
    public void onObtainPoTokenResult(String identifier, String poTokenCsv) {
        if (!sessionActive) {
            return;
        }
        mintResult = csvBytesToBase64Url(poTokenCsv);
        failMint();
    }

    @JavascriptInterface
    public void onObtainPoTokenError(String identifier, String error) {
        if (!sessionActive) {
            return;
        }
        Log.w(TAG, "obtain poToken error: " + error);
        mintResult = null;
        failMint();
    }

    // ---------------------------------------------------------- minting

    /** Runs BotGuard's obtainPoToken for one identifier; base64url or null. */
    private String mintPoToken(String identifier) throws Exception {
        Throwable error = initError;
        if (error != null) {
            throw new IllegalStateException("init failed earlier", error);
        }
        CountDownLatch latch = new CountDownLatch(1);
        mintLatch = latch;
        mintResult = null;
        final String id = escape(identifier);
        runOnMain(evalScript("try {\n"
                + "    poTokenU8 = obtainPoToken(new Uint8Array(["
                + csvOf(identifier.getBytes(StandardCharsets.UTF_8)) + "]))\n"
                + "    poTokenU8String = \"\"\n"
                + "    for (i = 0; i < poTokenU8.length; i++) {\n"
                + "        if (i != 0) poTokenU8String += \",\"\n"
                + "        poTokenU8String += poTokenU8[i]\n"
                + "    }\n"
                + "    " + JS_INTERFACE + ".onObtainPoTokenResult(\"" + id + "\", poTokenU8String)\n"
                + "    poTokenU8 = null\n"
                + "    poTokenU8String = null\n"
                + "} catch (error) {\n"
                + "    " + JS_INTERFACE + ".onObtainPoTokenError(\"" + id + "\", error + \"\\n\" + error.stack)\n"
                + "}"));
        try {
            if (!latch.await(MINT_TIMEOUT_SECONDS, TimeUnit.SECONDS)) {
                throw new TimeoutException("poToken mint timeout");
            }
        } finally {
            mintLatch = null;
        }
        if (rendererGone) {
            throw new IllegalStateException("WebView renderer gone");
        }
        Throwable late = initError;
        if (late != null) {
            throw new IllegalStateException("init failed during mint", late);
        }
        String pot = mintResult;
        if (pot != null) {
            Log.i(TAG, "poToken minted for " + identifier + ": "
                    + pot.length() + " chars");
        }
        return pot;
    }

    /**
     * POST /att/get for the TV client, then download the interpreter script
     * and build the challenge object runBotGuard expects.
     */
    private String fetchAttChallenge() throws Exception {
        // The reference forces the TV /att/get challenge for the TV session
        // token; tv_config supplies only the BotGuard request key.
        // CHALLENGE_SOURCE (debug only) pins one source to compare runs.
        String forced = CHALLENGE_SOURCE;
        if ("att".equals(forced)) {
            Log.i(TAG, "challenge: /att/get (TV) [forced]");
            return fetchAttGetChallenge();
        }
        if ("home".equals(forced)) {
            HomeChallenge forcedHome = fetchHomeChallenge();
            if (forcedHome != null) {
                ytcfgJson = forcedHome.ytcfg;
                Log.i(TAG, "challenge: homepage [forced]");
                return forcedHome.parsedChallenge;
            }
        }
        if ("tvconfig".equals(forced)) {
            String fromConfig = tvConfigChallenge;
            if (fromConfig != null && fromConfig.contains("bgChallenge")) {
                Log.i(TAG, "challenge: tv_config [forced]");
                return buildChallenge(fromConfig);
            }
            throw new IllegalStateException("tv_config challenge unavailable");
        }
        Log.i(TAG, "challenge: /att/get (TV)");
        return fetchAttGetChallenge();
    }

    /** ytcfg of the homepage challenge; injected into BotGuard's global. */
    private volatile String ytcfgJson;

    private static final class HomeChallenge {
        final String parsedChallenge;
        final String ytcfg;

        HomeChallenge(String parsedChallenge, String ytcfg) {
            this.parsedChallenge = parsedChallenge;
            this.ytcfg = ytcfg;
        }
    }

    /** GET the homepage; pull out a self-consistent (ytcfg, ytAtN) pair. */
    private HomeChallenge fetchHomeChallenge() {
        try {
            String page = get("https://www.youtube.com");
            Matcher ytcfg = YTCFG.matcher(page);
            Matcher att = YT_AT_N.matcher(page);
            if (!att.find()) {
                Log.w(TAG, "homepage: no ytAtN challenge");
                return null;
            }
            String config = ytcfg.find() ? ytcfg.group(1) : null;
            String payload = looseJsField(att.group(1), "R");
            if (payload == null || !payload.contains("bgChallenge")) {
                Log.w(TAG, "homepage: ytAtN payload has no bgChallenge");
                return null;
            }
            return new HomeChallenge(buildChallenge(payload), config);
        } catch (Exception e) {
            Log.w(TAG, "homepage challenge failed: " + e);
            return null;
        }
    }

/**
     * Reads a JS string literal of a loose object literal: handles hex and
     * unicode escapes, and a closing quote that is either ' or ".
     */
    static String looseJsField(String literal, String field) {
        Pattern pattern = Pattern.compile(
                "[\"']" + field + "[\"']\\s*:\\s*([\"'])");
        Matcher matcher = pattern.matcher(literal);
        if (!matcher.find()) {
            return null;
        }
        char quote = matcher.group(1).charAt(0);
        StringBuilder out = new StringBuilder();
        int i = matcher.end();
        while (i < literal.length()) {
            char c = literal.charAt(i);
            if (c == '\\' && i + 1 < literal.length()) {
                char next = literal.charAt(i + 1);
                if (next == 'x' && i + 3 < literal.length()) {
                    out.append((char) Integer.parseInt(
                            literal.substring(i + 2, i + 4), 16));
                    i += 4;
                    continue;
                }
                if (next == 'u' && i + 5 < literal.length()) {
                    out.append((char) Integer.parseInt(
                            literal.substring(i + 2, i + 6), 16));
                    i += 6;
                    continue;
                }
                if (next == 'n') {
                    out.append('\n');
                } else if (next == 'r') {
                    out.append('\r');
                } else if (next == 't') {
                    out.append('\t');
                } else {
                    out.append(next);
                }
                i += 2;
                continue;
            }
            if (c == quote) {
                return out.toString();
            }
            out.append(c);
            i++;
        }
        return null;
    }

    /** Minimal reader for one escaped string field of a JS object literal. */
    private static String looseJsonField(String literal, String field) {
        Pattern pattern = Pattern.compile(
                "\"" + field + "\"\\s*:\\s*\"((?:[^\"\\\\]|\\\\.)*)\"");
        Matcher matcher = pattern.matcher(literal);
        if (!matcher.find()) {
            return null;
        }
        try {
            return new JSONObject().put("v", matcher.group(1)).getString("v");
        } catch (JSONException e) {
            return matcher.group(1);
        }
    }

    /**
     * The /tv page's own script (/s/_/kabuki/...), fetched at the point the
     * reference fetches it: after the interpreter, before GenerateIT.
     */
    private void fetchKabukiScript() {
        String page = tvPage;
        if (page == null) {
            return;
        }
        Matcher kabuki = KABUKI_SCRIPT.matcher(page);
        while (kabuki.find()) {
            String path = kabuki.group(0);
            if (path.contains("\\u003d")) {
                continue;
            }
            try {
                // The reference fetches it with the browser encoding too.
                com.ylight.app.net.YouTubeHttp.get()
                        .getPageText("https://www.youtube.com" + path, "okhttp/3.12.13");
                Log.i(TAG, "kabuki script ok");
            } catch (Exception e) {
                Log.w(TAG, "kabuki script failed: " + e);
            }
            return;
        }
    }

    private String buildChallenge(String rawChallengeData) throws Exception {
        JSONObject bgChallenge = new JSONObject(rawChallengeData)
                .getJSONObject("bgChallenge");
        String interpreterUrl = bgChallenge.getJSONObject("interpreterUrl")
                .getString("privateDoNotAccessOrElseTrustedResourceUrlWrappedValue");
        String absolute = interpreterUrl.startsWith("//")
                ? "https:" + interpreterUrl : interpreterUrl;
        String interpreter = getRaw(absolute);
        Log.d(TAG, "interpreter " + absolute.substring(0, Math.min(60, absolute.length()))
                + " -> " + interpreter.length() + " chars");
        // Capture order: /tv, tv_config, att/get, interpreter, then the page's
        // kabuki script, and only after that GenerateIT.
        fetchKabukiScript();
        JSONObject wrapped = new JSONObject()
                .put("privateDoNotAccessOrElseSafeScriptWrappedValue", interpreter)
                .put("privateDoNotAccessOrElseTrustedResourceUrlWrappedValue",
                        interpreterUrl);
        return new JSONObject()
                .put("interpreterJavascript", wrapped)
                .put("interpreterHash", bgChallenge.getString("interpreterHash"))
                .put("program", bgChallenge.getString("program"))
                .put("globalName", bgChallenge.getString("globalName"))
                .put("clientExperimentsStateBlob",
                        bgChallenge.optString("clientExperimentsStateBlob"))
                .toString();
    }

    private String fetchAttGetWebChallenge() throws Exception {
        return fetchAttGetChallenge("WEB", "2.20260907.06.00");
    }

    private String fetchAttGetChallenge() throws Exception {
        return fetchAttGetChallenge(InnerTubeClients.TVHTML5.clientName,
                InnerTubeClients.TVHTML5.clientVersion);
    }

    private String fetchAttGetChallenge(String clientName, String clientVersion)
            throws Exception {
        // Byte for byte the reference's request body: unquoted keys and its
        // own indentation, 398 bytes for the TV client.
        String body = "\n                {\n"
                + "                            context: {\n"
                + "                                client: {\n"
                + "                                    clientName: \"" + clientName + "\",\n"
                + "                                    clientVersion: \"" + clientVersion + "\",\n"
                + "                                },\n"
                + "                            },\n"
                + "                            engagementType: \"ENGAGEMENT_TYPE_UNBOUND\",\n"
                + "                 }\n"
                + "            ";
        String raw = postJson(ATT_URL, body, false);
        // One construction path: buildChallenge fetches the interpreter, then
        // the page's kabuki script, in the order the reference uses.
        return buildChallenge(raw);
    }

    // ---------------------------------------------------------- helpers

    private Runnable evalScript(final String script) {
        // The view is snapshotted when the runnable is created: an eval of a
        // closed session never lands in the next session's WebView.
        final WebView view = webView;
        return new Runnable() {
            @Override
            public void run() {
                if (view != null && sessionActive) {
                    view.evaluateJavascript(script, null);
                }
            }
        };
    }

    private void runOnMain(Runnable runnable) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            runnable.run();
        } else {
            main.post(runnable);
        }
    }

    private String get(String url) throws Exception {
        Request request = new Request.Builder()
                .url(url)
                .header("User-Agent", USER_AGENT)
                .header("Accept", "application/json")
                .header("accept-language", "en-US,en;q=0.7")
                .build();
        try (Response response = com.ylight.app.net.YouTubeHttp.get()
                .get(url, USER_AGENT)) {
            if (!response.isSuccessful() || response.body() == null) {
                throw new IllegalStateException(
                        "HTTP " + response.code() + " for " + url);
            }
            return response.body().string();
        }
    }

    /**
     * The reference fetches tv_config and the player/interpreter JS through
     * its plain OkHttpManager: its default okhttp user agent and no Accept or
     * Accept-Language headers at all. Reproduced here byte for byte.
     */
    private String getRaw(String url) throws Exception {
        try (Response response = com.ylight.app.net.YouTubeHttp.get()
                .getRaw(url, OKHTTP_UA)) {
            if (!response.isSuccessful() || response.body() == null) {
                throw new IllegalStateException(
                        "HTTP " + response.code() + " for " + url);
            }
            return response.body().string();
        }
    }

    private String postJson(String url, String body, boolean protobuf)
            throws Exception {
        // No charset: the reference sends exactly "application/json" and
        // "application/json+protobuf".
        MediaType type = protobuf
                ? com.ylight.app.net.YouTubeHttp.JSON_PROTOBUF
                : com.ylight.app.net.YouTubeHttp.JSON;
        try (Response response = com.ylight.app.net.YouTubeHttp.get()
                .postJson(url, body, type, USER_AGENT, JNN_API_KEY)) {
            if (!response.isSuccessful() || response.body() == null) {
                throw new IllegalStateException(
                        "HTTP " + response.code() + " for " + url);
            }
            return response.body().string();
        }
    }

    /** GenerateIT token: base64url bytes as a JS Uint8Array literal. */
    private static String base64ToU8(String base64Url) {
        return "new Uint8Array([" + csvOf(decodeBase64Url(base64Url)) + "])";
    }

    /** Token bytes ("97,98,...") -> base64url string (trusted format). */
    private static String csvBytesToBase64Url(String csv) {
        byte[] bytes = parseCsvBytes(csv);
        if (bytes == null) {
            return null;
        }
        String base64 = android.util.Base64
                .encodeToString(bytes, android.util.Base64.NO_WRAP);
        StringBuilder sb = new StringBuilder(base64.length());
        for (int i = 0; i < base64.length(); i++) {
            char c = base64.charAt(i);
            if (c == '+') {
                sb.append('-');
            } else if (c == '/') {
                sb.append('_');
            } else if (c == '=') {
                // YouTube pads with '.' instead of '='
                sb.append('.');
            } else {
                sb.append(c);
            }
        }
        return sb.toString();
    }

    private static byte[] decodeBase64Url(String value) {
        String base64 = value.replace('-', '+').replace('_', '/')
                .replace('.', '=');
        int remainder = base64.length() % 4;
        if (remainder == 2) {
            base64 += "==";
        } else if (remainder == 3) {
            base64 += "=";
        }
        return android.util.Base64.decode(base64, android.util.Base64.NO_WRAP);
    }

    private static String csvOf(byte[] bytes) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < bytes.length; i++) {
            if (i > 0) {
                sb.append(',');
            }
            sb.append(bytes[i] & 0xff);
        }
        return sb.toString();
    }

    private static byte[] parseCsvBytes(String csv) {
        if (csv == null || csv.isEmpty()) {
            return null;
        }
        String[] parts = csv.split(",");
        byte[] out = new byte[parts.length];
        for (int i = 0; i < parts.length; i++) {
            out[i] = (byte) Integer.parseInt(parts[i].trim());
        }
        return out;
    }

    private static String escape(String value) {
        return value.replace("\\", "\\\\").replace("\"", "\\\"");
    }

    private String readAsset(String name) throws Exception {
        try (InputStream in = context.getAssets().open(name)) {
            ByteArrayOutputStream out = new ByteArrayOutputStream();
            byte[] buffer = new byte[8 * 1024];
            int read;
            while ((read = in.read(buffer)) != -1) {
                out.write(buffer, 0, read);
            }
            return new String(out.toByteArray(), StandardCharsets.UTF_8);
        }
    }
}
