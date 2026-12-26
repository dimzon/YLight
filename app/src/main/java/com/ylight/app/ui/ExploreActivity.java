package com.ylight.app.ui;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.TextView;

import com.ylight.app.Fonts;
import com.ylight.app.R;
import com.ylight.app.Themes;
import com.ylight.app.innertube.Track;
import com.ylight.app.innertube.YtMusic;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * Explore (KB-07): moods and genres buttons, charts (top songs, chart
 * playlists, top artists) and new releases. Guest WEB_REMIX; a geo-blocked
 * answer shows the standard notice instead of sections.
 */
public final class ExploreActivity extends Activity {
    @Override
    protected void attachBaseContext(Context base) {
        super.attachBaseContext(Themes.wrap(base));
    }

    public static Intent intent(Activity activity) {
        return new Intent(activity, ExploreActivity.class);
    }

    private final ExecutorService io = Executors.newSingleThreadExecutor();
    private final Handler main = new Handler(Looper.getMainLooper());

    private TextView statusView;
    private ListView list;
    private ExploreAdapter adapter;
    private MiniPlayerBar miniPlayer;

    private List<YtMusic.MoodGroup> moods = new ArrayList<YtMusic.MoodGroup>();
    private YtMusic.Charts charts;
    private List<YtMusic.MixCard> newReleases = new ArrayList<YtMusic.MixCard>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Themes.apply(this);
        com.ylight.app.AppWiring.applyOrientation(this);
        setContentView(R.layout.activity_explore);
        BackButton.bind(this);
        miniPlayer = new MiniPlayerBar(this, findViewById(R.id.mini_player));
        setTitle(R.string.tab_explore);

        statusView = findViewById(R.id.explore_status);
        list = findViewById(R.id.explore_list);
        adapter = new ExploreAdapter();
        list.setAdapter(adapter);

