package com.ylight.app.player;

import android.app.Activity;
import android.content.res.ColorStateList;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.SeekBar;
import android.widget.TextView;

import androidx.media3.common.Player;

import com.ylight.app.ImageLoader;
import com.ylight.app.R;
import com.ylight.app.innertube.Track;
import com.ylight.app.ui.TrackActions;
import com.ylight.app.ui.TrackAdapter;

import java.util.List;
import java.util.Locale;

/**
 * Full-screen player: art, seek bar, transport, shuffle/repeat and the
 * logical queue. All state lives in PlaybackService; this screen only renders
 * and forwards intents.
 */
public final class PlayerActivity extends Activity implements PlaybackService.Listener {

    private ImageView art;
    private ImageView shuffle;
    private ImageView prev;
    private ImageView toggle;
    private ImageView next;
    private ImageView repeat;
    private TextView title;
    private TextView artist;
    private TextView positionLabel;
    private TextView durationLabel;
    private SeekBar seekBar;
    private ListView queueList;
    private TrackAdapter queueAdapter;

    private final Handler main = new Handler(Looper.getMainLooper());
    private boolean userSeeking;
    private int lastQueueIndex = -2;
    private int lastQueueSize = -1;
    private String lastArtUrl;

    private final Runnable tick = new Runnable() {
        @Override
        public void run() {
            refresh();
            main.postDelayed(this, 500);
        }
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_player);
        art = findViewById(R.id.player_art);
        shuffle = findViewById(R.id.player_shuffle);
        prev = findViewById(R.id.player_prev);
        toggle = findViewById(R.id.player_toggle);
        next = findViewById(R.id.player_next);
        repeat = findViewById(R.id.player_repeat);
        title = findViewById(R.id.player_title);
        artist = findViewById(R.id.player_artist);
        positionLabel = findViewById(R.id.player_position);
        durationLabel = findViewById(R.id.player_duration);
        seekBar = findViewById(R.id.player_seek);
        queueList = findViewById(R.id.player_queue);
        queueAdapter = new TrackAdapter(this);
        queueList.setAdapter(queueAdapter);

        prev.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                PlaybackService.skipPrevious();
                refresh();
            }
        });
        toggle.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                PlaybackService.togglePlayPause();
                refresh();
            }
        });
        next.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                PlaybackService.skipNext();
                refresh();
            }
        });
        shuffle.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                PlaybackService.setShuffleEnabled(!PlaybackService.isShuffleEnabled());
                refresh();
            }
        });
        repeat.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int current = PlaybackService.repeatMode();
                int nextMode = current == Player.REPEAT_MODE_OFF
                        ? Player.REPEAT_MODE_ALL
                        : current == Player.REPEAT_MODE_ALL
                        ? Player.REPEAT_MODE_ONE : Player.REPEAT_MODE_OFF;
                PlaybackService.setRepeatMode(nextMode);
                refresh();
            }
        });
        queueList.setOnItemClickListener(new android.widget.AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(android.widget.AdapterView<?> parent, View v,
                                    int position, long id) {
                PlaybackService.playAtQueueIndex(position);
            }
        });
        queueList.setOnItemLongClickListener(new android.widget.AdapterView.OnItemLongClickListener() {
            @Override
            public boolean onItemLongClick(android.widget.AdapterView<?> parent, View v,
                                           int position, long id) {
                if (position >= 0 && position < queueAdapter.tracks.size()) {
                    TrackActions.show(PlayerActivity.this,
                            queueAdapter.tracks.get(position));
                }
                return true;
            }
        });
        seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar bar, int progress, boolean fromUser) {
                if (fromUser) {
                    positionLabel.setText(formatTime(progress * 1000L));
                }
            }

            @Override
            public void onStartTrackingTouch(SeekBar bar) {
                userSeeking = true;
            }

            @Override
            public void onStopTrackingTouch(SeekBar bar) {
                userSeeking = false;
                PlaybackService.seekToMs(bar.getProgress() * 1000L);
            }
        });
    }

    @Override
    protected void onStart() {
        super.onStart();
        PlaybackService.addListener(this);
        main.post(tick);
    }

    @Override
    protected void onStop() {
        PlaybackService.removeListener(this);
        main.removeCallbacks(tick);
        super.onStop();
    }

    @Override
    public void onChanged() {
        refresh();
    }

    private void refresh() {
        int accent = getColor(R.color.tab_active);
        int icon = getColor(R.color.player_icon);

        Track track = PlaybackService.currentTrack();
        if (track != null) {
            title.setText(track.title != null ? track.title : track.videoId);
            artist.setText(track.author != null ? track.author : "");
            String artUrl = track.thumbnailUrl;
            if (artUrl != null ? !artUrl.equals(lastArtUrl) : lastArtUrl != null) {
                lastArtUrl = artUrl;
                if (artUrl != null && !artUrl.isEmpty()) {
                    ImageLoader.load(artUrl, art);
                } else {
                    art.setImageDrawable(null);
                }
            }
        }

        tint(prev, icon);
        tint(next, icon);
        tint(toggle, icon);
        tint(shuffle, PlaybackService.isShuffleEnabled() ? accent : icon);
        int repeatMode = PlaybackService.repeatMode();
        repeat.setImageResource(repeatMode == Player.REPEAT_MODE_ALL
                ? R.drawable.ic_repeat_all
                : repeatMode == Player.REPEAT_MODE_ONE ? R.drawable.ic_repeat_one
                : R.drawable.ic_repeat_off);
        tint(repeat, repeatMode == Player.REPEAT_MODE_OFF ? icon : accent);
        toggle.setImageResource(PlaybackService.isPlaying()
                ? R.drawable.ic_transport_pause : R.drawable.ic_transport_play);

        long duration = PlaybackService.durationMs();
        long position = PlaybackService.currentPositionMs();
        if (duration > 0) {
            int max = (int) Math.min(Integer.MAX_VALUE, duration / 1000L);
            if (seekBar.getMax() != max) {
                seekBar.setMax(max);
            }
            if (!userSeeking) {
                seekBar.setProgress((int) Math.min(max, position / 1000L));
                positionLabel.setText(formatTime(position));
            }
            durationLabel.setText(formatTime(duration));
        } else {
            if (!userSeeking) {
                positionLabel.setText(formatTime(position));
            }
            durationLabel.setText("--:--");
        }

        int index = PlaybackService.queueIndex();
        List<Track> snapshot = PlaybackService.queueSnapshot();
        if (index != lastQueueIndex || snapshot.size() != lastQueueSize) {
            boolean indexChanged = index != lastQueueIndex;
            lastQueueIndex = index;
            lastQueueSize = snapshot.size();
            queueAdapter.setTracks(snapshot);
            if (indexChanged && index >= 0 && index < snapshot.size()) {
                queueList.setSelection(index);
            }
        }
    }

    private static void tint(ImageView view, int color) {
        view.setImageTintList(ColorStateList.valueOf(color));
    }

    private static String formatTime(long ms) {
        if (ms < 0) {
            return "--:--";
        }
        long seconds = ms / 1000L;
        return String.format(Locale.US, "%d:%02d", seconds / 60, seconds % 60);
    }
}
