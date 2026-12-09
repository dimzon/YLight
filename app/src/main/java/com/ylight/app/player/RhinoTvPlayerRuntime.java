package com.ylight.app.player;

import android.content.Context;

import com.ylight.app.core.YLog;
import com.ylight.app.innertube.TvPlayerExtras;

import org.json.JSONArray;
import org.json.JSONObject;
import org.mozilla.javascript.RhinoException;
import org.mozilla.javascript.Scriptable;
import org.mozilla.javascript.ScriptableObject;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/**
 * Runs the TV player's own n transform in Rhino (pure Java). The player is
 * the ES5 "ias-tcl" variant: it computes the same n as the ES6 TCL build, but
 * Rhino can parse and execute it. The EJS libraries are pre-transpiled to ES5
 * and shipped in assets; yt.solver.core.js is patched at load (Rhino does not
 * support `const` in for-in/of bindings).
 *
 * All Rhino work runs on one worker thread: Rhino scopes are not thread-safe.
 */
public final class RhinoTvPlayerRuntime implements TvPlayerExtras.MediaUrlProcessor {
    private static final String TAG = "RhinoTvPlayerRuntime";
    private static final String ASSET_DIR = "player/rhino-es5/";
    private static final String[] LIBRARIES = {
            "polyfill.js", "meriyah-6.1.4.min.js", "astring-1.9.0.min.js", "yt.solver.core.js"
    };
    private static final long SOLVE_TIMEOUT_MINUTES = 10;

    /** Mirrors the WebView runtime: one solver factory call for all challenges. */
    private static final String SOLVE = ""
            + "var webSolveLoaded = function (requests) {\n"
            + "  var solvers = { n: null, sig: null };\n"
            + "  webSolverFactory(solvers);\n"
            + "  var responses = requests.map(function (request) {\n"
            + "    if (request.type !== 'n' && request.type !== 'sig') {\n"
            + "      return { type: 'error', error: 'Unknown request type: ' + request.type };\n"
            + "    }\n"
            + "    var solver = solvers[request.type];\n"
            + "    if (!solver) {\n"
            + "      return { type: 'error', error: 'Failed to extract ' + request.type + ' function' };\n"
            + "    }\n"
            + "    try {\n"
            + "      var data = {};\n"
            + "      for (var i = 0; i < request.challenges.length; i++) {\n"
            + "        data[request.challenges[i]] = solver(request.challenges[i]);\n"
            + "      }\n"
            + "      return { type: 'result', data: data };\n"
            + "    } catch (error) {\n"
            + "      return { type: 'error', error: error instanceof Error ? error.message + '\\n' + error.stack : '' + error };\n"
            + "    }\n"
            + "  });\n"
            + "  return { type: 'result', responses: responses };\n"
            + "};\n";

    private final Context context;
    private final ExecutorService worker;

    // Only touched on the worker thread.
    private Scriptable scope;
    private String loadedPlayerUrl;
    private boolean ready;

    public RhinoTvPlayerRuntime(Context context) {
        this.context = context.getApplicationContext();
        this.worker = Executors.newSingleThreadExecutor(new ThreadFactory() {
            @Override
            public Thread newThread(Runnable runnable) {
                Thread thread = new Thread(runnable, "rhino-tv-player");
                thread.setDaemon(true);
                return thread;
            }
        });
    }

    @Override
    public String prepare(String playerUrl, String playerSource, String input) throws IOException {
        if (playerUrl == null || playerSource == null || playerSource.isEmpty() || input == null) {
            throw new IOException("Rhino n transform needs a player script and an n value");
        }
        Future<String> future = worker.submit(new Callable<String>() {
            @Override
            public String call() throws Exception {
                return solve(playerUrl, playerSource, input);
            }
        });
        try {
            return future.get(SOLVE_TIMEOUT_MINUTES, TimeUnit.MINUTES);
        } catch (InterruptedException e) {
            future.cancel(true);
            Thread.currentThread().interrupt();
            throw new IOException("Rhino n transform interrupted", e);
        } catch (TimeoutException e) {
            future.cancel(true);
            throw new IOException("Rhino n transform timed out", e);
        } catch (ExecutionException e) {
            Throwable cause = e.getCause();
            if (cause instanceof IOException) {
                throw (IOException) cause;
            }
            throw new IOException("Rhino n transform failed: " + cause, cause);
        }
    }

    private String solve(String playerUrl, String playerSource, String input) throws IOException {
        long started = System.currentTimeMillis();
        org.mozilla.javascript.Context cx = org.mozilla.javascript.Context.enter();
        try {
            cx.setLanguageVersion(org.mozilla.javascript.Context.VERSION_ES6);
            // Android cannot load JVM bytecode: always interpret.
            cx.setOptimizationLevel(-1);
            ensureRuntime(cx, playerUrl, playerSource);

            long solveAt = System.currentTimeMillis();
            String quoted = JSONObject.quote(input);
            Object raw = cx.evaluateString(scope,
                    "JSON.stringify(webSolveLoaded([{type:'n',challenges:[" + quoted + "]}]))",
                    "solve", 1, null);
            String value = resultOf(org.mozilla.javascript.Context.toString(raw), input);
            YLog.i(TAG, "n solved in " + (System.currentTimeMillis() - solveAt) + " ms");
            YLog.i(TAG, "Rhino n runtime total " + (System.currentTimeMillis() - started) + " ms");
            return value;
        } catch (RhinoException e) {
            reset();
            throw new IOException("Rhino script error: " + e.getMessage(), e);
        } finally {
            org.mozilla.javascript.Context.exit();
        }
    }

