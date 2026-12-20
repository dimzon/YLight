package com.ylight.app.ui;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.TextView;

import com.ylight.app.AppWiring;
import com.ylight.app.Design;
import com.ylight.app.Fonts;
import com.ylight.app.R;
import com.ylight.app.Themes;
import com.ylight.app.cache.CacheJob;
import com.ylight.app.cache.CacheManager;
import com.ylight.app.download.DownloadJob;
import com.ylight.app.download.DownloadedFile;
import com.ylight.app.download.DownloadsModel;
import com.ylight.app.innertube.Track;
import com.ylight.app.player.DownloadService;

import java.util.ArrayList;
import java.util.List;

/**
 * Downloads manager: filters/counters over active pinned downloads, the
 * automatic-cache queue and completed files, with pause/resume/cancel/retry
 * and bulk delete actions. Completed rows play the downloaded local track.
 */
public final class DownloadsActivity extends Activity {

    private static final String EXTRA_NAV_TAB = "navTab";
    private static final int SEL_PLAY = 1;
    private static final int SEL_PAUSE = 2;
    private static final int SEL_RESUME = 3;
    private static final int SEL_RETRY = 4;
    private static final int SEL_CANCEL = 5;
    private static final int SEL_DELETE = 6;
    private static final int SEL_MORE = 7;

    private final Handler main = new Handler(Looper.getMainLooper());
    private final Runnable refreshTick = new Runnable() {
        @Override
        public void run() {
            refreshNow();
            main.postDelayed(this, 700);
        }
    };

    private DownloadsAdapter adapter;
    private SelectionBar selectionBar;
    private SelectionBar.Listener selectionBarListener;
    private TextView subtitleView;
    private LinearLayout filterLayout;
    private final TextView[] filterTabs = new TextView[4];
    private ListView listView;
    private PullToRefreshLayout refresh;
    private MiniPlayerBar miniPlayer;
    private int filter = DownloadsModel.FILTER_ALL;
    private DownloadsModel.Snapshot snapshot = new DownloadsModel.Snapshot(
            DownloadsModel.FILTER_ALL, new ArrayList<DownloadsModel.Entry>(),
            0, 0, 0, 0);

    @Override
    protected void attachBaseContext(Context base) {
        super.attachBaseContext(Themes.wrap(base));
    }

