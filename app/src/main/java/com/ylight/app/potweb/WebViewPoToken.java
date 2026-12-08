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

    /** Longer tokens came from an untrusted BotGuard run: mint again. */
    private static final int MAX_TRUSTED_POT_LENGTH = 120;
    private static final int MAX_MINT_ATTEMPTS = 3;

    /** First WebView start in a process can take ~30 s on slow devices. */
    private static final long INIT_TIMEOUT_SECONDS = 45;
    private static final long MINT_TIMEOUT_SECONDS = 10;
    /** Stop serving a token 10 minutes before the server-side expiry. */
    private static final long EXPIRY_MARGIN_SECONDS = 600;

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
    private volatile long expirationMs = -1;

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
        synchronized (generationLock) {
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

    private boolean sessionValid() {
        String pot = sessionPotBase64Url;
        return pot != null && System.currentTimeMillis() < expirationMs;
    }

    private void resetSession() {
        requestKey = null;
        sessionPotBase64Url = null;
        tvVisitorData = null;
        livingRoomId = null;
        expirationMs = -1;
    }

    // ---------------------------------------------------------- mint session

    /** Under generationLock. Throws when any step fails. */
    private void mintSession() throws Exception {
        fetchChallengeRequestKey(); // sanity: tv_config carries the key
        fetchTvSessionIdentity();   // sets tvVisitorData + livingRoomId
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
            if (best == null) {
                throw new IllegalStateException("no poToken minted");
            }
            if (expirationMs <= System.currentTimeMillis()) {
                throw new IllegalStateException("no integrity token expiry");
            }
            Log.i(TAG, "TV PoToken session ready: " + best.length()
                    + " chars, visitor " + tvVisitorData);
            sessionPotBase64Url = best;
        } finally {
            closeWebView();
        }
    }

    /** GET /tv_config -> BotGuard request key and the ready TV challenge. */
    private void fetchChallengeRequestKey() throws Exception {
        String page = get(TV_CONFIG_URL);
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

    /** GET /tv -> livingRoomPoTokenId + visitorData (session identity). */
    private void fetchTvSessionIdentity() throws Exception {
        String page = get(TV_PAGE_URL);
        Matcher visitor = VISITOR_DATA.matcher(page);
        Matcher room = LIVING_ROOM_ID.matcher(page);
        tvVisitorData = visitor.find() ? visitor.group(1) : null;
        livingRoomId = room.find()
                ? room.group(1).replace("\\u003d", "=") : null;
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
            runOnMain(evalScript("try {\n"
                    + (ytcfg != null ? "    yt = { config_: " + ytcfg + " };\n" : "")
                    + "    runBotGuard(" + parsedChallenge + ").then(function (result) {\n"
                    + "        webPoSignalOutput = result.webPoSignalOutput\n"
                    + "        " + JS_INTERFACE + ".onRunBotguardResult(result.botguardResponse)\n"
                    + "    }, function (error) {\n"
                    + "        " + JS_INTERFACE + ".onJsInitializationError(error + \"\\n\" + error.stack)\n"
                    + "    })\n"
                    + "} catch (error) {\n"
                    + "    " + JS_INTERFACE + ".onJsInitializationError(error + \"\\n\" + error.stack)\n"
                    + "}"));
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
                    "[\"" + escape(requestKey) + "\", \"" + escape(botguardResponse) + "\"]", true);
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
            runOnMain(evalScript("try {\n"
                    + "    " + JS_INTERFACE + ".onObtainPoTokenError('dbg', 'signalLen=' + (webPoSignalOutput ? webPoSignalOutput.length : -1))\n"
                    + "    getMinter = webPoSignalOutput[0]\n"
                    + "    mintCallback = getMinter(" + integrityTokenU8 + ")\n"
                    + "    if (typeof mintCallback === 'undefined')\n"
                    + "        " + JS_INTERFACE + ".onJsInitializationError(\"mintCallback is not defined\")\n"
                    + "    " + JS_INTERFACE + ".onJsInitializationDone(" + seconds + ")\n"
                    + "    webPoSignalOutput = null\n"
                    + "    getMinter = null\n"
                    + "} catch (error) {\n"
                    + "    " + JS_INTERFACE + ".onJsInitializationError(error + \"\\n\" + error.stack)\n"
                    + "}"));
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
        // Measured on this box: tv_config -> SABR 200, /att/get -> SABR 403
        // with an otherwise identical request. tv_config is therefore first.
        String fromConfig = tvConfigChallenge;
        if (fromConfig != null && fromConfig.contains("bgChallenge")) {
            try {
                Log.i(TAG, "challenge: tv_config");
                return buildChallenge(fromConfig);
            } catch (Exception e) {
                Log.w(TAG, "tv_config challenge failed: " + e);
            }
        }
        try {
            Log.i(TAG, "challenge: /att/get (TV)");
            return fetchAttGetChallenge();
        } catch (Exception e) {
            Log.w(TAG, "/att/get (TV) failed: " + e);
        }
        HomeChallenge home = fetchHomeChallenge();
        if (home != null) {
            ytcfgJson = home.ytcfg;
            Log.i(TAG, "challenge: homepage (ytcfg=" + (home.ytcfg != null) + ")");
            return home.parsedChallenge;
        }
        throw new IllegalStateException("no BotGuard challenge available");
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

    private String buildChallenge(String rawChallengeData) throws Exception {
        JSONObject bgChallenge = new JSONObject(rawChallengeData)
                .getJSONObject("bgChallenge");
        String interpreterUrl = bgChallenge.getJSONObject("interpreterUrl")
                .getString("privateDoNotAccessOrElseTrustedResourceUrlWrappedValue");
        String absolute = interpreterUrl.startsWith("//")
                ? "https:" + interpreterUrl : interpreterUrl;
        String interpreter = get(absolute);
        Log.d(TAG, "interpreter " + absolute.substring(0, Math.min(60, absolute.length()))
                + " -> " + interpreter.length() + " chars");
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
        JSONObject client = new JSONObject()
                .put("clientName", clientName)
                .put("clientVersion", clientVersion);
        String body = new JSONObject()
                .put("context", new JSONObject().put("client", client))
                .put("engagementType", "ENGAGEMENT_TYPE_UNBOUND")
                .toString();
        String raw = postJson(ATT_URL, body, false);

        JSONObject bgChallenge = new JSONObject(raw)
                .getJSONObject("bgChallenge");
        String interpreterUrl = bgChallenge.getJSONObject("interpreterUrl")
                .getString("privateDoNotAccessOrElseTrustedResourceUrlWrappedValue");
        // Network loads are blocked in the WebView; Java fetches the script.
        String interpreter = get("https:" + interpreterUrl);

        JSONObject wrapped = new JSONObject()
                .put("privateDoNotAccessOrElseSafeScriptWrappedValue",
                        interpreter)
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
        try (Response response = InnerTube.get().httpClient().newCall(request).execute()) {
            if (!response.isSuccessful() || response.body() == null) {
                throw new IllegalStateException(
                        "HTTP " + response.code() + " for " + url);
            }
            return response.body().string();
        }
    }

    private String postJson(String url, String body, boolean protobuf)
            throws Exception {
        Request request = new Request.Builder()
                .url(url)
                .post(RequestBody.create(protobuf ? JSON_PROTOBUF : JSON, body))
                .header("User-Agent", USER_AGENT)
                .header("Accept", "application/json")
                .header("Content-Type",
                        protobuf ? "application/json+protobuf" : "application/json")
                .header("x-goog-api-key", JNN_API_KEY)
                .header("x-user-agent", "grpc-web-javascript/0.1")
                .build();
        try (Response response = InnerTube.get().httpClient().newCall(request).execute()) {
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
