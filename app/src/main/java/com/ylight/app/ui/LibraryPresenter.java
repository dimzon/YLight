package com.ylight.app.ui;

import android.os.Handler;
import android.os.Looper;

import com.ylight.app.innertube.LoginManager;
import com.ylight.app.innertube.Track;
import com.ylight.app.innertube.YtMusic;
import com.ylight.app.library.LibraryActions;
import com.ylight.app.library.LibraryModel;
import com.ylight.app.library.LibraryRepository;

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

        void showRows(List<Track> rows);

        void showStatusResource(int resId, Object... args);

        void showStatusText(String text);

        void showLoadError(String message);

        void showCreatePlaylistDialog();

        void showDeletePlaylistDialog(String playlistId, String title);

        void showEmptyPlaylist();

        void showChannelLoading(String title);

        void showTrackActions(Track track);

        void play(List<Track> tracks, int startIndex);
    }

    private final View view;
    private final LibraryActions actions;
    private final ExecutorService io = Executors.newSingleThreadExecutor();
    private final Handler main = new Handler(Looper.getMainLooper());

    private YtMusic.SubscriptionFeed feed;
    private boolean loading;
    private LibraryModel model;
    private List<Track> channelTracks;
    private String channelTitle;

    public LibraryPresenter(View view, LibraryRepository repository) {
        this.view = view;
        this.actions = new LibraryActions(repository);
    }

    public void onSelected() {
        channelTracks = null;
        channelTitle = null;
        if (LoginManager.isLoggedIn() && feed == null && !loading) {
            loadSubscriptions();
        } else {
            publish();
        }
    }

    public void onClick(int position) {
        if (channelTracks != null) {
            if (position >= 0 && position < channelTracks.size()) {
                view.play(new ArrayList<Track>(channelTracks), position);
            }
            return;
        }
        if (model == null) {
            return;
        }
        LibraryModel.Intent intent = model.resolveClick(position);
        switch (intent.type) {
            case PLAY:
                view.play(intent.tracks, intent.startIndex);
                break;
            case OPEN_CHANNEL:
                loadChannel(intent.channelId, intent.channelParams, intent.channelTitle);
                break;
            case CREATE_PLAYLIST:
                view.showCreatePlaylistDialog();
                break;
            default:
                LibraryModel.Row row = model.row(position);
                if (row != null && row.kind == LibraryModel.Kind.PLAYLIST) {
                    view.showEmptyPlaylist();
                }
                break;
        }
    }

    public void onLongClick(Track track, int position) {
        if (channelTracks != null) {
            view.showTrackActions(track);
            return;
        }
        if (model == null) {
            return;
        }
        String playlistId = model.playlistIdAt(position);
        if (playlistId != null) {
            LibraryModel.Row row = model.row(position);
            view.showDeletePlaylistDialog(playlistId, row != null ? row.title : playlistId);
        } else if (model.isActionable(position)) {
            view.showTrackActions(track);
        }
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

    public void clearLocalHistory() {
        actions.clearLocalHistory();
        publish();
    }

    private void publish() {
        if (channelTracks != null) {
            view.showRows(new ArrayList<Track>(channelTracks));
            view.showStatusResource(com.ylight.app.R.string.library_channel_videos,
                    channelTitle != null ? channelTitle : "", channelTracks.size());
            return;
        }
        int videos = feed != null ? feed.videos.size() : 0;
        int channels = feed != null ? feed.channels.size() : 0;
        model = new LibraryModel(actions.repository(), feed,
                view.labels(videos, channels));
        view.showRows(toRows(model));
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
                Exception failure = null;
                try {
                    result = YtMusic.subscriptionsFeed();
                } catch (Exception e) {
                    failure = e;
                }
                final YtMusic.SubscriptionFeed finalResult = result;
                final Exception error = failure;
                main.post(new Runnable() {
                    @Override
                    public void run() {
                        loading = false;
                        if (error == null) {
                            feed = finalResult;
                        }
                        publish();
                        if (error != null) {
                            view.showLoadError(error.getMessage());
                        }
                    }
                });
            }
        });
    }

    private void loadChannel(final String channelId, final String params,
                             final String title) {
        loading = true;
        view.showChannelLoading(title != null ? title : channelId);
        io.execute(new Runnable() {
            @Override
            public void run() {
                List<Track> result = null;
                Exception failure = null;
                try {
                    result = YtMusic.channelVideos(channelId, params);
                } catch (Exception e) {
                    failure = e;
                }
                final List<Track> finalResult = result;
                final Exception error = failure;
                main.post(new Runnable() {
                    @Override
                    public void run() {
                        loading = false;
                        if (error != null || finalResult == null) {
                            publish();
                            view.showLoadError(error != null ? error.getMessage() : "");
                            return;
                        }
                        channelTracks = finalResult;
                        channelTitle = title != null ? title : channelId;
                        publish();
                    }
                });
            }
        });
    }

    private static List<Track> toRows(LibraryModel model) {
        List<Track> rows = new ArrayList<Track>();
        for (LibraryModel.Row row : model.rows()) {
            switch (row.kind) {
                case HEADER:
                    rows.add(new Track("", row.title, null, null, null));
                    break;
                case PLAYLIST:
                    rows.add(new Track("playlist:" + row.id, row.title,
                            null, null, null));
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
