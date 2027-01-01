package com.ylight.app.ui;

import android.os.Handler;
import android.os.Looper;

import com.ylight.app.innertube.LoginManager;
import com.ylight.app.innertube.Track;
import com.ylight.app.innertube.YtMusic;
import com.ylight.app.library.LibraryActions;
import com.ylight.app.library.LibraryModel;
import com.ylight.app.library.LibraryRepository;
import com.ylight.app.ml.MusicFilter;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * Library presenter: owns the model, subscription/channel loading and every
 * click decision. The view only renders rows, shows dialogs and executes the
 * playback callback.
 */
public final class LibraryPresenter {

    public interface View {
        LibraryModel.Labels labels(int videoCount, int channelCount);

        void showModel(LibraryModel model);

        void showStatusResource(int resId, Object... args);

        void showStatusText(String text);

        void showLoadError(String message);

        void showCreatePlaylistDialog();

        void showDeletePlaylistDialog(String playlistId, String title);

        void showPlaylistMenu(String playlistId, String title);

        void showRenamePlaylistDialog(String playlistId, String currentName);

        void openPlaylist(String playlistId, String title);

        void openServerPlaylist(String browseId, String params, String title);

        void playMusicMix(Track track, String playlistId);

        void openChannel(String channelId, String params, String title);

        void openAccountTab(String params, String title);

        void showTrackActions(Track track);

        void play(List<Track> tracks, int startIndex);

        /** Stops (or starts) the pull-to-refresh indicator, if the view has one. */
        void setRefreshing(boolean refreshing);
    }

    private View view;
    private final LibraryActions actions;
    private final ExecutorService io = Executors.newSingleThreadExecutor();
    private final Handler main = new Handler(Looper.getMainLooper());

    private YtMusic.SubscriptionFeed feed;
    private List<YtMusic.AccountTab> accountTabs;
    private List<YtMusic.MixCard> serverPlaylists;
    private List<YtMusic.MusicMix> musicMixes;
    private boolean loading;
    private LibraryModel model;

    public LibraryPresenter(View view, LibraryRepository repository) {
        this.view = view;
        this.actions = new LibraryActions(repository);
    }

    /**
     * Rebinds the view (library tab vs section list screen). The model
     * and click resolution stay shared; only rendering and dialogs move.
     */
    public void attach(View newView) {
        view = newView;
        if (!loading) {
            view.setRefreshing(false);
        }
    }

    /** Rebuilds the model from the repository/caches and re-renders. */
    public void refresh() {
        publish();
    }

    /**
     * Drops the cached subscription feed and re-reads it (plus account tabs,
     * server playlists and music mixes) from the server: pull-to-refresh.
     */
    public void reload() {
        if (loading) {
            view.setRefreshing(false);
            return;
        }
        feed = null;
        if (LoginManager.isLoggedIn()) {
            loadSubscriptions();
        } else {
            publish();
            view.setRefreshing(false);
        }
    }

    public void onSelected() {
        if (LoginManager.isLoggedIn() && feed == null && !loading) {
            loadSubscriptions();
        } else {
            publish();
        }
    }

    public void onClick(int position) {
        if (model == null) {
            return;
        }
        LibraryModel.Row row = model.row(position);
        if (row == null) {
            return;
        }
        if (row.kind == LibraryModel.Kind.PLAYLIST) {
            view.openPlaylist(row.id, playlistName(row.id));
            return;
        }
        if (row.kind == LibraryModel.Kind.SERVER_PLAYLIST) {
            view.openServerPlaylist(row.id, row.channelParams, row.title);
            return;
        }
        if (row.kind == LibraryModel.Kind.MUSIC_MIX) {
            view.playMusicMix(new Track(row.id, row.title, row.subtitle, null,
                    row.thumbnailUrl), row.channelParams);
            return;
        }
        LibraryModel.Intent intent = model.resolveClick(position);
        switch (intent.type) {
            case PLAY:
                view.play(intent.tracks, intent.startIndex);
                break;
            case OPEN_CHANNEL:
                view.openChannel(intent.channelId, intent.channelParams,
                        intent.channelTitle);
                break;
            case OPEN_ACCOUNT_TAB:
                view.openAccountTab(intent.channelParams, intent.channelTitle);
                break;
            case CREATE_PLAYLIST:
                view.showCreatePlaylistDialog();
                break;
            default:
                break;
        }
    }

    public void onLongClick(Track track, int position) {
        if (model == null) {
            return;
        }
        String playlistId = model.playlistIdAt(position);
        if (playlistId != null) {
            view.showPlaylistMenu(playlistId, playlistName(playlistId));
        } else if (model.isActionable(position)) {
            view.showTrackActions(track);
        }
    }

    private String playlistName(String playlistId) {
        for (LibraryRepository.Playlist playlist : actions.playlists()) {
            if (playlist.id.equals(playlistId)) {
                return playlist.name;
            }
        }
        return playlistId;
    }

