package com.ylight.app.ui;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.ListView;
import android.widget.TextView;

import com.ylight.app.AppWiring;
import com.ylight.app.R;
import com.ylight.app.Themes;
import com.ylight.app.innertube.Track;
import com.ylight.app.lyrics.Lyrics;
import com.ylight.app.lyrics.LyricsCache;
import com.ylight.app.lyrics.LyricsClient;
import com.ylight.app.lyrics.TitleSplit;
import com.ylight.app.player.PlaybackService;

import java.io.IOException;

import java.io.File;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * Synced lyrics for the invoked track (LRCLIB via core). The active line is
 * highlighted and auto-scrolled to the playback position; tapping a line
 * seeks there. Plain lyrics (no timestamps) have no highlight or seek.
 */
public final class LyricsActivity extends Activity {
    @Override
    protected void attachBaseContext(android.content.Context base) {
        super.attachBaseContext(com.ylight.app.Themes.wrap(base));
    }

    private static final String EXTRA_VIDEO_ID = "videoId";
    private static final String EXTRA_TITLE = "title";
    private static final String EXTRA_AUTHOR = "author";
    private static final long TICK_MS = 300;

    public static Intent intent(Activity activity, Track track) {
        Intent intent = new Intent(activity, LyricsActivity.class);
        intent.putExtra(EXTRA_VIDEO_ID, track.videoId);
        intent.putExtra(EXTRA_TITLE, track.title);
        intent.putExtra(EXTRA_AUTHOR, track.author);
        return intent;
    }

    private final ExecutorService io = Executors.newSingleThreadExecutor();
    private final Handler main = new Handler(Looper.getMainLooper());

    private TextView titleView;
    private TextView artistView;
    private TextView sourceView;
    private TextView statusView;
    private ListView list;
    private LinesAdapter adapter;
    private MiniPlayerBar miniPlayer;
    private String videoId;
    private List<Lyrics> synced;
    private List<String> plain;
    private int activeIndex = -2;

