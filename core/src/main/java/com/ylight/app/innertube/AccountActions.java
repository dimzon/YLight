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
        call(like ? "like/like" : "like/removelike", videoTarget(videoId));
        YLog.i(TAG, (like ? "liked " : "unliked ") + videoId);
    }

    /** Saves/removes a foreign playlist in the account library (reference path). */
    public static void setPlaylistSaved(String playlistId, boolean saved) throws IOException {
        call(saved ? "like/like" : "like/removelike", playlistTarget(playlistId));
        YLog.i(TAG, (saved ? "saved playlist " : "removed playlist ") + playlistId);
    }

    public static void setDislike(String videoId, boolean dislike) throws IOException {
        // Clearing a rating is removelike; like/removedislike 404s on TV.
        call(dislike ? "like/dislike" : "like/removelike", videoTarget(videoId));
        YLog.i(TAG, (dislike ? "disliked " : "undisliked ") + videoId);
    }

    private static JSONObject videoTarget(String videoId) throws IOException {
        try {
            JSONObject body = new JSONObject();
            JSONObject target = new JSONObject();
            target.put("videoId", videoId);
            body.put("target", target);
            return body;
        } catch (JSONException e) {
            throw new IOException("action body", e);
        }
    }

    private static JSONObject playlistTarget(String playlistId) throws IOException {
        try {
            JSONObject body = new JSONObject();
            JSONObject target = new JSONObject();
            target.put("playlistId", playlistId);
            body.put("target", target);
            return body;
        } catch (JSONException e) {
            throw new IOException("action body", e);
        }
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