    public void createPlaylist(String name, Track track) {
        LibraryRepository.Playlist playlist = actions.createPlaylist(name);
        if (track != null) {
            actions.addToPlaylist(playlist.id, track);
        }
        publish();
    }

    public void deletePlaylist(String playlistId) {
        actions.deletePlaylist(playlistId);
        publish();
    }

    public void renamePlaylist(String playlistId, String name) {
        if (name == null || name.trim().isEmpty()) {
            return;
        }
        actions.repository().renamePlaylist(playlistId, name.trim());
        publish();
    }

    public void clearLocalHistory() {
        actions.clearLocalHistory();
        publish();
    }

    private void publish() {
        int videos = feed != null ? feed.videos.size() : 0;
        int channels = feed != null ? feed.channels.size() : 0;
        if (com.ylight.app.AppWiring.downloaded() != null) {
            com.ylight.app.AppWiring.downloaded().refresh();
        }
        java.util.List<LibraryRepository.Item> downloaded =
                com.ylight.app.AppWiring.downloaded() != null
                        ? com.ylight.app.AppWiring.downloaded().items()
                        : new ArrayList<LibraryRepository.Item>();
        model = new LibraryModel(actions.repository(), downloaded, feed, accountTabs,
                serverPlaylists, musicMixes, view.labels(videos, channels),
                MusicFilter.libraryFilter());
        view.showModel(model);
        if (model.isEmpty()) {
            view.showStatusResource(com.ylight.app.R.string.library_empty);
        } else if (!LoginManager.isLoggedIn()) {
            view.showStatusResource(com.ylight.app.R.string.library_not_signed_in);
        } else if (feed != null) {
            view.showStatusResource(com.ylight.app.R.string.library_feed_count,
                    videos, channels);
        }
    }

    private void loadSubscriptions() {
        loading = true;
        view.showStatusResource(com.ylight.app.R.string.library_loading);
        io.execute(new Runnable() {
            @Override
            public void run() {
                YtMusic.SubscriptionFeed result = null;
                List<YtMusic.AccountTab> tabs = null;
                List<YtMusic.MixCard> playlists = null;
                Exception failure = null;
                try {
                    result = YtMusic.subscriptionsFeed();
                } catch (Exception e) {
                    failure = e;
                }
                try {
                    tabs = YtMusic.accountLibrary().tabs;
                } catch (Exception e) {
                    // Account library is optional; keep subscriptions result.
                }
                try {
                    playlists = YtMusic.tvLibraryPlaylists();
                } catch (Exception e) {
                    // TV library is the reference path; YTM is the fallback.
                }
                if (playlists == null || playlists.isEmpty()) {
                    try {
                        playlists = YtMusic.libraryPlaylists();
                    } catch (Exception e) {
                        // YTM library may be unavailable; local playlists still work.
                    }
                }
                List<YtMusic.MusicMix> mixes = null;
                try {
                    mixes = YtMusic.musicMixes();
                } catch (Exception e) {
                    // The Music section is optional.
                }
                final YtMusic.SubscriptionFeed finalResult = result;
                final List<YtMusic.AccountTab> finalTabs = tabs;
                final List<YtMusic.MixCard> finalPlaylists = playlists;
                final List<YtMusic.MusicMix> finalMixes = mixes;
                final Exception error = failure;
                main.post(new Runnable() {
                    @Override
                    public void run() {
                        loading = false;
                        if (error == null) {
                            feed = finalResult;
                        }
                        accountTabs = finalTabs;
                        serverPlaylists = finalPlaylists;
                        musicMixes = finalMixes;
                        publish();
                        if (error != null) {
                            view.showLoadError(error.getMessage());
                        }
                        view.setRefreshing(false);
                    }
                });
            }
        });
    }

    /** Converts model rows to adapter tracks (the old flat-list rendering). */
    static List<Track> toRows(List<LibraryModel.Row> modelRows) {
        List<Track> rows = new ArrayList<Track>();
        for (LibraryModel.Row row : modelRows) {
            switch (row.kind) {
                case HEADER:
                    rows.add(new Track("", row.title, null, null, null));
                    break;
                case PLAYLIST:
                    rows.add(new Track("playlist:" + row.id, row.title,
                            null, null, null));
                    break;
                case SERVER_PLAYLIST:
                    rows.add(new Track("server:" + row.id, row.title,
                            row.subtitle, null, row.thumbnailUrl));
                    break;
                case MUSIC_MIX:
                    rows.add(new Track("mix:" + row.id, row.title,
                            row.subtitle, null, row.thumbnailUrl));
                    break;
                case NEW_PLAYLIST:
                    rows.add(new Track("new_playlist:", row.title,
                            null, null, null));
                    break;
                case CHANNEL:
                    rows.add(new Track("channel:" + row.id, row.title,
                            null, null, row.thumbnailUrl));
                    break;
                default:
                    rows.add(new Track(row.id, row.title, row.subtitle,
                            row.durationText, row.thumbnailUrl));
                    break;
            }
        }
        return rows;
    }
}
