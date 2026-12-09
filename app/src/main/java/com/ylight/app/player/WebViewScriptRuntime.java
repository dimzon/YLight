package com.ylight.app.player;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.ValueCallback;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;

import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/**
 * A script context backed by an offscreen WebView with network loading
 * disabled. The player's own URL transform runs in it, so the device never
 * executes a native JavaScript engine.
 */
final class WebViewScriptRuntime implements AutoCloseable {
    private static final int CHUNK_SIZE = 48 * 1024;
    /** The TV player's first evaluation on a low-end box takes tens of seconds. */
    private static final int TIMEOUT_SECONDS = 90;
    private static final String BUFFER = "__ylightScriptBuffer";

    // Scripts designed for a standalone engine can set their own location and browser globals.
    private static final String BOOTSTRAP =
            "(function(host) {\n"
            + "  var createFunction = host.Function;\n"
            + "  var scope = {document: undefined, navigator: undefined, location: undefined,"
            + " XMLHttpRequest: undefined};\n"
            + "  scope.window = scope.self = scope.globalThis = scope;\n"
            + "  host.Function = function() {\n"
            + "    var args = Array.prototype.slice.call(arguments);\n"
            + "    var body = args.length ? args.pop() : '';\n"
            + "    return createFunction('scope', 'with (scope) { return function('\n"
            + "        + args.join(',') + ') {\\n' + body + '\\n}; }')(scope);\n"
            + "  };\n"
            + "  host.Function.prototype = createFunction.prototype;\n"
            + "})(window); true;";

    private final Context context;
    private final Handler main = new Handler(Looper.getMainLooper());
    private boolean closed;

    // Only accessed on the WebView's owning thread.
    private WebView view;
    private Job active;

    WebViewScriptRuntime(Context context) {
        this.context = context.getApplicationContext();
    }

    synchronized String execute(String source) {
        try {
            String argument = quote(source);
            if (source.length() > CHUNK_SIZE) {
                requireTrue(evaluate(BUFFER + " = []; true;"));
                for (int start = 0; start < source.length();) {
                    int end = Math.min(source.length(), start + CHUNK_SIZE);
                    if (end < source.length() && Character.isHighSurrogate(source.charAt(end - 1))) {
                        end--;
                    }
                    requireTrue(evaluate(BUFFER + ".push(" + quote(source.substring(start, end)) + "); true;"));
                    start = end;
                }
                argument = BUFFER + ".join('')";
            }
            String command = "(function(source) {"
                    + "try { var result = (0, eval)(source);"
                    + "return JSON.stringify({value: typeof result === 'string' ? result : null});"
                    + "} catch (error) { return JSON.stringify({error: error && error.name || 'Error'}); }"
                    + "finally { window." + BUFFER + " = undefined; }"
                    + "})(" + argument + ");";
            String raw = evaluate(command);
            Object decoded = raw == null ? null : new JSONTokener(raw).nextValue();
            if (!(decoded instanceof String)) {
                throw new IllegalStateException("WebView returned no evaluation result");
            }
            JSONObject envelope = new JSONObject((String) decoded);
            if (envelope.has("error")) {
                throw new IllegalStateException("WebView script error: " + envelope.getString("error"));
            }
            return envelope.isNull("value") ? null : envelope.getString("value");
        } catch (JSONException e) {
            throw new IllegalStateException("Invalid WebView evaluation result", e);
        }
    }

    /**
     * Defines a global string without building a multi-megabyte script
     * literal: chunks are transferred into a JS array and joined inside
     * the page, like the reference's V8 {@code add()}.
     */
    synchronized void define(String name, String value) {
        if (!name.matches("[A-Za-z_$][A-Za-z0-9_$]*")) {
            throw new IllegalArgumentException("Invalid global name: " + name);
        }
        if (value.length() <= CHUNK_SIZE) {
            execute("var " + name + " = " + quote(value) + "; true;");
            return;
        }
        requireTrue(evaluate(BUFFER + " = []; true;"));
        for (int start = 0; start < value.length();) {
            int end = Math.min(value.length(), start + CHUNK_SIZE);
            if (end < value.length() && Character.isHighSurrogate(value.charAt(end - 1))) {
                end--;
            }
            requireTrue(evaluate(BUFFER + ".push(" + quote(value.substring(start, end)) + "); true;"));
            start = end;
        }
        execute("var " + name + " = " + BUFFER + ".join(''); "
                + BUFFER + " = undefined; true;");
    }