    public static Intent intent(Context context, int navTab) {
        return new Intent(context, DownloadsActivity.class)
                .putExtra(EXTRA_NAV_TAB, navTab);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        AppWiring.init(this);
        Themes.apply(this);
        AppWiring.applyOrientation(this);
        setContentView(R.layout.activity_downloads);
        BackButton.bind(this);
        miniPlayer = new MiniPlayerBar(this, findViewById(R.id.mini_player));
        new TabBar(this, findViewById(R.id.tab_bar), new TabBar.Listener() {
            @Override
            public void onTabSelected(int index) {
                TabBar.openMainTab(DownloadsActivity.this, index);
            }
        }).setActive(getIntent().getIntExtra(EXTRA_NAV_TAB, -1));

        subtitleView = findViewById(R.id.downloads_subtitle);
        selectionBar = findViewById(R.id.selection_bar);
        filterLayout = findViewById(R.id.downloads_filters);
        refresh = findViewById(R.id.downloads_refresh);
        listView = findViewById(R.id.downloads_list);
        adapter = new DownloadsAdapter(this);
        listView.setAdapter(adapter);
        refresh.setOnRefreshListener(new PullToRefreshLayout.OnRefreshListener() {
            @Override
            public void onRefresh() {
                refreshNow();
                refresh.setRefreshing(false);
            }
        });
        buildFilterTabs();
        adapter.setOnSelectionListener(new DownloadsAdapter.OnSelectionListener() {
            @Override
            public void onSelectionChanged() {
                updateSelectionBar();
            }
        });
        adapter.setOnEntryClick(new DownloadsAdapter.OnEntryClick() {
            @Override
            public void onEntryClick(DownloadsModel.Entry entry) {
                playCompleted(entry);
            }
        });
        adapter.setOnEntryLongClick(new DownloadsAdapter.OnEntryLongClick() {
            @Override
            public void onEntryLongClick(DownloadsModel.Entry entry) {
                showEntryMenu(entry);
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
        refreshNow();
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
    protected void onResume() {
        super.onResume();
        main.removeCallbacks(refreshTick);
        main.post(refreshTick);
    }

    @Override
    protected void onPause() {
        main.removeCallbacks(refreshTick);
        super.onPause();
    }

    @Override
    public void onBackPressed() {
        if (adapter != null && adapter.isSelectionMode()) {
            adapter.clearSelection();
            return;
        }
        super.onBackPressed();
    }

    private void buildFilterTabs() {
        int[] filters = {
                DownloadsModel.FILTER_ALL,
                DownloadsModel.FILTER_ACTIVE,
                DownloadsModel.FILTER_DONE,
                DownloadsModel.FILTER_FAILED
        };
        for (int i = 0; i < filters.length; i++) {
            final int value = filters[i];
            TextView tab = new TextView(this);
            tab.setTextSize(android.util.TypedValue.COMPLEX_UNIT_SP, 12.5f);
            tab.setTypeface(Fonts.bold(this));
            tab.setSingleLine(true);
            tab.setPadding(dp(12), dp(7), dp(12), dp(7));
            LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.WRAP_CONTENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT);
            lp.rightMargin = dp(8);
            tab.setLayoutParams(lp);
            tab.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (filter != value) {
                        filter = value;
                        adapter.clearSelection();
                        refreshNow();
                    }
                }
            });
            filterTabs[i] = tab;
            filterLayout.addView(tab);
        }
    }

    private void updateFilterTabs(DownloadsModel.Snapshot snap) {
        int accent = Themes.accentColor(this);
        String[] labels = {
                getString(R.string.downloads_filter_all, snap.countAll),
                getString(R.string.downloads_filter_active, snap.countActive),
                getString(R.string.downloads_filter_done, snap.countDone),
                getString(R.string.downloads_filter_failed, snap.countFailed)
        };
        int[] filters = {
                DownloadsModel.FILTER_ALL,
                DownloadsModel.FILTER_ACTIVE,
                DownloadsModel.FILTER_DONE,
                DownloadsModel.FILTER_FAILED
        };
        for (int i = 0; i < filterTabs.length; i++) {
            TextView tab = filterTabs[i];
            boolean active = filters[i] == filter;
            tab.setText(labels[i]);
            GradientDrawable bg = new GradientDrawable();
            bg.setCornerRadius(dp(999));
            if (active) {
                bg.setColor(accent);
                tab.setTextColor(Design.onColor(accent));
            } else {
                bg.setColor(Design.withAlpha(accent, 0x1F));
                tab.setTextColor(accent);
            }
            tab.setBackground(bg);
        }
    }

    private void refreshNow() {
        if (AppWiring.downloaded() != null) {
            AppWiring.downloaded().refresh();
        }
        List<DownloadJob> jobs = DownloadService.jobs();
        List<CacheJob> cacheJobs = CacheManager.jobs();
        List<DownloadedFile> downloaded = AppWiring.downloaded() != null
                ? AppWiring.downloaded().list()
                : new ArrayList<DownloadedFile>();
        snapshot = DownloadsModel.build(jobs, cacheJobs, downloaded, filter);
        updateFilterTabs(snapshot);
        if (snapshot.countAll == 0) {
            subtitleView.setText(R.string.downloads_empty);
        } else {
            subtitleView.setText(getString(R.string.downloads_summary,
                    snapshot.countActive, snapshot.countDone, snapshot.countFailed));
        }
        // Rebuilding rows every tick would cancel a long-press gesture (and
        // rebind finished rows for nothing); only push when content changed.
        if (!adapter.isSelectionMode() && !sameEntries(adapter, snapshot.entries)) {
            adapter.setEntries(snapshot.entries);
        }
    }

