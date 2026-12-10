package com.ylight.app.ui;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.widget.Toast;

import com.ylight.app.AppWiring;
import com.ylight.app.R;
import com.ylight.app.innertube.Track;
import com.ylight.app.library.LibraryActions;
import com.ylight.app.player.DownloadService;

import androidx.core.content.FileProvider;

import java.io.File;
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
        labels.add(activity.getString(R.string.action_share));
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
                        } else if (action == 4) {
                            com.ylight.app.player.PlaybackService.requestRadio(activity, track);
                        } else {
                            share(activity, track);
                        }
                    }
                })
                .show();
    }

    /** Share the YouTube link, or the downloaded M4A/MKA file when present. */
    private static void share(final Activity activity, final Track track) {
        com.ylight.app.library.LibraryRepository repository = AppWiring.library();
        com.ylight.app.library.LibraryRepository.Item item = repository != null
                ? repository.findById(track.videoId) : null;
        final File file = item != null && item.filePath != null
                ? new File(item.filePath) : null;
        if (file == null || !file.exists() || file.length() == 0) {
            shareLink(activity, track);
            return;
        }
        String name = file.getName();
        int dot = name.lastIndexOf('.');
        String extension = dot >= 0 ? name.substring(dot + 1).toUpperCase() : "FILE";
        String[] items = {
                activity.getString(R.string.share_link),
                activity.getString(R.string.share_file, extension)
        };
        new AlertDialog.Builder(activity)
                .setTitle(track.title != null ? track.title : track.videoId)
                .setItems(items, new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        if (which == 0) {
                            shareLink(activity, track);
                        } else {
                            shareFile(activity, track, file, item != null
                                    ? item.mimeType : null);
                        }
                    }
                })
                .setNegativeButton(R.string.action_cancel, null)
                .show();
    }

    private static void shareLink(Activity activity, Track track) {
        Intent send = new Intent(Intent.ACTION_SEND)
                .setType("text/plain")
                .putExtra(Intent.EXTRA_TEXT,
                        "https://music.youtube.com/watch?v=" + track.videoId);
        try {
            activity.startActivity(Intent.createChooser(send,
                    activity.getString(R.string.action_share)));
        } catch (RuntimeException e) {
            Toast.makeText(activity, R.string.share_failed, Toast.LENGTH_SHORT).show();
        }
    }

    private static void shareFile(Activity activity, Track track, File file, String mime) {
        if (mime == null || mime.isEmpty()) {
            mime = file.getName().endsWith(".mka") ? "audio/x-matroska" : "audio/mp4";
        }
        try {
            Uri uri = FileProvider.getUriForFile(activity,
                    activity.getPackageName() + ".files", file);
            Intent send = new Intent(Intent.ACTION_SEND)
                    .setType(mime)
                    .putExtra(Intent.EXTRA_STREAM, uri)
                    .putExtra(Intent.EXTRA_TEXT,
                            "https://music.youtube.com/watch?v=" + track.videoId)
                    .addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
            activity.startActivity(Intent.createChooser(send,
                    activity.getString(R.string.action_share)));
        } catch (RuntimeException e) {
            Toast.makeText(activity, R.string.share_failed, Toast.LENGTH_SHORT).show();
        }
    }

    private static void runFeedback(Runnable sync) {
        if (sync != null) {
            IO.execute(sync);
        }
    }
}
