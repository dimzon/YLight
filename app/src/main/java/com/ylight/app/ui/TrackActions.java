package com.ylight.app.ui;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.util.Log;
import android.widget.Toast;

import com.ylight.app.AppWiring;
import com.ylight.app.R;
import com.ylight.app.innertube.AccountActions;
import com.ylight.app.innertube.LoginManager;
import com.ylight.app.innertube.Track;
import com.ylight.app.library.LibraryRepository;
import com.ylight.app.player.DownloadService;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/** Long-press actions for a track row: like / download. */
public final class TrackActions {

    private static final String TAG = "TrackActions";
    private static final ExecutorService IO = Executors.newSingleThreadExecutor();

    private TrackActions() {
    }

    public static void show(final Activity activity, final Track track) {
        final LibraryRepository repository = AppWiring.library();
        boolean liked = repository != null && repository.isLiked(track.videoId);
        final String likeLabel = activity.getString(
                liked ? R.string.action_unlike : R.string.action_like);
        String[] items = {likeLabel, activity.getString(R.string.action_download)};

        new AlertDialog.Builder(activity)
                .setTitle(track.title != null ? track.title : track.videoId)
                .setItems(items, new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        if (which == 0) {
                            toggleLike(activity, repository, track);
                        } else {
                            DownloadService.start(activity, track);
                            Toast.makeText(activity, R.string.download_notification_title,
                                    Toast.LENGTH_SHORT).show();
                        }
                    }
                })
                .show();
    }

    private static void toggleLike(Activity activity, LibraryRepository repository,
                                   Track track) {
        if (repository == null) {
            return;
        }
        LibraryRepository.Item existing = repository.findById(track.videoId);
        LibraryRepository.Item item = existing != null ? existing
                : new LibraryRepository.Item(
                track.videoId, track.title, track.author, track.durationText,
                track.thumbnailUrl, null, null, System.currentTimeMillis());
        final boolean liked = repository.toggleLiked(item);
        Toast.makeText(activity,
                liked ? R.string.action_like : R.string.action_unlike,
                Toast.LENGTH_SHORT).show();
        // Likes are also a recommendation signal on the account (SmartTube
        // does the same through MediaServiceCore's ActionsApi).
        if (LoginManager.isLoggedIn()) {
            final String videoId = track.videoId;
            IO.execute(new Runnable() {
                @Override
                public void run() {
                    try {
                        AccountActions.setLike(videoId, liked);
                    } catch (Exception e) {
                        Log.w(TAG, "account like sync failed: " + e);
                    }
                }
            });
        }
    }
}
