package com.ylight.app.ui;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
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

import com.ylight.app.R;
import com.ylight.app.Themes;
import com.ylight.app.innertube.Track;
import com.ylight.app.innertube.YtMusic;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/** One mood/genre page (KB-07): its shelves (playlists, albums, songs). */
public final class MoodActivity extends Activity {
    @Override
    protected void attachBaseContext(Context base) {
        super.attachBaseContext(Themes.wrap(base));
    }

    private static final String EXTRA_PARAMS = "params";
    private static final String EXTRA_TITLE = "title";

    public static Intent intent(Activity activity, String params, String title) {
        return new Intent(activity, MoodActivity.class)
                .putExtra(EXTRA_PARAMS, params)
                .putExtra(EXTRA_TITLE, title);
    }

    private final ExecutorService io = Executors.newSingleThreadExecutor();
    private final Handler main = new Handler(Looper.getMainLooper());

    private TextView titleView;
    private TextView statusView;
    private ListView list;
    private ShelfAdapter adapter;
    private MiniPlayerBar miniPlayer;
    private String params;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Themes.apply(this);
        com.ylight.app.AppWiring.applyOrientation(this);
        setContentView(R.layout.activity_artist);
        BackButton.bind(this);
        miniPlayer = new MiniPlayerBar(this, findViewById(R.id.mini_player));

        titleView = findViewById(R.id.artist_title);
        statusView = findViewById(R.id.artist_status);
        findViewById(R.id.artist_subtitle).setVisibility(View.GONE);
        findViewById(R.id.artist_radio).setVisibility(View.GONE);
        list = findViewById(R.id.artist_list);

        params = getIntent().getStringExtra(EXTRA_PARAMS);
        String title = getIntent().getStringExtra(EXTRA_TITLE);
        titleView.setText(title != null ? title : "");
        setTitle(title != null ? title : getString(R.string.tab_explore));

        adapter = new ShelfAdapter();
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
                YtMusic.MoodPage loaded = null;
                Exception failure = null;
                try {
                    loaded = YtMusic.mood(params);
                } catch (Exception e) {
                    failure = e;
                }
                final YtMusic.MoodPage page = loaded;
                final Exception error = failure;
                main.post(new Runnable() {
                    @Override
                    public void run() {
                        if (isFinishing() || isDestroyed()) {
                            return;
                        }
                        if (error != null || page == null) {
                            statusView.setText(R.string.library_load_failed);
                            statusView.setVisibility(View.VISIBLE);
                            return;
                        }
                        if (page.title != null && !page.title.isEmpty()) {
                            titleView.setText(page.title);
                            setTitle(page.title);
                        }
                        adapter.setShelves(page.shelves);
                        if (page.shelves.isEmpty()) {
                            statusView.setText(R.string.collection_empty);
                            statusView.setVisibility(View.VISIBLE);
                        } else {
                            statusView.setVisibility(View.GONE);
                        }
                    }
                });
            }
        });
    }

    private void playTracks(YtMusic.RelatedShelf shelf, int startIndex) {
        if (shelf == null || shelf.tracks.isEmpty()
                || startIndex < 0 || startIndex >= shelf.tracks.size()) {
            return;
        }
        PlayPrompt.play(this, shelf.tracks.get(startIndex),
                new ArrayList<Track>(shelf.tracks), startIndex);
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

    private static final int TYPE_HEADER = 0;
    private static final int TYPE_TRACK = 1;
    private static final int TYPE_CARDS = 2;

    private static final class Row {
        final int type;
        final YtMusic.RelatedShelf shelf;
        final int trackIndex;

        Row(int type, YtMusic.RelatedShelf shelf, int trackIndex) {
            this.type = type;
            this.shelf = shelf;
            this.trackIndex = trackIndex;
        }
    }

    private final class ShelfAdapter extends BaseAdapter {
        private final List<Row> rows = new ArrayList<Row>();

        void setShelves(List<YtMusic.RelatedShelf> loaded) {
            rows.clear();
            if (loaded != null) {
                for (YtMusic.RelatedShelf shelf : loaded) {
                    if (shelf == null || shelf.isEmpty()) {
                        continue;
                    }
                    rows.add(new Row(TYPE_HEADER, shelf, -1));
                    if (!shelf.tracks.isEmpty()) {
                        for (int i = 0; i < shelf.tracks.size(); i++) {
                            rows.add(new Row(TYPE_TRACK, shelf, i));
                        }
                    } else {
                        rows.add(new Row(TYPE_CARDS, shelf, -1));
                    }
                }
            }
            notifyDataSetChanged();
        }

        @Override
        public int getCount() {
            return rows.size();
        }

        @Override
        public int getViewTypeCount() {
            return 3;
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
                    return SectionHeader.build(MoodActivity.this,
                            row.shelf.title, String.valueOf(
                                    !row.shelf.tracks.isEmpty()
                                            ? row.shelf.tracks.size() : row.shelf.cards.size()),
                            null, null);
                case TYPE_TRACK:
                    return trackView(row.shelf, row.trackIndex, parent);
                default:
                    return cardsView(row.shelf);
            }
        }

        private View trackView(final YtMusic.RelatedShelf shelf, final int trackIndex,
                               ViewGroup parent) {
            View row = LayoutInflater.from(MoodActivity.this)
                    .inflate(R.layout.list_item_track, parent, false);
            row.findViewById(R.id.track_drag).setVisibility(View.GONE);
            row.findViewById(R.id.track_select).setVisibility(View.GONE);
            Track track = shelf.tracks.get(trackIndex);
            ((TextView) row.findViewById(R.id.track_title))
                    .setText(track.title != null ? track.title : track.videoId);
            ((TextView) row.findViewById(R.id.track_subtitle))
                    .setText(track.author != null ? track.author : "");
            ((TextView) row.findViewById(R.id.track_duration))
                    .setText(track.durationText != null ? track.durationText : "");
            row.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    playTracks(shelf, trackIndex);
                }
            });
            row.setOnLongClickListener(new View.OnLongClickListener() {
                @Override
                public boolean onLongClick(View v) {
                    TrackActions.show(MoodActivity.this, shelf.tracks.get(trackIndex));
                    return true;
                }
            });
            return row;
        }

        private View cardsView(final YtMusic.RelatedShelf shelf) {
            HorizontalScrollView scroll = new HorizontalScrollView(MoodActivity.this);
            scroll.setHorizontalScrollBarEnabled(false);
            LinearLayout rowLayout = new LinearLayout(MoodActivity.this);
            rowLayout.setOrientation(LinearLayout.HORIZONTAL);
            for (final YtMusic.MixCard card : shelf.cards) {
                MediaCardView cardView = new MediaCardView(MoodActivity.this,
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
}