    private static boolean sameEntries(DownloadsAdapter adapter,
                                       List<DownloadsModel.Entry> next) {
        if (adapter.getCount() != next.size()) {
            return false;
        }
        for (int i = 0; i < next.size(); i++) {
            DownloadsModel.Entry a = adapter.getItem(i);
            DownloadsModel.Entry b = next.get(i);
            if (a.kind != b.kind
                    || a.headerSection != b.headerSection
                    || a.headerCount != b.headerCount
                    || a.state() != b.state()
                    || a.writtenBytes() != b.writtenBytes()
                    || a.totalBytes() != b.totalBytes()
                    || a.sizeBytes != b.sizeBytes) {
                return false;
            }
            String ka = a.selectionKey();
            String kb = b.selectionKey();
            if (ka == null ? kb != null : !ka.equals(kb)) {
                return false;
            }
            if (!same(a.title(), b.title()) || !same(a.author(), b.author())
                    || !same(a.error(), b.error())
                    || !same(a.thumbnailUrl(), b.thumbnailUrl())) {
                return false;
            }
        }
        return true;
    }

    private static boolean same(String a, String b) {
        return a == null ? b == null : a.equals(b);
    }

    private void updateSelectionBar() {
        if (selectionBar == null || adapter == null) {
            return;
        }
        int count = adapter.selectedCount();
        if (count == 0) {
            selectionBar.render(0, 0, false, null, null);
            return;
        }
        List<DownloadsModel.Entry> selected = adapter.selectedEntries();
        boolean hasPlayable = false;
        boolean hasPausable = false;
        boolean hasResumable = false;
        boolean hasRetryable = false;
        boolean hasCancelable = false;
        boolean hasCompleted = false;
        for (DownloadsModel.Entry entry : selected) {
            if (entry.isCompleted()) {
                hasPlayable = true;
                hasCompleted = true;
                continue;
            }
            if (!entry.isJob()) {
                continue;
            }
            hasCancelable = true;
            int state = entry.state();
            if (state == DownloadJob.STATE_QUEUED
                    || state == DownloadJob.STATE_RUNNING) {
                hasPausable = true;
            } else if (state == DownloadJob.STATE_PAUSED) {
                hasResumable = true;
            } else if (state == DownloadJob.STATE_FAILED) {
                hasRetryable = true;
            }
        }
        List<SelectionBar.Action> actions = new ArrayList<SelectionBar.Action>();
        if (hasPlayable) {
            actions.add(new SelectionBar.Action(SEL_PLAY,
                    getString(R.string.selection_play)));
        }
        if (hasPausable) {
            actions.add(new SelectionBar.Action(SEL_PAUSE,
                    getString(R.string.cache_pause)));
        }
        if (hasResumable) {
            actions.add(new SelectionBar.Action(SEL_RESUME,
                    getString(R.string.cache_resume)));
        }
        if (hasRetryable) {
            actions.add(new SelectionBar.Action(SEL_RETRY,
                    getString(R.string.downloads_action_retry)));
        }
        if (hasCancelable) {
            actions.add(new SelectionBar.Action(SEL_CANCEL,
                    getString(R.string.downloads_action_cancel), true));
        }
        if (hasCompleted) {
            actions.add(new SelectionBar.Action(SEL_DELETE,
                    getString(R.string.action_delete_download), true));
        }
        if (count == 1 && hasCompleted) {
            actions.add(new SelectionBar.Action(SEL_MORE,
                    getString(R.string.queue_more)));
        }
        selectionBar.render(count, adapter.selectableCount(), adapter.allSelected(),
                actions, selectionBarListener);
    }