    private String evaluate(String javascript) {
        if (closed || Looper.myLooper() == main.getLooper()) {
            throw new IllegalStateException("WebView runtime requires an open context on a worker thread");
        }
        Job job = new Job(javascript);
        if (!main.post(() -> start(job))) {
            throw new IllegalStateException("Cannot schedule WebView evaluation");
        }
        try {
            if (!job.done.await(TIMEOUT_SECONDS, TimeUnit.SECONDS)) {
                close();
                throw new IllegalStateException("WebView evaluation timed out");
            }
        } catch (InterruptedException e) {
            close();
            Thread.currentThread().interrupt();
            throw new IllegalStateException("WebView evaluation interrupted", e);
        }
        if (job.error != null) {
            throw job.error;
        }
        return job.value;
    }

    private void start(Job job) {
        active = job;
        try {
            if (view != null) {
                evaluateOnView(job.script, value -> finish(job, value, null));
                return;
            }
            view = new WebView(context);
            view.getSettings().setJavaScriptEnabled(true);
            view.getSettings().setBlockNetworkLoads(true);
            view.getSettings().setAllowFileAccess(false);
            view.getSettings().setAllowContentAccess(false);
            view.getSettings().setDomStorageEnabled(false);
            view.setWebViewClient(new WebViewClient() {
                @Override
                public boolean shouldOverrideUrlLoading(WebView target, WebResourceRequest request) {
                    return true;
                }

                @Override
                public void onPageFinished(WebView target, String url) {
                    if (target != view || active != job || job.pageReady) {
                        return;
                    }
                    job.pageReady = true;
                    evaluateOnView(BOOTSTRAP, value -> {
                        if ("true".equals(value)) {
                            evaluateOnView(job.script, result -> finish(job, result, null));
                        } else {
                            finish(job, null, new IllegalStateException("Cannot initialize WebView script context"));
                        }
                    });
                }

                @Override
                public boolean onRenderProcessGone(WebView target, RenderProcessGoneDetail detail) {
                    if (target == view) {
                        destroyOnMain();
                    }
                    return true;
                }
            });
            view.loadDataWithBaseURL(null, "<!doctype html><meta charset=utf-8>", "text/html", "UTF-8", null);
        } catch (RuntimeException e) {
            finish(job, null, e);
        }
    }

    private void evaluateOnView(String javascript, ValueCallback<String> callback) {
        Job job = active;
        if (job == null || view == null) {
            return;
        }
        try {
            view.evaluateJavascript(javascript, value -> {
                if (active == job) {
                    callback.onReceiveValue(value);
                }
            });
        } catch (RuntimeException e) {
            finish(job, null, e);
        }
    }

    private void finish(Job job, String value, RuntimeException error) {
        if (active == job) {
            active = null;
            job.value = value;
            job.error = error;
            job.done.countDown();
        }
    }

    private static String quote(String text) {
        return JSONObject.quote(text).replace("\u2028", "\\u2028").replace("\u2029", "\\u2029");
    }

    private static void requireTrue(String value) {
        if (!"true".equals(value)) {
            throw new IllegalStateException("Cannot transfer script to WebView");
        }
    }

    @Override
    public synchronized void close() {
        if (!closed) {
            closed = true;
            main.post(this::destroyOnMain);
        }
    }

    private void destroyOnMain() {
        if (active != null) {
            finish(active, null, new IllegalStateException("WebView script context closed"));
        }
        WebView old = view;
        view = null;
        if (old != null) {
            old.destroy();
        }
    }

    private static final class Job {
        final String script;
        final CountDownLatch done = new CountDownLatch(1);
        boolean pageReady;
        String value;
        RuntimeException error;

        Job(String script) {
            this.script = script;
        }
    }
}
