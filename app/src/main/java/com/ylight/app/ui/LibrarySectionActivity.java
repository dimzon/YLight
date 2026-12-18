package com.ylight.app.ui;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ListView;
import android.widget.TextView;

import com.ylight.app.R;
import com.ylight.app.Themes;
import com.ylight.app.innertube.Track;
import com.ylight.app.library.LibraryModel;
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
    private TextView titleView;
    private MiniPlayerBar miniPlayer;
    private PullToRefreshLayout refresh;
    private int sectionIndex;
    /** Flat model positions of the rows currently shown, in list order. */
    private List<Integer> positions = new ArrayList<Integer>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setTheme(Themes.accentThemeRes(this));
        getWindow().setStatusBarColor(Themes.statusBarColor(this));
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
        titleView.setText(sectionTitle(section));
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
