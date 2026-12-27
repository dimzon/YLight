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

    /** One bell option from a subscribed channel's notification toggle. */
    public static final class NotificationOption {
        public final String label;
        public final String state;
        public final String params;
        public boolean selected;

        NotificationOption(String label, String state, String params,
                           boolean selected) {
            this.label = label;
            this.state = state;
            this.params = params;
            this.selected = selected;
        }
    }

    /** Channel subscription state and endpoint params from the TV channel page. */
    public static final class ChannelSubscription {
        public final boolean subscribed;
        public final String channelId;
        public final String subscribeParams;
        public final String unsubscribeParams;
        public final java.util.List<NotificationOption> notifications;

        ChannelSubscription(boolean subscribed, String channelId,
                            String subscribeParams, String unsubscribeParams,
                            java.util.List<NotificationOption> notifications) {
            this.subscribed = subscribed;
            this.channelId = channelId;
            this.subscribeParams = subscribeParams;
            this.unsubscribeParams = unsubscribeParams;
            this.notifications = notifications;
        }
    }

    /** Tokens of a TV home tile's feedback panel. */
    public static final class FeedbackTokens {
        public final String notInterested;
        public final String dontRecommendChannel;

        FeedbackTokens(String notInterested, String dontRecommendChannel) {
            this.notInterested = notInterested;
            this.dontRecommendChannel = dontRecommendChannel;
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
                subscribeParams, unsubscribeParams, parseNotificationOptions(button));
    }

    private static java.util.List<NotificationOption> parseNotificationOptions(
            JSONObject button) {
        java.util.List<NotificationOption> options =
                new java.util.ArrayList<NotificationOption>();
        JSONObject preference = button.optJSONObject("notificationPreferenceButton");
        JSONObject toggle = preference != null
                ? preference.optJSONObject("subscriptionNotificationToggleButtonRenderer")
                : null;
        JSONArray states = toggle != null ? toggle.optJSONArray("states") : null;
        if (states == null) {
            return options;
        }
        long current = toggle.optLong("currentStateId", Long.MIN_VALUE);
        for (int i = 0; i < states.length(); i++) {
            JSONObject entry = states.optJSONObject(i);
            if (entry == null) {
                continue;
            }
            JSONObject inline = entry.optJSONObject("inlineMenuButton");
            JSONObject btn = inline != null
                    ? inline.optJSONObject("buttonRenderer") : null;
            if (btn == null) {
                continue;
            }
            JSONObject endpoint = btn.optJSONObject("serviceEndpoint");
            JSONObject modify = endpoint != null
                    ? endpoint.optJSONObject("modifyChannelNotificationPreferenceEndpoint")
                    : null;
            String params = modify != null ? modify.optString("params", null) : null;
            if (params == null || params.isEmpty()) {
                continue;
            }
            options.add(new NotificationOption(
                    textOf(btn.opt("text")),
                    entry.optString("notificationState", ""),
                    params,
                    entry.optLong("stateId", Long.MIN_VALUE) == current));
        }
        return options;
    }

    /** Changes the subscription notification bell (params from a NotificationOption). */
    public static void setChannelNotification(String params) throws IOException {
        if (params == null || params.isEmpty()) {
            throw new IOException("empty notification params");
        }
        try {
            InnerTube.get().call(InnerTubeClients.TVHTML5,
                    "notification/modify_channel_preference",
                    notificationBody(params));
            YLog.i(TAG, "notification preference updated");
        } catch (JSONException e) {
            throw new IOException("notification body", e);
        }
    }

    static JSONObject notificationBody(String params) throws JSONException {
        JSONObject body = new JSONObject();
        // YouTube sends the params URL-encoded; the endpoint wants them decoded.
        body.put("params", percentDecode(params));
        return body;
    }

    static String percentDecode(String value) {
        if (value == null || value.indexOf('%') < 0) {
            return value != null ? value : "";
        }
        StringBuilder out = new StringBuilder(value.length());
        for (int i = 0; i < value.length(); i++) {
            char c = value.charAt(i);
            if (c == '%' && i + 2 < value.length()) {
                int hi = Character.digit(value.charAt(i + 1), 16);
                int lo = Character.digit(value.charAt(i + 2), 16);
                if (hi >= 0 && lo >= 0) {
                    out.append((char) (hi * 16 + lo));
                    i += 2;
                    continue;
                }
            }
            out.append(c);
        }
        return out.toString();
    }

    /** Loads a TV home tile's feedback panel and parses its action tokens. */
    public static FeedbackTokens fetchFeedbackPanel(String panelId, String params)
            throws IOException {
        if (panelId == null || panelId.isEmpty() || params == null) {
            return null;
        }
        try {
            JSONObject body = new JSONObject();
            body.put("panelId", panelId);
            body.put("params", params);
            JSONObject response = InnerTube.get()
                    .call(InnerTubeClients.TVHTML5, "get_panel", body);
            return parseFeedbackPanel(response);
        } catch (JSONException e) {
            throw new IOException("feedback panel body", e);
        }
    }

    /** Parses Not interested / Don't recommend channel tokens from get_panel. */
    static FeedbackTokens parseFeedbackPanel(JSONObject response) {
        if (response == null) {
            return null;
        }
        JSONObject content = response.optJSONObject("content");
        JSONObject panel = content != null
                ? content.optJSONObject("engagementPanelSectionListRenderer") : null;
        JSONObject panelContent = panel != null
                ? panel.optJSONObject("content") : null;
        JSONObject list = panelContent != null
                ? panelContent.optJSONObject("listViewModel") : null;
        JSONArray items = list != null ? list.optJSONArray("listItems") : null;
        if (items == null) {
            return null;
        }
        String notInterested = null;
        String dontRecommend = null;
        for (int i = 0; i < items.length(); i++) {
            JSONObject item = items.optJSONObject(i);
            JSONObject viewModel = item != null
                    ? item.optJSONObject("listItemViewModel") : null;
            JSONObject context = viewModel != null
                    ? viewModel.optJSONObject("rendererContext") : null;
            JSONObject commandContext = context != null
                    ? context.optJSONObject("commandContext") : null;
            JSONObject onTap = commandContext != null
                    ? commandContext.optJSONObject("onTap") : null;
            JSONObject command = onTap != null
                    ? onTap.optJSONObject("innertubeCommand") : null;
            if (command == null) {
                continue;
            }
            JSONObject feedback = command.optJSONObject("feedbackEndpoint");
            if (feedback != null) {
                String token = feedback.optString("feedbackToken", null);
                if (token != null && !token.isEmpty() && notInterested == null) {
                    notInterested = token;
                }
                continue;
            }
            JSONObject popup = command.optJSONObject("openPopupAction");
            if (popup != null && dontRecommend == null) {
                String token = findFeedbackToken(popup, 0);
                if (token != null) {
                    dontRecommend = token;
                }
            }
        }
        if (notInterested == null && dontRecommend == null) {
            return null;
        }
        return new FeedbackTokens(notInterested, dontRecommend);
    }

    private static String findFeedbackToken(Object node, int depth) {
        if (node == null || depth > 16) {
            return null;
        }
        if (node instanceof JSONObject) {
            JSONObject object = (JSONObject) node;
            JSONObject feedback = object.optJSONObject("feedbackEndpoint");
            if (feedback != null) {
                String token = feedback.optString("feedbackToken", null);
                if (token != null && !token.isEmpty()) {
                    return token;
                }
            }
            java.util.Iterator<String> keys = object.keys();
            while (keys.hasNext()) {
                String token = findFeedbackToken(object.opt(keys.next()), depth + 1);
                if (token != null) {
                    return token;
                }
            }
        } else if (node instanceof JSONArray) {
            JSONArray array = (JSONArray) node;
            for (int i = 0; i < array.length(); i++) {
                String token = findFeedbackToken(array.opt(i), depth + 1);
                if (token != null) {
                    return token;
                }
            }
        }
        return null;
    }

    /** Sends a feedback token (Not interested / Don't recommend channel). */
    public static void sendFeedback(String feedbackToken) throws IOException {
        if (feedbackToken == null || feedbackToken.isEmpty()) {
            throw new IOException("empty feedback token");
        }
        try {
            InnerTube.get().call(InnerTubeClients.TVHTML5, "feedback",
                    feedbackBody(feedbackToken));
            YLog.i(TAG, "feedback sent");
        } catch (JSONException e) {
            throw new IOException("feedback body", e);
        }
    }

    static JSONObject feedbackBody(String feedbackToken) throws JSONException {
        JSONObject body = new JSONObject();
        JSONArray tokens = new JSONArray();
        tokens.put(feedbackToken);
        body.put("feedbackTokens", tokens);
        body.put("isFeedbackTokenUnencrypted", false);
        body.put("shouldMerge", false);
        return body;
    }

    private static String textOf(Object value) {
        if (value instanceof JSONObject) {
            JSONObject object = (JSONObject) value;
            if (object.has("simpleText")) {
                return object.optString("simpleText", "");
            }
            JSONArray runs = object.optJSONArray("runs");
            if (runs != null) {
                StringBuilder out = new StringBuilder();
                for (int i = 0; i < runs.length(); i++) {
                    JSONObject run = runs.optJSONObject(i);
                    if (run != null) {
                        out.append(run.optString("text", ""));
                    }
                }
                return out.toString();
            }
            if (object.has("content")) {
                return object.optString("content", "");
            }
        }
        return value instanceof String ? (String) value : "";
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
