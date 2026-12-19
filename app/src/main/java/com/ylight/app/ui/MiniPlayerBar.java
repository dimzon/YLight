package com.ylight.app.ui;

import android.app.Activity;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;

import com.ylight.app.R;
import com.ylight.app.Themes;
import com.ylight.app.format.TrackFormat;
import com.ylight.app.innertube.Track;
import com.ylight.app.player.DspActivity;
import com.ylight.app.player.PlaybackService;
import com.ylight.app.player.PlayerActivity;

/** Shared mini-player bar backed by PlaybackService. */
public final class MiniPlayerBar implements PlaybackService.Listener {
    private static final long TICK_MS = 500;

    private final Activity activity;
    private final View root;
    private final TextView titleView;
    private final ImageView toggleView;
    private final SeekBar progressView;
    private final Handler main = new Handler(Looper.getMainLooper());

    private boolean running;
    private boolean scrubbing;
    private String lastTitle;
    private boolean lastShowPause;

    private final Runnable tick = new Runnable() {
        @Override
        public void run() {
            if (!running) {
                return;
            }
            update();
            main.postDelayed(this, TICK_MS);
        }
    };

    public MiniPlayerBar(Activity activity, View root) {
        this.activity = activity;
        this.root = root;
        titleView = root.findViewById(R.id.mini_title);
        toggleView = root.findViewById(R.id.mini_toggle);
        progressView = root.findViewById(R.id.mini_progress);
        UiStyle.tintControls(progressView, activity);

        progressView.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {
                scrubbing = true;
            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {
                scrubbing = false;
                long duration = PlaybackService.durationMs();
                if (duration > 0) {
                    PlaybackService.seekToMs(seekBar.getProgress() * duration / 1000);
                }
            }
        });

        View.OnClickListener openPlayer = new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                MiniPlayerBar.this.activity.startActivity(
                        new Intent(MiniPlayerBar.this.activity, PlayerActivity.class));
            }
        };
        root.setOnClickListener(openPlayer);
        titleView.setOnClickListener(openPlayer);
        toggleView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                PlaybackService.togglePlayPause();
                update();
            }
        });
        root.findViewById(R.id.mini_dsp).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                MiniPlayerBar.this.activity.startActivity(
                        new Intent(MiniPlayerBar.this.activity, DspActivity.class));
            }
        });
        root.findViewById(R.id.mini_prev).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                PlaybackService.skipPrevious();
                update();
            }
        });
        root.findViewById(R.id.mini_next).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                PlaybackService.skipNext();
                update();
            }
        });
    }

    public void start() {
        if (running) {
            return;
        }
        running = true;
        PlaybackService.addListener(this);
        main.post(tick);
    }

    public void stop() {
        if (!running) {
            return;
        }
        running = false;
        main.removeCallbacks(tick);
        PlaybackService.removeListener(this);
    }

    @Override
    public void onChanged() {
        main.post(new Runnable() {
            @Override
            public void run() {
                if (running) {
                    update();
                }
            }
        });
    }

    private void update() {
        // One line only: the mini-player shows the formatted title line
        // (the format setting may already merge artist into it).
        Track track = PlaybackService.currentTrack();
        String title = track != null
                ? TrackFormats.lines(activity, TrackFormat.Surface.MINI_PLAYER, track).title
                : PlaybackService.currentTitle();
        if (title == null) {
            root.setVisibility(View.GONE);
            lastTitle = null;
            return;
        }
        root.setVisibility(View.VISIBLE);
        if (!title.equals(lastTitle)) {
            titleView.setText(title);
            lastTitle = title;
        }
        int accent = Themes.accentColor(activity);
        // The toggle shows pause whenever playback is wanted — already
        // while the first track is still resolving/buffering, not only
        // once audio actually plays — so it can stop the load at any
        // point. Showing play during the load looked like the tap had
        // no effect at all.
        boolean showPause = PlaybackService.isPlaying()
                || PlaybackService.isLoadingItem() || PlaybackService.isBuffering();
        if (showPause != lastShowPause) {
            toggleView.setImageResource(showPause
                    ? R.drawable.ic_playback_pause : R.drawable.ic_playback_play);
            lastShowPause = showPause;
        }
        if (progressView != null && !scrubbing) {
            progressView.setProgressTintList(ColorStateList.valueOf(accent));
            progressView.setThumbTintList(ColorStateList.valueOf(accent));
            long duration = PlaybackService.durationMs();
            long position = PlaybackService.currentPositionMs();
            progressView.setProgress(duration > 0
                    ? (int) Math.min(1000, position * 1000 / duration) : 0);
        }
    }
}
