package com.ylight.app.ui;

import android.app.Activity;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.ylight.app.AppWiring;
import com.ylight.app.Fonts;
import com.ylight.app.ImageLoader;
import com.ylight.app.R;
import com.ylight.app.Themes;
import com.ylight.app.innertube.Track;
import com.ylight.app.library.LibraryModel;
import com.ylight.app.player.PlaybackService;

import java.util.List;

/**
 * Library view: one horizontal shelf per section, like Home - a header
 * and a scrolling row of cards, with a trailing "All" card opening the
 * section's full list in a new window. All model building, section
 * grouping and click resolution live in {@link LibraryPresenter} /
 * {@link LibraryModel}; this class only renders cards and dialogs.
 */
public final class LibraryTab implements LibraryPresenter.View {

    /** Cards shown inline per shelf before the trailing "All" card. */
    private static final int SHELF_PREVIEW = 8;

    private final Activity activity;
    private final View view;
    private final TextView status;
    private final LinearLayout sections;
    private final PullToRefreshLayout refresh;
    private final LibraryPresenter presenter;
    private LibraryModel lastModel;
    private final boolean wide;

    public LibraryTab(Activity activity) {
        this.activity = activity;
        wide = activity.getResources().getConfiguration().screenWidthDp >= 600;
        view = LayoutInflater.from(activity).inflate(R.layout.library_tab, null);
        status = view.findViewById(R.id.library_status);
        sections = view.findViewById(R.id.library_sections);
        refresh = view.findViewById(R.id.library_refresh);
        presenter = new LibraryPresenter(this, AppWiring.library());
        refresh.setOnRefreshListener(new PullToRefreshLayout.OnRefreshListener() {
            @Override
            public void onRefresh() {
                presenter.reload();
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
    public void showModel(LibraryModel model) {
        lastModel = model;
        renderShelves(model);
    }

    /**
     * Opens a library section as a full list screen, or returns false when it
     * has no rows (e.g. liked/playlists empty).
     */
    public boolean openSectionByTitle(String title) {
        presenter.refresh();
        if (lastModel == null || title == null) {
            return false;
        }
        List<LibraryModel.Section> shelves = lastModel.sections();
        for (int i = 0; i < shelves.size(); i++) {
            LibraryModel.Section section = shelves.get(i);
            if (title.equals(section.title)) {
                openSection(i, sectionTitle(section));
                return true;
            }
        }
        return false;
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
        LibraryDialogs.showCreatePlaylistDialog(activity, presenter);
    }

    @Override
    public void showPlaylistMenu(String playlistId, String title) {
        LibraryDialogs.showPlaylistMenu(activity, presenter, playlistId, title);
    }

    @Override
    public void showRenamePlaylistDialog(String playlistId, String currentName) {
        LibraryDialogs.showRenamePlaylistDialog(activity, presenter,
                playlistId, currentName);
    }

    @Override
    public void showDeletePlaylistDialog(String playlistId, String title) {
        LibraryDialogs.showDeletePlaylistDialog(activity, presenter, playlistId, title);
    }

    @Override
    public void openPlaylist(String playlistId, String title) {
        activity.startActivity(CollectionActivity.playlistIntent(activity, playlistId, title,
                TabBar.TAB_LIBRARY));
    }

    @Override
    public void openServerPlaylist(String browseId, String params, String title) {
        activity.startActivity(CollectionActivity.serverPlaylistIntent(
                activity, browseId, params, title, TabBar.TAB_LIBRARY));
    }

    @Override
    public void playMusicMix(Track track, String playlistId) {
        PlaybackService.requestMusicMix(activity, track, playlistId);
    }

    @Override
    public void openChannel(String channelId, String params, String title) {
        activity.startActivity(CollectionActivity.channelIntent(
                activity, channelId, params, title, TabBar.TAB_LIBRARY));
    }

    @Override
    public void openAccountTab(String params, String title) {
        activity.startActivity(CollectionActivity.accountTabIntent(activity, params, title,
                TabBar.TAB_LIBRARY));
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

    @Override
    public void setRefreshing(boolean refreshing) {
        refresh.setRefreshing(refreshing);
    }

    // ------------------------------------------------------------- shelves

    private void renderShelves(LibraryModel model) {
        sections.removeAllViews();
        if (model == null) {
            return;
        }
        List<LibraryModel.Section> shelves = model.sections();
        for (int s = 0; s < shelves.size(); s++) {
            final LibraryModel.Section section = shelves.get(s);
            final String title = sectionTitle(section);
            final int sectionIndex = s;
            int total = 0;
            for (int position : section.positions) {
                if (model.row(position).kind != LibraryModel.Kind.NEW_PLAYLIST) {
                    total++;
                }
            }
            final boolean hasContent = total > 0;
            View.OnClickListener openAll = hasContent ? new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    openSection(sectionIndex, title);
                }
            } : null;
            sections.addView(SectionHeader.build(activity, title,
                    hasContent ? String.valueOf(total) : null,
                    hasContent ? activity.getString(R.string.library_all) + " ›" : null,
                    openAll));

            HorizontalScrollView scroll = new HorizontalScrollView(activity);
            scroll.setHorizontalScrollBarEnabled(false);
            LinearLayout row = new LinearLayout(activity);
            row.setOrientation(LinearLayout.HORIZONTAL);

            int shown = 0;
            for (int position : section.positions) {
                LibraryModel.Row modelRow = model.row(position);
                if (modelRow.kind == LibraryModel.Kind.NEW_PLAYLIST) {
                    // Always reachable, even past the preview limit.
                    row.addView(buildCard(modelRow, position));
                    continue;
                }
                if (shown >= SHELF_PREVIEW) {
                    continue;
                }
                shown++;
                row.addView(buildCard(modelRow, position));
            }
            scroll.addView(row);
            sections.addView(scroll);
        }
    }

    private void openSection(int sectionIndex, String title) {
        if (lastModel != null) {
            List<LibraryModel.Section> shelves = lastModel.sections();
            if (sectionIndex >= 0 && sectionIndex < shelves.size()
                    && shelves.get(sectionIndex).kind
                    == LibraryModel.SectionKind.TRACKS
                    && activity.getString(R.string.library_downloads).equals(title)) {
                activity.startActivity(DownloadsActivity.intent(
                        activity, TabBar.TAB_LIBRARY));
                return;
            }
        }
        LibrarySectionActivity.pendingPresenter = presenter;
        LibrarySectionActivity.pendingTabView = this;
        activity.startActivity(
                LibrarySectionActivity.intent(activity, sectionIndex, title));
    }

    private String sectionTitle(LibraryModel.Section section) {
        switch (section.kind) {
            case CHANNELS:
                return activity.getString(R.string.library_channels);
            case FEED_VIDEOS:
                return activity.getString(R.string.library_feed_videos);
            default:
                return section.title;
        }
    }

    private View buildCard(final LibraryModel.Row modelRow, final int position) {
        MediaCardView card = new MediaCardView(activity,
                MediaCardView.shelfWidth(wide), false, false);
        String title = modelRow.title != null ? modelRow.title : modelRow.id;
        String subtitle = modelRow.subtitle != null ? modelRow.subtitle : "";
        card.setContent(title, subtitle, modelRow.thumbnailUrl,
                placeholderGlyph(modelRow));
        card.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                presenter.onClick(position);
            }
        });
        card.setOnLongClickListener(new View.OnLongClickListener() {
            @Override
            public boolean onLongClick(View v) {
                presenter.onLongClick(trackForRow(modelRow), position);
                return true;
            }
        });
        return card;
    }

    private String placeholderGlyph(LibraryModel.Row row) {
        switch (row.kind) {
            case PLAYLIST:
                return "▶";
            case NEW_PLAYLIST:
                return "+";
            case ACCOUNT_TAB:
                return "☰";
            case MUSIC_MIX:
            case SERVER_PLAYLIST:
                return "♪";
            default:
                if (row.title != null && !row.title.isEmpty()) {
                    return row.title.substring(0, 1).toUpperCase();
                }
                return "♪";
        }
    }

    private Track trackForRow(LibraryModel.Row row) {
        return new Track(row.id, row.title, row.subtitle,
                row.durationText, row.thumbnailUrl);
    }

    private int dp(float value) {
        return (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP,
                value, activity.getResources().getDisplayMetrics());
    }
}
