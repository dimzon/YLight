package com.ylight.app.innertube;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * A live stream's chat (read-only), the way YouTube's TV app and SmartTube read
 * it: the web watch page's conversationBar carries the first continuation, then
 * live_chat/get_live_chat returns messages, removed ids and the next token with
 * its wait time. Public data, so requests carry no account token.
 */
public final class LiveChat {

    public enum Kind { TEXT, PAID, MEMBERSHIP }

    public enum Role { VIEWER, MEMBER, MODERATOR, OWNER }

    public static final class ChatMessage {
        public final String id;
        public final String author;
        public final String text;
        public final Kind kind;
        public final String amount;
        public final String header;
        public final Role role;
        public final int color;
        public final long sentSecs;

        ChatMessage(String id, String author, String text, Kind kind, String amount,
                    String header, Role role, int color, long sentSecs) {
            this.id = id;
            this.author = author;
            this.text = text;
            this.kind = kind;
            this.amount = amount;
            this.header = header;
            this.role = role;
            this.color = color;
            this.sentSecs = sentSecs;
        }
    }

    public static final class Page {
        public final List<ChatMessage> messages = new ArrayList<ChatMessage>();
        public final List<String> removed = new ArrayList<String>();
        public String continuation;
        public long timeoutMs;
    }

    private LiveChat() {
    }

    /**
     * First chat continuation of a live video, from the web watch page
     * (conversationBar.liveChatRenderer). Null when the video has no active
     * chat (not live, chat off, or an ended stream's replay).
     */
    public static String firstContinuation(String videoId) throws IOException {
        if (videoId == null || videoId.isEmpty()) {
            return null;
        }
        try {
            JSONObject body = new JSONObject();
            body.put("videoId", videoId);
            JSONObject watch = InnerTube.get()
                    .call(InnerTubeClients.WEB, "next", body);
            return firstContinuationFromWatch(watch);
        } catch (JSONException e) {
            throw new IOException("live chat watch parse", e);
        }
    }

    static String firstContinuationFromWatch(JSONObject watch) {
        JSONObject contents = watch.optJSONObject("contents");
        JSONObject two = contents != null
                ? contents.optJSONObject("twoColumnWatchNextResults") : null;
        JSONObject bar = two != null ? two.optJSONObject("conversationBar") : null;
        JSONObject renderer = bar != null ? bar.optJSONObject("liveChatRenderer") : null;
        if (renderer == null || renderer.optBoolean("isReplay", false)) {
            return null;
        }
        return continuationOf(renderer.optJSONArray("continuations")).token;
    }

    /** One get_live_chat page from a continuation token. */
    public static Page fetch(String continuation) throws IOException {
        if (continuation == null || continuation.isEmpty()) {
            return new Page();
        }
        try {
            JSONObject body = new JSONObject();
            body.put("continuation", continuation);
            JSONObject response = InnerTube.get()
                    .call(InnerTubeClients.WEB, "live_chat/get_live_chat", body);
            return parseResponse(response);
        } catch (JSONException e) {
            throw new IOException("live chat parse", e);
        }
    }

    static Page parseResponse(JSONObject response) {
        Page page = new Page();
        JSONObject contents = response.optJSONObject("continuationContents");
        JSONObject chat = contents != null
                ? contents.optJSONObject("liveChatContinuation") : null;
        if (chat == null) {
            return page;
        }
        JSONArray actions = chat.optJSONArray("actions");
        if (actions != null) {
            for (int i = 0; i < actions.length(); i++) {
                JSONObject action = actions.optJSONObject(i);
                if (action != null) {
                    parseAction(action, page);
                }
            }
        }
        Next next = continuationOf(chat.optJSONArray("continuations"));
        if (next.token != null) {
            page.continuation = next.token;
            page.timeoutMs = next.timeoutMs;
        }
        return page;
    }