        load();
    }

    @Override
    protected void onDestroy() {
        main.removeCallbacksAndMessages(null);
        io.shutdownNow();
        super.onDestroy();
    }

    private void load() {
        statusView.setText(R.string.collection_loading);
        statusView.setVisibility(View.VISIBLE);
        io.execute(new Runnable() {
            @Override
            public void run() {
                List<YtMusic.MoodGroup> loadedMoods = null;
                YtMusic.Charts loadedCharts = null;
                List<YtMusic.MixCard> loadedNew = null;
                try {
                    loadedMoods = YtMusic.moods();
                } catch (Exception ignored) {
                }
                try {
                    loadedCharts = YtMusic.charts("US");
                } catch (Exception ignored) {
                }
                try {
                    loadedNew = YtMusic.newReleases();
                } catch (Exception ignored) {
                }
                final List<YtMusic.MoodGroup> m = loadedMoods;
                final YtMusic.Charts c = loadedCharts;
                final List<YtMusic.MixCard> n = loadedNew;
                main.post(new Runnable() {
                    @Override
                    public void run() {
                        if (isFinishing() || isDestroyed()) {
                            return;
                        }
                        moods = m != null ? m : new ArrayList<YtMusic.MoodGroup>();
                        charts = c;
                        newReleases = n != null ? n : new ArrayList<YtMusic.MixCard>();
                        adapter.rebuild();
                        boolean empty = moods.isEmpty()
                                && (charts == null || (charts.top.isEmpty()
                                && charts.playlists.isEmpty()))
                                && newReleases.isEmpty();
                        if (empty) {
                            statusView.setText(R.string.home_fallback);
                            statusView.setVisibility(View.VISIBLE);
                        } else {
                            statusView.setVisibility(View.GONE);
                        }
                    }
                });
            }
        });
    }

    // ------------------------------------------------------------ navigation

    private void openMood(YtMusic.MoodButton button) {
        if (button == null || button.params == null) {
            return;
        }
        startActivity(MoodActivity.intent(this, button.params, button.title));
    }

    private void playTracks(List<Track> tracks, int startIndex) {
        if (tracks == null || tracks.isEmpty()
                || startIndex < 0 || startIndex >= tracks.size()) {
            return;
        }
        PlayPrompt.play(this, tracks.get(startIndex),
                new ArrayList<Track>(tracks), startIndex);
    }

    private void openCard(YtMusic.MixCard card) {
        if (card == null || card.browseId == null || card.browseId.isEmpty()) {
            return;
        }
        String id = card.browseId;
        if (id.startsWith("UC") || id.startsWith("MPLA")) {
            startActivity(ArtistActivity.intent(this, id, card.title));
        } else if (id.startsWith("MPRE")) {
            startActivity(CollectionActivity.albumIntent(this, id, card.title,
                    TabBar.TAB_HOME));
        } else {
            startActivity(CollectionActivity.serverPlaylistIntent(this,
                    id, card.params, card.title, TabBar.TAB_HOME));
        }
    }

    // -------------------------------------------------------------- adapter

    private static final int TYPE_HEADER = 0;
    private static final int TYPE_MOODS = 1;
    private static final int TYPE_TRACKS = 2;
    private static final int TYPE_CARDS = 3;

    private static final class Row {
        final int type;
        final String header;
        final YtMusic.MoodGroup moodGroup;
        final List<Track> tracks;
        final List<YtMusic.MixCard> cards;

        Row(String header) {
            this.type = TYPE_HEADER;
            this.header = header;
            this.moodGroup = null;
            this.tracks = null;
            this.cards = null;
        }

        Row(YtMusic.MoodGroup group) {
            this.type = TYPE_MOODS;
            this.header = null;
            this.moodGroup = group;
            this.tracks = null;
            this.cards = null;
        }

        Row(List<Track> tracks, boolean unused) {
            this.type = TYPE_TRACKS;
            this.header = null;
            this.moodGroup = null;
            this.tracks = tracks;
            this.cards = null;
        }

        Row(List<YtMusic.MixCard> cards) {
            this.type = TYPE_CARDS;
            this.header = null;
            this.moodGroup = null;
            this.tracks = null;
            this.cards = cards;
        }
    }

    private final class ExploreAdapter extends BaseAdapter {
        private final List<Row> rows = new ArrayList<Row>();

        void rebuild() {
            rows.clear();
            if (!moods.isEmpty()) {
                rows.add(new Row(getString(R.string.explore_moods)));
                for (YtMusic.MoodGroup group : moods) {
                    rows.add(new Row(group));
                }
            }
            if (charts != null && !charts.top.isEmpty()) {
                rows.add(new Row(getString(R.string.explore_top_songs)));
                rows.add(new Row(charts.top, true));
            }
            if (charts != null && !charts.playlists.isEmpty()) {
                rows.add(new Row(getString(R.string.explore_charts)));
                rows.add(new Row(charts.playlists));
            }
            if (!newReleases.isEmpty()) {
                rows.add(new Row(getString(R.string.explore_new_releases)));
                rows.add(new Row(newReleases));
            }
            notifyDataSetChanged();
        }

        @Override
        public int getCount() {
            return rows.size();
        }

        @Override
        public int getViewTypeCount() {
            return 4;
        }

        @Override
        public int getItemViewType(int position) {
            return rows.get(position).type;
        }

        @Override
        public Object getItem(int position) {
            return rows.get(position);
        }

        @Override
        public long getItemId(int position) {
            return position;
        }

        @Override
        public boolean isEnabled(int position) {
            return rows.get(position).type != TYPE_HEADER;
        }

        @Override
        public View getView(int position, View convertView, ViewGroup parent) {
            Row row = rows.get(position);
            switch (row.type) {
                case TYPE_HEADER:
                    return SectionHeader.build(ExploreActivity.this,
                            row.header, null, null, null);
                case TYPE_MOODS:
                    return moodsView(row.moodGroup);
                case TYPE_TRACKS:
                    return tracksView(row.tracks);
                default:
                    return cardsView(row.cards);
            }
        }

        private View moodsView(YtMusic.MoodGroup group) {
            HorizontalScrollView scroll = new HorizontalScrollView(ExploreActivity.this);
            scroll.setHorizontalScrollBarEnabled(false);
            LinearLayout rowLayout = new LinearLayout(ExploreActivity.this);
            rowLayout.setOrientation(LinearLayout.HORIZONTAL);
            for (final YtMusic.MoodButton button : group.buttons) {
                TextView chip = new TextView(ExploreActivity.this);
                chip.setText(button.title);
                chip.setTextSize(13f);
                chip.setTypeface(Fonts.bold(ExploreActivity.this));
                chip.setTextColor(Themes.textPrimary(ExploreActivity.this));
                chip.setSingleLine(true);
                int padH = dp(14);
                int padV = dp(8);
                chip.setPadding(padH, padV, padH, padV);
                android.graphics.drawable.GradientDrawable bg =
                        new android.graphics.drawable.GradientDrawable();
                bg.setShape(android.graphics.drawable.GradientDrawable.RECTANGLE);
                bg.setCornerRadius(dp(16));
                int stripe = button.stripeColor != 0
                        ? (int) button.stripeColor : Themes.tabBg(ExploreActivity.this);
                bg.setColor(darken(stripe));
                bg.setStroke(dp(2), stripe);
                chip.setBackground(bg);
                LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.WRAP_CONTENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT);
                lp.rightMargin = dp(8);
                lp.topMargin = dp(4);
                lp.bottomMargin = dp(4);
                chip.setLayoutParams(lp);
                chip.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        openMood(button);
                    }
                });
                rowLayout.addView(chip);
            }
            scroll.addView(rowLayout);
            return scroll;
        }

        private int darken(int color) {
            float[] hsv = new float[3];
            Color.colorToHSV(color, hsv);
            hsv[2] *= 0.35f;
            return Color.HSVToColor(0xCC, hsv);
        }

        private View tracksView(List<Track> tracks) {
            LinearLayout column = new LinearLayout(ExploreActivity.this);
            column.setOrientation(LinearLayout.VERTICAL);
            for (int i = 0; i < tracks.size(); i++) {
                final int index = i;
                View row = LayoutInflater.from(ExploreActivity.this)
                        .inflate(R.layout.list_item_track, column, false);
                row.findViewById(R.id.track_drag).setVisibility(View.GONE);
                row.findViewById(R.id.track_select).setVisibility(View.GONE);
                Track track = tracks.get(i);
                ((TextView) row.findViewById(R.id.track_title))
                        .setText(track.title != null ? track.title : track.videoId);
                ((TextView) row.findViewById(R.id.track_subtitle))
                        .setText(track.author != null ? track.author : "");
                TextView duration = row.findViewById(R.id.track_duration);
                duration.setText(track.durationText != null ? track.durationText : "");
                row.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        playTracks(tracks, index);
                    }
                });
                row.setOnLongClickListener(new View.OnLongClickListener() {
                    @Override
                    public boolean onLongClick(View v) {
                        TrackActions.show(ExploreActivity.this, tracks.get(index));
                        return true;
                    }
                });
                column.addView(row);
            }
            return column;
        }

        private View cardsView(List<YtMusic.MixCard> cards) {
            HorizontalScrollView scroll = new HorizontalScrollView(ExploreActivity.this);
            scroll.setHorizontalScrollBarEnabled(false);
            LinearLayout rowLayout = new LinearLayout(ExploreActivity.this);
            rowLayout.setOrientation(LinearLayout.HORIZONTAL);
            for (final YtMusic.MixCard card : cards) {
                MediaCardView cardView = new MediaCardView(ExploreActivity.this,
                        MediaCardView.shelfWidth(false), false, false);
                String glyph = card.title != null && !card.title.isEmpty()
                        ? card.title.substring(0, 1).toUpperCase() : "♪";
                cardView.setContent(card.title, card.subtitle, card.thumbnailUrl, glyph);
                cardView.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        openCard(card);
                    }
                });
                rowLayout.addView(cardView);
            }
            scroll.addView(rowLayout);
            return scroll;
        }
    }

    private int dp(float value) {
        return (int) android.util.TypedValue.applyDimension(
                android.util.TypedValue.COMPLEX_UNIT_DIP,
                value, getResources().getDisplayMetrics());
    }
}
