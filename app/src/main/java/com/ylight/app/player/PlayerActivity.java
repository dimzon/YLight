package com.ylight.app.player;

import android.app.Activity;
import android.content.ComponentName;

import androidx.media3.session.MediaController;
import androidx.media3.session.SessionToken;

import com.google.common.util.concurrent.ListenableFuture;
import android.content.DialogInterface;
import android.content.pm.ActivityInfo;
import android.content.res.ColorStateList;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.SeekBar;
import android.widget.TextView;

import androidx.media3.common.Player;

import com.ylight.app.AppWiring;
import com.ylight.app.ImageLoader;
import com.ylight.app.R;
import com.ylight.app.Themes;
import com.ylight.app.innertube.Track;
import com.ylight.app.library.LibraryActions;
import com.ylight.app.library.LibraryRepository;
import com.ylight.app.ui.BackButton;
import com.ylight.app.ui.TrackActions;
import com.ylight.app.ui.TrackAdapter;
import com.ylight.app.ui.TokenDialogs;

import java.util.List;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * Full-screen player: art, seek bar, transport, shuffle/repeat and the
 * logical queue. All state lives in PlaybackService; this screen only renders
 * and forwards intents.
 */
public final class PlayerActivity extends Activity implements PlaybackService.Listener {
    @Override
    protected void attachBaseContext(android.content.Context base) {
        super.attachBaseContext(com.ylight.app.Themes.wrap(base));
    }


    private ImageView art;
    private ImageView likeButton;
    private ImageView shuffle;
    private ImageView prev;
    private ImageView toggle;
    private ImageView next;
    private ImageView repeat;
    private TextView title;
    private TextView artist;
    private TextView positionLabel;
    private TextView durationLabel;
    private TextView speedView;
    private TextView sleepView;
    private TextView radioView;
    private TextView abView;
    private TextView infoOverlay;
    private ImageView infoToggle;
    private ImageView visualizerToggle;
    private ImageView vizFullscreen;
    private android.view.TextureView glPlayerViz;
    private TextureGlRenderer vizGl;
    private SpectrumRenderer vizRenderer;
    private final SpectrumSource vizSource = new SpectrumSource();
    private boolean vizOverlayOn;
    private PlaybackService.Connection playbackConnection;
    private ListenableFuture<MediaController> controllerFuture;
    private boolean showInfo;
    private int dragFromPosition = -1;
    private float dragStartRawY;
    private int dragRowHeightPx;
    private View dragRowView;
    private int dragPointerId = -1;
    private TokenDialogs.DialogHandle openDialog;
    private volatile int vizArtGeneration;
    private SeekBar seekBar;
    private HeatmapView heatmapView;
    private String heatmapVideoId;
    private Heatmap loadedHeatmap;
    private int heatmapGeneration;
    private ListView queueList;
    private TrackAdapter queueAdapter;
    private int sleepMinutes;

    private final Handler main = new Handler(Looper.getMainLooper());
    private boolean userSeeking;
    private int lastQueueIndex = -2;
    private int lastQueueSize = -1;
    private int lastQueueVersion = -1;
    private String lastArtUrl;
    private String lastLikeVideoId;
    private boolean lastLiked;
    private boolean lastDisliked;

