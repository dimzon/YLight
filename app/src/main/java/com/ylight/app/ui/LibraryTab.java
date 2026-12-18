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

    public LibraryTab(Activity activity) {
        this.activity = activity;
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
        renderShelves(model);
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
            TextView header = new TextView(activity);
            header.setText(title);
            header.setTextSize(18);
            header.setTypeface(Fonts.bold(activity));
            header.setPadding(dp(8), dp(12), dp(8), dp(8));
            sections.addView(header);

            HorizontalScrollView scroll = new HorizontalScrollView(activity);
            scroll.setHorizontalScrollBarEnabled(false);
            LinearLayout row = new LinearLayout(activity);
            row.setOrientation(LinearLayout.HORIZONTAL);

            int shown = 0;
            int total = 0;
            for (int position : section.positions) {
                LibraryModel.Row modelRow = model.row(position);
                if (modelRow.kind == LibraryModel.Kind.NEW_PLAYLIST) {
                    // Always reachable, even past the preview limit.
                    row.addView(buildCard(modelRow, position));
                    continue;
                }
                total++;
                if (shown >= SHELF_PREVIEW) {
                    continue;
                }
                shown++;
                row.addView(buildCard(modelRow, position));
            }
            if (total > SHELF_PREVIEW) {
                final int sectionIndex = s;
                row.addView(buildAllCard(title, total, new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        openSection(sectionIndex, title);
                    }
                }));
            }
            scroll.addView(row);
            sections.addView(scroll);
        }
    }

    private void openSection(int sectionIndex, String title) {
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

    private View buildAllCard(String title, int count, View.OnClickListener onClick) {
        LinearLayout layout = cardShell();
        layout.setGravity(Gravity.CENTER_HORIZONTAL);

        // Same structure as buildCard (80dp block + 2-line title + 1-line
        // subtitle) so every card in the shelf has identical height.
        TextView all = new TextView(activity);
        all.setText(R.string.library_all);
        all.setAllCaps(true);
        all.setTextSize(20);
        all.setTypeface(Fonts.bold(activity));
        all.setTextColor(activity.getColor(R.color.card_title));
        all.setGravity(Gravity.CENTER);
        all.setBackgroundColor(activity.getColor(R.color.tab_bg));
        layout.addView(all, new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, dp(80)));

        TextView name = new TextView(activity);
        name.setText(title);
        name.setTextSize(15);
        name.setTypeface(Fonts.bold(activity));
        name.setTextColor(activity.getColor(R.color.card_title));
        name.setMaxLines(2);
        name.setMinLines(2);
        name.setEllipsize(android.text.TextUtils.TruncateAt.END);
        name.setPadding(0, dp(6), 0, 0);
        layout.addView(name);

        TextView subtitle = cardSubtitle(String.valueOf(count));
        layout.addView(subtitle);
        layout.setOnClickListener(onClick);
        return layout;
    }

    private View buildCard(final LibraryModel.Row modelRow, final int position) {
        LinearLayout layout = cardShell();
        layout.setGravity(Gravity.CENTER_HORIZONTAL);

        if (modelRow.thumbnailUrl != null && !modelRow.thumbnailUrl.isEmpty()) {
            ImageView cover = new ImageView(activity);
            cover.setScaleType(ImageView.ScaleType.CENTER_CROP);
            layout.addView(cover, new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT, dp(80)));
            ImageLoader.load(modelRow.thumbnailUrl, cover);
        } else {
            TextView placeholder = new TextView(activity);
            placeholder.setText(placeholderGlyph(modelRow));
            placeholder.setTextSize(26);
            placeholder.setGravity(Gravity.CENTER);
            placeholder.setTextColor(activity.getColor(R.color.card_subtitle));
            placeholder.setBackgroundColor(activity.getColor(R.color.tab_bg));
            layout.addView(placeholder, new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT, dp(80)));
        }

        TextView title = new TextView(activity);
        title.setText(modelRow.title != null ? modelRow.title : modelRow.id);
        title.setTextSize(15);
        title.setTypeface(Fonts.bold(activity));
        title.setTextColor(activity.getColor(R.color.card_title));
        // Exactly two lines in every card: single-line titles would leave
        // that card shorter than its neighbors in the same shelf.
        title.setMaxLines(2);
        title.setMinLines(2);
        title.setEllipsize(android.text.TextUtils.TruncateAt.END);
        title.setPadding(0, dp(6), 0, 0);
        layout.addView(title);

        // Always present (invisible when empty) so heights stay equal.
        String subtitleText = modelRow.subtitle != null ? modelRow.subtitle : "";
        layout.addView(cardSubtitle(subtitleText.isEmpty() ? " " : subtitleText));
        if (subtitleText.isEmpty()) {
            ((TextView) layout.getChildAt(layout.getChildCount() - 1))
                    .setVisibility(View.INVISIBLE);
        }

        layout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                presenter.onClick(position);
            }
        });
        layout.setOnLongClickListener(new View.OnLongClickListener() {
            @Override
            public boolean onLongClick(View v) {
                presenter.onLongClick(trackForRow(modelRow), position);
                return true;
            }
        });
        return layout;
    }

    /** Uniform one-line subtitle row for both card builders. */
    private TextView cardSubtitle(String text) {
        TextView subtitle = new TextView(activity);
        subtitle.setText(text);
        subtitle.setTextSize(12);
        subtitle.setTextColor(activity.getColor(R.color.card_subtitle));
        subtitle.setMaxLines(1);
        subtitle.setEllipsize(android.text.TextUtils.TruncateAt.END);
        return subtitle;
    }

    private LinearLayout cardShell() {
        LinearLayout layout = new LinearLayout(activity);
        layout.setOrientation(LinearLayout.VERTICAL);
        int pad = dp(10);
        layout.setPadding(pad, pad, pad, pad);
        layout.setBackgroundColor(activity.getColor(R.color.card_bg));
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                dp(140), LinearLayout.LayoutParams.WRAP_CONTENT);
        params.setMargins(dp(6), 0, dp(6), 0);
        layout.setLayoutParams(params);
        return layout;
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
