package com.ylight.app.library;

import com.ylight.app.innertube.AccountActions;
import com.ylight.app.innertube.LoginManager;
import com.ylight.app.innertube.Track;

import java.io.File;
import java.util.List;

/**
 * All Library mutations in one place: like/dislike (mutually exclusive),
 * playlists, local history. Account feedback sync is returned as a Runnable so
 * the caller owns threading; null means "nothing to sync" (signed out).
 *
 * Pure Java (account calls are HTTP DTOs), no Android imports.
 */
public final class LibraryActions {

    private final LibraryRepository repository;

    public LibraryActions(LibraryRepository repository) {
        this.repository = repository;
    }

    public LibraryRepository repository() {
        return repository;
    }

    public LibraryRepository.Item itemFor(Track track) {
        LibraryRepository.Item existing = repository.findById(track.videoId);
        return existing != null ? existing
                : new LibraryRepository.Item(
                track.videoId, track.title, track.author, track.durationText,
                track.thumbnailUrl, null, null, System.currentTimeMillis());
    }

    public boolean isLiked(String videoId) {
        return repository.isLiked(videoId);
    }

    public boolean isDisliked(String videoId) {
        return repository.isDisliked(videoId);
    }

    /** Returns the new liked state; a dislike on the same track is dropped. */
    public boolean toggleLike(Track track) {
        return repository.toggleLiked(itemFor(track));
    }

    /** Returns the new disliked state; a like on the same track is dropped. */
    public boolean toggleDislike(Track track) {
        return repository.toggleDisliked(itemFor(track));
    }

    public List<LibraryRepository.Playlist> playlists() {
        return repository.playlists();
    }

    public LibraryRepository.Playlist createPlaylist(String name) {
        return repository.createPlaylist(name);
    }

    public boolean addToPlaylist(String playlistId, Track track) {
        return repository.addToPlaylist(playlistId, itemFor(track));
    }

    public boolean deletePlaylist(String playlistId) {
        List<LibraryRepository.Playlist> before = repository.playlists();
        repository.deletePlaylist(playlistId);
        for (LibraryRepository.Playlist playlist : before) {
            if (playlist.id.equals(playlistId)) {
                return true;
            }
        }
        return false;
    }

    public List<LibraryRepository.Item> history() {
        return repository.history();
    }

    public List<LibraryRepository.Item> downloads() {
        return repository.downloaded();
    }

    /** Removes the index entry and deletes the local file when it exists. */
    public void removeDownload(String videoId) {
        String path = null;
        for (LibraryRepository.Item item : repository.downloaded()) {
            if (item.videoId.equals(videoId)) {
                path = item.filePath;
                break;
            }
        }
        repository.removeDownloaded(videoId);
        if (path != null) {
            File file = new File(path);
            if (file.exists()) {
                file.delete();
            }
        }
    }

    public void clearLocalHistory() {
        repository.clearHistory();
    }

    /**
     * Account-side like/dislike signal (recommendation feedback). The caller
     * runs the returned Runnable on a background executor.
     */
    public Runnable feedbackSync(final String videoId,
                                 final boolean liked, final boolean disliked) {
        if (!LoginManager.isLoggedIn()) {
            return null;
        }
        return new Runnable() {
            @Override
            public void run() {
                try {
                    // One rating per video on the account: a single call
                    // sets it (like/dislike override each other) and
                    // removelike clears it. like/removedislike does not
                    // exist on the TV client (HTTP 404 on the wire).
                    if (liked) {
                        AccountActions.setLike(videoId, true);
                    } else if (disliked) {
                        AccountActions.setDislike(videoId, true);
                    } else {
                        AccountActions.setLike(videoId, false);
                    }
                } catch (Exception e) {
                    com.ylight.app.core.YLog.w("LibraryActions",
                            "account feedback sync failed: " + e);
                }
            }
        };
    }
}
