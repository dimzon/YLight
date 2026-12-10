package com.ylight.app.ui;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import com.ylight.app.AppWiring;
import com.ylight.app.R;
import com.ylight.app.innertube.Track;
import com.ylight.app.library.LibraryModel;
import com.ylight.app.player.PlaybackService;

import java.util.List;

/**
 * Library view. All model building, section grouping and click resolution
 * live in {@link LibraryPresenter}; this class renders rows and shows dialogs.
 */
public final class LibraryTab implements LibraryPresenter.View {

    private final Activity activity;
    private final View view;
    private final TextView status;
    private final TrackAdapter adapter;
    private final LibraryPresenter presenter;

    public LibraryTab(Activity activity) {
        this.activity = activity;
        view = LayoutInflater.from(activity).inflate(R.layout.library_tab, null);
        status = view.findViewById(R.id.library_status);
        ListView list = view.findViewById(R.id.library_list);
        adapter = new TrackAdapter(activity);
        list.setAdapter(adapter);
        presenter = new LibraryPresenter(this, AppWiring.library());

        adapter.setOnTrackLongClick(new TrackAdapter.OnTrackLongClick() {
            @Override
            public void onLongClick(Track track, int position) {
                presenter.onLongClick(track, position);
            }
        });
        list.setOnItemClickListener(new android.widget.AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(android.widget.AdapterView<?> parent, View v,
                                    int position, long id) {
                presenter.onClick(position);
            }
        });
    }

    public View getView() {
        return view;
    }

    public void onSelected() {
        presenter.onSelected();
    }

    // -------------------------------------------------------- presenter view

    @Override
    public LibraryModel.Labels labels(int videoCount, int channelCount) {
        return new LibraryModel.Labels(
                activity.getString(R.string.library_downloads),
                activity.getString(R.string.library_liked),
                activity.getString(R.string.library_history),
                activity.getString(R.string.playlists_title),
                activity.getString(R.string.library_new_playlist),
                activity.getString(R.string.library_account),
                activity.getString(R.string.library_feed_count, videoCount, channelCount),
                activity.getString(R.string.library_server_playlists),
                activity.getString(R.string.library_music));
    }

    @Override
    public void showRows(List<Track> rows) {
        adapter.setTracks(rows);
    }

    @Override
    public void showStatusResource(int resId, Object... args) {
        if (args == null || args.length == 0) {
            status.setText(resId);
        } else {
            status.setText(activity.getString(resId, args));
        }
    }

    @Override
    public void showStatusText(String text) {
        status.setText(text);
    }

    @Override
    public void showLoadError(String message) {
        status.setText(activity.getString(R.string.library_load_failed)
                + (message != null && !message.isEmpty() ? ": " + message : ""));
    }

    @Override
    public void showCreatePlaylistDialog() {
        PlaylistActions.askName(activity, new PlaylistActions.NameCallback() {
            @Override
            public void onName(String name) {
                presenter.createPlaylist(name, null);
            }
        });
    }

    @Override
    public void showPlaylistMenu(final String playlistId, final String title) {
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
                            showRenamePlaylistDialog(playlistId, title);
                        } else {
                            showDeletePlaylistDialog(playlistId, title);
                        }
                    }
                })
                .setNegativeButton(R.string.action_cancel, null)
                .show();
    }

    @Override
    public void showRenamePlaylistDialog(final String playlistId, String currentName) {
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

    @Override
    public void showDeletePlaylistDialog(final String playlistId, final String title) {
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

    @Override
    public void openPlaylist(String playlistId, String title) {
        activity.startActivity(CollectionActivity.playlistIntent(activity, playlistId, title));
    }

    @Override
    public void openServerPlaylist(String browseId, String params, String title) {
        activity.startActivity(CollectionActivity.serverPlaylistIntent(
                activity, browseId, params, title));
    }

    @Override
    public void playMusicMix(Track track, String playlistId) {
        PlaybackService.requestMusicMix(activity, track, playlistId);
    }

    @Override
    public void openChannel(String channelId, String params, String title) {
        activity.startActivity(CollectionActivity.channelIntent(
                activity, channelId, params, title));
    }

    @Override
    public void openAccountTab(String params, String title) {
        activity.startActivity(CollectionActivity.accountTabIntent(activity, params, title));
    }

    @Override
    public void showTrackActions(Track track) {
        TrackActions.show(activity, track);
    }

    @Override
    public void play(List<Track> tracks, int startIndex) {
        if (tracks == null || startIndex < 0 || startIndex >= tracks.size()) {
            return;
        }
        PlayPrompt.play(activity, tracks.get(startIndex), tracks, startIndex);
    }
}
