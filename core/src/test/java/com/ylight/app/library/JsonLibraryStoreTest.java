package com.ylight.app.library;

import com.ylight.app.core.Storage;

import org.json.JSONArray;
import org.json.JSONObject;
import org.junit.Test;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

/** JVM tests for the swappable library index (JsonLibraryStore + Storage stub). */
public class JsonLibraryStoreTest {

    private static final class MapStorage implements Storage {
        final Map<String, String> map = new HashMap<String, String>();

        @Override
        public String get(String key) {
            return map.get(key);
        }

        @Override
        public void put(String key, String value) {
            map.put(key, value);
        }

        @Override
        public void remove(String key) {
            map.remove(key);
        }
    }

    private static LibraryRepository.Item item(String id, String title) {
        return new LibraryRepository.Item(id, title, "Author", "3:45",
                "https://example/thumb.jpg", System.currentTimeMillis());
    }

    @Test
    public void likeToggleAndPersistence() {
        MapStorage storage = new MapStorage();
        JsonLibraryStore store = new JsonLibraryStore(storage);

        assertFalse(store.isLiked("v1"));
        assertTrue(store.toggleLiked(item("v1", "Song One")));
        assertTrue(store.isLiked("v1"));
        assertEquals(1, store.liked().size());

        // Persisted copy re-reads the same state.
        JsonLibraryStore reloaded = new JsonLibraryStore(storage);
        assertTrue(reloaded.isLiked("v1"));
        assertEquals("Song One", reloaded.liked().get(0).title);

        assertFalse(store.toggleLiked(item("v1", "Song One")));
        assertFalse(new JsonLibraryStore(storage).isLiked("v1"));
    }

    @Test
    public void historyDeduplicatesAndCaps() {
        JsonLibraryStore store = new JsonLibraryStore(new MapStorage());
        store.addHistory(item("a", "A"));
        store.addHistory(item("b", "B"));
        store.addHistory(item("a", "A")); // moves to front

        assertEquals(2, store.history().size());
        assertEquals("a", store.history().get(0).videoId);

        JSONArray seeded = new JSONArray();
        for (int i = 0; i < 1000; i++) {
            seeded.put(new JSONObject()
                    .put("videoId", "track" + i)
                    .put("title", "Track " + i)
                    .put("addedAtMs", i));
        }
        MapStorage seededStorage = new MapStorage();
        seededStorage.map.put("library_v1",
                new JSONObject().put("history", seeded).toString());
        JsonLibraryStore capped = new JsonLibraryStore(seededStorage);
        assertEquals(1000, capped.history().size());

        capped.addHistory(item("new", "New"));
        assertEquals(1000, capped.history().size());
        assertEquals("new", capped.history().get(0).videoId);
        assertEquals("track998", capped.history().get(999).videoId);
    }

    @Test
    public void dislikeIsMutuallyExclusiveWithLike() {
        MapStorage storage = new MapStorage();
        JsonLibraryStore store = new JsonLibraryStore(storage);
        store.toggleLiked(item("v1", "One"));

        assertTrue(store.toggleDisliked(item("v1", "One")));
        assertTrue(store.isDisliked("v1"));
        assertFalse(store.isLiked("v1"));
        assertEquals(0, store.liked().size());
        assertEquals(1, store.disliked().size());

        // Reload keeps the dislike and its mutual exclusion.
        JsonLibraryStore reloaded = new JsonLibraryStore(storage);
        assertTrue(reloaded.isDisliked("v1"));
        assertFalse(reloaded.isLiked("v1"));

        // Liking removes the dislike.
        assertTrue(store.toggleLiked(item("v1", "One")));
        assertFalse(store.isDisliked("v1"));
        assertTrue(store.isLiked("v1"));

        // Toggling the dislike off leaves both lists empty.
        store.toggleDisliked(item("v2", "Two"));
        assertFalse(store.toggleDisliked(item("v2", "Two")));
        assertFalse(store.isDisliked("v2"));
    }

    @Test
    public void clearHistoryKeepsOtherSections() {
        MapStorage storage = new MapStorage();
        JsonLibraryStore store = new JsonLibraryStore(storage);
        store.addHistory(item("h1", "History One"));
        store.toggleLiked(item("l1", "Liked One"));

        store.clearHistory();

        assertTrue(store.history().isEmpty());
        assertEquals(1, store.liked().size());
        assertTrue(new JsonLibraryStore(storage).history().isEmpty());
    }

    @Test
    public void playlistsLifecycle() {
        JsonLibraryStore store = new JsonLibraryStore(new MapStorage());
        LibraryRepository.Playlist playlist = store.createPlaylist("Favorites");
        assertNotNull(playlist.id);

        assertTrue(store.addToPlaylist(playlist.id, item("v1", "One")));
        assertFalse(store.addToPlaylist(playlist.id, item("v1", "One"))); // duplicate
        assertEquals(1, store.playlists().get(0).items.size());

        store.removeFromPlaylist(playlist.id, "v1");
        assertEquals(0, store.playlists().get(0).items.size());

        store.deletePlaylist(playlist.id);
        assertEquals(0, store.playlists().size());
    }
}
