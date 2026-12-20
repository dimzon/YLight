package com.ylight.app.ui;

import android.app.Activity;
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
        TokenDialogs.options(activity, title, items, -1, false, new TokenDialogs.OnPick() {
            @Override
            public void onPick(int which) {
                if (which == 0) {
                    showRenamePlaylistDialog(activity, presenter, playlistId, title);
                } else {
                    showDeletePlaylistDialog(activity, presenter, playlistId, title);
                }
            }
        });
    }

    static void showRenamePlaylistDialog(final Activity activity,
                                         final LibraryPresenter presenter,
                                         final String playlistId,
                                         String currentName) {
        final EditText input = new EditText(activity);
        input.setSingleLine(true);
        input.setText(currentName != null ? currentName : "");
        input.setSelection(input.getText().length());
        TokenDialogs.styleInput(input);
        TokenDialogs.custom(activity, activity.getString(R.string.playlist_rename_title),
                input, activity.getString(android.R.string.ok), false,
                new TokenDialogs.OnAction() {
                    @Override
                    public void onClick(TokenDialogs.DialogHandle dialog) {
                        presenter.renamePlaylist(playlistId,
                                input.getText().toString());
                    }
                }, true);
    }

    static void showDeletePlaylistDialog(final Activity activity,
                                         final LibraryPresenter presenter,
                                         final String playlistId,
                                         final String title) {
        TokenDialogs.confirm(activity,
                activity.getString(R.string.playlist_delete_title),
                activity.getString(R.string.playlist_delete_confirm, title),
                activity.getString(android.R.string.ok), true,
                new TokenDialogs.OnAction() {
                    @Override
                    public void onClick(TokenDialogs.DialogHandle dialog) {
                        presenter.deletePlaylist(playlistId);
                        Toast.makeText(activity, R.string.playlist_deleted,
                                Toast.LENGTH_SHORT).show();
                    }
                });
    }
}