    private static void parseAction(JSONObject action, Page page) {
        JSONObject add = action.optJSONObject("addChatItemAction");
        if (add != null) {
            JSONObject item = add.optJSONObject("item");
            ChatMessage message = item != null ? messageOf(item) : null;
            if (message != null) {
                page.messages.add(message);
            }
        }
        JSONObject remove = action.optJSONObject("removeChatItemAction");
        if (remove != null) {
            String id = remove.optString("targetItemId", null);
            if (id != null && !id.isEmpty()) {
                page.removed.add(id);
            }
        }
        JSONObject replay = action.optJSONObject("replayChatItemAction");
        if (replay != null) {
            JSONArray inner = replay.optJSONArray("actions");
            if (inner != null) {
                for (int i = 0; i < inner.length(); i++) {
                    JSONObject nested = inner.optJSONObject(i);
                    if (nested != null) {
                        parseAction(nested, page);
                    }
                }
            }
        }
    }

    private static final class Next {
        String token;
        long timeoutMs;
    }

    private static Next continuationOf(JSONArray continuations) {
        Next next = new Next();
        if (continuations == null) {
            return next;
        }
        String[] kinds = {"invalidationContinuationData", "timedContinuationData",
                "reloadContinuationData", "liveChatReplayContinuationData"};
        for (int i = 0; i < continuations.length(); i++) {
            JSONObject entry = continuations.optJSONObject(i);
            if (entry == null) {
                continue;
            }
            for (String kind : kinds) {
                JSONObject data = entry.optJSONObject(kind);
                if (data == null) {
                    continue;
                }
                String token = data.optString("continuation", null);
                if (token == null || token.isEmpty()) {
                    continue;
                }
                next.token = token;
                next.timeoutMs = data.optLong("timeoutMs", 0L);
                return next;
            }
        }
        return next;
    }

    private static ChatMessage messageOf(JSONObject item) {
        JSONObject renderer = item.optJSONObject("liveChatTextMessageRenderer");
        if (renderer != null) {
            return base(renderer, Kind.TEXT, "", "");
        }
        renderer = item.optJSONObject("liveChatPaidMessageRenderer");
        if (renderer != null) {
            int color = colorOf(renderer, "headerBackgroundColor", "bodyBackgroundColor");
            return base(renderer, Kind.PAID, textOf(renderer.opt("purchaseAmountText")),
                    "", color);
        }
        renderer = item.optJSONObject("liveChatPaidStickerRenderer");
        if (renderer != null) {
            int color = colorOf(renderer, "backgroundColor", "moneyChipBackgroundColor");
            return base(renderer, Kind.PAID, textOf(renderer.opt("purchaseAmountText")),
                    "", color);
        }
        renderer = item.optJSONObject("liveChatMembershipItemRenderer");
        if (renderer != null) {
            String header = textOf(renderer.opt("headerPrimaryText"));
            if (header.isEmpty()) {
                header = textOf(renderer.opt("headerSubtext"));
            }
            ChatMessage m = base(renderer, Kind.MEMBERSHIP, "", header);
            if (m.text.isEmpty()) {
                String sub = textOf(renderer.opt("headerSubtext"));
                if (!sub.equals(header) && !sub.isEmpty()) {
                    return new ChatMessage(m.id, m.author, sub, m.kind, m.amount,
                            m.header, m.role, m.color, m.sentSecs);
                }
            }
            return m;
        }
        renderer = item.optJSONObject(
                "liveChatSponsorshipsGiftPurchaseAnnouncementRenderer");
        if (renderer != null) {
            JSONObject headerObj = renderer.optJSONObject("header");
            JSONObject gift = headerObj != null
                    ? headerObj.optJSONObject("liveChatSponsorshipsHeaderRenderer") : null;
            JSONObject source = gift != null ? gift : renderer;
            String header = richOf(source.opt("primaryText"));
            ChatMessage m = base(source, Kind.MEMBERSHIP, "", header);
            String id = renderer.optString("id", m.id);
            return new ChatMessage(id, m.author, m.text, m.kind, m.amount,
                    m.header, m.role, m.color, m.sentSecs);
        }
        return null;
    }

