package com.ylight.app.ui;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.ListView;
import android.widget.TextView;

import com.ylight.app.AppWiring;
import com.ylight.app.R;
import com.ylight.app.Themes;
import com.ylight.app.cache.CacheManager;
import com.ylight.app.cache.CacheProgress;
import com.ylight.app.innertube.AccountActions;
import com.ylight.app.innertube.LoginManager;
import com.ylight.app.innertube.Track;
import com.ylight.app.innertube.YtMusic;
import com.ylight.app.library.DitheredShuffle;
import com.ylight.app.library.LibraryActions;
import com.ylight.app.library.LibraryRepository;
import com.ylight.app.ml.MusicFilter;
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
    @Override
    protected void attachBaseContext(android.content.Context base) {
        super.attachBaseContext(com.ylight.app.Themes.wrap(base));
    }


    private static final String EXTRA_PLAYLIST_ID = "playlistId";
    private static final String EXTRA_SERVER_PLAYLIST_ID = "serverPlaylistId";
    private static final String EXTRA_SERVER_PLAYLIST_PARAMS = "serverPlaylistParams";
    private static final String EXTRA_ALBUM_ID = "albumId";
    private static final String EXTRA_CHANNEL_ID = "channelId";
    private static final String EXTRA_CHANNEL_PARAMS = "channelParams";
    private static final String EXTRA_ACCOUNT_PARAMS = "accountParams";
    private static final String EXTRA_TITLE = "title";
    private static final String EXTRA_NAV_TAB = "navTab";

    private static Intent withTab(Intent intent, int navTab) {
        return intent.putExtra(EXTRA_NAV_TAB, navTab);
    }

    public static Intent playlistIntent(Context context, String playlistId, String title,
                                        int navTab) {
        return withTab(new Intent(context, CollectionActivity.class)
                .putExtra(EXTRA_PLAYLIST_ID, playlistId)
                .putExtra(EXTRA_TITLE, title), navTab);
    }

    /** Read-only YouTube Music playlist (browse id starts with VL). */
    public static Intent serverPlaylistIntent(Context context, String browseId,
                                              String params, String title, int navTab) {
        return withTab(new Intent(context, CollectionActivity.class)
                .putExtra(EXTRA_SERVER_PLAYLIST_ID, browseId)
                .putExtra(EXTRA_SERVER_PLAYLIST_PARAMS, params)
                .putExtra(EXTRA_TITLE, title), navTab);
    }

    public static Intent channelIntent(Context context, String channelId,
                                       String params, String title, int navTab) {
        return withTab(new Intent(context, CollectionActivity.class)
                .putExtra(EXTRA_CHANNEL_ID, channelId)
                .putExtra(EXTRA_CHANNEL_PARAMS, params)
                .putExtra(EXTRA_TITLE, title), navTab);
    }

    /** YouTube Music album (MPRE... browse id). */
    public static Intent albumIntent(Context context, String browseId, String title,
                                     int navTab) {
        return withTab(new Intent(context, CollectionActivity.class)
                .putExtra(EXTRA_ALBUM_ID, browseId)
                .putExtra(EXTRA_TITLE, title), navTab);
    }

    /** YouTube account tab (FEmy_youtube + params): History, Watch later, ... */
    public static Intent accountTabIntent(Context context, String params, String title,
                                          int navTab) {
        return withTab(new Intent(context, CollectionActivity.class)
                .putExtra(EXTRA_ACCOUNT_PARAMS, params)
                .putExtra(EXTRA_TITLE, title), navTab);
    }

    public static Intent downloadsIntent(Context context, int navTab) {
        return DownloadsActivity.intent(context, navTab);
    }

    private final ExecutorService io = Executors.newSingleThreadExecutor();
    private final Handler main = new Handler(Looper.getMainLooper());
    private final Runnable cacheTick = new Runnable() {
        @Override
        public void run() {
            refreshCacheStatus();
            main.postDelayed(this, 500);
        }
    };

    private TextView titleView;
    private TextView subtitleView;
    private TextView cacheStatus;
    private android.widget.Button cacheAll;
    private android.widget.Button renameButton;
    private android.widget.Button deleteButton;
    private android.widget.ImageView shareButton;
    private android.widget.Button playButton;
    private android.widget.Button shuffleButton;
    private android.widget.Button addButton;
    private boolean playlistSaved;
    private boolean refreshingSavedState;
    private boolean togglingSaved;
    private TrackAdapter adapter;
    private MiniPlayerBar miniPlayer;
    private PlaybackService.Connection playbackConnection;
    private SelectionBar selectionBar;
    private PullToRefreshLayout refresh;
    private boolean loading;
    private List<Track> tracks = new ArrayList<Track>();
    private String playlistId;
    private String serverPlaylistId;
    private String albumId;
    private String title;
    private SelectionBar.Listener selectionBarListener;
    private static final int SEL_PLAY = 1;
    private static final int SEL_QUEUE = 2;
    private static final int SEL_DOWNLOAD = 3;
    private static final int SEL_CACHE = 4;
    private static final int SEL_LIKE = 5;
    private static final int SEL_DISLIKE = 6;
    private static final int SEL_REMOVE_PLAYLIST = 7;
    private static final int SEL_REMOVE_SERVER = 8;
    private static final int SEL_MORE = 9;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        playbackConnection = new PlaybackService.Connection(this);
        Themes.apply(this);
        com.ylight.app.AppWiring.applyOrientation(this);
        setContentView(R.layout.activity_collection);
        BackButton.bind(this);
        miniPlayer = new MiniPlayerBar(this, findViewById(R.id.mini_player));
        new TabBar(this, findViewById(R.id.tab_bar), new TabBar.Listener() {
            @Override
            public void onTabSelected(int index) {
                TabBar.openMainTab(CollectionActivity.this, index);
            }
        }).setActive(getIntent().getIntExtra(EXTRA_NAV_TAB, -1));
        titleView = findViewById(R.id.collection_title);
        subtitleView = findViewById(R.id.collection_subtitle);
        cacheAll = findViewById(R.id.collection_cache);
        cacheStatus = findViewById(R.id.collection_cache_status);
        cacheStatus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(DownloadsActivity.intent(CollectionActivity.this,
                        getIntent().getIntExtra(EXTRA_NAV_TAB, -1)));
            }
        });
        renameButton = findViewById(R.id.collection_rename);
        deleteButton = findViewById(R.id.collection_delete);
        playButton = findViewById(R.id.collection_play);
        shuffleButton = findViewById(R.id.collection_shuffle);
        addButton = findViewById(R.id.collection_add);
        playButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (!tracks.isEmpty()) {
                    PlayPrompt.playList(CollectionActivity.this, title, tracks);
                }
            }
        });
        shuffleButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (!tracks.isEmpty()) {
                    // Dithered shuffle: artists and albums spread out, and
                    // the first one isn't by whatever is playing right now.
                    List<Track> shuffled = DitheredShuffle.shuffle(tracks,
                            PlaybackService.currentTrack());
                    PlayPrompt.playList(CollectionActivity.this, title, shuffled);
                }
            }
        });
        addButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                toggleCurrentPlaylistSaved();
            }
        });
        renameButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showRenameServerPlaylistDialog();
            }
        });
        renameButton.setOnLongClickListener(new View.OnLongClickListener() {
            @Override
            public boolean onLongClick(View v) {
                showDescriptionServerPlaylistDialog();
                return true;
            }
        });
        deleteButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showDeleteServerPlaylistDialog();
            }
        });
        shareButton = findViewById(R.id.collection_share);
        shareButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                shareCollection();
            }
        });
        shareButton.setVisibility(canShareCollection() ? View.VISIBLE : View.GONE);
        cacheAll.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int added = CacheManager.enqueueAll(new ArrayList<Track>(tracks));
                android.widget.Toast.makeText(CollectionActivity.this,
                        added > 0
                                ? getString(R.string.cache_all_added, added)
                                : getString(R.string.cache_up_to_date),
                        android.widget.Toast.LENGTH_SHORT).show();
                refreshCacheStatus();
            }
        });
        ListView list = findViewById(R.id.collection_list);
        adapter = new TrackAdapter(this);
        list.setAdapter(adapter);
        selectionBar = findViewById(R.id.selection_bar);
        adapter.setOnSelectionListener(new TrackAdapter.OnSelectionListener() {
            @Override
            public void onSelectionChanged(int count, boolean active) {
                updateSelectionBar();
            }
        });
        adapter.setOnTrackLongClick(new TrackAdapter.OnTrackLongClick() {
            @Override
            public void onLongClick(Track track, int position) {
                if (position < 0 || position >= tracks.size()) {
                    return;
                }
                if (playlistId != null) {
                    showPlaylistItemMenu(position);
                } else if (serverPlaylistId != null) {
                    showServerItemMenu(position);
                } else {
                    TrackActions.show(CollectionActivity.this, track);
                }
            }
        });
        selectionBarListener = new SelectionBar.Listener() {
            @Override
            public void onSelectionClose() {
                adapter.clearSelection();
            }

            @Override
            public void onSelectionSelectAll() {
                if (adapter.allSelected()) {
                    adapter.clearSelection();
                } else {
                    adapter.selectAll();
                }
            }

            @Override
            public void onSelectionAction(int actionId) {
                handleSelectionAction(actionId);
            }
        };
        refresh = findViewById(R.id.collection_refresh);
        refresh.setOnRefreshListener(new PullToRefreshLayout.OnRefreshListener() {
            @Override
            public void onRefresh() {
                reload();
            }
        });

        playlistId = getIntent().getStringExtra(EXTRA_PLAYLIST_ID);
        serverPlaylistId = getIntent().getStringExtra(EXTRA_SERVER_PLAYLIST_ID);
        albumId = getIntent().getStringExtra(EXTRA_ALBUM_ID);
        title = getIntent().getStringExtra(EXTRA_TITLE);
        titleView.setText(title != null ? title : "");
        playlistSaved = cachedAccountSaved();

        list.setOnItemClickListener(new android.widget.AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(android.widget.AdapterView<?> parent, View v,
                                    int position, long id) {
                if (position >= 0 && position < tracks.size()) {
                    PlayPrompt.play(CollectionActivity.this, tracks.get(position), tracks, position);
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
                    showPlaylistItemMenu(position);
                } else if (serverPlaylistId != null) {
                    showServerItemMenu(position);
                } else {
                    TrackActions.show(CollectionActivity.this, tracks.get(position));
                }
                return true;
            }
        });

        if (playlistId != null) {
            loadPlaylist();
        } else if (serverPlaylistId != null) {
            loadServerPlaylist(serverPlaylistId,
                    getIntent().getStringExtra(EXTRA_SERVER_PLAYLIST_PARAMS));
        } else if (albumId != null) {
            loadAlbum(albumId);
        } else if (getIntent().getStringExtra(EXTRA_CHANNEL_ID) != null) {
            loadChannel(getIntent().getStringExtra(EXTRA_CHANNEL_ID),
                    getIntent().getStringExtra(EXTRA_CHANNEL_PARAMS));
        } else if (getIntent().getStringExtra(EXTRA_ACCOUNT_PARAMS) != null) {
            loadAccountTab(getIntent().getStringExtra(EXTRA_ACCOUNT_PARAMS));
        }
        refreshAccountSavedState();
    }

    @Override
    protected void onStart() {
        super.onStart();
        playbackConnection.bind();
        if (miniPlayer != null) {
            miniPlayer.start();
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        main.removeCallbacks(cacheTick);
        main.post(cacheTick);
    }

    @Override
    protected void onPause() {
        main.removeCallbacks(cacheTick);
        super.onPause();
    }

    private void refreshCacheStatus() {
        if (cacheStatus == null) {
            return;
        }
        CacheProgress progress = CacheManager.progress();
        if (progress == null || !progress.active || progress.total <= 0) {
            cacheStatus.setVisibility(View.GONE);
            return;
        }
        String track = progress.title != null && !progress.title.isEmpty()
                ? progress.title
                : (progress.videoId != null ? progress.videoId : "");
        if (progress.paused) {
            cacheStatus.setText(getString(R.string.cache_status_paused,
                    progress.current, progress.total));
        } else if (progress.percent() >= 0) {
            cacheStatus.setText(getString(R.string.cache_status_progress,
                    progress.current, progress.total, track,
                    progress.percent()));
        } else {
            cacheStatus.setText(getString(
                    R.string.cache_status_progress_indeterminate,
                    progress.current, progress.total, track));
        }
        cacheStatus.setVisibility(View.VISIBLE);
    }

    @Override
    protected void onStop() {
        if (miniPlayer != null) {
            miniPlayer.stop();
        }
        playbackConnection.unbind();
        super.onStop();
    }

    @Override
    public void onWindowFocusChanged(boolean hasFocus) {
        super.onWindowFocusChanged(hasFocus);
        if (hasFocus) {
            startService(new Intent(this, PlaybackService.class));
        }
    }

    @Override
    public void onBackPressed() {
        if (adapter != null && adapter.isSelectionMode()) {
            adapter.clearSelection();
            return;
        }
        super.onBackPressed();
    }

    // -------------------------------------------------------------- selection

    private void updateSelectionBar() {
        int count = adapter.selectedCount();
        if (count == 0) {
            selectionBar.render(0, 0, false, null, null);
            return;
        }
        List<Track> selected = adapter.selectedTracks();
        List<SelectionBar.Action> actions = new ArrayList<SelectionBar.Action>();
        actions.add(new SelectionBar.Action(SEL_PLAY,
                getString(R.string.selection_play)));
        actions.add(new SelectionBar.Action(SEL_QUEUE,
                getString(R.string.action_enqueue)));
        actions.add(new SelectionBar.Action(SEL_DOWNLOAD,
                getString(R.string.action_download)));
        actions.add(new SelectionBar.Action(SEL_CACHE,
                getString(R.string.action_cache)));
        LibraryRepository repository = AppWiring.library();
        boolean allLiked = !selected.isEmpty();
        boolean allDisliked = !selected.isEmpty();
        if (repository != null) {
            LibraryActions selectionActions = new LibraryActions(repository);
            for (Track track : selected) {
                if (!selectionActions.isLiked(track.videoId)) {
                    allLiked = false;
                }
                if (!selectionActions.isDisliked(track.videoId)) {
                    allDisliked = false;
                }
            }
        }
        actions.add(new SelectionBar.Action(SEL_LIKE,
                getString(allLiked ? R.string.action_unlike : R.string.action_like)));
        actions.add(new SelectionBar.Action(SEL_DISLIKE,
                getString(allDisliked ? R.string.action_remove_dislike
                        : R.string.action_dislike)));
        if (playlistId != null) {
            actions.add(new SelectionBar.Action(SEL_REMOVE_PLAYLIST,
                    getString(R.string.action_remove_from_playlist), true));
        } else if (serverPlaylistId != null
                && !serverPlaylistId.startsWith("VLLL")) {
            actions.add(new SelectionBar.Action(SEL_REMOVE_SERVER,
                    getString(R.string.action_remove_from_playlist), true));
        }
        if (count == 1) {
            actions.add(new SelectionBar.Action(SEL_MORE,
                    getString(R.string.queue_more)));
        }
        selectionBar.render(count, adapter.selectableCount(), adapter.allSelected(),
                actions, selectionBarListener);
    }

    private void handleSelectionAction(int actionId) {
        final List<Track> selected = adapter.selectedTracks();
        if (selected.isEmpty()) {
            return;
        }
        if (actionId == SEL_PLAY) {
            TrackBatch.play(this, title, selected);
            adapter.clearSelection();
        } else if (actionId == SEL_QUEUE) {
            TrackBatch.enqueue(this, selected);
            adapter.clearSelection();
        } else if (actionId == SEL_DOWNLOAD) {
            TrackBatch.download(this, selected);
            adapter.clearSelection();
        } else if (actionId == SEL_CACHE) {
            TrackBatch.cache(this, selected);
            adapter.clearSelection();
        } else if (actionId == SEL_LIKE) {
            TrackBatch.setLiked(this, selected, true);
            adapter.clearSelection();
        } else if (actionId == SEL_DISLIKE) {
            TrackBatch.setLiked(this, selected, false);
            adapter.clearSelection();
        } else if (actionId == SEL_REMOVE_PLAYLIST) {
            TrackBatch.removeFromPlaylist(this, playlistId, selected, new Runnable() {
                @Override
                public void run() {
                    adapter.clearSelection();
                    loadPlaylist();
                }
            });
        } else if (actionId == SEL_REMOVE_SERVER) {
            removeSelectedFromServerPlaylist(selected);
        } else if (actionId == SEL_MORE) {
            final Track track = selected.get(0);
            int position = -1;
            for (int i = 0; i < tracks.size(); i++) {
                if (tracks.get(i) == track || (track.videoId != null
                        && track.videoId.equals(tracks.get(i).videoId))) {
                    position = i;
                    break;
                }
            }
            adapter.clearSelection();
            if (position < 0) {
                return;
            }
            if (playlistId != null) {
                showPlaylistItemMenu(position);
            } else if (serverPlaylistId != null) {
                showServerItemMenu(position);
            } else {
                TrackActions.show(this, track);
            }
        }
    }

    private void removeSelectedFromServerPlaylist(final List<Track> selected) {
        if (serverPlaylistId == null || serverPlaylistId.startsWith("VLLL")) {
            adapter.clearSelection();
            return;
        }
        subtitleView.setText(R.string.collection_loading);
        io.execute(new Runnable() {
            @Override
            public void run() {
                boolean ok = true;
                try {
                    String id = serverPlaylistId.startsWith("VL")
                            ? serverPlaylistId.substring(2) : serverPlaylistId;
                    for (Track track : selected) {
                        YtMusic.removeFromTvPlaylist(id, track.videoId);
                    }
                } catch (Exception e) {
                    ok = false;
                }
                final boolean success = ok;
                main.post(new Runnable() {
                    @Override
                    public void run() {
                        adapter.clearSelection();
                        if (!success) {
                            subtitleView.setText(R.string.playlist_remove_failed);
                            return;
                        }
                        loadServerPlaylist(serverPlaylistId,
                                getIntent().getStringExtra(EXTRA_SERVER_PLAYLIST_PARAMS));
                    }
                });
            }
        });
    }

    /**
     * Re-reads the collection from its source (pull-to-refresh), with the
     * same dispatch as onCreate: a server-backed screen fetches again and a
     * local one re-reads the repository.
     */
    private void reload() {
        if (loading) {
            refresh.setRefreshing(false);
            return;
        }
        if (playlistId != null) {
            loadPlaylist();
            refresh.setRefreshing(false);
        } else if (serverPlaylistId != null) {
            loadServerPlaylist(serverPlaylistId,
                    getIntent().getStringExtra(EXTRA_SERVER_PLAYLIST_PARAMS));
        } else if (albumId != null) {
            loadAlbum(albumId);
        } else if (getIntent().getStringExtra(EXTRA_CHANNEL_ID) != null) {
            loadChannel(getIntent().getStringExtra(EXTRA_CHANNEL_ID),
                    getIntent().getStringExtra(EXTRA_CHANNEL_PARAMS));
        } else if (getIntent().getStringExtra(EXTRA_ACCOUNT_PARAMS) != null) {
            loadAccountTab(getIntent().getStringExtra(EXTRA_ACCOUNT_PARAMS));
        }
    }

    /** Local playlist row: playback actions plus reorder/remove. */
    private void showPlaylistItemMenu(final int position) {
        if (playlistId == null || position < 0 || position >= tracks.size()) {
            return;
        }
        final Track track = tracks.get(position);
        final java.util.ArrayList<String> labels = new java.util.ArrayList<String>();
        final java.util.ArrayList<Integer> actions = new java.util.ArrayList<Integer>();
        labels.add(getString(R.string.queue_play));
        actions.add(0);
        labels.add(getString(R.string.queue_play_next));
        actions.add(1);
        labels.add(getString(R.string.action_enqueue));
        actions.add(2);
        if (position > 0) {
            labels.add(getString(R.string.queue_move_up));
            actions.add(3);
        }
        if (position < tracks.size() - 1) {
            labels.add(getString(R.string.queue_move_down));
            actions.add(4);
        }
        labels.add(getString(R.string.action_remove_from_playlist));
        actions.add(5);
        labels.add(getString(R.string.queue_more));
        actions.add(6);
        TokenDialogs.options(this,
                track.title != null ? track.title : track.videoId,
                labels.toArray(new String[0]), -1, false,
                new TokenDialogs.OnPick() {
                    @Override
                    public void onPick(int which) {
                        int action = actions.get(which);
                        LibraryRepository repository = AppWiring.library();
                        if (action == 0) {
                            PlaybackService.playNow(new ArrayList<Track>(tracks), position);
                        } else if (action == 1) {
                            PlaybackService.playNext(track);
                        } else if (action == 2) {
                            PlaybackService.enqueue(track);
                            android.widget.Toast.makeText(CollectionActivity.this,
                                    R.string.queue_added, android.widget.Toast.LENGTH_SHORT).show();
                        } else if (action == 3) {
                            if (repository != null) {
                                repository.movePlaylistItem(playlistId, track.videoId, -1);
                            }
                            loadPlaylist();
                        } else if (action == 4) {
                            if (repository != null) {
                                repository.movePlaylistItem(playlistId, track.videoId, 1);
                            }
                            loadPlaylist();
                        } else if (action == 5) {
                            if (repository != null) {
                                repository.removeFromPlaylist(playlistId, track.videoId);
                            }
                            loadPlaylist();
                        } else {
                            TrackActions.show(CollectionActivity.this, track);
                        }
                    }
                });
    }

    /** Server playlist row: playback plus removal from the account list. */
    private void showServerItemMenu(final int position) {
        if (serverPlaylistId == null || position < 0 || position >= tracks.size()) {
            return;
        }
        final Track track = tracks.get(position);
        final boolean canRemove = !serverPlaylistId.startsWith("VLLL");
        final java.util.ArrayList<String> labels = new java.util.ArrayList<String>();
        final java.util.ArrayList<Integer> actions = new java.util.ArrayList<Integer>();
        labels.add(getString(R.string.queue_play));
        actions.add(0);
        labels.add(getString(R.string.queue_play_next));
        actions.add(1);
        labels.add(getString(R.string.action_enqueue));
        actions.add(2);
        if (canRemove) {
            labels.add(getString(R.string.action_remove_from_playlist));
            actions.add(3);
        }
        labels.add(getString(R.string.queue_more));
        actions.add(4);
        TokenDialogs.options(this,
                track.title != null ? track.title : track.videoId,
                labels.toArray(new String[0]), -1, false,
                new TokenDialogs.OnPick() {
                    @Override
                    public void onPick(int which) {
                        int action = actions.get(which);
                        if (action == 0) {
                            PlaybackService.playNow(new ArrayList<Track>(tracks), position);
                        } else if (action == 1) {
                            PlaybackService.playNext(track);
                        } else if (action == 2) {
                            PlaybackService.enqueue(track);
                            android.widget.Toast.makeText(CollectionActivity.this,
                                    R.string.queue_added, android.widget.Toast.LENGTH_SHORT).show();
                        } else if (action == 3) {
                            removeFromServerPlaylist(track);
                        } else {
                            TrackActions.show(CollectionActivity.this, track);
                        }
                    }
                });
    }

    private void showRenameServerPlaylistDialog() {
        if (serverPlaylistId == null) {
            return;
        }
        final android.widget.EditText input = new android.widget.EditText(this);
        input.setSingleLine(true);
        input.setText(title != null ? title : "");
        input.setSelection(input.getText().length());
        TokenDialogs.styleInput(input);
        TokenDialogs.custom(this, getString(R.string.playlist_rename_title),
                input, getString(android.R.string.ok), false,
                new TokenDialogs.OnAction() {
                    @Override
                    public void onClick(TokenDialogs.DialogHandle dialog) {
                        renameServerPlaylist(input.getText().toString().trim());
                    }
                }, true);
    }

    private void showDeleteServerPlaylistDialog() {
        if (serverPlaylistId == null || serverPlaylistId.startsWith("VLLL")
                || serverPlaylistId.startsWith("VLWL")) {
            return;
        }
        TokenDialogs.confirm(this,
                getString(R.string.playlist_delete_title),
                getString(R.string.playlist_delete_confirm,
                        title != null ? title : ""),
                getString(android.R.string.ok), true,
                new TokenDialogs.OnAction() {
                    @Override
                    public void onClick(TokenDialogs.DialogHandle dialog) {
                        deleteServerPlaylist();
                    }
                });
    }

    private void deleteServerPlaylist() {
        if (serverPlaylistId == null) {
            return;
        }
        subtitleView.setText(R.string.collection_loading);
        io.execute(new Runnable() {
            @Override
            public void run() {
                boolean ok = true;
                try {
                    String playlistId = serverPlaylistId.startsWith("VL")
                            ? serverPlaylistId.substring(2) : serverPlaylistId;
                    AccountActions.deletePlaylist(playlistId);
                } catch (Exception e) {
                    ok = false;
                }
                final boolean success = ok;
                main.post(new Runnable() {
                    @Override
                    public void run() {
                        if (isFinishing() || isDestroyed()) {
                            return;
                        }
                        if (!success) {
                            subtitleView.setText(R.string.playlist_delete_failed);
                            return;
                        }
                        android.widget.Toast.makeText(CollectionActivity.this,
                                R.string.playlist_deleted,
                                android.widget.Toast.LENGTH_SHORT).show();
                        finish();
                    }
                });
            }
        });
    }

    /** Long-press on Rename: edit the server playlist's description. */
    private void showDescriptionServerPlaylistDialog() {
        if (serverPlaylistId == null) {
            return;
        }
        final android.widget.EditText input = new android.widget.EditText(this);
        input.setSingleLine(false);
        input.setMinLines(2);
        input.setHint(R.string.playlist_description_hint);
        TokenDialogs.styleInput(input);
        TokenDialogs.custom(this, getString(R.string.playlist_description_title),
                input, getString(android.R.string.ok), false,
                new TokenDialogs.OnAction() {
                    @Override
                    public void onClick(TokenDialogs.DialogHandle dialog) {
                        setServerPlaylistDescription(input.getText().toString());
                    }
                }, true);
    }

    private void setServerPlaylistDescription(final String description) {
        subtitleView.setText(R.string.collection_loading);
        io.execute(new Runnable() {
            @Override
            public void run() {
                boolean ok = true;
                try {
                    String playlistId = serverPlaylistId.startsWith("VL")
                            ? serverPlaylistId.substring(2) : serverPlaylistId;
                    YtMusic.setTvPlaylistDescription(playlistId, description);
                } catch (Exception e) {
                    ok = false;
                }
                final boolean success = ok;
                main.post(new Runnable() {
                    @Override
                    public void run() {
                        subtitleView.setText(success
                                ? R.string.playlist_description_saved
                                : R.string.playlist_rename_failed);
                    }
                });
            }
        });
    }

    private void renameServerPlaylist(final String name) {
        if (name == null || name.isEmpty()) {
            return;
        }
        subtitleView.setText(R.string.collection_loading);
        io.execute(new Runnable() {
            @Override
            public void run() {
                boolean ok = true;
                try {
                    String playlistId = serverPlaylistId.startsWith("VL")
                            ? serverPlaylistId.substring(2) : serverPlaylistId;
                    YtMusic.renameTvPlaylist(playlistId, name);
                } catch (Exception e) {
                    ok = false;
                }
                final boolean success = ok;
                main.post(new Runnable() {
                    @Override
                    public void run() {
                        if (!success) {
                            subtitleView.setText(R.string.playlist_rename_failed);
                            return;
                        }
                        title = name;
                        titleView.setText(title);
                        loadServerPlaylist(serverPlaylistId,
                                getIntent().getStringExtra(EXTRA_SERVER_PLAYLIST_PARAMS));
                    }
                });
            }
        });
    }

    private void removeFromServerPlaylist(final Track track) {
        if (serverPlaylistId == null || serverPlaylistId.startsWith("VLLL")) {
            return;
        }
        subtitleView.setText(R.string.collection_loading);
        io.execute(new Runnable() {
            @Override
            public void run() {
                boolean ok = true;
                try {
                    String playlistId = serverPlaylistId.startsWith("VL")
                            ? serverPlaylistId.substring(2) : serverPlaylistId;
                    YtMusic.removeFromTvPlaylist(playlistId, track.videoId);
                } catch (Exception e) {
                    ok = false;
                }
                final boolean success = ok;
                main.post(new Runnable() {
                    @Override
                    public void run() {
                        if (!success) {
                            subtitleView.setText(R.string.playlist_remove_failed);
                            return;
                        }
                        loadServerPlaylist(serverPlaylistId,
                                getIntent().getStringExtra(EXTRA_SERVER_PLAYLIST_PARAMS));
                    }
                });
            }
        });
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
            refresh.setRefreshing(false);
            render();
            return;
        }
        loading = true;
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
                        loading = false;
                        refresh.setRefreshing(false);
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

    private void loadAccountTab(final String params) {
        subtitleView.setText(R.string.collection_loading);
        if (params == null || params.isEmpty()) {
            refresh.setRefreshing(false);
            render();
            return;
        }
        loading = true;
        io.execute(new Runnable() {
            @Override
            public void run() {
                List<Track> loaded = null;
                Exception failure = null;
                try {
                    loaded = YtMusic.accountTabVideos(params);
                } catch (Exception e) {
                    failure = e;
                }
                final List<Track> result = loaded;
                final Exception error = failure;
                main.post(new Runnable() {
                    @Override
                    public void run() {
                        loading = false;
                        refresh.setRefreshing(false);
                        if (error != null || result == null) {
                            subtitleView.setText(activityError(error));
                            return;
                        }
                        tracks = MusicFilter.filter(result);
                        render();
                    }
                });
            }
        });
    }

    private void loadAlbum(final String browseId) {
        subtitleView.setText(R.string.collection_loading);
        loading = true;
        io.execute(new Runnable() {
            @Override
            public void run() {
                List<Track> loaded = null;
                Exception failure = null;
                try {
                    loaded = YtMusic.musicPlaylist(browseId, null);
                } catch (Exception e) {
                    failure = e;
                }
                final List<Track> result = loaded;
                final Exception error = failure;
                main.post(new Runnable() {
                    @Override
                    public void run() {
                        loading = false;
                        refresh.setRefreshing(false);
                        if (error != null || result == null) {
                            subtitleView.setText(activityError(error));
                            return;
                        }
                        tracks = withAlbumContext(result, browseId);
                        render();
                    }
                });
            }
        });
    }

    /**
     * The album page is the album: its own title is the album tag/context for
     * every track on it. A placeholder title (the raw browse id from a shared
     * link) is not an album name and is skipped.
     */
    private List<Track> withAlbumContext(List<Track> source, String browseId) {
        if (title == null || title.isEmpty() || title.equals(browseId)) {
            return source;
        }
        List<Track> tagged = new ArrayList<Track>(source.size());
        for (Track track : source) {
            tagged.add(track.withAlbum(title));
        }
        return tagged;
    }

    private void loadServerPlaylist(final String browseId, final String params) {
        subtitleView.setText(R.string.collection_loading);
        loading = true;
        io.execute(new Runnable() {
            @Override
            public void run() {
                // Link entry passes the raw list id as the title placeholder;
                // fetch the display name through the same browse endpoint.
                String rawId = browseId.startsWith("VL")
                        ? browseId.substring(2) : browseId;
                final boolean needTitle = title == null || title.equals(rawId);
                String fetchedTitle = null;
                if (needTitle) {
                    try {
                        fetchedTitle = YtMusic.tvPlaylistTitle(rawId);
                    } catch (Exception ignored) {
                        // Keep the placeholder header.
                    }
                }
                List<Track> loaded = null;
                Exception failure = null;
                try {
                    if (browseId.startsWith("VL")) {
                        loaded = YtMusic.tvPlaylistVideos(browseId.substring(2));
                    }
                    if (loaded == null || loaded.isEmpty()) {
                        loaded = YtMusic.musicPlaylist(browseId, params);
                    }
                } catch (Exception e) {
                    failure = e;
                    try {
                        loaded = YtMusic.musicPlaylist(browseId, params);
                        failure = null;
                    } catch (Exception ignored) {
                        // Keep the TV error: it is the reference path.
                    }
                }
                final List<Track> result = loaded;
                final Exception error = failure;
                final String resolvedTitle = fetchedTitle;
                main.post(new Runnable() {
                    @Override
                    public void run() {
                        loading = false;
                        refresh.setRefreshing(false);
                        if (resolvedTitle != null && !resolvedTitle.isEmpty()) {
                            title = resolvedTitle;
                            titleView.setText(title);
                        }
                        if (error != null || result == null) {
                            subtitleView.setText(activityError(error));
                            return;
                        }
                        tracks = browseId.startsWith("VL")
                                ? MusicFilter.filter(result) : result;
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

    /** Foreign playlist/album id that can be copied into the local library. */
    private String addSourceId() {
        return serverPlaylistId != null ? serverPlaylistId : albumId;
    }

    private String savedCacheKey() {
        String sourceId = addSourceId();
        return sourceId != null ? "saved_acct_pl_" + sourceId : null;
    }

    private boolean cachedAccountSaved() {
        String key = savedCacheKey();
        if (key == null) {
            return false;
        }
        SharedPreferences prefs = getSharedPreferences(
                "ylight_settings", MODE_PRIVATE);
        return "1".equals(prefs.getString(key, null));
    }

    private void cacheAccountSaved(boolean saved) {
        String key = savedCacheKey();
        if (key != null) {
            getSharedPreferences("ylight_settings", MODE_PRIVATE)
                    .edit().putString(key, saved ? "1" : "0").apply();
        }
    }

    /** Playlist id for the account like/like target (browse VL prefix stripped). */
    private String playlistTargetId() {
        String sourceId = addSourceId();
        if (sourceId == null) {
            return null;
        }
        if (serverPlaylistId != null && sourceId.startsWith("VL")) {
            return sourceId.substring(2);
        }
        return sourceId;
    }

    private static String normalizePlaylistId(String id) {
        if (id == null) {
            return null;
        }
        return id.startsWith("VL") ? id.substring(2) : id;
    }

    /**
     * Refreshes the saved state from the account library (TV aggregation
     * first, MUSIC library as fallback). Unknown results keep the cache.
     */
    private void refreshAccountSavedState() {
        if (serverPlaylistId == null || refreshingSavedState
                || !LoginManager.isLoggedIn()) {
            return;
        }
        refreshingSavedState = true;
        io.execute(new Runnable() {
            @Override
            public void run() {
                Boolean saved = null;
                try {
                    List<YtMusic.MixCard> cards = YtMusic.tvLibraryPlaylists();
                    if (cards == null || cards.isEmpty()) {
                        cards = YtMusic.libraryPlaylists();
                    }
                    if (cards != null && !cards.isEmpty()) {
                        String target = normalizePlaylistId(serverPlaylistId);
                        saved = Boolean.FALSE;
                        for (YtMusic.MixCard card : cards) {
                            if (target != null
                                    && target.equals(normalizePlaylistId(card.browseId))) {
                                saved = Boolean.TRUE;
                                break;
                            }
                        }
                    }
                } catch (Exception ignored) {
                    saved = null;
                }
                final Boolean result = saved;
                main.post(new Runnable() {
                    @Override
                    public void run() {
                        refreshingSavedState = false;
                        if (result != null && !togglingSaved) {
                            playlistSaved = result.booleanValue();
                            cacheAccountSaved(playlistSaved);
                            render();
                        }
                    }
                });
            }
        });
    }

    private void toggleCurrentPlaylistSaved() {
        final String targetId = playlistTargetId();
        if (targetId == null || tracks.isEmpty() || togglingSaved) {
            return;
        }
        final boolean wantSaved = !playlistSaved;
        togglingSaved = true;
        addButton.setEnabled(false);
        io.execute(new Runnable() {
            @Override
            public void run() {
                boolean success = false;
                try {
                    AccountActions.setPlaylistSaved(targetId, wantSaved);
                    success = true;
                } catch (Exception ignored) {
                    success = false;
                }
                final boolean ok = success;
                main.post(new Runnable() {
                    @Override
                    public void run() {
                        togglingSaved = false;
                        if (ok) {
                            playlistSaved = wantSaved;
                            cacheAccountSaved(playlistSaved);
                        }
                        android.widget.Toast.makeText(CollectionActivity.this,
                                ok ? (wantSaved ? R.string.playlist_added_library
                                        : R.string.playlist_removed_library)
                                        : R.string.playlist_add_library_failed,
                                android.widget.Toast.LENGTH_SHORT).show();
                        render();
                    }
                });
            }
        });
    }

    private void render() {
        adapter.setTracks(tracks);
        boolean hasTracks = !tracks.isEmpty();
        playButton.setVisibility(hasTracks ? View.VISIBLE : View.GONE);
        shuffleButton.setVisibility(hasTracks ? View.VISIBLE : View.GONE);
        boolean canAdd = hasTracks && addSourceId() != null
                && LoginManager.isLoggedIn();
        addButton.setVisibility(canAdd ? View.VISIBLE : View.GONE);
        if (canAdd) {
            addButton.setText(playlistSaved ? R.string.playlist_in_library
                    : R.string.playlist_add_library);
            addButton.setEnabled(!togglingSaved);
        }
        cacheAll.setVisibility(!tracks.isEmpty()
                ? View.VISIBLE : View.GONE);
        renameButton.setVisibility(serverPlaylistId != null
                && !serverPlaylistId.startsWith("VLLL") ? View.VISIBLE : View.GONE);
        deleteButton.setVisibility(serverPlaylistId != null
                && !serverPlaylistId.startsWith("VLLL")
                && !serverPlaylistId.startsWith("VLWL") ? View.VISIBLE : View.GONE);
        shareButton.setVisibility(canShareCollection() ? View.VISIBLE : View.GONE);
        if (tracks.isEmpty()) {
            subtitleView.setText(R.string.collection_empty);
            return;
        }
        subtitleView.setText(getString(R.string.collection_count, tracks.size()));
    }

    /** Any collection with tracks can be shared (link when it has one, else export). */
    private boolean canShareCollection() {
        return !tracks.isEmpty()
                && (albumId != null || playlistId != null || serverPlaylistId != null);
    }

    /** Album / YouTube playlist modes share the link; a local playlist exports CSV. */
    private void shareCollection() {
        if (playlistId != null && albumId == null && serverPlaylistId == null) {
            exportLocalPlaylist();
            return;
        }
        String listId = albumId != null ? albumId
                : serverPlaylistId != null && serverPlaylistId.startsWith("VL")
                ? serverPlaylistId.substring(2)
                : serverPlaylistId != null ? serverPlaylistId : playlistId;
        Intent send = new Intent(Intent.ACTION_SEND)
                .setType("text/plain")
                .putExtra(Intent.EXTRA_TEXT,
                        "https://music.youtube.com/playlist?list=" + listId);
        try {
            startActivity(Intent.createChooser(send, getString(R.string.action_share)));
        } catch (RuntimeException e) {
            android.widget.Toast.makeText(this,
                    R.string.share_failed, android.widget.Toast.LENGTH_SHORT).show();
        }
    }

    /** Exports the local playlist's tracks as a CSV file and shares it. */
    private void exportLocalPlaylist() {
        if (tracks.isEmpty()) {
            return;
        }
        try {
            String csv = com.ylight.app.library.PlaylistExport.toCsv(
                    new ArrayList<Track>(tracks));
            File dir = new File(getCacheDir(), "share");
            //noinspection ResultOfMethodCallIgnored
            dir.mkdirs();
            String safeName = title != null
                    ? title.replaceAll("[^\\p{L}\\p{N} _-]", "").trim() : "playlist";
            if (safeName.isEmpty()) {
                safeName = "playlist";
            }
            File file = new File(dir, safeName + ".csv");
            java.io.FileOutputStream out = new java.io.FileOutputStream(file);
            out.write(csv.getBytes(java.nio.charset.StandardCharsets.UTF_8));
            out.close();
            android.net.Uri uri = androidx.core.content.FileProvider.getUriForFile(
                    this, getPackageName() + ".files", file);
            Intent send = new Intent(Intent.ACTION_SEND)
                    .setType("text/csv")
                    .putExtra(Intent.EXTRA_STREAM, uri)
                    .addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
            startActivity(Intent.createChooser(send, getString(R.string.action_share)));
        } catch (Exception e) {
            android.widget.Toast.makeText(this,
                    R.string.share_failed, android.widget.Toast.LENGTH_SHORT).show();
        }
    }

    private static List<Track> toTracks(List<LibraryRepository.Item> items) {
        return com.ylight.app.library.LibraryTracks.of(items);
    }
}
