package com.ylight.app.ui;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.widget.EditText;
import android.widget.Toast;

import com.ylight.app.R;

/**
 * Playlist dialogs shared by the library tab (shelves) and the section
 * list screen; the presenter owns the mutations and re-renders whichever
 * view is currently attached.
 */
final class LibraryDialogs {

    private LibraryDialogs() {
    }

    static void showCreatePlaylistDialog(final Activity activity,
                                         final LibraryPresenter presenter) {
        PlaylistActions.askName(activity, new PlaylistActions.NameCallback() {
            @Override
            public void onName(String name) {
                presenter.createPlaylist(name, null);
            }
        });
    }

    static void showPlaylistMenu(final Activity activity,
                                 final LibraryPresenter presenter,
                                 final String playlistId, final String title) {
        String[] items = {
                activity.getString(R.string.playlist_rename),
                activity.getString(R.string.playlist_delete)
        };
        new AlertDialog.Builder(activity)
                .setTitle(title)
                .setItems(items, new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        if (which == 0) {
                            showRenamePlaylistDialog(activity, presenter,
                                    playlistId, title);
                        } else {
                            showDeletePlaylistDialog(activity, presenter,
                                    playlistId, title);
                        }
                    }
                })
                .setNegativeButton(R.string.action_cancel, null)
                .show();
    }

    static void showRenamePlaylistDialog(final Activity activity,
                                         final LibraryPresenter presenter,
                                         final String playlistId,
                                         String currentName) {
        final EditText input = new EditText(activity);
        input.setText(currentName != null ? currentName : "");
        input.setSelection(input.getText().length());
        new AlertDialog.Builder(activity)
                .setTitle(R.string.playlist_rename_title)
                .setView(input)
                .setPositiveButton(android.R.string.ok,
                        new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                presenter.renamePlaylist(playlistId,
                                        input.getText().toString());
                            }
                        })
                .setNegativeButton(R.string.action_cancel, null)
                .show();
    }

    static void showDeletePlaylistDialog(final Activity activity,
                                         final LibraryPresenter presenter,
                                         final String playlistId,
                                         final String title) {
        new AlertDialog.Builder(activity)
                .setTitle(R.string.playlist_delete_title)
                .setMessage(activity.getString(R.string.playlist_delete_confirm, title))
                .setPositiveButton(android.R.string.ok, new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        presenter.deletePlaylist(playlistId);
                        Toast.makeText(activity, R.string.playlist_deleted,
                                Toast.LENGTH_SHORT).show();
                    }
                })
                .setNegativeButton(android.R.string.cancel, null)
                .show();
    }
}
