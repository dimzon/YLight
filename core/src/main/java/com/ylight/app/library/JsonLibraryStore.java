package com.ylight.app.library;

import com.ylight.app.core.Storage;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 * Default LibraryRepository: one JSON document in Storage.
 * All mutations persist the whole document; the volume is small and this keeps
 * the implementation trivially JVM-testable.
 */
public final class JsonLibraryStore implements LibraryRepository {

    private static final String STORAGE_KEY = "library_v1";
    private static final int HISTORY_LIMIT = 100;

    private final Storage storage;
    private final List<Item> liked = new ArrayList<Item>();
    private final List<Item> disliked = new ArrayList<Item>();
    private final List<Item> history = new ArrayList<Item>();
    private final List<Item> downloaded = new ArrayList<Item>();
    private final List<Playlist> playlists = new ArrayList<Playlist>();
    private QueueSnapshot queue;

    public JsonLibraryStore(Storage storage) {
        this.storage = storage;
        load();
    }

    @Override
    public synchronized void saveQueue(List<Item> items, int currentIndex,
                                       long positionMs, boolean wasPlaying) {
        queue = new QueueSnapshot(new ArrayList<Item>(items), currentIndex,
                positionMs, wasPlaying, System.currentTimeMillis());
    }

    @Override
    public synchronized QueueSnapshot queue() {
        return queue;
    }

    @Override
    public synchronized void clearQueue() {
        queue = null;
    }

    // ------------------------------------------------------------------ liked

    @Override
    public synchronized List<Item> liked() {
        return new ArrayList<Item>(liked);
    }

    @Override
    public synchronized boolean isLiked(String videoId) {
        return indexOf(liked, videoId) >= 0;
    }

    @Override
    public synchronized boolean toggleLiked(Item item) {
        int index = indexOf(liked, item.videoId);
        boolean nowLiked;
        if (index >= 0) {
            liked.remove(index);
            nowLiked = false;
        } else {
            int dislikeIndex = indexOf(disliked, item.videoId);
            if (dislikeIndex >= 0) {
                disliked.remove(dislikeIndex);
            }
            Item existing = findInAll(item.videoId);
            liked.add(new Item(item.videoId, item.title, item.author, item.durationText,
                    item.thumbnailUrl,
                    existing != null ? existing.filePath : item.filePath,
                    existing != null ? existing.mimeType : item.mimeType,
                    item.addedAtMs));
            nowLiked = true;
        }
        persist();
        return nowLiked;
    }

    // --------------------------------------------------------------- disliked

    @Override
    public synchronized List<Item> disliked() {
        return new ArrayList<Item>(disliked);
    }

    @Override
    public synchronized boolean isDisliked(String videoId) {
        return indexOf(disliked, videoId) >= 0;
    }

    @Override
    public synchronized boolean toggleDisliked(Item item) {
        int index = indexOf(disliked, item.videoId);
        boolean nowDisliked;
        if (index >= 0) {
            disliked.remove(index);
            nowDisliked = false;
        } else {
            int likeIndex = indexOf(liked, item.videoId);
            if (likeIndex >= 0) {
                liked.remove(likeIndex);
            }
            Item existing = findInAll(item.videoId);
            disliked.add(new Item(item.videoId, item.title, item.author, item.durationText,
                    item.thumbnailUrl,
                    existing != null ? existing.filePath : item.filePath,
                    existing != null ? existing.mimeType : item.mimeType,
                    item.addedAtMs));
            nowDisliked = true;
        }
        persist();
        return nowDisliked;
    }

    // ---------------------------------------------------------------- history

    @Override
    public synchronized List<Item> history() {
        return new ArrayList<Item>(history);
    }

    @Override
    public synchronized void addHistory(Item item) {
        int previous = indexOf(history, item.videoId);
        if (previous >= 0) {
            history.remove(previous);
        }
        Item existing = findInAll(item.videoId);
        history.add(0, new Item(item.videoId, item.title, item.author, item.durationText,
                item.thumbnailUrl,
                existing != null ? existing.filePath : item.filePath,
                existing != null ? existing.mimeType : item.mimeType,
                item.addedAtMs));
        while (history.size() > HISTORY_LIMIT) {
            history.remove(history.size() - 1);
        }
        persist();
    }

