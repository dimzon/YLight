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

import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/** Long-press actions for a track row: like, dislike, playlists, download. */
public final class TrackActions {

    private static final ExecutorService IO = Executors.newSingleThreadExecutor();

    private TrackActions() {
    }

    public static void show(final Activity activity, final Track track) {
        show(activity, track, null, null, null);
    }

    public static void show(final Activity activity, final Track track,
                            final String removeFromPlaylistId, final Runnable onRemoved) {
        show(activity, track, removeFromPlaylistId, null, onRemoved);
    }

    /**
     * @param removeFromPlaylistId when non-null, prepends "Remove from playlist"
     * @param deleteDownloadId     when non-null, prepends "Delete download"
     * @param onChanged            runs after either extra action
     */
    public static void show(final Activity activity, final Track track,
                            final String removeFromPlaylistId,
                            final String deleteDownloadId,
                            final Runnable onChanged) {
        if (AppWiring.library() == null || track.videoId == null || track.videoId.isEmpty()) {
            return;
        }
        final LibraryActions actions = new LibraryActions(AppWiring.library());
        final boolean liked = actions.isLiked(track.videoId);
        final boolean disliked = actions.isDisliked(track.videoId);
        final boolean canRemoveFromPlaylist = removeFromPlaylistId != null;
        final boolean canDeleteDownload = deleteDownloadId != null;
        final int base = (canRemoveFromPlaylist ? 1 : 0) + (canDeleteDownload ? 1 : 0);
        ArrayList<String> labels = new ArrayList<String>();
        if (canRemoveFromPlaylist) {
            labels.add(activity.getString(R.string.action_remove_from_playlist));
        }
        if (canDeleteDownload) {
            labels.add(activity.getString(R.string.action_delete_download));
        }
        labels.add(activity.getString(liked
                ? R.string.action_unlike : R.string.action_like));
        labels.add(activity.getString(disliked
                ? R.string.action_remove_dislike : R.string.action_dislike));
        labels.add(activity.getString(R.string.action_add_to_playlist));
        labels.add(activity.getString(R.string.action_download));
        labels.add(activity.getString(R.string.action_radio));
        final String[] items = labels.toArray(new String[0]);

        new AlertDialog.Builder(activity)
                .setTitle(track.title != null ? track.title : track.videoId)
                .setItems(items, new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        int cursor = 0;
                        if (canRemoveFromPlaylist) {
                            if (which == cursor) {
                                actions.repository().removeFromPlaylist(
                                        removeFromPlaylistId, track.videoId);
                                Toast.makeText(activity, R.string.playlist_removed,
                                        Toast.LENGTH_SHORT).show();
                                if (onChanged != null) {
                                    onChanged.run();
                                }
                                return;
                            }
                            cursor++;
                        }
                        if (canDeleteDownload) {
                            if (which == cursor) {
                                actions.removeDownload(track.videoId);
                                Toast.makeText(activity, R.string.download_deleted,
                                        Toast.LENGTH_SHORT).show();
                                if (onChanged != null) {
                                    onChanged.run();
                                }
                                return;
                            }
                            cursor++;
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
                        } else if (action == 3) {
                            DownloadService.start(activity, track);
                            Toast.makeText(activity, R.string.download_notification_title,
                                    Toast.LENGTH_SHORT).show();
                        } else {
                            com.ylight.app.player.PlaybackService.requestRadio(activity, track);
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
