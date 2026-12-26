package com.ylight.app.innertube;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * A song's YouTube comments (read-only): the Comments tab of the watch-next
 * page holds a continuation token for the first page, and every list
 * ("Show more", a thread's replies, Newest) has its own. Comments come as
 * entities (frameworkUpdates) that each thread points to by key.
 *
 * <p>Java port of Kinada {@code comments.rs} (read-only part).
 */
public final class Comments {

    /** One comment: author, time, text and counts. */
    public static final class Comment {
        public final String id;
        public final String author;
        public final String avatar;
        public final String published;
        public final String text;
        public final String likes;
        public final String replies;
        public final boolean creator;
        public final boolean hearted;
        /** Top-level only: the token for its replies, or null. */
        public final String repliesToken;

        Comment(String id, String author, String avatar, String published, String text,
                String likes, String replies, boolean creator, boolean hearted,
                String repliesToken) {
            this.id = id;
            this.author = author;
            this.avatar = avatar;
            this.published = published;
            this.text = text;
            this.likes = likes;
            this.replies = replies;
            this.creator = creator;
            this.hearted = hearted;
            this.repliesToken = repliesToken;
        }
    }

    /** "Show more": the next page of this list. */
    public static final class More {
        public final String token;
        /** YouTube's label for the button, or null (UI picks the default). */
        public final String label;
        public final int depth;

        More(String token, String label, int depth) {
            this.token = token;
            this.label = label;
            this.depth = depth;
        }
    }

    /** One row of a comments list: a comment or a "Show more" button. */
    public static final class Node {
        public final Comment comment;
        public final More more;
        public final int depth;

        private Node(Comment comment, More more, int depth) {
            this.comment = comment;
            this.more = more;
            this.depth = depth;
        }

        static Node comment(Comment comment, int depth) {
            return new Node(comment, null, depth);
        }

        static Node more(More more) {
            return new Node(null, more, more.depth);
        }

        public boolean isComment() {
            return comment != null;
        }
    }

    /** A first page: the count, the Top/Newest tokens and the rows. */
    public static final class Page {
        public String count;
        public String topToken;
        public String newestToken;
        public final List<Node> nodes = new ArrayList<Node>();
        /** True when the song has comments turned off or no Comments tab. */
        public boolean commentsOff;
    }

    private Comments() {
    }

    /**
     * First page of a song's comments: watch-next finds the Comments tab and
     * its continuation token, then next loads the page. A song with comments
     * off (no tab token) returns a page with {@code commentsOff}.
     */
    public static Page fetch(String videoId) throws IOException {
        if (videoId == null || videoId.isEmpty()) {
            Page off = new Page();
            off.commentsOff = true;
            return off;
        }
        try {
            JSONObject watchBody = new JSONObject();
            watchBody.put("videoId", videoId);
            JSONObject watch = InnerTube.get()
                    .call(InnerTubeClients.MUSIC, "next", watchBody);
            String token = commentsTabToken(watch);
            if (token == null) {
                Page off = new Page();
                off.commentsOff = true;
                return off;
            }
            JSONObject body = new JSONObject();
            body.put("continuation", token);
            JSONObject response = InnerTube.get()
                    .call(InnerTubeClients.MUSIC, "next", body);
            return parsePage(response);
        } catch (JSONException e) {
            throw new IOException("Comments parse failed", e);
        }
    }

    /** Another sort's first page (Top/Newest): the token comes from the header. */
    public static Page fetchPage(String token) throws IOException {
        try {
            JSONObject body = new JSONObject();
            body.put("continuation", token);
            JSONObject response = InnerTube.get()
                    .call(InnerTubeClients.MUSIC, "next", body);
            return parsePage(response);
        } catch (JSONException e) {
            throw new IOException("Comments parse failed", e);
        }
    }

    /**
     * A continuation page ("Show more", a thread's replies): the rows at
     * {@code depth} (0 for top-level, 1 for replies).
     */
    public static List<Node> fetchMore(String token, int depth) throws IOException {
        try {
            JSONObject body = new JSONObject();
            body.put("continuation", token);
            JSONObject response = InnerTube.get()
                    .call(InnerTubeClients.MUSIC, "next", body);
            return parseMore(response, depth);
        } catch (JSONException e) {
            throw new IOException("Comments parse failed", e);
        }
    }

    /** The continuation token of the Comments tab in a watch-next response. */
    static String commentsTabToken(JSONObject watch) {
        JSONObject contents = watch.optJSONObject("contents");
        JSONObject single = contents != null
                ? contents.optJSONObject("singleColumnMusicWatchNextResultsRenderer") : null;
        JSONObject tabbed = single != null
                ? single.optJSONObject("tabbedRenderer") : null;
        JSONObject watchNext = tabbed != null
                ? tabbed.optJSONObject("watchNextTabbedResultsRenderer") : null;
        JSONArray tabs = watchNext != null ? watchNext.optJSONArray("tabs") : null;
        if (tabs == null) {
            return null;
        }
        // By its title in English; in another language by its content: Up next
        // holds the queue, Lyrics and Related are pages of their own, Comments
        // a list loaded later (sectionListRenderer).
        JSONObject fallbackContent = null;
        for (int i = 0; i < tabs.length(); i++) {
            JSONObject tab = tabs.optJSONObject(i);
            JSONObject renderer = tab != null ? tab.optJSONObject("tabRenderer") : null;
            JSONObject content = renderer != null
                    ? renderer.optJSONObject("content") : null;
            if (content == null) {
                continue;
            }
            if ("Comments".equals(renderer.optString("title"))) {
                String token = firstString(content, "continuation");
                if (token != null) {
                    return token;
                }
            }
            if (fallbackContent == null
                    && content.optJSONObject("sectionListRenderer") != null) {
                fallbackContent = content;
            }
        }
        return fallbackContent != null
                ? firstString(fallbackContent, "continuation") : null;
    }

    /** Parse a first page (the song's, or another sort's). */
    static Page parsePage(JSONObject response) {
        Page page = new Page();
        List<JSONObject> items = new ArrayList<JSONObject>();
        collectItems(response, items);
        for (JSONObject item : items) {
            JSONObject header = item.optJSONObject("commentsHeaderRenderer");
            if (header != null) {
                fillHeader(header, page);
            }
        }
        Map<String, JSONObject> payloads = payloads(response);
        nodes(items, payloads, 0, page.nodes);
        return page;
    }

    /** Parse a "Show more"/replies continuation page into rows at depth. */
    static List<Node> parseMore(JSONObject response, int depth) {
        List<JSONObject> items = new ArrayList<JSONObject>();
        collectItems(response, items);
        Map<String, JSONObject> payloads = payloads(response);
        List<Node> out = new ArrayList<Node>();
        nodes(items, payloads, depth, out);
        return out;
    }

    private static void fillHeader(JSONObject header, Page page) {
        JSONObject countText = header.optJSONObject("countText");
        JSONArray runs = countText != null ? countText.optJSONArray("runs") : null;
        if (runs != null) {
            StringBuilder text = new StringBuilder();
            for (int i = 0; i < runs.length(); i++) {
                JSONObject run = runs.optJSONObject(i);
                if (run != null) {
                    text.append(run.optString("text", ""));
                }
            }
            page.count = text.toString();
        }
        JSONObject sortMenu = header.optJSONObject("sortMenu");
        JSONObject menu = sortMenu != null
                ? sortMenu.optJSONObject("sortFilterSubMenuRenderer") : null;
        JSONArray subs = menu != null ? menu.optJSONArray("subMenuItems") : null;
        if (subs == null) {
            return;
        }
        for (int i = 0; i < subs.length() && i < 2; i++) {
            JSONObject sub = subs.optJSONObject(i);
            if (sub == null) {
                continue;
            }
            String token = firstString(sub.opt("continuation"), "continuation");
            if (token == null) {
                token = firstString(sub.opt("serviceEndpoint"), "token");
            }
            if (i == 0) {
                page.topToken = token;
            } else {
                page.newestToken = token;
            }
        }
    }

    private static void collectItems(JSONObject response, List<JSONObject> out) {
        JSONArray endpoints = response.optJSONArray("onResponseReceivedEndpoints");
        if (endpoints == null) {
            return;
        }
        for (int i = 0; i < endpoints.length(); i++) {
            JSONObject endpoint = endpoints.optJSONObject(i);
            if (endpoint == null) {
                continue;
            }
            for (String key : new String[]{
                    "reloadContinuationItemsCommand", "appendContinuationItemsAction"}) {
                JSONObject action = endpoint.optJSONObject(key);
                JSONArray items = action != null
                        ? action.optJSONArray("continuationItems") : null;
                if (items == null) {
                    continue;
                }
                for (int j = 0; j < items.length(); j++) {
                    JSONObject item = items.optJSONObject(j);
                    if (item != null) {
                        out.add(item);
                    }
                }
            }
        }
    }

    /** Entity payloads by their entityKey (commentEntityPayload and friends). */
    private static Map<String, JSONObject> payloads(JSONObject response) {
        Map<String, JSONObject> map = new HashMap<String, JSONObject>();
        JSONObject framework = response.optJSONObject("frameworkUpdates");
        JSONObject batch = framework != null
                ? framework.optJSONObject("entityBatchUpdate") : null;
        JSONArray mutations = batch != null ? batch.optJSONArray("mutations") : null;
        if (mutations == null) {
            return map;
        }
        for (int i = 0; i < mutations.length(); i++) {
            JSONObject mutation = mutations.optJSONObject(i);
            if (mutation == null) {
                continue;
            }
            String key = mutation.optString("entityKey", null);
            JSONObject payload = mutation.optJSONObject("payload");
            if (key != null && payload != null) {
                map.put(key, payload);
            }
        }
        return map;
    }

    private static JSONObject payload(Map<String, JSONObject> payloads, String key) {
        return key != null ? payloads.get(key) : null;
    }

    private static Comment comment(JSONObject vm, Map<String, JSONObject> payloads,
                                   String repliesToken) {
        if (vm == null) {
            return null;
        }
        if (vm.isNull("commentKey") || !vm.has("commentKey")) {
            JSONObject nested = vm.optJSONObject("commentViewModel");
            return nested != null ? comment(nested, payloads, repliesToken) : null;
        }
        String key = vm.optString("commentKey", null);
        JSONObject payload = payloads.get(key);
        JSONObject entity = payload != null
                ? payload.optJSONObject("commentEntityPayload") : null;
        if (entity == null) {
            return null;
        }
        JSONObject author = entity.optJSONObject("author");
        JSONObject properties = entity.optJSONObject("properties");
        JSONObject content = properties != null
                ? properties.optJSONObject("content") : null;
        JSONObject toolbar = entity.optJSONObject("toolbar");
        JSONObject statePayload = payload(payloads, vm.optString("toolbarStateKey", null));
        JSONObject state = statePayload != null
                ? statePayload.optJSONObject("engagementToolbarStateEntityPayload") : null;
        return new Comment(
                vm.optString("commentId", ""),
                author != null ? author.optString("displayName", "") : "",
                author != null ? author.optString("avatarThumbnailUrl", "") : "",
                properties != null ? properties.optString("publishedTime", "") : "",
                content != null ? content.optString("content", "") : "",
                toolbar != null ? toolbar.optString("likeCountNotliked", "") : "",
                toolbar != null ? toolbar.optString("replyCount", "") : "",
                author != null && author.optBoolean("isCreator", false),
                state != null && "TOOLBAR_HEART_STATE_HEARTED".equals(
                        state.optString("heartState", "")),
                repliesToken);
    }

    /**
     * {@code items} as rows at {@code depth}. A top-level thread keeps its
     * replies behind a token; a reply's own replies (YouTube nests one level
     * deeper) come inline.
     */
    private static void nodes(List<JSONObject> items, Map<String, JSONObject> payloads,
                              int depth, List<Node> out) {
        for (JSONObject item : items) {
            JSONObject thread = item.optJSONObject("commentThreadRenderer");
            if (thread != null) {
                JSONArray subs = subThreads(thread);
                String token = depth == 0 ? repliesTokenOf(subs) : null;
                JSONObject wrapper = thread.optJSONObject("commentViewModel");
                JSONObject vm = wrapper != null
                        ? wrapper.optJSONObject("commentViewModel") : null;
                Comment comment = comment(vm, payloads, token);
                if (comment != null) {
                    out.add(Node.comment(comment, depth));
                }
                if (depth > 0) {
                    nodes(subArrayToList(subs), payloads, depth + 1, out);
                }
            } else if (!item.isNull("commentViewModel")) {
                Comment comment = comment(item.optJSONObject("commentViewModel"),
                        payloads, null);
                if (comment != null) {
                    out.add(Node.comment(comment, depth));
                }
            } else {
                JSONObject more = item.optJSONObject("continuationItemRenderer");
                if (more == null) {
                    continue;
                }
                String token = tokenOf(more);
                if (token != null) {
                    out.add(Node.more(new More(token, moreLabel(more), depth)));
                }
            }
        }
    }

    private static JSONArray subThreads(JSONObject thread) {
        JSONObject replies = thread.optJSONObject("replies");
        JSONObject renderer = replies != null
                ? replies.optJSONObject("commentRepliesRenderer") : null;
        return renderer != null ? renderer.optJSONArray("subThreads") : null;
    }

    private static String repliesTokenOf(JSONArray subs) {
        if (subs == null) {
            return null;
        }
        for (int i = 0; i < subs.length(); i++) {
            JSONObject sub = subs.optJSONObject(i);
            if (sub == null) {
                continue;
            }
            JSONObject more = sub.optJSONObject("continuationItemRenderer");
            if (more != null) {
                String token = tokenOf(more);
                if (token != null) {
                    return token;
                }
            }
        }
        return null;
    }

    private static List<JSONObject> subArrayToList(JSONArray array) {
        List<JSONObject> list = new ArrayList<JSONObject>();
        if (array != null) {
            for (int i = 0; i < array.length(); i++) {
                JSONObject item = array.optJSONObject(i);
                if (item != null) {
                    list.add(item);
                }
            }
        }
        return list;
    }

    private static String tokenOf(JSONObject cir) {
        JSONObject endpoint = cir.optJSONObject("continuationEndpoint");
        JSONObject command = endpoint != null
                ? endpoint.optJSONObject("continuationCommand") : null;
        if (command != null && command.has("token")) {
            return command.optString("token", null);
        }
        JSONObject button = cir.optJSONObject("button");
        JSONObject buttonRenderer = button != null
                ? button.optJSONObject("buttonRenderer") : null;
        JSONObject buttonCommand = buttonRenderer != null
                ? buttonRenderer.optJSONObject("command") : null;
        JSONObject buttonContinuation = buttonCommand != null
                ? buttonCommand.optJSONObject("continuationCommand") : null;
        return buttonContinuation != null
                ? buttonContinuation.optString("token", null) : null;
    }

    private static String moreLabel(JSONObject cir) {
        JSONObject button = cir.optJSONObject("button");
        JSONObject renderer = button != null
                ? button.optJSONObject("buttonRenderer") : null;
        JSONObject text = renderer != null ? renderer.optJSONObject("text") : null;
        JSONArray runs = text != null ? text.optJSONArray("runs") : null;
        if (runs == null || runs.length() == 0) {
            return null;
        }
        JSONObject first = runs.optJSONObject(0);
        return first != null ? first.optString("text", null) : null;
    }

    /** The first string keyed {@code key} anywhere under {@code node}. */
    private static String firstString(Object node, String key) {
        if (node instanceof JSONObject) {
            JSONObject object = (JSONObject) node;
            if (object.has(key) && object.opt(key) instanceof String) {
                return object.optString(key, null);
            }
            java.util.Iterator<String> keys = object.keys();
            while (keys.hasNext()) {
                String found = firstString(object.opt(keys.next()), key);
                if (found != null) {
                    return found;
                }
            }
        } else if (node instanceof JSONArray) {
            JSONArray array = (JSONArray) node;
            for (int i = 0; i < array.length(); i++) {
                String found = firstString(array.opt(i), key);
                if (found != null) {
                    return found;
                }
            }
        }
        return null;
    }
}