    @Override
    public synchronized void clearHistory() {
        if (!history.isEmpty()) {
            history.clear();
            persist();
        }
    }

    // -------------------------------------------------------------- downloads

    @Override
    public synchronized List<Item> downloaded() {
        return new ArrayList<Item>(downloaded);
    }

    @Override
    public synchronized void markDownloaded(Item item) {
        updateFile(item);
        int index = indexOf(downloaded, item.videoId);
        if (index >= 0) {
            downloaded.remove(index);
        }
        downloaded.add(0, item);
        persist();
    }

    @Override
    public synchronized void removeDownloaded(String videoId) {
        int index = indexOf(downloaded, videoId);
        if (index >= 0) {
            downloaded.remove(index);
        }
        clearFile(liked, videoId);
        clearFile(disliked, videoId);
        clearFile(history, videoId);
        for (Playlist playlist : playlists) {
            clearFile(playlist.items, videoId);
        }
        persist();
    }

    private static void clearFile(List<Item> list, String videoId) {
        int index = indexOf(list, videoId);
        if (index >= 0) {
            list.set(index, list.get(index).withFile(null, null));
        }
    }

    @Override
    public synchronized Item findById(String videoId) {
        Item found = findInAll(videoId);
        return found;
    }

    // --------------------------------------------------------------- playlists

    @Override
    public synchronized List<Playlist> playlists() {
        List<Playlist> copy = new ArrayList<Playlist>();
        for (Playlist playlist : playlists) {
            copy.add(new Playlist(playlist.id, playlist.name,
                    new ArrayList<Item>(playlist.items)));
        }
        return copy;
    }

    @Override
    public synchronized Playlist createPlaylist(String name) {
        Playlist playlist = new Playlist(UUID.randomUUID().toString(), name,
                new ArrayList<Item>());
        playlists.add(playlist);
        persist();
        return playlist;
    }

    @Override
    public synchronized void deletePlaylist(String playlistId) {
        for (int i = 0; i < playlists.size(); i++) {
            if (playlists.get(i).id.equals(playlistId)) {
                playlists.remove(i);
                persist();
                return;
            }
        }
    }

    @Override
    public synchronized boolean addToPlaylist(String playlistId, Item item) {
        Playlist playlist = findPlaylist(playlistId);
        if (playlist == null || indexOf(playlist.items, item.videoId) >= 0) {
            return false;
        }
        playlist.items.add(item);
        persist();
        return true;
    }

    @Override
    public synchronized void renamePlaylist(String playlistId, String name) {
        for (int i = 0; i < playlists.size(); i++) {
            Playlist playlist = playlists.get(i);
            if (playlist.id.equals(playlistId)) {
                playlists.set(i, new Playlist(playlist.id, name,
                        new ArrayList<Item>(playlist.items)));
                persist();
                return;
            }
        }
    }

    @Override
    public synchronized void movePlaylistItem(String playlistId, String videoId, int delta) {
        Playlist playlist = findPlaylist(playlistId);
        if (playlist == null) {
            return;
        }
        int from = indexOf(playlist.items, videoId);
        int to = from + delta;
        if (from < 0 || to < 0 || to >= playlist.items.size()) {
            return;
        }
        Item item = playlist.items.remove(from);
        playlist.items.add(to, item);
        persist();
    }

    @Override
    public synchronized void removeFromPlaylist(String playlistId, String videoId) {
        Playlist playlist = findPlaylist(playlistId);
        if (playlist == null) {
            return;
        }
        int index = indexOf(playlist.items, videoId);
        if (index >= 0) {
            playlist.items.remove(index);
            persist();
        }
    }

    // ---------------------------------------------------------------- helpers

    private Playlist findPlaylist(String playlistId) {
        for (Playlist playlist : playlists) {
            if (playlist.id.equals(playlistId)) {
                return playlist;
            }
        }
        return null;
    }

    private Item findInAll(String videoId) {
        Item item = find(liked, videoId);
        if (item == null) {
            item = find(disliked, videoId);
        }
        if (item == null) {
            item = find(history, videoId);
        }
        if (item == null) {
            item = find(downloaded, videoId);
        }
        if (item == null) {
            for (Playlist playlist : playlists) {
                item = find(playlist.items, videoId);
                if (item != null) {
                    break;
                }
            }
        }
        return item;
    }

