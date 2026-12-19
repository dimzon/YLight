package com.ylight.app.ui;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ListView;
import android.widget.TextView;

import com.ylight.app.AppWiring;
import com.ylight.app.R;
import com.ylight.app.Themes;
import com.ylight.app.innertube.Track;
import com.ylight.app.library.LibraryActions;
import com.ylight.app.library.LibraryModel;
import com.ylight.app.library.LibraryRepository;
import com.ylight.app.player.PlaybackService;

import java.util.ArrayList;
import java.util.List;

/**
 * Full list of one library section (the "All" card on a library shelf):
 * the same rows, click resolution and dialogs as the library tab, in a
 * plain scrolling list. Shares the tab's presenter - this activity is
 * attached as its view while in front, and the tab is re-attached (and
 * refreshed) when this screen goes away.
 */
public final class LibrarySectionActivity extends Activity
        implements LibraryPresenter.View {
    @Override
    protected void attachBaseContext(android.content.Context base) {
        super.attachBaseContext(Themes.wrap(base));
    }

    private static final String EXTRA_SECTION = "sectionIndex";

    /** Set by the library tab before launching; presenter is process-wide. */
    static LibraryPresenter pendingPresenter;
    static LibraryPresenter.View pendingTabView;

    public static Intent intent(Context context, int sectionIndex, String title) {
        return new Intent(context, LibrarySectionActivity.class)
                .putExtra(EXTRA_SECTION, sectionIndex)
                .putExtra("title", title);
    }

    private LibraryPresenter presenter;
    private TrackAdapter adapter;
    private SelectionBar selectionBar;
    private SelectionBar.Listener selectionBarListener;
    private boolean downloadsSection;
    private TextView titleView;
    private MiniPlayerBar miniPlayer;
    private PullToRefreshLayout refresh;
    private int sectionIndex;
    private static final int SEL_PLAY = 1;
    private static final int SEL_QUEUE = 2;
    private static final int SEL_DOWNLOAD = 3;
    private static final int SEL_CACHE = 4;
    private static final int SEL_LIKE = 5;
    private static final int SEL_DISLIKE = 6;
    private static final int SEL_DELETE_DOWNLOAD = 7;
    private static final int SEL_MORE = 8;
    /** Flat model positions of the rows currently shown, in list order. */
    private List<Integer> positions = new ArrayList<Integer>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Themes.apply(this);
        setContentView(R.layout.activity_library_section);
        BackButton.bind(this);
        miniPlayer = new MiniPlayerBar(this, findViewById(R.id.mini_player));
        new TabBar(this, findViewById(R.id.tab_bar), new TabBar.Listener() {
            @Override
            public void onTabSelected(int index) {
                TabBar.openMainTab(LibrarySectionActivity.this, index);
            }
        }).setActive(TabBar.TAB_LIBRARY);

        titleView = findViewById(R.id.library_section_title);
        ListView list = findViewById(R.id.library_section_list);
        adapter = new TrackAdapter(this);
        list.setAdapter(adapter);
        selectionBar = findViewById(R.id.selection_bar);
        adapter.setOnSelectionListener(new TrackAdapter.OnSelectionListener() {
            @Override
            public void onSelectionChanged(int count, boolean active) {
                updateSelectionBar();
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
        refresh = findViewById(R.id.library_section_refresh);
        refresh.setOnRefreshListener(new PullToRefreshLayout.OnRefreshListener() {
            @Override
            public void onRefresh() {
                presenter.reload();
            }
        });

        sectionIndex = getIntent().getIntExtra(EXTRA_SECTION, -1);
        String title = getIntent().getStringExtra("title");
        if (title != null) {
            titleView.setText(title);
        }

        presenter = pendingPresenter;
        if (presenter == null) {
            finish();
            return;
        }
        presenter.attach(this);

        list.setOnItemClickListener(new android.widget.AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(android.widget.AdapterView<?> parent, View v,
                                    int position, long id) {
                if (position >= 0 && position < positions.size()) {
                    presenter.onClick(positions.get(position));
                }
            }
        });
        adapter.setOnTrackLongClick(new TrackAdapter.OnTrackLongClick() {
            @Override
            public void onLongClick(Track track, int position) {
                if (position >= 0 && position < positions.size()) {
                    presenter.onLongClick(track, positions.get(position));
                }
            }
        });

        presenter.refresh();
    }

    @Override
    protected void onStart() {
        super.onStart();
        if (miniPlayer != null) {
            miniPlayer.start();
        }
    }

    @Override
    protected void onStop() {
        if (miniPlayer != null) {
            miniPlayer.stop();
        }
        super.onStop();
    }

    @Override
    protected void onDestroy() {
        if (presenter != null && pendingTabView != null) {
            presenter.attach(pendingTabView);
            presenter.refresh();
        }
        super.onDestroy();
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
        if (downloadsSection) {
            actions.add(new SelectionBar.Action(SEL_DELETE_DOWNLOAD,
                    getString(R.string.action_delete_download), true));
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
            TrackBatch.play(this, titleView.getText().toString(), selected);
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
        } else if (actionId == SEL_DELETE_DOWNLOAD) {
            TrackBatch.removeDownloads(this, selected, new Runnable() {
                @Override
                public void run() {
                    adapter.clearSelection();
                    presenter.refresh();
                }
            });
        } else if (actionId == SEL_MORE) {
            final Track track = selected.get(0);
            adapter.clearSelection();
            if (downloadsSection) {
                TrackActions.show(this, track, null, track.videoId, new Runnable() {
                    @Override
                    public void run() {
                        presenter.refresh();
                    }
                });
            } else {
                TrackActions.show(this, track);
            }
        }
    }

    // -------------------------------------------------------- presenter view

    @Override
    public LibraryModel.Labels labels(int videoCount, int channelCount) {
        return new LibraryModel.Labels(
                getString(R.string.library_downloads),
                getString(R.string.library_liked),
                getString(R.string.library_history),
                getString(R.string.playlists_title),
                getString(R.string.library_new_playlist),
                getString(R.string.library_account),
                getString(R.string.library_feed_count, videoCount, channelCount),
                getString(R.string.library_server_playlists),
                getString(R.string.library_music));
    }

    @Override
    public void showModel(LibraryModel model) {
        List<LibraryModel.Section> shelves = model.sections();
        if (sectionIndex < 0 || sectionIndex >= shelves.size()) {
            finish();
            return;
        }
        LibraryModel.Section section = shelves.get(sectionIndex);
        String sectionName = sectionTitle(section);
        titleView.setText(sectionName);
        downloadsSection = getString(R.string.library_downloads).equals(sectionName);
        positions = new ArrayList<Integer>(section.positions);
        List<LibraryModel.Row> rows = new ArrayList<LibraryModel.Row>();
        for (int position : positions) {
            rows.add(model.row(position));
        }
        adapter.setTracks(LibraryPresenter.toRows(rows));
    }

    private String sectionTitle(LibraryModel.Section section) {
        switch (section.kind) {
            case CHANNELS:
                return getString(R.string.library_channels);
            case FEED_VIDEOS:
                return getString(R.string.library_feed_videos);
            default:
                return section.title;
        }
    }

    // Status lines belong to the tab behind this screen; the section
    // title above the list already says where the user is.
    @Override
    public void showStatusResource(int resId, Object... args) {
    }

    @Override
    public void showStatusText(String text) {
    }

    @Override
    public void showLoadError(String message) {
    }

    @Override
    public void showCreatePlaylistDialog() {
        LibraryDialogs.showCreatePlaylistDialog(this, presenter);
    }

    @Override
    public void showPlaylistMenu(String playlistId, String title) {
        LibraryDialogs.showPlaylistMenu(this, presenter, playlistId, title);
    }

    @Override
    public void showRenamePlaylistDialog(String playlistId, String currentName) {
        LibraryDialogs.showRenamePlaylistDialog(this, presenter,
                playlistId, currentName);
    }

    @Override
    public void showDeletePlaylistDialog(String playlistId, String title) {
        LibraryDialogs.showDeletePlaylistDialog(this, presenter, playlistId, title);
    }

    @Override
    public void openPlaylist(String playlistId, String title) {
        startActivity(CollectionActivity.playlistIntent(this, playlistId, title,
                TabBar.TAB_LIBRARY));
    }

    @Override
    public void openServerPlaylist(String browseId, String params, String title) {
        startActivity(CollectionActivity.serverPlaylistIntent(
                this, browseId, params, title, TabBar.TAB_LIBRARY));
    }

    @Override
    public void playMusicMix(Track track, String playlistId) {
        PlaybackService.requestMusicMix(this, track, playlistId);
    }

    @Override
    public void openChannel(String channelId, String params, String title) {
        startActivity(CollectionActivity.channelIntent(this, channelId, params, title,
                TabBar.TAB_LIBRARY));
    }

    @Override
    public void openAccountTab(String params, String title) {
        startActivity(CollectionActivity.accountTabIntent(this, params, title,
                TabBar.TAB_LIBRARY));
    }

    @Override
    public void showTrackActions(Track track) {
        TrackActions.show(this, track);
    }

    @Override
    public void play(List<Track> tracks, int startIndex) {
        if (tracks == null || startIndex < 0 || startIndex >= tracks.size()) {
            return;
        }
        PlayPrompt.play(this, tracks.get(startIndex), tracks, startIndex);
    }

    @Override
    public void setRefreshing(boolean refreshing) {
        refresh.setRefreshing(refreshing);
    }
}