    private void handleSelectionAction(int actionId) {
        List<DownloadsModel.Entry> selected = adapter.selectedEntries();
        if (selected.isEmpty()) {
            return;
        }
        if (actionId == SEL_PLAY) {
            List<Track> tracks = completedTracks(selected);
            if (!tracks.isEmpty()) {
                TrackBatch.play(this, getString(R.string.library_downloads), tracks);
            }
            adapter.clearSelection();
        } else if (actionId == SEL_PAUSE) {
            for (DownloadsModel.Entry entry : selected) {
                if (entry.downloadJob != null && entry.state() != DownloadJob.STATE_PAUSED
                        && entry.state() != DownloadJob.STATE_FAILED) {
                    DownloadService.pause(this, entry.downloadJob.videoId);
                } else if (entry.cacheJob != null
                        && entry.state() != CacheJob.STATE_PAUSED
                        && entry.state() != CacheJob.STATE_FAILED) {
                    CacheManager.pauseJob(entry.cacheJob);
                }
            }
            adapter.clearSelection();
            refreshSoon();
        } else if (actionId == SEL_RESUME) {
            for (DownloadsModel.Entry entry : selected) {
                if (entry.downloadJob != null
                        && entry.state() == DownloadJob.STATE_PAUSED) {
                    DownloadService.resume(this, entry.downloadJob.videoId);
                } else if (entry.cacheJob != null
                        && entry.state() == CacheJob.STATE_PAUSED) {
                    CacheManager.resumeJob(entry.cacheJob);
                }
            }
            adapter.clearSelection();
            refreshSoon();
        } else if (actionId == SEL_RETRY) {
            for (DownloadsModel.Entry entry : selected) {
                if (entry.downloadJob != null
                        && entry.state() == DownloadJob.STATE_FAILED) {
                    DownloadService.resume(this, entry.downloadJob.videoId);
                } else if (entry.cacheJob != null
                        && entry.state() == CacheJob.STATE_FAILED) {
                    CacheManager.resumeJob(entry.cacheJob);
                }
            }
            adapter.clearSelection();
            refreshSoon();
        } else if (actionId == SEL_CANCEL) {
            for (DownloadsModel.Entry entry : selected) {
                if (entry.downloadJob != null) {
                    DownloadService.cancel(this, entry.downloadJob.videoId);
                } else if (entry.cacheJob != null) {
                    CacheManager.cancelJob(entry.cacheJob);
                }
            }
            adapter.clearSelection();
            refreshSoon();
        } else if (actionId == SEL_DELETE) {
            List<String> paths = new ArrayList<String>();
            for (DownloadsModel.Entry entry : selected) {
                if (entry.isCompleted() && entry.downloaded != null) {
                    paths.add(entry.downloaded.filePath);
                }
            }
            TrackBatch.removeDownloadFiles(this, paths, new Runnable() {
                @Override
                public void run() {
                    adapter.clearSelection();
                    refreshNow();
                }
            });
        } else if (actionId == SEL_MORE) {
            adapter.clearSelection();
            if (!selected.isEmpty()) {
                DownloadsModel.Entry entry = selected.get(0);
                Track track = toTrack(entry);
                if (track != null) {
                    String path = entry.downloaded != null
                            ? entry.downloaded.filePath : null;
                    TrackActions.showDownloaded(this, track, path, new Runnable() {
                        @Override
                        public void run() {
                            refreshNow();
                        }
                    });
                }
            }
        }
    }

