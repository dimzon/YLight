package com.ylight.app.library;

import java.util.List;

/**
 * Local library index: liked tracks, play history and playlists.
 *
 * The Android app implements this with SQLite; pure-JVM tests use an in-memory
 * JSON-backed store in the test source set.
 */
public interface LibraryRepository {

    /** Unique tracks kept in the local play history, newest first. */
    int HISTORY_LIMIT = 1000;

    /** One indexed track (metadata is enough to rebuild a queue offline). */
    final class Item {
        public final String videoId;
        public final String title;
        public final String author;
        public final String durationText;
        public final String thumbnailUrl;
        public final long addedAtMs;

        public Item(String videoId, String title, String author, String durationText,
                    String thumbnailUrl, long addedAtMs) {
            this.videoId = videoId;
            this.title = title;
            this.author = cleanAuthor(author, durationText);
            this.durationText = durationText;
            this.thumbnailUrl = thumbnailUrl;
            this.addedAtMs = addedAtMs;
        }

        /**
         * Old history rows stored the notification subtitle as the artist, so
         * the duration could end up duplicated inside the author string.
         * Keep the real artist when reading such an entry back.
         */
        private static String cleanAuthor(String author, String durationText) {
            if (author == null || durationText == null || durationText.isEmpty()) {
                return author;
            }
            String suffix = " \u00B7 " + durationText;
            return author.endsWith(suffix)
                    ? author.substring(0, author.length() - suffix.length()).trim()
                    : author;
        }
    }

    /** Persisted playback queue: IDs and a small display snapshot. */
    final class QueueSnapshot {
        public final List<Item> items;
        public final int currentIndex;
        public final long positionMs;
        public final boolean wasPlaying;
        public final long updatedAtMs;

        public QueueSnapshot(List<Item> items, int currentIndex, long positionMs,
                             boolean wasPlaying, long updatedAtMs) {
            this.items = items;
            this.currentIndex = currentIndex;
            this.positionMs = positionMs;
            this.wasPlaying = wasPlaying;
            this.updatedAtMs = updatedAtMs;
        }
    }

    final class Playlist {
        public final String id;
        public final String name;
        public final List<Item> items;

        public Playlist(String id, String name, List<Item> items) {
            this.id = id;
            this.name = name;
            this.items = items;
        }
    }

    // ------------------------------------------------------------ liked/history

    List<Item> liked();

    boolean isLiked(String videoId);

    /** Adds when absent, removes when present. Returns the new liked state. */
    boolean toggleLiked(Item item);

    List<Item> disliked();

    boolean isDisliked(String videoId);

    /** Like and dislike are mutually exclusive. Returns the new disliked state. */
    boolean toggleDisliked(Item item);

    List<Item> history();

    /** Records a play; newest first, deduplicated by videoId, capped. */
    void addHistory(Item item);

    /** Drops the whole play history (liked playlists are untouched). */
    void clearHistory();

    Item findById(String videoId);

    // --------------------------------------------------------------- playlists

    List<Playlist> playlists();

    Playlist createPlaylist(String name);

    void deletePlaylist(String playlistId);

    boolean addToPlaylist(String playlistId, Item item);

    void removeFromPlaylist(String playlistId, String videoId);

    void renamePlaylist(String playlistId, String name);

    /** Moves an item by delta (-1 up, +1 down), keeping the rest in order. */
    void movePlaylistItem(String playlistId, String videoId, int delta);

    // ------------------------------------------------------------- playback queue

    /** Replaces the persisted queue and its playback position. */
    void saveQueue(List<Item> items, int currentIndex, long positionMs,
                   boolean wasPlaying);

    /** Last persisted queue, or null when there is none. */
    QueueSnapshot queue();

    void clearQueue();
}
