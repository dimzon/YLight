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
import com.ylight.app.lyrics.LyricsService;
import com.ylight.app.player.PlaybackService;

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
    private volatile boolean destroyed;
    private String videoId;
    private List<Lyrics> synced;
    private List<String> plain;
    /** Word-synced lyrics (Unison TTML), when found: lights the active word. */
    private com.ylight.app.lyrics.WordLyrics wordLyrics;
    private int activeIndex = -2;
    private int activeWordIndex = -2;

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
                // Seeking while another track plays would jump that track;
                // only the track these lyrics belong to may be seeked.
                Track playing = PlaybackService.currentTrack();
                if (playing == null || videoId == null
                        || !videoId.equals(playing.videoId)) {
                    return;
                }
                if (wordLyrics != null) {
                    if (position >= 0 && position < wordLyrics.lines.size()) {
                        PlaybackService.seekToMs(wordLyrics.lines.get(position).startMs);
                    }
                    return;
                }
                if (synced == null || position < 0 || position >= synced.size()) {
                    return;
                }
                PlaybackService.seekToMs(synced.get(position).timeMs);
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
        destroyed = true;
        super.onDestroy();
        io.shutdownNow();
    }

    private void load(final String title, final String author) {
        showStatus(R.string.lyrics_loading);
        io.execute(new Runnable() {
            @Override
            public void run() {
                final LyricsCache cache = cache();
                final LyricsService.Result result = LyricsService.shared().lookup(
                        videoId, title, author, cache, AppWiring.lyricsYtmFirst());
                main.post(new Runnable() {
                    @Override
                    public void run() {
                        if (destroyed) {
                            return;
                        }
                        showResult(result);
                    }
                });
            }
        });
    }

    private void showResult(LyricsService.Result result) {
        if (result.status == LyricsService.Status.FOUND) {
            if (result.wordLyrics != null) {
                showWords(result.wordLyrics);
            } else if (result.document != null) {
                show(result.document);
            } else {
                showStatus(R.string.lyrics_none);
            }
            return;
        }
        if (result.status == LyricsService.Status.NOT_FOUND) {
            showStatus(R.string.lyrics_none);
        } else {
            showStatus(R.string.lyrics_unavailable);
        }
    }

    /** Shows word-synced lyrics: the active word lights inside the line. */
    private void showWords(com.ylight.app.lyrics.WordLyrics words) {
        wordLyrics = words;
        synced = null;
        plain = null;
        statusView.setVisibility(View.GONE);
        sourceView.setText(getString(R.string.lyrics_source, "Unison"));
        sourceView.setVisibility(View.VISIBLE);
        list.setVisibility(View.VISIBLE);
        adapter.notifyDataSetChanged();
        tick();
    }

    private void show(LyricsClient.Document doc) {
        if (doc == null || doc.isEmpty()) {
            showStatus(R.string.lyrics_none);
            return;
        }
        wordLyrics = null;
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
        if (wordLyrics == null && (synced == null || synced.isEmpty())) {
            return;
        }
        // Only follow playback while the invoking track is the playing one.
        Track playing = PlaybackService.currentTrack();
        if (playing == null || videoId == null
                || !videoId.equals(playing.videoId)) {
            return;
        }
        long position = PlaybackService.currentPositionMs();
        if (wordLyrics != null) {
            int index = wordLyrics.lineIndexAt(position);
            int wordIndex = index >= 0
                    ? wordLyrics.lines.get(index).wordIndexAt(position) : -1;
            if (index != activeIndex || wordIndex != activeWordIndex) {
                activeIndex = index;
                activeWordIndex = wordIndex;
                adapter.notifyDataSetChanged();
                if (index >= 0) {
                    list.smoothScrollToPositionFromTop(index, list.getHeight() / 3, 250);
                }
            }
            return;
        }
        int index = Lyrics.indexAt(synced, position);
        if (index != activeIndex) {
            activeIndex = index;
            activeWordIndex = -2;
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
            if (wordLyrics != null) {
                return wordLyrics.lines.size();
            }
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
            if (wordLyrics != null) {
                bindWordLine(row, position);
                return row;
            }
            boolean active = synced != null && position == activeIndex;
            row.setText(synced != null ? synced.get(position).text : plain.get(position));
            row.setTypeface(active ? com.ylight.app.Fonts.bold(LyricsActivity.this)
                    : com.ylight.app.Fonts.regular(LyricsActivity.this));
            row.setTextColor(active ? Themes.accentColor(LyricsActivity.this)
                    : Themes.textPrimary(LyricsActivity.this));
            return row;
        }

        /** A word-synced line: the sung word is lit, the rest of the line dim. */
        private void bindWordLine(TextView row, int position) {
            com.ylight.app.lyrics.WordLyrics.Line line = wordLyrics.lines.get(position);
            boolean activeLine = position == activeIndex;
            android.text.SpannableStringBuilder text =
                    new android.text.SpannableStringBuilder();
            int accent = Themes.accentColor(LyricsActivity.this);
            int dim = Themes.textSecondary(LyricsActivity.this);
            int normal = Themes.textPrimary(LyricsActivity.this);
            for (int i = 0; i < line.words.size(); i++) {
                if (i > 0) {
                    text.append(' ');
                }
                com.ylight.app.lyrics.WordLyrics.Word word = line.words.get(i);
                int start = text.length();
                text.append(word.text);
                int end = text.length();
                int color;
                if (activeLine && i == activeWordIndex) {
                    color = accent; // the word being sung right now
                } else if (activeLine) {
                    color = normal;  // the rest of the active line
                } else {
                    color = dim;     // other lines
                }
                text.setSpan(new android.text.style.ForegroundColorSpan(color),
                        start, end, android.text.Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
            }
            row.setText(text);
            row.setTypeface(activeLine
                    ? com.ylight.app.Fonts.bold(LyricsActivity.this)
                    : com.ylight.app.Fonts.regular(LyricsActivity.this));
        }
    }
}