    /** Long-press context menu: track actions for completed files, job actions otherwise. */
    private void showEntryMenu(final DownloadsModel.Entry entry) {
        if (entry == null || entry.isHeader()) {
            return;
        }
        final String title = entry.title() != null ? entry.title() : entry.videoId();
        if (entry.isCompleted()) {
            Track track = toTrack(entry);
            if (track != null) {
                String path = entry.downloaded != null
                        ? entry.downloaded.filePath : null;
                TrackActions.showDownloaded(this, track, path, new Runnable() {
                    @Override
                    public void run() {
                        adapter.clearSelection();
                        refreshNow();
                    }
                });
            }
            return;
        }
        if (!entry.isJob()) {
            return;
        }
        final List<String> labels = new ArrayList<String>();
        final List<Integer> actions = new ArrayList<Integer>();
        int state = entry.state();
        if (state == DownloadJob.STATE_QUEUED || state == DownloadJob.STATE_RUNNING) {
            labels.add(getString(R.string.cache_pause));
            actions.add(SEL_PAUSE);
        } else if (state == DownloadJob.STATE_PAUSED) {
            labels.add(getString(R.string.cache_resume));
            actions.add(SEL_RESUME);
        } else if (state == DownloadJob.STATE_FAILED) {
            labels.add(getString(R.string.downloads_action_retry));
            actions.add(SEL_RETRY);
        }
        labels.add(getString(R.string.downloads_action_cancel));
        actions.add(SEL_CANCEL);
        TokenDialogs.options(this, title, labels.toArray(new String[0]), -1, false,
                new TokenDialogs.OnPick() {
                    @Override
                    public void onPick(int which) {
                        int action = actions.get(which);
                        if (action == SEL_PAUSE) {
                            if (entry.downloadJob != null) {
                                DownloadService.pause(DownloadsActivity.this,
                                        entry.downloadJob.videoId);
                            } else if (entry.cacheJob != null) {
                                CacheManager.pauseJob(entry.cacheJob);
                            }
                        } else if (action == SEL_RESUME || action == SEL_RETRY) {
                            if (entry.downloadJob != null) {
                                DownloadService.resume(DownloadsActivity.this,
                                        entry.downloadJob.videoId);
                            } else if (entry.cacheJob != null) {
                                CacheManager.resumeJob(entry.cacheJob);
                            }
                        } else if (action == SEL_CANCEL) {
                            if (entry.downloadJob != null) {
                                DownloadService.cancel(DownloadsActivity.this,
                                        entry.downloadJob.videoId);
                            } else if (entry.cacheJob != null) {
                                CacheManager.cancelJob(entry.cacheJob);
                            }
                        }
                        refreshSoon();
                    }
                });
    }

    private void refreshSoon() {
        if (main != null) {
            main.postDelayed(new Runnable() {
                @Override
                public void run() {
                    refreshNow();
                }
            }, 350);
        }
    }

    private List<Track> completedTracks(List<DownloadsModel.Entry> entries) {
        List<Track> out = new ArrayList<Track>();
        for (DownloadsModel.Entry entry : entries) {
            Track track = toTrack(entry);
            if (track != null) {
                out.add(track);
            }
        }
        return out;
    }

    private static Track toTrack(DownloadsModel.Entry entry) {
        if (entry.downloaded == null) {
            return null;
        }
        DownloadedFile file = entry.downloaded;
        return new Track(file.videoId, file.title, file.author,
                file.durationText(), AppWiring.downloaded().track(file).thumbnailUrl,
                file.album);
    }

    private void playCompleted(DownloadsModel.Entry clicked) {
        if (clicked == null || clicked.downloaded == null) {
            return;
        }
        List<Track> tracks = new ArrayList<Track>();
        int index = -1;
        for (DownloadsModel.Entry entry : snapshot.entries) {
            if (!entry.isCompleted()) {
                continue;
            }
            Track track = toTrack(entry);
            if (track == null) {
                continue;
            }
            if (entry.downloaded.videoId != null
                    && entry.downloaded.videoId.equals(clicked.downloaded.videoId)) {
                index = tracks.size();
            }
            tracks.add(track);
        }
        if (index < 0 || index >= tracks.size()) {
            return;
        }
        PlayPrompt.play(this, tracks.get(index), tracks, index);
    }

    private int dp(float value) {
        return Math.round(value * getResources().getDisplayMetrics().density);
    }
}
