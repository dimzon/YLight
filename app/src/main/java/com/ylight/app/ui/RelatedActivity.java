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

/**
 * Related screen (KB-01): songs, playlists and artists YTM recommends for a
 * track, from its Related tab. Track shelves play as a queue; card shelves
 * open the playlist/album/artist through the existing collection screen.
 */
public final class RelatedActivity extends Activity {
    @Override
    protected void attachBaseContext(Context base) {
        super.attachBaseContext(Themes.wrap(base));
    }

    private static final String EXTRA_VIDEO_ID = "videoId";
    private static final String EXTRA_TITLE = "title";
    private static final String EXTRA_AUTHOR = "author";

    public static Intent intent(Activity activity, Track track) {
        return new Intent(activity, RelatedActivity.class)
                .putExtra(EXTRA_VIDEO_ID, track.videoId)
                .putExtra(EXTRA_TITLE, track.title)
                .putExtra(EXTRA_AUTHOR, track.author);
    }

    private final ExecutorService io = Executors.newSingleThreadExecutor();
    private final Handler main = new Handler(Looper.getMainLooper());

    private TextView titleView;
    private TextView subtitleView;
    private TextView statusView;
    private ListView list;
    private RelatedAdapter adapter;
    private MiniPlayerBar miniPlayer;
    private String videoId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Themes.apply(this);
        com.ylight.app.AppWiring.applyOrientation(this);
        setContentView(R.layout.activity_related);
        BackButton.bind(this);
        miniPlayer = new MiniPlayerBar(this, findViewById(R.id.mini_player));

        titleView = findViewById(R.id.related_title);
        subtitleView = findViewById(R.id.related_subtitle);
        statusView = findViewById(R.id.related_status);
        list = findViewById(R.id.related_list);

        videoId = getIntent().getStringExtra(EXTRA_VIDEO_ID);
        String title = getIntent().getStringExtra(EXTRA_TITLE);
        String author = getIntent().getStringExtra(EXTRA_AUTHOR);
        titleView.setText(title != null ? title : "");
        subtitleView.setText(author != null ? author : "");
        setTitle(R.string.action_related);

