package com.ylight.app.innertube;

import com.ylight.app.core.YLog;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.IOException;

/**
 * Authenticated account actions, same endpoints as MediaServiceCore:
 * watch-history pause/resume/clear, like/removelike and channel
 * subscribe/unsubscribe. All of them use the TV client, the only client that
 * accepts the OAuth bearer token.
 */
public final class AccountActions {

    private static final String TAG = "AccountActions";

    /** Channel subscription state and endpoint params from the TV channel page. */
    public static final class ChannelSubscription {
        public final boolean subscribed;
        public final String channelId;
        public final String subscribeParams;
        public final String unsubscribeParams;

        ChannelSubscription(boolean subscribed, String channelId,
                            String subscribeParams, String unsubscribeParams) {
            this.subscribed = subscribed;
            this.channelId = channelId;
            this.subscribeParams = subscribeParams;
            this.unsubscribeParams = unsubscribeParams;
        }
    }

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

    /**
     * Reads a channel's subscription state with the signed-in TV client: the
     * channel header's subscribeButtonRenderer carries subscribed and the
     * subscribe/unsubscribe endpoint params. Null when the page has no
     * subscribe button.
     */
    public static ChannelSubscription channelSubscription(String channelId)
            throws IOException {
        if (channelId == null || channelId.isEmpty()) {
            return null;
        }
        try {
            JSONObject body = new JSONObject();
            body.put("browseId", channelId);
            body.put("racyCheckOk", true);
            body.put("contentCheckOk", true);
            JSONObject tvAppInfo = new JSONObject();
            tvAppInfo.put("appQuality", "TV_APP_QUALITY_LIMITED_ANIMATION");
            tvAppInfo.put("zylonLeftNav", true);
            body.put("tvAppInfo", tvAppInfo);
            body.put("webpSupport", false);
            body.put("animatedWebpSupport", true);
            JSONObject response = InnerTube.get()
                    .call(InnerTubeClients.TVHTML5, "browse", body);
            return parseChannelSubscription(response, channelId);
        } catch (JSONException e) {
            throw new IOException("channel subscription parse", e);
        }
    }

    /** Parse the TV channel page's subscribeButtonRenderer. */
    static ChannelSubscription parseChannelSubscription(JSONObject response,
                                                        String fallbackChannelId) {
        JSONObject button = findSubscribeButton(response, 0);
        if (button == null) {
            return null;
        }
        String subscribeParams = "";
        String unsubscribeParams = "";
        JSONArray endpoints = button.optJSONArray("serviceEndpoints");
        if (endpoints != null) {
            for (int i = 0; i < endpoints.length(); i++) {
                JSONObject endpoint = endpoints.optJSONObject(i);
                if (endpoint == null) {
                    continue;
                }
                JSONObject sub = endpoint.optJSONObject("subscribeEndpoint");
                if (sub != null) {
                    subscribeParams = sub.optString("params", subscribeParams);
                }
                JSONObject auth = endpoint.optJSONObject("authDeterminedCommand");
                JSONObject authed = auth != null
                        ? auth.optJSONObject("authenticatedCommand") : null;
                JSONObject authedSub = authed != null
                        ? authed.optJSONObject("subscribeEndpoint") : null;
                if (authedSub != null) {
                    subscribeParams = authedSub.optString("params", subscribeParams);
                }
                JSONObject unsub = endpoint.optJSONObject("unsubscribeEndpoint");
                if (unsub != null) {
                    unsubscribeParams = unsub.optString("params", unsubscribeParams);
                }
            }
        }
        String id = button.optString("channelId", fallbackChannelId);
        return new ChannelSubscription(button.optBoolean("subscribed", false), id,
                subscribeParams, unsubscribeParams);
    }

    private static JSONObject findSubscribeButton(Object node, int depth) {
        if (node instanceof JSONObject) {
            JSONObject object = (JSONObject) node;
            JSONObject button = object.optJSONObject("subscribeButtonRenderer");
            if (button != null) {
                return button;
            }
            if (depth > 12) {
                return null;
            }
            java.util.Iterator<String> keys = object.keys();
            while (keys.hasNext()) {
                JSONObject found = findSubscribeButton(object.opt(keys.next()), depth + 1);
                if (found != null) {
                    return found;
                }
            }
        } else if (node instanceof JSONArray) {
            JSONArray array = (JSONArray) node;
            if (depth > 12) {
                return null;
            }
            for (int i = 0; i < array.length(); i++) {
                JSONObject found = findSubscribeButton(array.opt(i), depth + 1);
                if (found != null) {
                    return found;
                }
            }
        }
        return null;
    }

    /** Creates a private YouTube playlist; optional video ids seed it. */
    public static String createPlaylist(String title, java.util.List<String> videoIds)
            throws IOException {
        if (title == null || title.trim().isEmpty()) {
            throw new IOException("empty playlist title");
        }
        try {
            JSONObject response = InnerTube.get().call(InnerTubeClients.TVHTML5_EMBEDDED,
                    "playlist/create", createPlaylistBody(title.trim(), videoIds));
            String id = parsePlaylistId(response);
            if (id == null || id.isEmpty()) {
                throw new IOException("playlist/create returned no playlistId");
            }
            YLog.i(TAG, "created playlist " + id);
            return id;
        } catch (JSONException e) {
            throw new IOException("create playlist body", e);
        }
    }

    static JSONObject createPlaylistBody(String title, java.util.List<String> videoIds)
            throws JSONException {
        JSONObject body = new JSONObject();
        body.put("title", title);
        body.put("privacyStatus", "PRIVATE");
        if (videoIds != null && !videoIds.isEmpty()) {
            JSONArray array = new JSONArray();
            for (String videoId : videoIds) {
                if (videoId != null && !videoId.isEmpty()) {
                    array.put(videoId);
                }
            }
            if (array.length() > 0) {
                body.put("videoIds", array);
            }
        }
        return body;
    }

    static String parsePlaylistId(JSONObject response) {
        return response != null ? response.optString("playlistId", null) : null;
    }

    /** Deletes a YouTube playlist (embedded TV client, TV bearer). */
    public static void deletePlaylist(String playlistId) throws IOException {
        if (playlistId == null || playlistId.isEmpty()) {
            throw new IOException("empty playlist id");
        }
        try {
            InnerTube.get().call(InnerTubeClients.TVHTML5_EMBEDDED,
                    "playlist/delete", deletePlaylistBody(playlistId));
            YLog.i(TAG, "deleted playlist " + playlistId);
        } catch (JSONException e) {
            throw new IOException("delete playlist body", e);
        }
    }

    static JSONObject deletePlaylistBody(String playlistId) throws JSONException {
        JSONObject body = new JSONObject();
        body.put("playlistId", playlistId);
        return body;
    }

    /** Subscribes or unsubscribes a channel: TV HTML5, same as SmartTube. */
    public static void setChannelSubscribed(String channelId, boolean subscribed,
                                            String params) throws IOException {
        if (channelId == null || channelId.isEmpty()) {
            throw new IOException("empty channel id");
        }
        try {
            JSONObject body = new JSONObject();
            JSONArray ids = new JSONArray();
            ids.put(channelId);
            body.put("channelIds", ids);
            body.put("params", params != null ? params : "");
            InnerTube.get().call(InnerTubeClients.TVHTML5,
                    subscribed ? "subscription/subscribe" : "subscription/unsubscribe",
                    body);
            YLog.i(TAG, (subscribed ? "subscribed " : "unsubscribed ") + channelId);
        } catch (JSONException e) {
            throw new IOException("subscribe body", e);
        }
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
