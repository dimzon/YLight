package com.ylight.app.ui;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.widget.Toast;

import com.ylight.app.R;
import com.ylight.app.innertube.Track;
import com.ylight.app.innertube.TrackQueue;
import com.ylight.app.player.PlaybackService;

import java.util.ArrayList;
import java.util.List;

/**
 * Guards a list tap while something is already playing: playing a list would
 * replace the current queue, so the user explicitly chooses play now, play
 * next, or enqueue. With nothing playing the tap starts immediately.
 */
public final class PlayPrompt {

    private static final String PREFS = "ylight_settings";
    private static final String KEY_CONFIRM = "confirm_play";

    private PlayPrompt() {
    }

    public static void play(Activity activity, Track track, List<Track> tracks, int index) {
        if (tracks == null || tracks.isEmpty() || index < 0 || index >= tracks.size()) {
            return;
        }
        // UI lists may mix in non-playable rows (search cards, headers):
        // sanitize and remap the tapped index before anything can play.
        final List<Track> queue = TrackQueue.sanitize(tracks);
        if (queue.isEmpty()) {
            return;
        }
        final int startIndex = Math.max(0, Math.min(
                TrackQueue.mappedIndex(tracks, index), queue.size() - 1));
        final Track selected = queue.get(startIndex);
        if (!confirmEnabled(activity) || !PlaybackService.hasQueue()) {
            PlaybackService.playNow(new ArrayList<Track>(queue), startIndex);
            return;
        }
        String[] items = {
                activity.getString(R.string.queue_play),
                activity.getString(R.string.queue_play_next),
                activity.getString(R.string.action_enqueue)
        };
        new AlertDialog.Builder(activity)
                .setTitle(selected.title != null ? selected.title : selected.videoId)
                .setItems(items, new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        if (which == 0) {
                            PlaybackService.playNow(queue, startIndex);
                        } else if (which == 1) {
                            PlaybackService.playNext(selected);
                        } else {
                            PlaybackService.enqueue(selected);
                            Toast.makeText(activity, R.string.queue_added,
                                    Toast.LENGTH_SHORT).show();
                        }
                    }
                })
                .setNegativeButton(R.string.action_cancel, null)
                .show();
    }

    /**
     * Playlist-level variant of {@link #play}: the confirm dialog acts on
     * the whole list (play now replaces the queue, play next inserts the
     * list after the current track, enqueue appends it to the queue end).
     */
    public static void playList(Activity activity, String title, List<Track> tracks) {
        if (tracks == null || tracks.isEmpty()) {
            return;
        }
        final List<Track> queue = TrackQueue.sanitize(tracks);
        if (queue.isEmpty()) {
            return;
        }
        if (!confirmEnabled(activity) || !PlaybackService.hasQueue()) {
            PlaybackService.playNow(queue, 0);
            return;
        }
        String dialogTitle = title != null && !title.trim().isEmpty() ? title
                : (queue.get(0).title != null ? queue.get(0).title : queue.get(0).videoId);
        String[] items = {
                activity.getString(R.string.queue_play),
                activity.getString(R.string.queue_play_next),
                activity.getString(R.string.action_enqueue)
        };
        new AlertDialog.Builder(activity)
                .setTitle(dialogTitle)
                .setItems(items, new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        if (which == 0) {
                            PlaybackService.playNow(queue, 0);
                        } else if (which == 1) {
                            PlaybackService.playNextTracks(queue);
                        } else {
                            PlaybackService.enqueueTracks(queue);
                            Toast.makeText(activity, R.string.queue_added,
                                    Toast.LENGTH_SHORT).show();
                        }
                    }
                })
                .setNegativeButton(R.string.action_cancel, null)
                .show();
    }

    private static boolean confirmEnabled(Activity activity) {
        SharedPreferences prefs = activity.getSharedPreferences(
                PREFS, Activity.MODE_PRIVATE);
        return prefs.getBoolean(KEY_CONFIRM, true);
    }
}
