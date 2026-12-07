package com.ylight.app.library;

import com.ylight.app.core.Storage;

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
                "https://example/thumb.jpg", null, null, System.currentTimeMillis());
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

        for (int i = 0; i < 120; i++) {
            store.addHistory(item("track" + i, "Track " + i));
        }
        assertEquals(100, store.history().size());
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
    public void removeDownloadClearsFileEverywhere() {
        JsonLibraryStore store = new JsonLibraryStore(new MapStorage());
        store.toggleLiked(item("v1", "One"));
        store.addHistory(item("v1", "One"));
        LibraryRepository.Playlist playlist = store.createPlaylist("Mix");
        store.addToPlaylist(playlist.id, item("v1", "One"));
        store.markDownloaded(item("v1", "One").withFile("/d/v1.m4a", "audio/mp4"));

        store.removeDownloaded("v1");

        assertTrue(store.downloaded().isEmpty());
        assertNull(store.liked().get(0).filePath);
        assertNull(store.history().get(0).filePath);
        assertNull(store.playlists().get(0).items.get(0).filePath);
        // Metadata survives in the other lists.
        assertEquals("One", store.liked().get(0).title);
    }

    @Test
    public void clearHistoryKeepsOtherSections() {
        MapStorage storage = new MapStorage();
        JsonLibraryStore store = new JsonLibraryStore(storage);
        store.addHistory(item("h1", "History One"));
        store.toggleLiked(item("l1", "Liked One"));
        store.markDownloaded(item("d1", "Downloaded One").withFile("/d/d1.m4a", "audio/mp4"));

        store.clearHistory();

        assertTrue(store.history().isEmpty());
        assertEquals(1, store.liked().size());
        assertEquals(1, store.downloaded().size());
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

    @Test
    public void downloadFilePropagatesToAllLists() {
        MapStorage storage = new MapStorage();
        JsonLibraryStore store = new JsonLibraryStore(storage);
        store.toggleLiked(item("v1", "One"));
        store.addHistory(item("v1", "One"));

        store.markDownloaded(item("v1", "One").withFile("/data/dl/v1.m4a", "audio/mp4"));

        LibraryRepository.Item found = store.findById("v1");
        assertNotNull(found);
        assertEquals("/data/dl/v1.m4a", found.filePath);
        assertEquals(1, store.downloaded().size());
        assertEquals("/data/dl/v1.m4a", store.liked().get(0).filePath);
        assertEquals("/data/dl/v1.m4a", store.history().get(0).filePath);

        // Persisted through Storage.
        MapStorage storage2 = new MapStorage();
        storage2.put("library_v1", storage.get("library_v1"));
        JsonLibraryStore reloaded = new JsonLibraryStore(storage2);
        assertNotNull(reloaded.findById("v1"));
    }
}