        adapter = new RelatedAdapter();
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
                List<YtMusic.RelatedShelf> loaded = null;
                Exception failure = null;
                try {
                    loaded = YtMusic.related(videoId);
                } catch (Exception e) {
                    failure = e;
                }
                final List<YtMusic.RelatedShelf> shelves = loaded;
                final Exception error = failure;
                main.post(new Runnable() {
                    @Override
                    public void run() {
                        if (isFinishing() || isDestroyed()) {
                            return;
                        }
                        if (error != null || shelves == null) {
                            statusView.setText(R.string.library_load_failed);
                            statusView.setVisibility(View.VISIBLE);
                            return;
                        }
                        adapter.setShelves(shelves);
                        if (shelves.isEmpty()) {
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

    // ------------------------------------------------------------ navigation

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
        String browseId = card.browseId;
        if (browseId.startsWith("UC") || browseId.startsWith("MPLA")) {
            // An artist card opens the honest artist page (header + shelves),
            // not a channel video feed (which is empty for YTM artists).
            startActivity(ArtistActivity.intent(this, browseId, card.title));
        } else if (browseId.startsWith("MPRE")) {
            startActivity(CollectionActivity.albumIntent(this,
                    browseId, card.title, TabBar.TAB_LIBRARY));
        } else {
            // Playlists, mixes and anything with a VL/RD/OLAK id.
            startActivity(CollectionActivity.serverPlaylistIntent(this,
                    browseId, card.params, card.title, TabBar.TAB_LIBRARY));
        }
    }

    // -------------------------------------------------------------- adapter

    private static final int TYPE_HEADER = 0;
    private static final int TYPE_TRACK = 1;
    private static final int TYPE_CARDS = 2;

    /** One rendered row: a shelf header, one of its tracks, or its card row. */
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

    private final class RelatedAdapter extends BaseAdapter {
        private final List<Row> rows = new ArrayList<Row>();
        private final List<YtMusic.RelatedShelf> shelves = new ArrayList<YtMusic.RelatedShelf>();

        void setShelves(List<YtMusic.RelatedShelf> loaded) {
            rows.clear();
            shelves.clear();
            if (loaded != null) {
                for (YtMusic.RelatedShelf shelf : loaded) {
                    if (shelf == null || shelf.isEmpty()) {
                        continue;
                    }
                    shelves.add(shelf);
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
            // Headers are not clickable; tracks and card rows are.
            return rows.get(position).type != TYPE_HEADER;
        }

        @Override
        public View getView(int position, View convertView, ViewGroup parent) {
            Row row = rows.get(position);
            switch (row.type) {
                case TYPE_HEADER:
                    return headerView(row.shelf, convertView, parent);
                case TYPE_TRACK:
                    return trackView(row.shelf, row.trackIndex, convertView, parent);
                default:
                    return cardsView(row.shelf, convertView, parent);
            }
        }

        private View headerView(YtMusic.RelatedShelf shelf, View convertView, ViewGroup parent) {
            LinearLayout header = convertView instanceof LinearLayout
                    ? (LinearLayout) convertView : null;
            int count = !shelf.tracks.isEmpty() ? shelf.tracks.size() : shelf.cards.size();
            if (header == null) {
                header = SectionHeader.build(RelatedActivity.this, shelf.title,
                        String.valueOf(count), null, null);
            } else {
                SectionHeader.updateMeta(header, String.valueOf(count));
            }
            return header;
        }

        private View trackView(final YtMusic.RelatedShelf shelf, final int trackIndex,
                               View convertView, ViewGroup parent) {
            View row = convertView;
            Holder holder;
            if (row == null || row.getTag() == null) {
                row = LayoutInflater.from(RelatedActivity.this)
                        .inflate(R.layout.list_item_track, parent, false);
                holder = new Holder();
                holder.title = row.findViewById(R.id.track_title);
                holder.subtitle = row.findViewById(R.id.track_subtitle);
                holder.duration = row.findViewById(R.id.track_duration);
                row.findViewById(R.id.track_drag).setVisibility(View.GONE);
                row.findViewById(R.id.track_select).setVisibility(View.GONE);
                row.setTag(holder);
            } else {
                holder = (Holder) row.getTag();
            }
            Track track = shelf.tracks.get(trackIndex);
            holder.title.setText(track.title != null ? track.title : track.videoId);
            String subtitle = track.author != null ? track.author : "";
            holder.subtitle.setText(subtitle);
            holder.subtitle.setVisibility(subtitle.isEmpty() ? View.GONE : View.VISIBLE);
            holder.duration.setText(track.durationText != null ? track.durationText : "");
            holder.duration.setVisibility(track.durationText != null
                    && !track.durationText.isEmpty() ? View.VISIBLE : View.GONE);
            row.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    playTracks(shelf, trackIndex);
                }
            });
            row.setOnLongClickListener(new View.OnLongClickListener() {
                @Override
                public boolean onLongClick(View v) {
                    TrackActions.show(RelatedActivity.this, shelf.tracks.get(trackIndex));
                    return true;
                }
            });
            return row;
        }

        private View cardsView(final YtMusic.RelatedShelf shelf, View convertView, ViewGroup parent) {
            // Card shelves are a horizontal row, rebuilt each bind (few shelves).
            HorizontalScrollView scroll = new HorizontalScrollView(RelatedActivity.this);
            scroll.setHorizontalScrollBarEnabled(false);
            LinearLayout rowLayout = new LinearLayout(RelatedActivity.this);
            rowLayout.setOrientation(LinearLayout.HORIZONTAL);
            for (final YtMusic.MixCard card : shelf.cards) {
                MediaCardView cardView = new MediaCardView(RelatedActivity.this,
                        MediaCardView.shelfWidth(false), false, false);
                String glyph = card.title != null && !card.title.isEmpty()
                        ? card.title.substring(0, 1).toUpperCase() : "\u266a";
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

    private static final class Holder {
        TextView title;
        TextView subtitle;
        TextView duration;
    }
}