    private static final ExecutorService LIKE_IO =
            Executors.newSingleThreadExecutor();
    private static final ExecutorService HEATMAP_IO =
            Executors.newSingleThreadExecutor();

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
        playbackConnection = new PlaybackService.Connection(this);
        com.ylight.app.AppWiring.init(this);
        Themes.apply(this);
        com.ylight.app.AppWiring.applyOrientation(this);
        setContentView(R.layout.activity_player);
        com.ylight.app.ui.UiStyle.tintControls(getWindow().getDecorView(), this);
        BackButton.bind(this);
        art = findViewById(R.id.player_art);
        infoOverlay = findViewById(R.id.player_info_overlay);
        infoToggle = findViewById(R.id.player_info_toggle);
        visualizerToggle = findViewById(R.id.player_visualizer);
        vizFullscreen = findViewById(R.id.player_viz_fullscreen);
        glPlayerViz = findViewById(R.id.player_viz_gl);
        vizRenderer = new SpectrumRenderer(
                Themes.accentColor(this), true, vizSource,
                com.ylight.app.AppWiring.vizSettings());
        vizGl = new TextureGlRenderer(vizRenderer);
        glPlayerViz.setSurfaceTextureListener(vizGl);
        showInfo = AppWiring.playerInfoEnabled();
        vizOverlayOn = com.ylight.app.AppWiring.vizOverlayEnabled();
        if (savedInstanceState != null) {
            vizOverlayOn = savedInstanceState.getBoolean("vizOverlay", vizOverlayOn);
        }
        likeButton = findViewById(R.id.player_like);
        shuffle = findViewById(R.id.player_shuffle);
        prev = findViewById(R.id.player_prev);
        toggle = findViewById(R.id.player_toggle);
        next = findViewById(R.id.player_next);
        repeat = findViewById(R.id.player_repeat);
        title = findViewById(R.id.player_title);
        artist = findViewById(R.id.player_artist);
        positionLabel = findViewById(R.id.player_position);
        durationLabel = findViewById(R.id.player_duration);
        speedView = findViewById(R.id.player_speed);
        sleepView = findViewById(R.id.player_sleep);
        radioView = findViewById(R.id.player_radio);
        findViewById(R.id.player_dsp).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new android.content.Intent(
                        PlayerActivity.this, DspActivity.class));
            }
        });
        seekBar = findViewById(R.id.player_seek);
        heatmapView = findViewById(R.id.player_heatmap);
        abView = findViewById(R.id.player_ab);
        abView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onAbClicked();
            }
        });
        abView.setOnLongClickListener(new View.OnLongClickListener() {
            @Override
            public boolean onLongClick(View v) {
                PlaybackService.clearAbLoop();
                refresh();
                return true;
            }
        });
        queueList = findViewById(R.id.player_queue);
        queueAdapter = new TrackAdapter(this);
        queueAdapter.setDragHandleEnabled(true);
        queueAdapter.setOnTrackLongClick(new TrackAdapter.OnTrackLongClick() {
            @Override
            public void onLongClick(Track track, int position) {
                showQueueTrackMenu(track, position);
            }
        });
        queueAdapter.setOnDragHandleTouch(new TrackAdapter.OnDragHandleTouch() {
            @Override
            public boolean onDragTouch(View handle, MotionEvent event, int position) {
                return onQueueDragTouch(handle, event, position);
            }
        });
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
        likeButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                cycleLikeCurrentTrack();
                refresh();
            }
        });
        shuffle.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                PlaybackService.setShuffleEnabled(!PlaybackService.isShuffleEnabled());
                android.widget.Toast.makeText(PlayerActivity.this,
                        PlaybackService.isShuffleEnabled()
                                ? R.string.shuffle_on : R.string.shuffle_off,
                        android.widget.Toast.LENGTH_SHORT).show();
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
                // Resolve against the live queue: the adapter snapshot can
                // lag a background replacement by up to one tick.
                if (position < 0 || position >= queueAdapter.tracks.size()) {
                    return;
                }
                Track tapped = queueAdapter.tracks.get(position);
                int live = PlaybackService.indexOfVideoId(tapped.videoId);
                if (live >= 0) {
                    PlaybackService.playAtQueueIndex(live);
                }
            }
        });
        queueList.setOnItemLongClickListener(new android.widget.AdapterView.OnItemLongClickListener() {
            @Override
            public boolean onItemLongClick(android.widget.AdapterView<?> parent, View v,
                                           int position, long id) {
                if (position < 0 || position >= queueAdapter.tracks.size()) {
                    return true;
                }
                showQueueTrackMenu(queueAdapter.tracks.get(position), position);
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
        speedView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                final float[] speeds = {0.75f, 1f, 1.25f, 1.5f, 2f};
                String[] labels = {"0.75x", "1.0x", "1.25x", "1.5x", "2.0x"};
                int speedIndex = -1;
                float currentSpeed = PlaybackService.playbackSpeed();
                for (int i = 0; i < speeds.length; i++) {
                    if (Math.abs(speeds[i] - currentSpeed) < 0.001f) {
                        speedIndex = i;
                        break;
                    }
                }
                final TokenDialogs.DialogHandle dialog = TokenDialogs.options(
                        PlayerActivity.this,
                        getString(R.string.player_speed_title),
                        labels, speedIndex, false, new TokenDialogs.OnPick() {
                            @Override
                            public void onPick(int which) {
                                PlaybackService.setPlaybackSpeed(speeds[which]);
                                refresh();
                            }
                        });
                openDialog = dialog;
                dialog.setOnDismissListener(new DialogInterface.OnDismissListener() {
                    @Override
                    public void onDismiss(DialogInterface d) {
                        if (openDialog == dialog) {
                            openDialog = null;
                        }
                    }
                });
            }
        });
        sleepView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                final int[] minutes = {0, 15, 30, 45, 60};
                String[] labels = {
                        getString(R.string.player_sleep_off),
                        getString(R.string.player_sleep_minutes, 15),
                        getString(R.string.player_sleep_minutes, 30),
                        getString(R.string.player_sleep_minutes, 45),
                        getString(R.string.player_sleep_minutes, 60)
                };
                int sleepIndex = -1;
                for (int i = 0; i < minutes.length; i++) {
                    if (minutes[i] == sleepMinutes) {
                        sleepIndex = i;
                        break;
                    }
                }
                final TokenDialogs.DialogHandle dialog = TokenDialogs.options(
                        PlayerActivity.this,
                        getString(R.string.player_sleep), labels, sleepIndex, false,
                        new TokenDialogs.OnPick() {
                            @Override
                            public void onPick(int which) {
                                PlaybackService.setSleepTimerMinutes(minutes[which]);
                                sleepMinutes = minutes[which];
                                refresh();
                            }
                        });
                openDialog = dialog;
                dialog.setOnDismissListener(new DialogInterface.OnDismissListener() {
                    @Override
                    public void onDismiss(DialogInterface d) {
                        if (openDialog == dialog) {
                            openDialog = null;
                        }
                    }
                });
            }
        });
        radioView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                AppWiring.setRadioSeedEnabled(!AppWiring.radioSeedEnabled());
                refresh();
            }
        });
        infoToggle.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showInfo = !showInfo;
                AppWiring.setPlayerInfoEnabled(showInfo);
                refresh();
            }
        });
        visualizerToggle.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                setVizOverlay(!vizOverlayOn);
            }
        });
        vizFullscreen.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new android.content.Intent(
                        PlayerActivity.this, VisualizerActivity.class));
            }
        });
        if (vizOverlayOn) {
            // Restore after recreation (rotation/theme change/return from
            // fullscreen viz): visibility was only ever set in setVizOverlay.
            setVizOverlay(true);
        }
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putBoolean("vizOverlay", vizOverlayOn);
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Fullscreen and overlay share one VizSettings instance; nothing to resync.
        if (vizOverlayOn) {
            vizGl.resume();
            vizSource.ensure();
            vizFullscreen.setVisibility(View.VISIBLE);
        }
    }

    @Override
    protected void onPause() {
        vizGl.pause();
        vizSource.release();
        super.onPause();
    }

    @Override
    protected void onStart() {
        super.onStart();
        // Revive the service via binding if it stopped at a queue end; its
        // onCreate restores the persisted queue this screen reads. Binding is
        // allowed while resuming from background; startService() is promoted
        // later, once this window is focused.
        playbackConnection.bind();
        // A live controller keeps the session/service from stopping
        // itself when playback reaches the end of the timeline.
        SessionToken token = new SessionToken(this,
                new ComponentName(this, PlaybackService.class));
        controllerFuture = new MediaController.Builder(this, token).buildAsync();
        PlaybackService.addListener(this);
        // Force a full resync (badges, accent, highlight) on return: the
        // service may have restarted with a reset queueVersion while this
        // activity instance survived.
        lastQueueIndex = -2;
        lastQueueSize = -1;
        lastQueueVersion = -1;
        main.post(tick);
    }

    @Override
    protected void onStop() {
        if (openDialog != null) {
            openDialog.dismiss();
            openDialog = null;
        }
        PlaybackService.removeListener(this);
        main.removeCallbacks(tick);
        if (controllerFuture != null) {
            MediaController.releaseFuture(controllerFuture);
            controllerFuture = null;
        }
        playbackConnection.unbind();
        super.onStop();
    }

    @Override
    public void onWindowFocusChanged(boolean hasFocus) {
        super.onWindowFocusChanged(hasFocus);
        if (hasFocus) {
            startService(new android.content.Intent(this, PlaybackService.class));
        }
    }

    @Override
    public void onChanged() {
        refresh();
    }

    @Override
    protected void onDestroy() {
        if (openDialog != null) {
            openDialog.dismiss();
            openDialog = null;
        }
        if (vizGl != null) {
            vizGl.shutdown();
        }
        super.onDestroy();
    }

    private void loadVizArtwork() {
        String artUrl = null;
        try {
            com.ylight.app.innertube.Track track = PlaybackService.currentTrack();
            if (track != null) {
                artUrl = TrackAdapter.thumbUrlFor(track);
            }
        } catch (Exception ignored) {
        }
        final String url = artUrl;
        final int generation = ++vizArtGeneration;
        if (url == null || url.isEmpty()) {
            vizRenderer.setArtwork(null);
            return;
        }
        new Thread(() -> {
            android.graphics.Bitmap bmp = ImageLoader.loadBitmapSync(this, url);
            // Rapid skips complete out of order: drop stale loads.
            if (generation == vizArtGeneration) {
                vizRenderer.setArtwork(bmp);
            }
        }, "viz-artwork").start();
    }

    /** Toggles the visualizer overlay on the (dimmed) artwork. */
    private void setVizOverlay(boolean on) {
        vizOverlayOn = on;
        com.ylight.app.AppWiring.setVizOverlayEnabled(on);
        if (on) {
            ((android.view.ViewGroup) art.getParent()).setBackgroundColor(0xFF000000);
            art.setAlpha(0.32f);
            glPlayerViz.setVisibility(View.VISIBLE);
            vizGl.resume();
            vizFullscreen.setVisibility(View.VISIBLE);
            vizSource.ensure();
            loadVizArtwork();
        } else {
            glPlayerViz.setVisibility(View.GONE);
            vizGl.pause();
            ((android.view.ViewGroup) art.getParent()).setBackgroundColor(0x00000000);
            art.setAlpha(1f);
            vizFullscreen.setVisibility(View.GONE);
        }
        refresh();
    }

    /** Tri-state rating cycle, like the repeat button: none -> liked -> disliked -> none. */
    private void cycleLikeCurrentTrack() {
        Track track = PlaybackService.currentTrack();
        if (track == null || track.videoId == null || track.videoId.isEmpty()) {
            return;
        }
        LibraryRepository repository = AppWiring.library();
        if (repository == null) {
            return;
        }
        LibraryActions actions = new LibraryActions(repository);
        boolean nowLiked;
        boolean nowDisliked;
        int toast;
        if (!lastLiked && !lastDisliked) {
            nowLiked = actions.toggleLike(track);
            nowDisliked = false;
            toast = R.string.player_like_liked;
        } else if (lastLiked) {
            nowLiked = false;
            nowDisliked = actions.toggleDislike(track);
            toast = R.string.player_like_disliked;
        } else {
            actions.toggleDislike(track);
            nowLiked = false;
            nowDisliked = false;
            toast = R.string.player_like_none;
        }
        lastLikeVideoId = track.videoId;
        lastLiked = nowLiked;
        lastDisliked = nowDisliked;
        Runnable sync = actions.feedbackSync(track.videoId, nowLiked, nowDisliked);
        if (sync != null) {
            LIKE_IO.execute(sync);
        }
        android.widget.Toast.makeText(this, toast,
                android.widget.Toast.LENGTH_SHORT).show();
    }

    private void updateLikeButton(Track track, int accent, int icon) {
        if (likeButton == null) {
            return;
        }
        String videoId = track != null ? track.videoId : null;
        if (videoId == null || !videoId.equals(lastLikeVideoId)) {
            lastLikeVideoId = videoId;
            lastLiked = false;
            lastDisliked = false;
            LibraryRepository repository = AppWiring.library();
            if (repository != null && videoId != null) {
                LibraryActions actions = new LibraryActions(repository);
                lastLiked = actions.isLiked(videoId);
                lastDisliked = actions.isDisliked(videoId);
            }
        }
        likeButton.setImageResource(lastLiked ? R.drawable.ic_rating_liked
                : lastDisliked ? R.drawable.ic_rating_disliked
                : R.drawable.ic_rating_none);
        likeButton.setContentDescription(getString(lastLiked
                ? R.string.player_like_liked
                : lastDisliked ? R.string.player_like_disliked
                : R.string.player_like_none));
        tint(likeButton, lastLiked ? accent : icon);
    }

    /**
     * Finds the live queue index of the long-pressed row: the same Track
     * instance closest to the original position, then the original position
     * if it still holds the same videoId, then the nearest videoId match.
     */
    private static int liveQueueIndex(final Track track, final int hint) {
        if (track == null || track.videoId == null) {
            return -1;
        }
        List<Track> live = PlaybackService.queueSnapshot();
        int identity = -1;
        int identityDistance = Integer.MAX_VALUE;
        for (int i = 0; i < live.size(); i++) {
            if (live.get(i) == track) {
                int distance = Math.abs(i - hint);
                if (distance < identityDistance) {
                    identityDistance = distance;
                    identity = i;
                }
            }
        }
        if (identity >= 0) {
            return identity;
        }
        if (hint >= 0 && hint < live.size()
                && track.videoId.equals(live.get(hint).videoId)) {
            return hint;
        }
        int nearest = -1;
        int nearestDistance = Integer.MAX_VALUE;
        for (int i = 0; i < live.size(); i++) {
            Track candidate = live.get(i);
            if (track.videoId.equals(candidate.videoId)) {
                int distance = Math.abs(i - hint);
                if (distance < nearestDistance) {
                    nearestDistance = distance;
                    nearest = i;
                }
            }
        }
        return nearest;
    }

    private void showQueueTrackMenu(final Track track, final int position) {
        if (track == null) {
            return;
        }
        final java.util.ArrayList<String> labels = new java.util.ArrayList<String>();
        final java.util.ArrayList<Integer> actions = new java.util.ArrayList<Integer>();
        labels.add(getString(R.string.queue_play));
        actions.add(0);
        labels.add(getString(R.string.queue_play_next));
        actions.add(1);
        if (position > 0) {
            labels.add(getString(R.string.queue_move_up));
            actions.add(2);
        }
        if (position < queueAdapter.tracks.size() - 1) {
            labels.add(getString(R.string.queue_move_down));
            actions.add(3);
        }
        labels.add(getString(R.string.queue_remove));
        actions.add(4);
        labels.add(getString(R.string.queue_more));
        actions.add(5);
        final TokenDialogs.DialogHandle dialog = TokenDialogs.options(
                PlayerActivity.this,
                track.title != null ? track.title : track.videoId,
                labels.toArray(new String[0]), -1, false,
                new TokenDialogs.OnPick() {
                    @Override
                    public void onPick(int which) {
                        int action = actions.get(which);
                        if (action == 5) {
                            TrackActions.show(PlayerActivity.this, track);
                        } else {
                            // Re-resolve the exact row: background queue
                            // mutations while this dialog was open may have
                            // shifted indices, and the queue allows duplicate
                            // tracks (videoId alone picks the wrong copy).
                            int live = liveQueueIndex(track, position);
                            if (live >= 0) {
                                if (action == 0) {
                                    PlaybackService.playAtQueueIndex(live);
                                } else if (action == 1) {
                                    PlaybackService.playNext(live);
                                } else if (action == 2 && live > 0) {
                                    PlaybackService.moveQueueItem(live, live - 1);
                                } else if (action == 3) {
                                    PlaybackService.moveQueueItem(live, live + 1);
                                } else if (action == 4) {
                                    PlaybackService.removeFromQueue(live);
                                }
                            }
                        }
                        refresh();
                    }
                });
        openDialog = dialog;
        dialog.setOnDismissListener(new DialogInterface.OnDismissListener() {
            @Override
            public void onDismiss(DialogInterface d) {
                if (openDialog == dialog) {
                    openDialog = null;
                }
            }
        });
    }

    private void onAbClicked() {
        com.ylight.app.player.AbLoop loop = PlaybackService.abLoop();
        if (loop == null || loop.startMs() == null
                || (loop.startMs() != null && loop.endMs() != null)) {
            // No loop yet, or a complete one: (re)start at the current position.
            PlaybackService.setAbLoopStart();
        } else {
            // A is set: close the loop at the current position.
            PlaybackService.setAbLoopEnd();
        }
        // The service posts the change; refresh shortly after to read it back.
        abView.postDelayed(new Runnable() {
            @Override
            public void run() {
                refresh();
            }
        }, 120);
    }

    private void updateAbLabel() {
        com.ylight.app.player.AbLoop loop = PlaybackService.abLoop();
        int accent = Themes.accentColor(PlayerActivity.this);
        int icon = Themes.playerIcon(PlayerActivity.this);
        if (loop == null || loop.startMs() == null) {
            abView.setText(R.string.player_ab);
            abView.setTextColor(icon);
        } else if (loop.endMs() == null) {
            abView.setText(getString(R.string.player_ab_a,
                    formatTime(loop.startMs())));
            abView.setTextColor(accent);
        } else {
            abView.setText(getString(R.string.player_ab_ab,
                    formatTime(loop.startMs()), formatTime(loop.endMs())));
            abView.setTextColor(accent);
        }
    }

    private void refresh() {
        int accent = Themes.accentColor(this);
        if (vizRenderer != null) {
            vizRenderer.setAccent(accent);
        }
        int icon = Themes.playerIcon(PlayerActivity.this);
        seekBar.setProgressTintList(ColorStateList.valueOf(accent));
        seekBar.setThumbTintList(ColorStateList.valueOf(accent));

        heatmapView.setAccent(accent);
        Track track = PlaybackService.currentTrack();
        updateHeatmap(track);
        if (track != null) {
            com.ylight.app.format.TrackFormat.Lines lines =
                    com.ylight.app.ui.TrackFormats.lines(this,
                            com.ylight.app.format.TrackFormat.Surface.PLAYER, track);
            title.setText(lines.title);
            artist.setText(lines.subtitle != null ? lines.subtitle : "");
            String artUrl = TrackAdapter.thumbUrlFor(track);
            if (artUrl != null ? !artUrl.equals(lastArtUrl) : lastArtUrl != null) {
                lastArtUrl = artUrl;
                if (artUrl != null && !artUrl.isEmpty()) {
                    ImageLoader.load(artUrl, art);
                    if (vizOverlayOn) {
                        loadVizArtwork();
                    }
                } else {
                    art.setImageDrawable(null);
                }
            }
        }

        tint(prev, icon);
        tint(next, icon);
        tint(toggle, icon);
        shuffle.setImageResource(PlaybackService.isShuffleEnabled()
                ? R.drawable.ic_mode_shuffle_on
                : R.drawable.ic_mode_shuffle_off);
        tint(shuffle, PlaybackService.isShuffleEnabled() ? accent : icon);
        int repeatMode = PlaybackService.repeatMode();
        repeat.setImageResource(repeatMode == Player.REPEAT_MODE_ALL
                ? R.drawable.ic_mode_repeat_all
                : repeatMode == Player.REPEAT_MODE_ONE ? R.drawable.ic_mode_repeat_one
                : R.drawable.ic_mode_repeat_off);
        tint(repeat, repeatMode == Player.REPEAT_MODE_OFF ? icon : accent);
        updateLikeButton(track, accent, icon);
        toggle.setImageResource(PlaybackService.isPlaying()
                || PlaybackService.isLoadingItem() || PlaybackService.isBuffering()
                ? R.drawable.ic_playback_pause : R.drawable.ic_playback_play);
        speedView.setText(PlaybackService.playbackSpeed() + "x");
        sleepView.setText(sleepMinutes > 0
                ? getString(R.string.player_sleep_minutes, sleepMinutes)
                : getString(R.string.player_sleep));
        radioView.setTextColor(AppWiring.radioSeedEnabled()
                ? accent : Themes.playerIcon(PlayerActivity.this));
        if (showInfo) {
            infoOverlay.setText(sourceInfoText());
            infoOverlay.setVisibility(View.VISIBLE);
        } else {
            infoOverlay.setVisibility(View.GONE);
        }
        tint(infoToggle, showInfo ? accent : icon);
        tint(visualizerToggle, vizOverlayOn ? accent : icon);
        if (vizOverlayOn) {
            vizSource.ensure();
        }

        updateAbLabel();

        long duration = PlaybackService.durationMs();
        long position = PlaybackService.currentPositionMs();
        if (duration > 0) {
            int max = (int) Math.min(Integer.MAX_VALUE, duration / 1000L);
            if (seekBar.getMax() != max) {
                seekBar.setMax(max);
            }
            seekBar.setSecondaryProgress(
                    (int) Math.min(max, PlaybackService.bufferedPositionMs() / 1000L));
            if (!userSeeking) {
                seekBar.setProgress((int) Math.min(max, position / 1000L));
                positionLabel.setText(formatTime(position));
            }
            durationLabel.setText(formatTime(duration));
        } else {
            if (!userSeeking) {
                seekBar.setProgress(0);
                seekBar.setSecondaryProgress(0);
                positionLabel.setText(formatTime(position));
            }
            durationLabel.setText("--:--");
        }

        PlaybackService.QueueState state = PlaybackService.queueState();
        int index = state.index;
        List<Track> snapshot = state.tracks;
        int version = state.version;
        if (index != lastQueueIndex || snapshot.size() != lastQueueSize
                || version != lastQueueVersion) {
            if (dragFromPosition >= 0) {
                // Defer the rebind until the drag ends: recycling the
                // dragged row mid-gesture loses its offset/identity.
                // lastQueue* stay stale, so the next tick resyncs.
                return;
            }
            boolean indexChanged = index != lastQueueIndex;
            boolean contentChanged = snapshot.size() != lastQueueSize
                    || version != lastQueueVersion;
            // Follow the current track only when it is not already on
            // screen: pinning it to the top on every change (including
            // taps on visible rows) made the queue jump under the finger.
            int firstVisible = queueList.getFirstVisiblePosition();
            int lastVisible = queueList.getLastVisiblePosition();
            boolean currentVisible = firstVisible >= 0
                    && index >= firstVisible && index <= lastVisible;
            lastQueueIndex = index;
            lastQueueSize = snapshot.size();
            lastQueueVersion = version;
            queueAdapter.setCurrentIndex(index);
            if (contentChanged) {
                queueAdapter.setTracks(snapshot);
            } else {
                // Index-only change (auto-advance): highlight moves, the
                // id set did not - skip the badge DB queries.
                queueAdapter.notifyHighlightOnly();
            }
            if (indexChanged && !currentVisible
                    && index >= 0 && index < snapshot.size()) {
                queueList.setSelection(index);
            }
        }
    }

    /** Fetches the "Most replayed" graph once per playing video and shows it when it fits. */
    private void updateHeatmap(Track track) {
        if (track == null || track.videoId == null) {
            heatmapVideoId = null;
            loadedHeatmap = null;
            heatmapView.setHeatmap(null);
            return;
        }
        if (!track.videoId.equals(heatmapVideoId)) {
            heatmapVideoId = track.videoId;
            loadedHeatmap = null;
            heatmapView.setHeatmap(null);
            final String id = track.videoId;
            final int generation = ++heatmapGeneration;
            HEATMAP_IO.execute(new Runnable() {
                @Override
                public void run() {
                    Heatmap fetched = null;
                    try {
                        fetched = com.ylight.app.innertube.YtMusic.heatmap(id);
                    } catch (Exception ignored) {
                        // The graph is optional: no network or no graph means no strip.
                    }
                    final Heatmap result = fetched;
                    main.post(new Runnable() {
                        @Override
                        public void run() {
                            if (generation != heatmapGeneration
                                    || !id.equals(heatmapVideoId)) {
                                return;
                            }
                            loadedHeatmap = result;
                            applyHeatmap();
                        }
                    });
                }
            });
        }
        applyHeatmap();
    }

    private void applyHeatmap() {
        if (loadedHeatmap == null) {
            heatmapView.setHeatmap(null);
            return;
        }
        long duration = PlaybackService.durationMs();
        if (duration <= 0L) {
            return;
        }
        float secs = duration / 1000f;
        heatmapView.setHeatmap(loadedHeatmap.fits(secs) ? loadedHeatmap : null);
    }

    private String sourceInfoText() {
        android.os.Bundle extras = PlaybackService.currentSourceExtras();
        if (extras == null) {
            return "";
        }
        long bitrate = extras.getLong("ylight_bitrate", 0);
        String bitrateText = bitrate > 0
                ? String.valueOf(Math.round(bitrate / 1000f)) + " kbps" : "\u2014";
        int itag = extras.getInt("ylight_itag", 0);
        int sampleRate = extras.getInt("ylight_sample_rate", 0);
        String sampleRateText = sampleRate > 0 ? sampleRate + " Hz" : "\u2014";
        String codec = codecOf(extras.getString("ylight_codec", null));
        if ("\u2014".equals(codec)) {
            codec = codecOf(extras.getString("ylight_mime", ""));
        }
        StringBuilder text = new StringBuilder();
        text.append(getString(R.string.player_info_bitrate, bitrateText));
        text.append('\n').append(getString(R.string.player_info_sample_rate, sampleRateText));
        text.append('\n').append(getString(R.string.player_info_codec, codec));
        if (itag > 0) {
            text.append('\n').append(getString(R.string.player_info_itag, itag));
        }
        text.append('\n').append(getString(R.string.player_info_source,
                sourceLabel(extras.getString("ylight_source", "net"))));
        return text.toString();
    }

    private static String codecOf(String mime) {
        if (mime == null || mime.isEmpty()) {
            return "\u2014";
        }
        String token = mime.trim();
        int from = token.indexOf("codecs=\"");
        if (from >= 0) {
            int to = token.indexOf('"', from + 8);
            if (to > from) {
                token = token.substring(from + 8, to);
            }
        }
        String lower = token.toLowerCase(java.util.Locale.ROOT);
        if (lower.startsWith("mp4a") || lower.contains("audio/mp4")
                || lower.contains("audio/aac") || lower.contains("audio/x-m4a")) {
            return "AAC";
        }
        if (lower.startsWith("opus") || lower.contains("audio/webm")
                || lower.contains("audio/opus") || lower.contains("matroska")) {
            return "Opus";
        }
        if (lower.startsWith("flac") || lower.contains("audio/flac")) {
            return "FLAC";
        }
        if (lower.startsWith("vorbis") || lower.contains("audio/vorbis")) {
            return "Vorbis";
        }
        if (lower.startsWith("mp3") || lower.contains("audio/mpeg")) {
            return "MP3";
        }
        return "\u2014";
    }

    private String sourceLabel(String kind) {
        if ("cache".equals(kind)) {
            return getString(R.string.player_info_cache);
        }
        if ("file".equals(kind)) {
            return getString(R.string.player_info_file);
        }
        if ("sabr".equals(kind)) {
            return getString(R.string.player_info_sabr);
        }
        return getString(R.string.player_info_network);
    }

    private boolean onQueueDragTouch(View handle, MotionEvent event, int position) {
        android.view.ViewGroup row = (android.view.ViewGroup) handle.getParent();
        switch (event.getActionMasked()) {
            case MotionEvent.ACTION_DOWN:
                if (dragFromPosition >= 0) {
                    return true; // second finger: do not hijack the drag
                }
                dragFromPosition = position;
                dragPointerId = event.getPointerId(event.getActionIndex());
                dragStartRawY = event.getRawY(event.getActionIndex());
                dragRowView = row;
                row.requestDisallowInterceptTouchEvent(true);
                dragRowHeightPx = row.getHeight() > 0 ? row.getHeight()
                        : (int) (56 * getResources().getDisplayMetrics().density);
                row.setTranslationZ(16 * getResources().getDisplayMetrics().density);
                handle.performHapticFeedback(android.view.HapticFeedbackConstants.LONG_PRESS);
                return true;
            case MotionEvent.ACTION_MOVE: {
                int pointerIndex = event.findPointerIndex(dragPointerId);
                if (pointerIndex < 0 || dragRowView == null) {
                    return true;
                }
                float rawY = event.getRawY(pointerIndex);
                dragRowView.setTranslationY(rawY - dragStartRawY);
                // Edge auto-scroll: the intercepted touch never reaches
                // the list, so scroll it ourselves near the edges.
                int[] loc = new int[2];
                queueList.getLocationOnScreen(loc);
                int edgePx = (int) (56 * getResources().getDisplayMetrics().density);
                if (rawY < loc[1] + edgePx
                        && queueList.getFirstVisiblePosition() > 0) {
                    queueList.smoothScrollBy(-dragRowHeightPx, 80);
                } else if (rawY > loc[1] + queueList.getHeight() - edgePx
                        && queueList.getLastVisiblePosition()
                                < queueAdapter.tracks.size() - 1) {
                    queueList.smoothScrollBy(dragRowHeightPx, 80);
                }
                return true;
            }
            case MotionEvent.ACTION_UP: {
                if (dragFromPosition < 0
                        || event.getPointerId(event.getActionIndex()) != dragPointerId) {
                    return true;
                }
                int dy = (int) Math.round(
                        event.getRawY(event.getActionIndex()) - dragStartRawY);
                int target = dragFromPosition + (dragRowHeightPx > 0
                        ? Math.round((float) dy / dragRowHeightPx) : 0);
                target = Math.max(0, Math.min(target, queueAdapter.tracks.size() - 1));
                int from = dragFromPosition;
                endQueueDrag();
                row.requestDisallowInterceptTouchEvent(false);
                if (target != from) {
                    PlaybackService.moveQueueItem(from, target);
                }
                refresh();
                return true;
            }
            case MotionEvent.ACTION_CANCEL:
                endQueueDrag();
                row.requestDisallowInterceptTouchEvent(false);
                return true;
            default:
                return dragFromPosition >= 0;
        }
    }

    private void endQueueDrag() {
        if (dragRowView != null) {
            dragRowView.setTranslationY(0);
            dragRowView.setTranslationZ(0);
            dragRowView = null;
        }
        dragFromPosition = -1;
        dragPointerId = -1;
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