    private final Runnable ticker = new Runnable() {
        @Override
        public void run() {
            tick();
            main.postDelayed(this, TICK_MS);
        }
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Themes.apply(this);
        com.ylight.app.AppWiring.applyOrientation(this);
        setContentView(R.layout.activity_lyrics);
        BackButton.bind(this);
        miniPlayer = new MiniPlayerBar(this, findViewById(R.id.mini_player));

        titleView = findViewById(R.id.lyrics_title);
        artistView = findViewById(R.id.lyrics_artist);
        sourceView = findViewById(R.id.lyrics_source);
        statusView = findViewById(R.id.lyrics_status);
        list = findViewById(R.id.lyrics_lines);

        videoId = getIntent().getStringExtra(EXTRA_VIDEO_ID);
        String title = getIntent().getStringExtra(EXTRA_TITLE);
        String author = getIntent().getStringExtra(EXTRA_AUTHOR);
        titleView.setText(title != null ? title : "");
        artistView.setText(author != null ? author : "");
        setTitle(R.string.action_lyrics);

        adapter = new LinesAdapter();
        list.setAdapter(adapter);
        list.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                if (synced == null || position < 0 || position >= synced.size()) {
                    return;
                }
                // Seeking while another track plays would jump that track;
                // only the track these lyrics belong to may be seeked.
                Track playing = PlaybackService.currentTrack();
                if (playing != null && videoId != null
                        && videoId.equals(playing.videoId)) {
                    PlaybackService.seekToMs(synced.get(position).timeMs);
                }
            }
        });

        load(title, author);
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
        main.post(ticker);
    }

    @Override
    protected void onPause() {
        super.onPause();
        main.removeCallbacks(ticker);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        io.shutdownNow();
    }

    private void load(final String title, final String author) {
        showStatus(R.string.lyrics_loading);
        io.execute(new Runnable() {
            @Override
            public void run() {
                final LyricsCache cache = cache();
                LyricsClient.Document doc = cache != null ? cache.load(videoId) : null;
                if (doc == null) {
                    TitleSplit split = TitleSplit.from(title, author);
                    boolean fetched = false;
                    try {
                        if (AppWiring.lyricsYtmFirst()) {
                            // YouTube Music first: the Lyrics tab is this
                            // videoId's own text, so it is always the right
                            // song (LRCLIB matches by title and can return
                            // another song's words). LRCLIB is the fallback;
                            // its synced document beats its plain one.
                            String ytm = fetchYtMusicLyrics();
                            doc = ytm != null ? plainDocument(ytm)
                                    : new LyricsClient().fetch(split.track, split.artist);
                        } else {
                            // LRCLIB first: the synced (timed) document wins
                            // for the line highlight; YTM is the plain fallback.
                            doc = new LyricsClient().fetch(split.track, split.artist);
                            if (doc == null || !doc.isSynced()) {
                                String ytm = fetchYtMusicLyrics();
                                if (ytm != null) {
                                    doc = plainDocument(ytm);
                                }
                            }
                        }
                        fetched = true;
                    } catch (Exception e) {
                        doc = null;
                    }
                    // Only a completed lookup may be cached as a miss: a
                    // network failure must retry next time, not stick as
                    // "no lyrics" forever (the whole point of the cache).
                    if (cache != null && fetched) {
                        cache.save(videoId, doc);
                    }
                }
                final LyricsClient.Document loaded = doc;
                main.post(new Runnable() {
                    @Override
                    public void run() {
                        show(loaded);
                    }
                });
            }
        });
    }

    /** YouTube Music's own Lyrics tab text, or null when it has none/fails. */
    private String fetchYtMusicLyrics() {
        try {
            return com.ylight.app.innertube.YtMusic.ytMusicLyrics(videoId);
        } catch (Exception e) {
            return null;
        }
    }

    /** A plain-text document: one line per row, no timings. */
    private static LyricsClient.Document plainDocument(String text) {
        java.util.List<String> lines = new java.util.ArrayList<String>();
        for (String line : text.split("\\r?\\n")) {
            lines.add(line);
        }
        return LyricsClient.Document.plain("YouTube Music", lines);
    }

    private void show(LyricsClient.Document doc) {
        if (doc == null || doc.isEmpty()) {
            showStatus(R.string.lyrics_none);
            return;
        }
        statusView.setVisibility(View.GONE);
        sourceView.setText(doc.source != null
                ? getString(R.string.lyrics_source, doc.source) : "");
        sourceView.setVisibility(View.VISIBLE);
        list.setVisibility(View.VISIBLE);
        if (doc.isSynced()) {
            synced = doc.synced;
            plain = null;
        } else {
            synced = null;
            plain = doc.plain;
        }
        adapter.notifyDataSetChanged();
        tick();
    }

    private void showStatus(int resId) {
        statusView.setText(resId);
        statusView.setVisibility(View.VISIBLE);
        list.setVisibility(View.GONE);
    }

    private void tick() {
        if (synced == null || synced.isEmpty()) {
            return;
        }
        // Only follow playback while the invoking track is the playing one.
        Track playing = PlaybackService.currentTrack();
        if (playing == null || videoId == null
                || !videoId.equals(playing.videoId)) {
            return;
        }
        int index = Lyrics.indexAt(synced, PlaybackService.currentPositionMs());
        if (index != activeIndex) {
            activeIndex = index;
            adapter.notifyDataSetChanged();
            if (index >= 0) {
                list.smoothScrollToPositionFromTop(index, list.getHeight() / 3, 250);
            }
        }
    }

    private LyricsCache cache() {
        try {
            return new LyricsCache(new File(getFilesDir(), "lyrics"));
        } catch (RuntimeException e) {
            return null;
        }
    }

    private final class LinesAdapter extends BaseAdapter {
        @Override
        public int getCount() {
            if (synced != null) {
                return synced.size();
            }
            return plain != null ? plain.size() : 0;
        }

        @Override
        public Object getItem(int position) {
            return position;
        }

        @Override
        public long getItemId(int position) {
            return position;
        }

        @Override
        public View getView(int position, View convertView, ViewGroup parent) {
            TextView row;
            if (convertView instanceof TextView) {
                row = (TextView) convertView;
            } else {
                row = new TextView(LyricsActivity.this);
                row.setPadding(4, 10, 4, 10);
                row.setTextSize(17);
            }
            boolean active = synced != null && position == activeIndex;
            row.setText(synced != null ? synced.get(position).text : plain.get(position));
            row.setTypeface(active ? com.ylight.app.Fonts.bold(LyricsActivity.this)
                    : com.ylight.app.Fonts.regular(LyricsActivity.this));
            row.setTextColor(active ? Themes.accentColor(LyricsActivity.this)
                    : Themes.textPrimary(LyricsActivity.this));
            return row;
        }
    }
}
