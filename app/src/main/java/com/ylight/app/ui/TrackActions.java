package com.ylight.app.ui;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.widget.Toast;

import com.ylight.app.AppWiring;
import com.ylight.app.R;
import com.ylight.app.innertube.Track;
import com.ylight.app.library.LibraryActions;
import com.ylight.app.player.DownloadService;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/** Long-press actions for a track row: like, dislike, playlists, download. */
public final class TrackActions {

    private static final ExecutorService IO = Executors.newSingleThreadExecutor();

    private TrackActions() {
    }

    public static void show(final Activity activity, final Track track) {
        show(activity, track, null, null);
    }

    /**
     * @param removeFromPlaylistId when non-null, a "Remove from playlist" action
     *                             is prepended and {@code onRemoved} runs after it
     */
    public static void show(final Activity activity, final Track track,
                            final String removeFromPlaylistId, final Runnable onRemoved) {
        if (AppWiring.library() == null || track.videoId == null || track.videoId.isEmpty()) {
            return;
        }
        final LibraryActions actions = new LibraryActions(AppWiring.library());
        final boolean liked = actions.isLiked(track.videoId);
        final boolean disliked = actions.isDisliked(track.videoId);
        final int base = removeFromPlaylistId != null ? 1 : 0;
        String[] items = new String[4 + base];
        int index = 0;
        if (base == 1) {
            items[index++] = activity.getString(R.string.action_remove_from_playlist);
        }
        items[index++] = activity.getString(liked
                ? R.string.action_unlike : R.string.action_like);
        items[index++] = activity.getString(disliked
                ? R.string.action_remove_dislike : R.string.action_dislike);
        items[index] = activity.getString(R.string.action_add_to_playlist);
        items[index + 1] = activity.getString(R.string.action_download);

        new AlertDialog.Builder(activity)
                .setTitle(track.title != null ? track.title : track.videoId)
                .setItems(items, new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        if (which < base) {
                            actions.repository().removeFromPlaylist(
                                    removeFromPlaylistId, track.videoId);
                            Toast.makeText(activity, R.string.playlist_removed,
                                    Toast.LENGTH_SHORT).show();
                            if (onRemoved != null) {
                                onRemoved.run();
                            }
                            return;
                        }
                        int action = which - base;
                        if (action == 0) {
                            boolean nowLiked = actions.toggleLike(track);
                            Toast.makeText(activity,
                                    nowLiked ? R.string.action_like : R.string.action_unlike,
                                    Toast.LENGTH_SHORT).show();
                            runFeedback(actions.feedbackSync(track.videoId, nowLiked, false));
                        } else if (action == 1) {
                            boolean nowDisliked = actions.toggleDislike(track);
                            Toast.makeText(activity,
                                    nowDisliked ? R.string.action_dislike
                                            : R.string.action_remove_dislike,
                                    Toast.LENGTH_SHORT).show();
                            runFeedback(actions.feedbackSync(track.videoId, false, nowDisliked));
                        } else if (action == 2) {
                            PlaylistActions.addToPlaylist(activity, actions, track);
                        } else {
                            DownloadService.start(activity, track);
                            Toast.makeText(activity, R.string.download_notification_title,
                                    Toast.LENGTH_SHORT).show();
                        }
                    }
                })
                .show();
    }

    private static void runFeedback(Runnable sync) {
        if (sync != null) {
            IO.execute(sync);
        }
    }
}