    private void ensureRuntime(org.mozilla.javascript.Context cx, String playerUrl, String playerSource) throws IOException {
        if (ready && playerUrl.equals(loadedPlayerUrl)) {
            return;
        }
        reset();
        scope = cx.initStandardObjects();
        // EJS logs only on diagnostics; the engine must not depend on a host console.
        cx.evaluateString(scope,
                "var console = {log:function(){}, warn:function(){}, error:function(){}};"
                        + "var print = function(){}; true;", "console", 1, null);

        long libsAt = System.currentTimeMillis();
        for (String name : LIBRARIES) {
            String source = readAsset(name);
            if (name.startsWith("meriyah")) {
                source = source.replace("this.refs[n]??=[],", "this.refs[n]=this.refs[n]??[],");
            }
            if (name.equals("yt.solver.core.js")) {
                // Rhino rejects `for (const ... of/in ...)`; let is equivalent here.
                source = source.replace("for (const ", "for (let ");
            }
            cx.evaluateString(scope, source, name, 1, null);
        }
        YLog.i(TAG, "EJS libraries loaded in " + (System.currentTimeMillis() - libsAt) + " ms");

        ScriptableObject.putProperty(scope, "webPlayerSource", playerSource);
        long preprocessAt = System.currentTimeMillis();
        Object output = cx.evaluateString(scope,
                "var webPreprocessedPlayer;"
                        + "(function () {"
                        + "  var out = jsc({type: 'player', player: webPlayerSource, requests: [], output_preprocessed: true});"
                        + "  webPreprocessedPlayer = out.preprocessed_player;"
                        + "  delete out.preprocessed_player;"
                        + "  return JSON.stringify(out);"
                        + "})();", "preprocess", 1, null);
        String json = org.mozilla.javascript.Context.toString(output);
        JSONObject result;
        try {
            result = new JSONObject(json);
        } catch (Exception e) {
            throw new IOException("Rhino preprocessing returned invalid JSON", e);
        }
        if ("error".equals(result.optString("type"))) {
            throw new IOException("Rhino player preprocessing rejected: " + result.optString("error"));
        }
        Object length = cx.evaluateString(scope, "String(webPreprocessedPlayer.length)", "length", 1, null);
        YLog.i(TAG, "preprocess " + (System.currentTimeMillis() - preprocessAt) + " ms, "
                + org.mozilla.javascript.Context.toString(length) + " chars");

        long factoryAt = System.currentTimeMillis();
        cx.evaluateString(scope,
                "var webSolverFactory = new Function('_result', webPreprocessedPlayer);"
                        + "webPreprocessedPlayer = undefined; webPlayerSource = undefined; true;",
                "factory", 1, null);
        cx.evaluateString(scope, SOLVE, "solve-fn", 1, null);
        YLog.i(TAG, "solver factory compiled in " + (System.currentTimeMillis() - factoryAt) + " ms");

        loadedPlayerUrl = playerUrl;
        ready = true;
        YLog.i(TAG, "Rhino n runtime ready (" + playerUrl + ")");
    }

    private void reset() {
        ready = false;
        loadedPlayerUrl = null;
        scope = null;
    }

    private String readAsset(String name) throws IOException {
        try (InputStream in = context.getAssets().open(ASSET_DIR + name)) {
            ByteArrayOutputStream out = new ByteArrayOutputStream(Math.max(8192, in.available()));
            byte[] buffer = new byte[64 * 1024];
            int read;
            while ((read = in.read(buffer)) != -1) {
                out.write(buffer, 0, read);
            }
            return new String(out.toByteArray(), StandardCharsets.UTF_8);
        }
    }

    /** The n value for [input] from the solver's JSON response. */
    private static String resultOf(String json, String input) throws IOException {
        JSONObject envelope;
        try {
            envelope = new JSONObject(json);
        } catch (Exception e) {
            throw new IOException("Rhino solver returned invalid JSON", e);
        }
        if ("error".equals(envelope.optString("type"))) {
            throw new IOException("Rhino solver error: " + envelope.optString("error"));
        }
        JSONArray responses = envelope.optJSONArray("responses");
        if (responses == null || responses.length() == 0) {
            throw new IOException("Rhino solver returned no responses");
        }
        JSONObject response = responses.optJSONObject(0);
        if (response == null) {
            throw new IOException("Rhino solver returned no response");
        }
        if ("error".equals(response.optString("type"))) {
            throw new IOException("Rhino solver rejected n: " + response.optString("error"));
        }
        JSONObject data = response.optJSONObject("data");
        if (data == null || !data.has(input)) {
            throw new IOException("Rhino solver returned no n value");
        }
        String value = data.optString(input, null);
        if (value == null || value.isEmpty()) {
            throw new IOException("Rhino solver returned an empty n value");
        }
        return value;
    }
}
