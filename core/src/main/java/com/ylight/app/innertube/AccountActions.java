package com.ylight.app.innertube;

import com.ylight.app.core.YLog;

import org.json.JSONException;
import org.json.JSONObject;

import java.io.IOException;

/**
 * Authenticated account actions, same endpoints as MediaServiceCore:
 * watch-history pause/resume/clear and like/removelike. All of them use the
 * TV client, the only client that accepts the OAuth bearer token.
 */
public final class AccountActions {

    private static final String TAG = "AccountActions";

    private AccountActions() {
    }

    public static void setWatchHistoryEnabled(boolean enabled) throws IOException {
        call(enabled ? "history/resume_watch_history" : "history/pause_watch_history");
        YLog.i(TAG, "watch history " + (enabled ? "resumed" : "paused"));
    }

    public static void clearWatchHistory() throws IOException {
        call("history/clear_watch_history");
        YLog.i(TAG, "watch history cleared");
    }

    public static void setLike(String videoId, boolean like) throws IOException {
        JSONObject body = new JSONObject();
        try {
            JSONObject target = new JSONObject();
            target.put("videoId", videoId);
            body.put("target", target);
        } catch (JSONException e) {
            throw new IOException("like body", e);
        }
        call(like ? "like/like" : "like/removelike", body);
        YLog.i(TAG, (like ? "liked " : "unliked ") + videoId);
    }

    private static void call(String endpoint) throws IOException {
        call(endpoint, new JSONObject());
    }

    private static void call(String endpoint, JSONObject body) throws IOException {
        try {
            body.put("nop", "false");
            InnerTube.get().call(InnerTubeClients.TVHTML5, endpoint, body);
        } catch (JSONException e) {
            throw new IOException("action body", e);
        }
    }
}
