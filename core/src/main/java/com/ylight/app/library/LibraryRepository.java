package com.ylight.app.library;

import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Local library index: liked tracks, play history and playlists.
 *
 * Swappable by design: the default JsonLibraryStore persists JSON through the
 * Storage abstraction; a SQLite-backed implementation can replace it without
 * touching callers.
 */
public interface LibraryRepository {

    /** One indexed track (metadata is enough to rebuild a queue offline). */
    final class Item {
        public final String videoId;
        public final String title;
        public final String author;
        public final String durationText;
        public final String thumbnailUrl;
        /** Local file path once the track is downloaded; null otherwise. */
        public final String filePath;
        /** Container mime of the local file ("audio/mp4", "audio/webm"). */
        public final String mimeType;
        public final long addedAtMs;

        public Item(String videoId, String title, String author, String durationText,
                    String thumbnailUrl, String filePath, String mimeType, long addedAtMs) {
            this.videoId = videoId;
            this.title = title;
            this.author = author;
            this.durationText = durationText;
            this.thumbnailUrl = thumbnailUrl;
            this.filePath = filePath;
            this.mimeType = mimeType;
            this.addedAtMs = addedAtMs;
        }

        public Item withFile(String path, String mime) {
            return new Item(videoId, title, author, durationText, thumbnailUrl,
                    path, mime, addedAtMs);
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

    /** Drops the whole play history (liked/downloads are untouched). */
    void clearHistory();

    // --------------------------------------------------------------- downloads

    List<Item> downloaded();

    /** Marks a track as downloaded (updates file path when already indexed). */
    void markDownloaded(Item item);

    /** Drops the download entry and clears its file path in every list. */
    void removeDownloaded(String videoId);

    Item findById(String videoId);

    /**
     * Ids from the given set that have a downloaded local file.
     * Default impl probes one by one; stores override with a batch query.
     */
    default Set<String> downloadedIds(Collection<String> videoIds) {
        Set<String> out = new HashSet<>();
        if (videoIds != null) {
            for (String id : videoIds) {
                Item item = id != null ? findById(id) : null;
                if (item != null && item.filePath != null
                        && new java.io.File(item.filePath).length() > 0) {
                    out.add(id);
                }
            }
        }
        return out;
    }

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