    private void updateFile(Item item) {
        replaceFile(liked, item);
        replaceFile(disliked, item);
        replaceFile(history, item);
        for (Playlist playlist : playlists) {
            replaceFile(playlist.items, item);
        }
    }

    private static void replaceFile(List<Item> list, Item item) {
        int index = indexOf(list, item.videoId);
        if (index >= 0) {
            Item old = list.get(index);
            list.set(index, old.withFile(item.filePath, item.mimeType));
        }
    }

    private static Item find(List<Item> list, String videoId) {
        int index = indexOf(list, videoId);
        return index >= 0 ? list.get(index) : null;
    }

    private static int indexOf(List<Item> list, String videoId) {
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).videoId.equals(videoId)) {
                return i;
            }
        }
        return -1;
    }

    // ------------------------------------------------------------ persistence

    private void load() {
        String raw = storage.get(STORAGE_KEY);
        if (raw == null || raw.isEmpty()) {
            return;
        }
        try {
            JSONObject root = new JSONObject(raw);
            readItems(root.optJSONArray("liked"), liked);
            readItems(root.optJSONArray("disliked"), disliked);
            readItems(root.optJSONArray("history"), history);
            readItems(root.optJSONArray("downloaded"), downloaded);
            JSONArray playlistArray = root.optJSONArray("playlists");
            if (playlistArray != null) {
                for (int i = 0; i < playlistArray.length(); i++) {
                    JSONObject object = playlistArray.optJSONObject(i);
                    if (object == null) {
                        continue;
                    }
                    List<Item> items = new ArrayList<Item>();
                    readItems(object.optJSONArray("items"), items);
                    playlists.add(new Playlist(
                            object.optString("id", UUID.randomUUID().toString()),
                            object.optString("name", "Playlist"), items));
                }
            }
        } catch (JSONException e) {
            // Corrupted index: start clean rather than crash.
        }
    }

    private static void readItems(JSONArray array, List<Item> target) {
        if (array == null) {
            return;
        }
        for (int i = 0; i < array.length(); i++) {
            JSONObject object = array.optJSONObject(i);
            if (object == null) {
                continue;
            }
            target.add(new Item(
                    object.optString("videoId", ""),
                    object.optString("title", null),
                    object.optString("author", null),
                    object.optString("durationText", null),
                    object.optString("thumbnailUrl", null),
                    object.has("filePath") ? object.optString("filePath", null) : null,
                    object.has("mimeType") ? object.optString("mimeType", null) : null,
                    object.optLong("addedAtMs", 0)));
        }
    }

    private void persist() {
        try {
            JSONObject root = new JSONObject();
            root.put("liked", writeItems(liked));
            root.put("disliked", writeItems(disliked));
            root.put("history", writeItems(history));
            root.put("downloaded", writeItems(downloaded));
            JSONArray playlistArray = new JSONArray();
            for (Playlist playlist : playlists) {
                JSONObject object = new JSONObject();
                object.put("id", playlist.id);
                object.put("name", playlist.name);
                object.put("items", writeItems(playlist.items));
                playlistArray.put(object);
            }
            root.put("playlists", playlistArray);
            storage.put(STORAGE_KEY, root.toString());
        } catch (JSONException e) {
            // Serialization of strings cannot fail; keep the in-memory state.
        }
    }

    private static JSONArray writeItems(List<Item> items) throws JSONException {
        JSONArray array = new JSONArray();
        for (Item item : items) {
            JSONObject object = new JSONObject();
            object.put("videoId", item.videoId);
            putIfPresent(object, "title", item.title);
            putIfPresent(object, "author", item.author);
            putIfPresent(object, "durationText", item.durationText);
            putIfPresent(object, "thumbnailUrl", item.thumbnailUrl);
            putIfPresent(object, "filePath", item.filePath);
            putIfPresent(object, "mimeType", item.mimeType);
            object.put("addedAtMs", item.addedAtMs);
            array.put(object);
        }
        return array;
    }

    private static void putIfPresent(JSONObject object, String key, String value)
            throws JSONException {
        if (value != null) {
            object.put(key, value);
        }
    }
}