    private static ChatMessage base(JSONObject renderer, Kind kind, String amount,
                                    String header) {
        return base(renderer, kind, amount, header, 0);
    }

    private static ChatMessage base(JSONObject renderer, Kind kind, String amount,
                                    String header, int color) {
        return new ChatMessage(
                renderer.optString("id", ""),
                textOf(renderer.opt("authorName")),
                richOf(renderer.opt("message")),
                kind, amount, header,
                roleOf(renderer.optJSONArray("authorBadges")),
                color,
                sentSecsOf(renderer.opt("timestampUsec")));
    }

    private static int colorOf(JSONObject renderer, String... keys) {
        for (String key : keys) {
            Object value = renderer.opt(key);
            if (value instanceof Number) {
                return ((Number) value).intValue();
            }
            if (value instanceof String) {
                try {
                    return (int) Long.parseLong((String) value);
                } catch (NumberFormatException ignored) {
                    // try next key
                }
            }
        }
        return 0;
    }

    private static long sentSecsOf(Object value) {
        long usec;
        if (value instanceof Number) {
            usec = ((Number) value).longValue();
        } else if (value instanceof String) {
            try {
                usec = Long.parseLong((String) value);
            } catch (NumberFormatException e) {
                return 0L;
            }
        } else {
            return 0L;
        }
        return usec > 0L ? usec / 1_000_000L : 0L;
    }

    /** Runs as text: emoji become their first shortcut (or emoji id/char). */
    private static String richOf(Object value) {
        if (!(value instanceof JSONObject)) {
            return "";
        }
        JSONObject object = (JSONObject) value;
        JSONArray runs = object.optJSONArray("runs");
        if (runs == null) {
            return textOf(object);
        }
        StringBuilder out = new StringBuilder();
        for (int i = 0; i < runs.length(); i++) {
            JSONObject run = runs.optJSONObject(i);
            if (run == null) {
                continue;
            }
            if (run.has("text")) {
                out.append(run.optString("text", ""));
                continue;
            }
            JSONObject emoji = run.optJSONObject("emoji");
            if (emoji == null) {
                continue;
            }
            JSONArray shortcuts = emoji.optJSONArray("shortcuts");
            String name = null;
            if (shortcuts != null && shortcuts.length() > 0) {
                name = shortcuts.optString(0, null);
            }
            if (name == null || name.isEmpty()) {
                name = emoji.optString("emojiId", "");
            }
            out.append(name);
        }
        return out.toString();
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
        if (value instanceof String) {
            return (String) value;
        }
        return "";
    }

    private static Role roleOf(JSONArray badges) {
        Role best = Role.VIEWER;
        if (badges == null) {
            return best;
        }
        for (int i = 0; i < badges.length(); i++) {
            JSONObject wrapper = badges.optJSONObject(i);
            JSONObject badge = wrapper != null
                    ? wrapper.optJSONObject("liveChatAuthorBadgeRenderer") : null;
            if (badge == null) {
                continue;
            }
            JSONObject icon = badge.optJSONObject("icon");
            String iconType = icon != null ? icon.optString("iconType", null) : null;
            Role role;
            if ("OWNER".equals(iconType)) {
                role = Role.OWNER;
            } else if ("MODERATOR".equals(iconType)) {
                role = Role.MODERATOR;
            } else if (iconType != null) {
                role = Role.VIEWER;
            } else if (badge.optJSONObject("customThumbnail") != null) {
                role = Role.MEMBER;
            } else {
                role = Role.VIEWER;
            }
            best = rank(role) > rank(best) ? role : best;
        }
        return best;
    }

    private static int rank(Role role) {
        switch (role) {
            case MEMBER: return 1;
            case MODERATOR: return 2;
            case OWNER: return 3;
            default: return 0;
        }
    }
}
