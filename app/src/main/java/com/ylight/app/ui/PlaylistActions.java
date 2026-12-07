package com.ylight.app.ui;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.widget.EditText;
import android.widget.Toast;

import com.ylight.app.R;
import com.ylight.app.innertube.Track;
import com.ylight.app.library.LibraryActions;
import com.ylight.app.library.LibraryRepository;

import java.util.List;

/** Dialogs for local playlists. Mutations go through {@link LibraryActions}. */
public final class PlaylistActions {

    public interface NameCallback {
        void onName(String name);
    }

    private PlaylistActions() {
    }

    public static void addToPlaylist(final Activity activity,
                                     final LibraryActions actions,
                                     final Track track) {
        final List<LibraryRepository.Playlist> playlists = actions.playlists();
        String[] names = new String[playlists.size() + 1];
        for (int i = 0; i < playlists.size(); i++) {
            names[i] = playlists.get(i).name;
        }
        names[playlists.size()] = activity.getString(R.string.playlist_new);

        new AlertDialog.Builder(activity)
                .setTitle(R.string.action_add_to_playlist)
                .setItems(names, new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        if (which == playlists.size()) {
                            askName(activity, new NameCallback() {
                                @Override
                                public void onName(String name) {
                                    LibraryRepository.Playlist playlist =
                                            actions.createPlaylist(name);
                                    actions.addToPlaylist(playlist.id, track);
                                    Toast.makeText(activity, R.string.playlist_created,
                                            Toast.LENGTH_SHORT).show();
                                }
                            });
                            return;
                        }
                        LibraryRepository.Playlist playlist = playlists.get(which);
                        actions.addToPlaylist(playlist.id, track);
                        Toast.makeText(activity,
                                activity.getString(R.string.playlist_added, playlist.name),
                                Toast.LENGTH_SHORT).show();
                    }
                })
                .show();
    }

    /** Asks for a playlist name; the caller decides what to do with it. */
    public static void askName(final Activity activity, final NameCallback callback) {
        final EditText input = new EditText(activity);
        input.setHint(R.string.playlist_name_hint);
        new AlertDialog.Builder(activity)
                .setTitle(R.string.playlist_new)
                .setView(input)
                .setPositiveButton(android.R.string.ok, new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        String name = input.getText().toString().trim();
                        if (name.isEmpty()) {
                            name = activity.getString(R.string.playlist_new);
                        }
                        callback.onName(name);
                    }
                })
                .setNegativeButton(android.R.string.cancel, null)
                .show();
    }
}
