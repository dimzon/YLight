package com.ylight.app.player;

import android.content.Context;

import com.ylight.app.core.YLog;
import com.ylight.app.innertube.TvPlayerExtras;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

/**
 * Runs the TV player's own {@code n} transform for the SABR address.
 *
 * Ported from the reference: the player JS is preprocessed with the yt-dlp
 * EJS toolchain, only its solver functions are compiled, and the SABR URL's
 * {@code n} value is passed through them. The WebView is offscreen and has
 * network/file access disabled; it only executes the shipped assets.
 */
public final class TvPlayerRuntime implements TvPlayerExtras.MediaUrlProcessor {
    private static final String TAG = "TvPlayerRuntime";
    private static final String ASSET_DIR = "player/";
    private static final String[] LIBRARIES = {
            "polyfill.js", "meriyah-6.1.4.min.js", "astring-1.9.0.min.js", "yt.solver.core.js"
    };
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
    private final Object lock = new Object();
    private WebViewScriptRuntime runtime;
    private String loadedPlayerUrl;
    private String libraries;

    public TvPlayerRuntime(Context context) {
        this.context = context.getApplicationContext();
    }

    @Override
    public String prepare(String playerUrl, String playerSource, String input) throws IOException {
        if (playerUrl == null || playerSource == null || playerSource.isEmpty() || input == null) {
            throw new IOException("TV player n transform needs a player script and an n value");
        }
        synchronized (lock) {
            try {
                ensureRuntime(playerUrl, playerSource);
                String raw = runtime.execute("JSON.stringify(webSolveLoaded([{type:'n',challenges:["
                        + quote(input) + "]}]))");
                String value = resultOf(raw, input);
                YLog.i(TAG, "SABR n prepared by TV player " + playerUrl);
                return value;
            } catch (IOException e) {
                disposeLocked();
                throw e;
            } catch (RuntimeException e) {
                disposeLocked();
                throw new IOException("TV player n transform failed", e);
            }
        }
    }

    private void ensureRuntime(String playerUrl, String playerSource) throws IOException {
        if (runtime != null && playerUrl.equals(loadedPlayerUrl)) {
            return;
        }
        disposeLocked();
        WebViewScriptRuntime fresh = new WebViewScriptRuntime(context);
        boolean ready = false;
        try {
            fresh.execute(libraries());
            YLog.d(TAG, "script context: jsc=" + fresh.execute("typeof jsc")
                    + ", meriyah=" + fresh.execute("typeof meriyah")
                    + ", astring=" + fresh.execute("typeof astring"));
            fresh.define("webPlayerSource", playerSource);
            YLog.d(TAG, "player source: " + fresh.execute("typeof webPlayerSource")
                    + ", length " + fresh.execute("String(webPlayerSource.length)"));
            String preprocess = "var webPreprocessedPlayer;\n"
                    + "(function () {\n"
                    + "  var output = jsc({type: 'player', player: webPlayerSource, requests: [], output_preprocessed: true});\n"
                    + "  webPreprocessedPlayer = output.preprocessed_player;\n"
                    + "  delete output.preprocessed_player;\n"
                    + "  return JSON.stringify(output);\n"
                    + "})();";
            String output = fresh.execute(preprocess);
            YLog.d(TAG, "preprocess: " + (output == null ? "no output"
                    : output.length() + " chars: " + output.substring(0, Math.min(80, output.length()))));
            if (!isResult(output)) {
                throw new IOException("player preprocessing rejected: " + solverError(output));
            }
            // The prepared player stays in JS: it is megabytes and never
            // needs to cross into Java.
            fresh.execute("var webSolverFactory = new Function('_result', webPreprocessedPlayer);"
                    + " webPreprocessedPlayer = undefined; true;");
            fresh.execute(SOLVE);
            runtime = fresh;
            loadedPlayerUrl = playerUrl;
            ready = true;
            YLog.i(TAG, "TV player n runtime ready (" + playerUrl + ")");
        } finally {
            if (!ready) {
                fresh.close();
            }
        }
    }

    private String libraries() throws IOException {
        String memo = libraries;
        if (memo != null) {
            return memo;
        }
        StringBuilder code = new StringBuilder();
        for (String name : LIBRARIES) {
            String text = new String(readAsset(ASSET_DIR + name), StandardCharsets.UTF_8);
            if (name.startsWith("meriyah")) {
                // Android 8's WebView lacks the logical assignment operator.
                text = text.replace("this.refs[n]??=[],", "this.refs[n]=this.refs[n]??[],");
            }
            code.append(text).append('\n');
        }
        libraries = code.append("\"\";").toString();
        return libraries;
    }

    private byte[] readAsset(String name) throws IOException {
        try (InputStream input = context.getAssets().open(name)) {
            ByteArrayOutputStream out = new ByteArrayOutputStream();
            byte[] buffer = new byte[16 * 1024];
            int read;
            while ((read = input.read(buffer)) != -1) {
                out.write(buffer, 0, read);
            }
            return out.toByteArray();
        }
    }

    private static String resultOf(String json, String input) throws IOException {
        try {
            if (json == null) {
                throw new IOException("no solver result");
            }
            JSONObject output = new JSONObject(json);
            if (!"result".equals(output.optString("type"))) {
                throw new IOException("n solve failed: " + output.optString("error"));
            }
            JSONArray responses = output.getJSONArray("responses");
            JSONObject first = responses.getJSONObject(0);
            if (!"result".equals(first.optString("type"))) {
                throw new IOException("n solve failed: " + first.optString("error"));
            }
            String value = first.getJSONObject("data").optString(input, null);
            if (value == null || value.isEmpty()) {
                throw new IOException("solver returned no value for n");
            }
            return value;
        } catch (JSONException e) {
            throw new IOException("bad solver output", e);
        }
    }

    private static boolean isResult(String json) {
        try {
            return json != null && "result".equals(new JSONObject(json).optString("type"));
        } catch (JSONException e) {
            return false;
        }
    }

    private static String solverError(String json) {
        try {
            return json == null ? "no output" : new JSONObject(json).optString("error", "no output");
        } catch (JSONException e) {
            return "unreadable output";
        }
    }

    private void disposeLocked() {
        loadedPlayerUrl = null;
        WebViewScriptRuntime old = runtime;
        runtime = null;
        if (old != null) {
            old.close();
        }
    }

    private static String quote(String text) {
        return JSONObject.quote(text)
                .replace("\u2028", "\\u2028")
                .replace("\u2029", "\\u2029");
    }
}
