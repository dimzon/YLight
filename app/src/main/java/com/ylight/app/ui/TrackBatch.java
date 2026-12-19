package com.ylight.app.ui;

import android.app.Activity;
import android.widget.Toast;

import com.ylight.app.AppWiring;
import com.ylight.app.R;
import com.ylight.app.cache.CacheManager;
import com.ylight.app.innertube.Track;
import com.ylight.app.innertube.TrackQueue;
import com.ylight.app.library.LibraryActions;
import com.ylight.app.library.LibraryRepository;
import com.ylight.app.player.DownloadService;
import com.ylight.app.player.PlaybackService;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/** Bulk operations over a multi-selection of tracks, shared by list screens. */
public final class TrackBatch {

    private static final ExecutorService IO = Executors.newSingleThreadExecutor();

    private TrackBatch() {
    }

    public static void play(Activity activity, String title, List<Track> tracks) {
        if (tracks == null || tracks.isEmpty()) {
            return;
        }
        PlayPrompt.playList(activity, title, new ArrayList<Track>(tracks));
    }

    public static void enqueue(Activity activity, List<Track> tracks) {
        final List<Track> clean = TrackQueue.sanitize(tracks);
        if (clean.isEmpty()) {
            return;
        }
        PlaybackService.enqueueTracks(clean);
        Toast.makeText(activity, activity.getString(
                R.string.selection_enqueued, clean.size()), Toast.LENGTH_SHORT).show();
    }

    public static void download(Activity activity, List<Track> tracks) {
        final List<Track> clean = TrackQueue.sanitize(tracks);
        if (clean.isEmpty()) {
            return;
        }
        if (!DownloadAccess.ensure(activity)) {
            return;
        }
        Set<String> seen = new HashSet<String>();
        int started = 0;
        for (Track track : clean) {
            if (seen.add(track.videoId)) {
                DownloadService.enqueue(activity, track);
                started++;
            }
        }
        Toast.makeText(activity, activity.getString(
                R.string.selection_downloading, started), Toast.LENGTH_SHORT).show();
    }

    public static void cache(Activity activity, List<Track> tracks) {
        final List<Track> clean = TrackQueue.sanitize(tracks);
        if (clean.isEmpty()) {
            return;
        }
        int added = CacheManager.enqueueAll(clean);
        Toast.makeText(activity, added > 0
                ? activity.getString(R.string.cache_all_added, added)
                : activity.getString(R.string.cache_up_to_date),
                Toast.LENGTH_SHORT).show();
    }

    public static void setLiked(final Activity activity, final List<Track> tracks,
                                final boolean liked) {
        final List<Track> clean = TrackQueue.sanitize(tracks);
        if (clean.isEmpty()) {
            return;
        }
        IO.execute(new Runnable() {
            @Override
            public void run() {
                LibraryRepository repository = AppWiring.library();
                if (repository == null) {
                    return;
                }
                LibraryActions actions = new LibraryActions(repository);
                boolean allAlready = true;
                for (Track track : clean) {
                    boolean current = liked ? actions.isLiked(track.videoId)
                            : actions.isDisliked(track.videoId);
                    if (!current) {
                        allAlready = false;
                        break;
                    }
                }
                final boolean remove = allAlready;
                for (Track track : clean) {
                    if (liked) {
                        boolean nowLiked = remove ? actions.toggleLike(track) : true;
                        if (!remove && !actions.isLiked(track.videoId)) {
                            nowLiked = actions.toggleLike(track);
                        }
                        runFeedback(actions.feedbackSync(track.videoId, nowLiked, false));
                    } else {
                        boolean nowDisliked = remove ? actions.toggleDislike(track) : true;
                        if (!remove && !actions.isDisliked(track.videoId)) {
                            nowDisliked = actions.toggleDislike(track);
                        }
                        runFeedback(actions.feedbackSync(track.videoId, false, nowDisliked));
                    }
                }
                activity.runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        int msg;
                        if (liked) {
                            msg = remove ? R.string.selection_unliked
                                    : R.string.selection_liked;
                        } else {
                            msg = remove ? R.string.selection_dislike_removed
                                    : R.string.selection_disliked;
                        }
                        Toast.makeText(activity, msg, Toast.LENGTH_SHORT).show();
                    }
                });
            }
        });
    }

    private static void runFeedback(Runnable sync) {
        if (sync != null) {
            sync.run();
        }
    }

    public static void removeDownloads(final Activity activity,
                                       final List<Track> tracks,
                                       final Runnable onDone) {
        final List<Track> clean = TrackQueue.sanitize(tracks);
        if (clean.isEmpty()) {
            if (onDone != null) {
                onDone.run();
            }
            return;
        }
        IO.execute(new Runnable() {
            @Override
            public void run() {
                com.ylight.app.player.DownloadedLibrary downloads = AppWiring.downloaded();
                if (downloads != null) {
                    Set<String> seen = new HashSet<String>();
                    for (Track track : clean) {
                        if (seen.add(track.videoId)) {
                            downloads.delete(track.videoId);
                        }
                    }
                }
                activity.runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        Toast.makeText(activity,
                                activity.getString(R.string.selection_deleted,
                                        clean.size()), Toast.LENGTH_SHORT).show();
                        if (onDone != null) {
                            onDone.run();
                        }
                    }
                });
            }
        });
    }

    /** Deletes downloaded files by their exact path (duplicates share ids). */
    public static void removeDownloadFiles(final Activity activity,
                                           final List<String> paths,
                                           final Runnable onDone) {
        if (paths == null || paths.isEmpty()) {
            if (onDone != null) {
                onDone.run();
            }
            return;
        }
        IO.execute(new Runnable() {
            @Override
            public void run() {
                com.ylight.app.player.DownloadedLibrary downloads = AppWiring.downloaded();
                int deleted = 0;
                if (downloads != null) {
                    for (String path : paths) {
                        if (downloads.deleteByPath(path)) {
                            deleted++;
                        }
                    }
                }
                final int count = deleted;
                activity.runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        Toast.makeText(activity,
                                activity.getString(R.string.selection_deleted, count),
                                Toast.LENGTH_SHORT).show();
                        if (onDone != null) {
                            onDone.run();
                        }
                    }
                });
            }
        });
    }

    public static void removeFromPlaylist(final Activity activity,
                                          final String playlistId,
                                          final List<Track> tracks,
                                          final Runnable onDone) {
        if (playlistId == null) {
            return;
        }
        final List<Track> clean = TrackQueue.sanitize(tracks);
        if (clean.isEmpty()) {
            return;
        }
        IO.execute(new Runnable() {
            @Override
            public void run() {
                LibraryRepository repository = AppWiring.library();
                if (repository != null) {
                    for (Track track : clean) {
                        repository.removeFromPlaylist(playlistId, track.videoId);
                    }
                }
                activity.runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        Toast.makeText(activity, R.string.playlist_removed,
                                Toast.LENGTH_SHORT).show();
                        if (onDone != null) {
                            onDone.run();
                        }
                    }
                });
            }
        });
    }
}
