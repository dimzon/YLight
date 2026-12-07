package com.ylight.app.ui;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.ListView;
import android.widget.TextView;

import com.ylight.app.AppWiring;
import com.ylight.app.R;
import com.ylight.app.innertube.Track;
import com.ylight.app.innertube.YtMusic;
import com.ylight.app.library.LibraryRepository;
import com.ylight.app.player.PlaybackService;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * Detail screen for a local playlist or a YouTube channel/artist: title,
 * count and a track list. Tapping a row plays the collection from that point.
 */
public final class CollectionActivity extends Activity {

    private static final String EXTRA_PLAYLIST_ID = "playlistId";
    private static final String EXTRA_CHANNEL_ID = "channelId";
    private static final String EXTRA_CHANNEL_PARAMS = "channelParams";
    private static final String EXTRA_TITLE = "title";

    public static Intent playlistIntent(Context context, String playlistId, String title) {
        return new Intent(context, CollectionActivity.class)
                .putExtra(EXTRA_PLAYLIST_ID, playlistId)
                .putExtra(EXTRA_TITLE, title);
    }

    public static Intent channelIntent(Context context, String channelId,
                                       String params, String title) {
        return new Intent(context, CollectionActivity.class)
                .putExtra(EXTRA_CHANNEL_ID, channelId)
                .putExtra(EXTRA_CHANNEL_PARAMS, params)
                .putExtra(EXTRA_TITLE, title);
    }

    private final ExecutorService io = Executors.newSingleThreadExecutor();
    private final Handler main = new Handler(Looper.getMainLooper());

    private TextView titleView;
    private TextView subtitleView;
    private TrackAdapter adapter;
    private List<Track> tracks = new ArrayList<Track>();
    private String playlistId;
    private String title;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_collection);
        startService(new Intent(this, PlaybackService.class));
        titleView = findViewById(R.id.collection_title);
        subtitleView = findViewById(R.id.collection_subtitle);
        ListView list = findViewById(R.id.collection_list);
        adapter = new TrackAdapter(this);
        list.setAdapter(adapter);

        playlistId = getIntent().getStringExtra(EXTRA_PLAYLIST_ID);
        title = getIntent().getStringExtra(EXTRA_TITLE);
        titleView.setText(title != null ? title : "");

        list.setOnItemClickListener(new android.widget.AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(android.widget.AdapterView<?> parent, View v,
                                    int position, long id) {
                if (position >= 0 && position < tracks.size()) {
                    PlaybackService.playNow(new ArrayList<Track>(tracks), position);
                }
            }
        });
        list.setOnItemLongClickListener(new android.widget.AdapterView.OnItemLongClickListener() {
            @Override
            public boolean onItemLongClick(android.widget.AdapterView<?> parent, View v,
                                           int position, long id) {
                if (position < 0 || position >= tracks.size()) {
                    return false;
                }
                if (playlistId != null) {
                    TrackActions.show(CollectionActivity.this, tracks.get(position),
                            playlistId, new Runnable() {
                                @Override
                                public void run() {
                                    loadPlaylist();
                                }
                            });
                } else {
                    TrackActions.show(CollectionActivity.this, tracks.get(position));
                }
                return true;
            }
        });

        if (playlistId != null) {
            loadPlaylist();
        } else {
            loadChannel(getIntent().getStringExtra(EXTRA_CHANNEL_ID),
                    getIntent().getStringExtra(EXTRA_CHANNEL_PARAMS));
        }
    }

    private void loadPlaylist() {
        LibraryRepository repository = AppWiring.library();
        if (repository == null) {
            render();
            return;
        }
        for (LibraryRepository.Playlist playlist : repository.playlists()) {
            if (!playlist.id.equals(playlistId)) {
                continue;
            }
            title = playlist.name;
            titleView.setText(title);
            tracks = toTracks(playlist.items);
            render();
            return;
        }
        tracks = new ArrayList<Track>();
        render();
    }

    private void loadChannel(final String channelId, final String params) {
        subtitleView.setText(R.string.collection_loading);
        if (channelId == null || channelId.isEmpty()) {
            render();
            return;
        }
        io.execute(new Runnable() {
            @Override
            public void run() {
                List<Track> loaded = null;
                Exception failure = null;
                try {
                    loaded = YtMusic.channelVideos(channelId, params);
                } catch (Exception e) {
                    failure = e;
                }
                final List<Track> result = loaded;
                final Exception error = failure;
                main.post(new Runnable() {
                    @Override
                    public void run() {
                        if (error != null || result == null) {
                            subtitleView.setText(activityError(error));
                            return;
                        }
                        tracks = result;
                        render();
                    }
                });
            }
        });
    }

    private String activityError(Exception error) {
        return getString(R.string.library_load_failed)
                + (error != null && error.getMessage() != null
                ? ": " + error.getMessage() : "");
    }

    private void render() {
        adapter.setTracks(tracks);
        subtitleView.setText(tracks.isEmpty()
                ? getString(R.string.collection_empty)
                : getString(R.string.collection_count, tracks.size()));
    }

    private static List<Track> toTracks(List<LibraryRepository.Item> items) {
        List<Track> result = new ArrayList<Track>();
        for (LibraryRepository.Item item : items) {
            if (item.filePath != null && !new File(item.filePath).exists()) {
                continue;
            }
            result.add(new Track(item.videoId, item.title, item.author,
                    item.durationText, item.thumbnailUrl));
        }
        return result;
    }
}
