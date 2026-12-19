package com.ylight.app.player;

import android.app.Notification;
import android.app.PendingIntent;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.media3.common.AudioAttributes;
import androidx.media3.common.C;
import androidx.media3.common.MediaItem;
import androidx.media3.common.MediaMetadata;
import androidx.media3.common.Player;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.source.DefaultMediaSourceFactory;
import androidx.media3.exoplayer.upstream.DefaultLoadErrorHandlingPolicy;
import androidx.media3.exoplayer.upstream.LoadErrorHandlingPolicy;
import androidx.media3.common.audio.AudioProcessor;
import androidx.media3.exoplayer.DefaultRenderersFactory;
import androidx.media3.exoplayer.audio.AudioSink;
import androidx.media3.exoplayer.audio.DefaultAudioSink;
import androidx.media3.session.MediaSession;
import androidx.media3.session.MediaSessionService;

import com.ylight.app.AppWiring;
import com.ylight.app.StreamResolver;
import com.ylight.app.cache.CacheManager;
import com.ylight.app.core.UserSettingsStore;
import com.ylight.app.innertube.PlaybackTracking;
import com.ylight.app.innertube.StreamInfo;
import com.ylight.app.innertube.Track;
import com.ylight.app.innertube.TrackQueue;
import com.ylight.app.sabr.SabrSession;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * Foreground playback service. Owns the ExoPlayer instance and the track
 * queue; resolves googlevideo URLs lazily (one item ahead) on a worker
 * thread. Media streams go through the same YouTubeHttp client as API
 * traffic, so the selected network mode and transport apply.
 */
public final class PlaybackService extends MediaSessionService {

    public static final String TAG = "PlaybackService";
    private static final String CHANNEL_ID = "ylight_playback";
    /**
     * The same id Media3's default media notification uses: starting the
     * service in the foreground early keeps it alive while the TV session
     * and the player script are prepared, and Media3's richer notification
     * later replaces this one.
     */
    private static final int NOTIFICATION_ID = 1001;

    private static volatile PlaybackService instance;
    /** Mirrors onIsPlayingChanged for renderer threads without touching ExoPlayer. */
    private static volatile boolean playingCache;

    /** Direct stream URL -> track, so the recording data source can name cache entries. */
    private static final java.util.Map<String, Track> STREAM_TRACKS =
            new java.util.concurrent.ConcurrentHashMap<String, Track>();

    private static final int FOCUS_PAUSE = 0;
    private static final int FOCUS_DUCK = 1;
    private static final int FOCUS_IGNORE = 2;

    private AudioManager audioManager;
    private AudioFocusRequest audioFocusRequest;
    private int audioFocusGainType;
    private boolean focusPaused;
    private boolean ducked;

    private final AudioManager.OnAudioFocusChangeListener audioFocusListener =
            new AudioManager.OnAudioFocusChangeListener() {
                @Override
                public void onAudioFocusChange(int change) {
                    if (player == null) {
                        return;
                    }
                    int mode = AppWiring.audioFocusMode();
                    if (mode == FOCUS_IGNORE) {
                        return;
                    }
                    switch (change) {
                        case AudioManager.AUDIOFOCUS_LOSS_TRANSIENT:
                        case AudioManager.AUDIOFOCUS_LOSS_TRANSIENT_CAN_DUCK:
                            if (mode == FOCUS_DUCK) {
                                ducked = true;
                                player.setVolume(0.2f);
                            } else if (player.isPlaying() || player.getPlayWhenReady()) {
                                focusPaused = true;
                                player.pause();
                            }
                            break;
                        case AudioManager.AUDIOFOCUS_LOSS:
                            restoreVolume();
                            focusPaused = false;
                            player.pause();
                            break;
                        case AudioManager.AUDIOFOCUS_GAIN:
                            restoreVolume();
                            if (focusPaused) {
                                focusPaused = false;
                                player.play();
                            }
                            break;
                        default:
                            break;
                    }
                }
            };

    private MediaSession session;
    private ExoPlayer player;
    private DspAudioProcessor dspProcessor;
    private HeadTracker headTracker;
    /** Starts/stops the head sensor from the current DSP settings. */
    private final Runnable updateHeadTracking = new Runnable() {
        @Override
        public void run() {
            if (headTracker == null || player == null) {
                return;
            }
            com.ylight.app.dsp.DspSettings dsp =
                    com.ylight.app.AppWiring.dsp().settings();
            boolean track = dsp.binauralEnabled && dsp.headTrackingEnabled
                    && !dsp.isDirect() && player.isPlaying();
            if (track) {
                headTracker.start();
            } else {
                headTracker.stop();
            }
        }
    };
    private final DspController.Listener dspListener = new DspController.Listener() {
        @Override
        public void onSettingsChanged() {
            main.post(updateHeadTracking);
        }
    };
    /** Debug-only yaw injection: adb broadcast on sensor-less devices. */
    private final android.content.BroadcastReceiver debugHeadYawReceiver =
            new android.content.BroadcastReceiver() {
                @Override
                public void onReceive(android.content.Context context, Intent intent) {
                    float yaw = intent.getFloatExtra("yaw", 0f);
                    com.ylight.app.AppWiring.dsp().setHeadYawDeg(yaw);
                    android.util.Log.d("DspHead", "injected yaw=" + yaw);
                }
            };
    private boolean debugHeadYawRegistered;
    private final SpectrumAudioProcessor spectrumProcessor =
            new SpectrumAudioProcessor();
    private final java.util.Set<String> evictedDownloads =
            java.util.Collections.synchronizedSet(new java.util.HashSet<>());
    /** Logical queue; TrackQueue drops non-playable items at insertion. */
    private final List<Track> queue = new TrackQueue();
    private int queueIndex = -1;
    /** Logical queue index of the player's first media item. */
    private int playerQueueOffset;
    /** Last time the queue was written to the library database. */
    private long lastQueueSaveMs;
    /** Bumped by every explicit start; a pending restore checks it. */
    private final java.util.concurrent.atomic.AtomicInteger queueGeneration =
            new java.util.concurrent.atomic.AtomicInteger();
    /** Bumped on every queue mutation so the UI can notice reorders. */
    private volatile int queueVersion;
    private volatile boolean resolving;
    /** True between the instant UI claim and the resolved item landing. */
    private volatile boolean loadingItem;
    /** Uptime deadline until which STATE_ENDED must not auto-advance:
     *  programmatic clear/set (claim, queue rebuild) surfaces a transient
     *  ENDED that is not a real track end. */
    private volatile long suppressAdvanceUntilMs;
    /** User repeat mode (OFF/ALL/ONE). Implemented manually below because
     *  ExoPlayer's native repeat loops only the resolved window (from the
     *  tapped track), never the logical queue. */
    private int userRepeatMode = Player.REPEAT_MODE_OFF;
    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    private final Handler main = new Handler(Looper.getMainLooper());
    /** Playback position cached on the main thread for the SABR loader thread. */
    private volatile long playbackClockMs;
    private long lastHistoryReportMs;
    private final Runnable clockTicker = new Runnable() {
        @Override
        public void run() {
            if (player != null) {
                playbackClockMs = player.getCurrentPosition();
                savePlaybackState(false);
                // Server-side watch history: one report per minute (SmartTube
                // uses a three-minute tickle; one minute keeps progress fresher).
                if (player.isPlaying()
                        && System.currentTimeMillis() - lastHistoryReportMs >= 60_000) {
                    MediaItem item = player.getCurrentMediaItem();
                    if (item != null && item.mediaId != null && !item.mediaId.isEmpty()) {
                        lastHistoryReportMs = System.currentTimeMillis();
                        final String videoId = item.mediaId;
                        final float positionSec = playbackClockMs / 1000f;
                        executor.execute(new Runnable() {
                            @Override
                            public void run() {
                                PlaybackTracking.update(videoId, positionSec);
                            }
                        });
                    }
                }
            }
            updateHeadTracking.run();
            main.postDelayed(this, 250);
        }
    };

    /** Minimal listener surface for in-app UI (same process). */
    public interface Listener {
        void onChanged();
    }

    private static final List<Listener> listeners = new ArrayList<Listener>();

    public static void addListener(Listener l) {
        listeners.add(l);
    }

    public static void removeListener(Listener l) {
        listeners.remove(l);
    }

    private static void notifyChanged() {
        for (Listener l : listeners) {
            l.onChanged();
        }
    }

    @Override
    public void onCreate() {
        super.onCreate();
        playingCache = false;
        instance = this;
        com.ylight.app.AppWiring.init(this);
        dspProcessor = new DspAudioProcessor(this);
        headTracker = new HeadTracker(this);
        com.ylight.app.AppWiring.dsp().addListener(dspListener);
        if ((getApplicationInfo().flags
                & android.content.pm.ApplicationInfo.FLAG_DEBUGGABLE) != 0) {
            android.content.IntentFilter filter = new android.content.IntentFilter(
                    "com.ylight.app.DEBUG_HEAD_YAW");
            if (android.os.Build.VERSION.SDK_INT >= 33) {
                registerReceiver(debugHeadYawReceiver, filter,
                        android.content.Context.RECEIVER_EXPORTED);
            } else {
                registerReceiver(debugHeadYawReceiver, filter);
            }
            debugHeadYawRegistered = true;
        }
        // Load DSP prefs here, not on the playback thread.
        com.ylight.app.AppWiring.dsp().settings();
        // IR/HRIR files are read in the background; the audio thread only
        // swaps the prepared banks when they arrive.
        executor.execute(new Runnable() {
            @Override
            public void run() {
                com.ylight.app.AppWiring.dsp().restoreImpulseResponse();
                com.ylight.app.AppWiring.dsp().restoreHrirProfile();
            }
        });
        // Resolution can take a minute (TV session and player script): the
        // service must be foreground from the start or Android stops it.
        ensureForeground();

        // sabr:// uris stream through live UMP sessions; http(s) through the
        // same YouTubeHttp client as the API.
        androidx.media3.datasource.DataSource.Factory dataSourceFactory =
                new androidx.media3.datasource.DataSource.Factory() {
                    @Override
                    public androidx.media3.datasource.DataSource createDataSource() {
                        return new RoutingDataSource();
                    }
                };

        DefaultMediaSourceFactory mediaSourceFactory = new DefaultMediaSourceFactory(dataSourceFactory)
                .setLoadErrorHandlingPolicy(new DefaultLoadErrorHandlingPolicy() {
                    @Override
                    public long getRetryDelayMsFor(LoadErrorHandlingPolicy.LoadErrorInfo error) {
                        return isSabrContinuationFailure(error.exception)
                                ? C.TIME_UNSET : super.getRetryDelayMsFor(error);
                    }
                });
        DefaultRenderersFactory renderersFactory = new DefaultRenderersFactory(this) {
            @Override
            protected AudioSink buildAudioSink(android.content.Context context,
                    boolean enableFloatOutput, boolean enableAudioTrackPlaybackParams) {
                return new DefaultAudioSink.Builder(context)
                        .setEnableFloatOutput(enableFloatOutput)
                        .setEnableAudioTrackPlaybackParams(enableAudioTrackPlaybackParams)
                        .setAudioProcessors(new AudioProcessor[]{
                                dspProcessor, spectrumProcessor})
                        .build();
            }
        };
        player = new ExoPlayer.Builder(this)
                .setMediaSourceFactory(mediaSourceFactory)
                .setRenderersFactory(renderersFactory)
                .setAudioAttributes(
                        new AudioAttributes.Builder()
                                .setUsage(C.USAGE_MEDIA)
                                .setContentType(C.AUDIO_CONTENT_TYPE_MUSIC)
                                .build(),
                        false /* handleAudioFocus: managed per user setting */)
                .setHandleAudioBecomingNoisy(true)
                .setWakeMode(C.WAKE_MODE_NETWORK)
                .setLoadControl(new androidx.media3.exoplayer.DefaultLoadControl.Builder()
                        .setBufferDurationsMs(5_000, 120_000, 2_500, 5_000)
                        .build())
                .build();
        player.addListener(playerListener);
        main.post(clockTicker);

        setMediaNotificationProvider(
                new androidx.media3.session.DefaultMediaNotificationProvider.Builder(this)
                        .setNotificationId(NOTIFICATION_ID)
                        .setChannelId(CHANNEL_ID)
                        .setChannelName(com.ylight.app.R.string.playback_channel)
                        .build());
        // Open the player with MainActivity beneath it, so Back from a
        // notification-launched player returns to the app instead of the launcher.
        android.app.TaskStackBuilder stackBuilder = android.app.TaskStackBuilder.create(this)
                .addNextIntent(new Intent(this, com.ylight.app.MainActivity.class))
                .addNextIntent(new Intent(this, PlayerActivity.class));
        PendingIntent sessionActivity = stackBuilder.getPendingIntent(0,
                PendingIntent.FLAG_IMMUTABLE | PendingIntent.FLAG_UPDATE_CURRENT);
        session = new MediaSession.Builder(this, player)
                .setSessionActivity(sessionActivity)
                .build();
        addSession(session);

        restoreQueue();

        player.addListener(new Player.Listener() {
            @Override
            public void onIsPlayingChanged(boolean isPlaying) {
                playingCache = isPlaying;
                notifyChanged();
                savePlaybackState(true);
                if (!isPlaying) {
                    final float positionSec = player != null
                            ? player.getCurrentPosition() / 1000f : 0f;
                    executor.execute(new Runnable() {
                        @Override
                        public void run() {
                            PlaybackTracking.flush(positionSec);
                        }
                    });
                }
            }

            @Override
            public void onMediaItemTransition(@Nullable MediaItem mediaItem, int reason) {
                if (loadingItem) {
                    // Clear/set artifacts while a tap-claim is resolving;
                    // queueIndex is owned by claimPlayback/startQueue here.
                    // Without this guard the highlight flickers through
                    // neighboring rows for the whole resolve window.
                    return;
                }
                if (userRepeatMode == Player.REPEAT_MODE_ONE
                        && reason == Player.MEDIA_ITEM_TRANSITION_REASON_AUTO) {
                    // Repeat-one: the auto-advance into the appended next
                    // window item must bounce back to the track that just
                    // ended. The player's previous-item index follows
                    // playback (shuffle) order; timeline index-1 does not.
                    int prev = player.getPreviousMediaItemIndex();
                    if (prev < 0) {
                        prev = player.getCurrentMediaItemIndex() - 1;
                    }
                    if (prev >= 0) {
                        player.seekTo(prev, 0);
                        player.play();
                        return;
                    }
                }
                queueIndex = playerQueueOffset + player.getCurrentMediaItemIndex();
                appendNextIfNeeded();
                notifyChanged();
                savePlaybackState(true);
                recordHistory(mediaItem);
                applyReplayGain(mediaItem);
                lastHistoryReportMs = System.currentTimeMillis();
                if (mediaItem != null && mediaItem.mediaId != null
                        && !mediaItem.mediaId.isEmpty()) {
                    final String videoId = mediaItem.mediaId;
                    executor.execute(new Runnable() {
                        @Override
                        public void run() {
                            PlaybackTracking.start(videoId, 0f);
                        }
                    });
                }
            }
        });
    }

    private void ensureForeground() {
        try {
            NotificationManager manager =
                    (NotificationManager) getSystemService(NOTIFICATION_SERVICE);
            if (Build.VERSION.SDK_INT >= 26
                    && manager.getNotificationChannel(CHANNEL_ID) == null) {
                manager.createNotificationChannel(new NotificationChannel(
                        CHANNEL_ID,
                        getString(com.ylight.app.R.string.playback_channel),
                        NotificationManager.IMPORTANCE_LOW));
            }
            Notification notification = new Notification.Builder(this, CHANNEL_ID)
                    .setSmallIcon(com.ylight.app.R.drawable.ic_notif_app)
                    .setContentTitle(getString(
                            com.ylight.app.R.string.playback_notification_title))
                    .setOngoing(true)
                    .build();
            startForeground(NOTIFICATION_ID, notification);
        } catch (RuntimeException e) {
            Log.w(TAG, "startForeground failed: " + e);
        }
    }

    @Nullable
    @Override
    public MediaSession onGetSession(MediaSession.ControllerInfo controllerInfo) {
        return session;
    }

    @Override
    public void onTaskRemoved(@Nullable Intent rootIntent) {
        Player player = session.getPlayer();
        if (!player.getPlayWhenReady() || player.getMediaItemCount() == 0) {
            stopSelf();
        }
    }

    @Override
    public void onDestroy() {
        if (debugHeadYawRegistered) {
            unregisterReceiver(debugHeadYawReceiver);
            debugHeadYawRegistered = false;
        }
        com.ylight.app.AppWiring.dsp().removeListener(dspListener);
        if (headTracker != null) {
            headTracker.stop();
        }
        savePlaybackState(true);
        // Invalidate in-flight start/append completions so they drop
        // instead of touching the released player.
        queueGeneration.incrementAndGet();
        instance = null;
        playingCache = false;
        stopForeground(true);
        main.removeCallbacks(clockTicker);
        abandonAudioFocus();
        if (session != null) {
            removeSession(session);
            session.getPlayer().removeListener(playerListener);
            session.release();
            session = null;
        }
        if (player != null) {
            player.release();
            player = null;
        }
        executor.shutdown();
        super.onDestroy();
    }

    // ----------------------------------------------------------------- queue

    /** Starts playback of the given track, seeding the queue with it. */
    public static void playNow(final List<Track> tracks, final int startIndex) {
        final PlaybackService svc = instance;
        if (svc == null) {
            Log.w(TAG, "Service not running; start it first");
            return;
        }
        int generation = -1;
        if (tracks != null && !tracks.isEmpty() && isOnMainThread()) {
            generation = svc.claimPlayback(tracks, clampStartIndex(tracks, startIndex));
        }
        startQueueAsync(svc, tracks, startIndex, UserSettingsStore.get().radioSeedEnabled(), generation);
    }

    /**
     * Plays a prebuilt mix, starting the service when it is not running yet.
     */
    public static void startMix(final Context context, final List<Track> tracks) {
        startMix(context, tracks, 0);
    }

    private static void startMix(final Context context, final List<Track> tracks,
                                 final int attempt) {
        if (tracks == null || tracks.isEmpty()) {
            return;
        }
        final PlaybackService svc = instance;
        if (svc == null) {
            if (attempt == 0) {
                context.startService(new Intent(context, PlaybackService.class));
                new Handler(Looper.getMainLooper()).postDelayed(new Runnable() {
                    @Override
                    public void run() {
                        startMix(context, tracks, 1);
                    }
                }, 1500);
            } else {
                Log.w(TAG, "Service not running; mix dropped");
            }
            return;
        }
        // Claim on main like every other play entry point, so the tap gets
        // instant UI feedback (queue swap + loading) instead of silence
        // until the background resolve installs the first media item.
        final int generation = isOnMainThread() ? svc.claimPlayback(tracks, 0) : -1;
        startQueueAsync(svc, tracks, 0, false, generation);
    }

    /**
     * Starts the seed track followed by its radio queue. Starts the service
     * when it is not running yet (long-press action from a list).
     */
    public static void requestRadio(final Context context, final Track track) {
        requestRadio(context, track, 0);
    }

    /**
     * Plays an account music mix. The exact RD playlist id from the card is
     * used (genre mixes are RDGMEM..., not RD + videoId).
     */
    public static void requestMusicMix(final Context context, final Track track,
                                       final String playlistId) {
        requestMusicMix(context, track, playlistId, 0);
    }

    private static void requestMusicMix(final Context context, final Track track,
                                        final String playlistId, final int attempt) {
        if (track == null || track.videoId == null) {
            return;
        }
        final PlaybackService svc = instance;
        if (svc == null) {
            if (attempt == 0) {
                context.startService(new Intent(context, PlaybackService.class));
                new Handler(Looper.getMainLooper()).postDelayed(new Runnable() {
                    @Override
                    public void run() {
                        requestMusicMix(context, track, playlistId, 1);
                    }
                }, 1500);
            } else {
                Log.w(TAG, "Service not running; mix request dropped");
            }
            return;
        }
        // Claim immediately (like requestRadio) so a tap during the fetch
        // supersedes the mix instead of being overwritten when it lands.
        final int generation = isOnMainThread()
                ? svc.claimPlayback(java.util.Collections.singletonList(track), 0) : -1;
        svc.executor.execute(new Runnable() {
            @Override
            public void run() {
                List<Track> queue = new ArrayList<Track>();
                try {
                    StreamResolver.resolve(track.videoId);
                    queue.add(track);
                } catch (Exception e) {
                    Log.w(TAG, "mix seed unplayable, starting from similar: " + e);
                }
                try {
                    queue.addAll(com.ylight.app.innertube.YtMusic.radio(
                            track.videoId, playlistId));
                } catch (Exception e) {
                    Log.w(TAG, "mix fetch failed for " + track.videoId + ": " + e);
                }
                if (!queue.isEmpty()) {
                    startQueueAsync(svc, queue, 0, false, generation);
                } else if (generation == svc.queueGeneration.get()) {
                    svc.main.post(() -> {
                        if (generation == svc.queueGeneration.get()) {
                            svc.loadingItem = false;
                            notifyChanged();
                        }
                    });
                }
            }
        });
    }

    private static void requestRadio(final Context context, final Track track,
                                     final int attempt) {
        if (track == null || track.videoId == null) {
            return;
        }
        final PlaybackService svc = instance;
        if (svc == null) {
            if (attempt == 0) {
                context.startService(new Intent(context, PlaybackService.class));
                new Handler(Looper.getMainLooper()).postDelayed(new Runnable() {
                    @Override
                    public void run() {
                        requestRadio(context, track, 1);
                    }
                }, 1500);
            } else {
                Log.w(TAG, "Service not running; radio request dropped");
            }
            return;
        }
        final int generation = isOnMainThread()
                ? svc.claimPlayback(java.util.Collections.singletonList(track), 0) : -1;
        svc.executor.execute(new Runnable() {
            @Override
            public void run() {
                List<Track> queue = new ArrayList<Track>();
                boolean seedPlayable = true;
                try {
                    StreamResolver.resolve(track.videoId);
                } catch (Exception e) {
                    seedPlayable = false;
                    Log.w(TAG, "radio seed unplayable, starting from similar: " + e);
                }
                if (seedPlayable) {
                    queue.add(track);
                }
                try {
                    queue.addAll(com.ylight.app.innertube.YtMusic.radio(track.videoId));
                } catch (Exception e) {
                    Log.w(TAG, "radio fetch failed for " + track.videoId + ": " + e);
                }
                if (!queue.isEmpty()) {
                    startQueueAsync(svc, queue, 0, false, generation);
                } else if (generation == svc.queueGeneration.get()) {
                    // Claim already cleared the old queue/player; do not
                    // leave loadingItem stuck on an empty result.
                    svc.main.post(() -> {
                        if (generation == svc.queueGeneration.get()) {
                            svc.loadingItem = false;
                            notifyChanged();
                        }
                    });
                }
            }
        });
    }

    public static boolean isPlaying() {
        PlaybackService svc = instance;
        return svc != null && svc.player != null && svc.player.isPlaying();
    }

    /** Thread-safe cached playing state for GL/background threads. */
    public static boolean isPlayingCached() {
        return instance != null && playingCache;
    }

    /** Audio session of the underlying track; 0 = global mix / unset. */
    public static int audioSessionId() {
        PlaybackService svc = instance;
        return svc != null && svc.player != null
                ? svc.player.getAudioSessionId() : 0;
    }

    /** Latest spectrum levels from the PCM tap; false if none yet. */
    public static boolean copySpectrumLevels(float[] out) {
        PlaybackService svc = instance;
        return svc != null && svc.spectrumProcessor.copyLevels(out);
    }

    /** elapsedRealtime of the newest spectrum computation; 0 if none. */
    public static long spectrumUpdatedMs() {
        PlaybackService svc = instance;
        return svc != null ? svc.spectrumProcessor.updatedMs() : 0;
    }

    /** Newest mono waveform samples in chronological order. */
    public static boolean copyWaveform(float[] out) {
        PlaybackService svc = instance;
        return svc != null && svc.spectrumProcessor.copyWaveform(out);
    }

    /** Newest interleaved stereo samples (L,R,L,R,...) for the vectorscope. */
    public static boolean copyStereoWaveform(float[] out) {
        PlaybackService svc = instance;
        return svc != null && svc.spectrumProcessor.copyStereoWaveform(out);
    }

    public static long vuUpdatedMs() {
        PlaybackService svc = instance;
        return svc != null ? svc.spectrumProcessor.vuUpdatedMs() : 0;
    }

    /** Peak/RMS levels in dBFS: [peakL, peakR, rmsL, rmsR]. */
    public static boolean copyVuDb(float[] out) {
        PlaybackService svc = instance;
        return svc != null && svc.spectrumProcessor.copyVuDb(out);
    }

    /** True once a queue exists (even while its first track is resolving). */
    public static boolean hasQueue() {
        PlaybackService svc = instance;
        if (svc == null) {
            return false;
        }
        synchronized (svc.queue) {
            return !svc.queue.isEmpty();
        }
    }

    public static String currentTitle() {
        PlaybackService svc = instance;
        if (svc == null) {
            return null;
        }
        if (svc.player != null) {
            MediaItem item = svc.player.getCurrentMediaItem();
            if (item != null && item.mediaMetadata != null
                    && item.mediaMetadata.title != null) {
                return String.valueOf(item.mediaMetadata.title);
            }
        }
        // No media item yet (a tap claim cleared the player and the first
        // track is still resolving): fall back to the logical queue so the
        // UI can react instantly instead of hiding the mini-player until
        // the resolved item lands.
        Track current = currentTrack();
        if (current == null) {
            return null;
        }
        return current.title != null ? current.title : current.videoId;
    }

    /** True while the first segment is still loading and playback is wanted. */
    public static boolean isBuffering() {
        PlaybackService svc = instance;
        return svc != null && svc.player != null && svc.player.getPlayWhenReady()
                && svc.player.getPlaybackState() == Player.STATE_BUFFERING;
    }

    public static void togglePlayPause() {
        PlaybackService svc = instance;
        if (svc == null || svc.player == null) {
            return;
        }
        if (svc.loadingItem) {
            // Stop while the first track is still resolving: invalidating
            // the generation drops the pending start when its resolve
            // lands, instead of the track starting right after the user
            // paused. The queue stays claimed, so pressing play again
            // re-resolves the same track (see the STATE_IDLE branch).
            svc.queueGeneration.incrementAndGet();
            svc.loadingItem = false;
            svc.player.pause();
            notifyChanged();
            return;
        }
        if (svc.player.getPlayerError() != null) {
            // Stuck in ERROR (e.g. broken local file): play() is a no-op,
            // re-resolve the current track instead.
            playAtQueueIndex(svc.queueIndex);
            return;
        }
        if (svc.player.getPlaybackState() == Player.STATE_IDLE) {
            if (svc.player.getMediaItemCount() == 0 && svc.queueIndex >= 0) {
                // Nothing in the timeline (a load the user stopped, or a
                // claim that never resolved): play() would be a no-op,
                // re-resolve the claimed track instead. With items present
                // (after stop()) prepare+play below is correct.
                playAtQueueIndex(svc.queueIndex);
                return;
            }
            // After stop() (e.g. media-button stop) play() alone is a no-op:
            // the source must be re-prepared first.
            svc.player.prepare();
            svc.player.play();
            return;
        }
        if (svc.player.getPlaybackState() == Player.STATE_ENDED) {
            if (svc.player.getMediaItemCount() == 0 && svc.queueIndex >= 0) {
                // Empty timeline at ENDED (failed/stalled start): re-resolve.
                playAtQueueIndex(svc.queueIndex);
            } else {
                svc.player.seekTo(0);
                svc.player.play();
            }
            return;
        }
        if (svc.player.getMediaItemCount() == 0) {
            // Wedged empty player (stalled SABR load / failed start):
            // play() is a no-op, re-resolve the claimed track instead.
            if (svc.queueIndex >= 0) {
                playAtQueueIndex(svc.queueIndex);
            }
            return;
        }
        if (svc.player.isPlaying() || svc.player.getPlayWhenReady()) {
            svc.player.pause();
        } else {
            svc.player.play();
        }
    }

    private boolean ensureAudioFocusForPlay() {
        int mode = AppWiring.audioFocusMode();
        if (mode == FOCUS_IGNORE) {
            return true;
        }
        if (audioManager == null) {
            audioManager = (AudioManager) getSystemService(Context.AUDIO_SERVICE);
            if (audioManager == null) {
                return true;
            }
        }
        int gainType = mode == FOCUS_DUCK
                ? AudioManager.AUDIOFOCUS_GAIN_TRANSIENT_MAY_DUCK
                : AudioManager.AUDIOFOCUS_GAIN;
        if (audioFocusRequest == null || audioFocusGainType != gainType) {
            abandonAudioFocus();
            android.media.AudioAttributes attrs = new android.media.AudioAttributes.Builder()
                    .setUsage(android.media.AudioAttributes.USAGE_MEDIA)
                    .setContentType(android.media.AudioAttributes.CONTENT_TYPE_MUSIC)
                    .build();
            audioFocusRequest = new AudioFocusRequest.Builder(gainType)
                    .setAudioAttributes(attrs)
                    .setOnAudioFocusChangeListener(audioFocusListener)
                    .build();
            audioFocusGainType = gainType;
        }
        int result = audioManager.requestAudioFocus(audioFocusRequest);
        if (result == AudioManager.AUDIOFOCUS_REQUEST_GRANTED) {
            return true;
        }
        Log.w(TAG, "audio focus denied, mode=" + mode);
        Toast.makeText(this, com.ylight.app.R.string.audio_focus_blocked,
                Toast.LENGTH_LONG).show();
        return false;
    }

    private void abandonAudioFocus() {
        if (audioManager != null && audioFocusRequest != null) {
            audioManager.abandonAudioFocusRequest(audioFocusRequest);
        }
        audioFocusRequest = null;
        audioFocusGainType = 0;
    }

    private void restoreVolume() {
        if (ducked) {
            ducked = false;
            if (player != null) {
                player.setVolume(1.0f);
            }
        }
    }

    /** Re-applies the audio-focus policy after the setting changes. */
    public static void applyAudioFocusMode() {
        final PlaybackService svc = instance;
        if (svc == null) {
            return;
        }
        svc.main.post(new Runnable() {
            @Override
            public void run() {
                svc.restoreVolume();
                svc.abandonAudioFocus();
                svc.focusPaused = false;
                if (svc.player != null && svc.player.getPlayWhenReady()
                        && !svc.ensureAudioFocusForPlay()) {
                    svc.player.pause();
                }
            }
        });
    }

    public static void skipNext() {
        PlaybackService svc = instance;
        if (svc == null || svc.player == null) {
            return;
        }
        if (svc.player.hasNextMediaItem()) {
            svc.player.seekToNextMediaItem();
            svc.player.prepare();
            svc.player.play();
            return;
        }
        // Lookahead not appended yet (still resolving / dropped): fall back
        // to the logical next queue item instead of doing nothing.
        int logicalNext = -1;
        synchronized (svc.queue) {
            if (svc.queueIndex + 1 < svc.queue.size()) {
                logicalNext = svc.queueIndex + 1;
            }
        }
        if (logicalNext >= 0) {
            playAtQueueIndex(logicalNext);
        }
    }

    /** Restarts the current track when pressed late, previous item when early. */
    public static void skipPrevious() {
        PlaybackService svc = instance;
        if (svc == null || svc.player == null) {
            return;
        }
        if (svc.player.getCurrentPosition() > 3_000) {
            svc.player.seekTo(0);
            return;
        }
        if (svc.player.hasPreviousMediaItem()) {
            svc.player.seekToPreviousMediaItem();
            svc.player.prepare();
            svc.player.play();
            return;
        }
        // Window starts at the current track (e.g. after a tap): fall back
        // to the logical previous item. Under shuffle the window-relative
        // check above already follows shuffle order, so only fall back
        // in sequential mode.
        if (!svc.player.getShuffleModeEnabled()) {
            int logicalPrev = -1;
            synchronized (svc.queue) {
                if (svc.queueIndex > 0) {
                    logicalPrev = svc.queueIndex - 1;
                }
            }
            if (logicalPrev >= 0) {
                playAtQueueIndex(logicalPrev);
                return;
            }
        }
        svc.player.seekTo(0);
    }

    // ------------------------------------------------- full player surface

    public static Track currentTrack() {
        PlaybackService svc = instance;
        if (svc == null) {
            return null;
        }
        synchronized (svc.queue) {
            return svc.queueIndex >= 0 && svc.queueIndex < svc.queue.size()
                    ? svc.queue.get(svc.queueIndex) : null;
        }
    }

    /** Source extras (itag/bitrate/mime/via/source) of the current item, or null. */
    public static android.os.Bundle currentSourceExtras() {
        PlaybackService svc = instance;
        if (svc == null || svc.player == null) {
            return null;
        }
        MediaItem item = svc.player.getCurrentMediaItem();
        if (item == null || item.mediaMetadata == null || item.mediaMetadata.extras == null) {
            return null;
        }
        android.os.Bundle extras = new android.os.Bundle(item.mediaMetadata.extras);
        svc.fillFromCurrentFormat(extras);
        return extras;
    }

    /** Local-file resolves carry no bitrate/codec; the playing format does. */
    private void fillFromCurrentFormat(android.os.Bundle extras) {
        androidx.media3.common.Tracks tracks;
        try {
            tracks = player.getCurrentTracks();
        } catch (RuntimeException e) {
            return;
        }
        for (androidx.media3.common.Tracks.Group group : tracks.getGroups()) {
            if (group.getType() != C.TRACK_TYPE_AUDIO || group.length == 0) {
                continue;
            }
            androidx.media3.common.Format format = group.getTrackFormat(0);
            if (extras.getLong("ylight_bitrate", 0) == 0 && format.bitrate > 0) {
                extras.putLong("ylight_bitrate", format.bitrate);
            }
            if (format.codecs != null && !format.codecs.isEmpty()) {
                extras.putString("ylight_codec", format.codecs);
            }
            String mime = extras.getString("ylight_mime", "");
            if (format.sampleMimeType != null && !format.sampleMimeType.isEmpty()
                    && (mime.isEmpty() || isContainerMime(mime))) {
                // Downloaded MKA files are indexed as audio/x-matroska
                // (container only); the playing format knows the codec.
                extras.putString("ylight_mime", format.sampleMimeType);
            }
            break;
        }
        if (extras.getLong("ylight_bitrate", 0) == 0) {
            String path = extras.getString("ylight_path", null);
            long durationMs = player.getDuration();
            if (path != null && durationMs > 0) {
                long bytes = new java.io.File(path).length();
                if (bytes > 0) {
                    extras.putLong("ylight_bitrate", bytes * 8 * 1000 / durationMs);
                }
            }
        }
        if (extras.getString("ylight_mime", "").isEmpty()) {
            String path = extras.getString("ylight_path", null);
            if (path != null) {
                String lower = path.toLowerCase(java.util.Locale.ROOT);
                if (lower.endsWith(".m4a") || lower.endsWith(".mp4")) {
                    extras.putString("ylight_mime", "audio/mp4");
                } else if (lower.endsWith(".mka") || lower.endsWith(".webm") || lower.endsWith(".opus")) {
                    extras.putString("ylight_mime", "audio/webm");
                }
            }
        }
    }

    private static boolean isContainerMime(String mime) {
        if (mime == null) {
            return false;
        }
        String lower = mime.toLowerCase(java.util.Locale.ROOT);
        return lower.equals("audio/webm") || lower.equals("audio/mp4")
                || lower.equals("audio/x-m4a") || lower.equals("audio/ogg")
                || lower.contains("matroska");
    }

    public static List<Track> queueSnapshot() {
        PlaybackService svc = instance;
        if (svc == null) {
            return new ArrayList<Track>();
        }
        synchronized (svc.queue) {
            return new ArrayList<Track>(svc.queue);
        }
    }

    public static int queueIndex() {
        PlaybackService svc = instance;
        return svc != null ? svc.queueIndex : -1;
    }

    public static int queueVersion() {
        PlaybackService svc = instance;
        return svc != null ? svc.queueVersion : 0;
    }

    /** Atomic (tracks, index, version) tuple for UI refresh: reading the
     *  three values separately can pair a new version with a stale
     *  snapshot when a background mutation lands in between. */
    public static final class QueueState {
        public final List<Track> tracks;
        public final int index;
        public final int version;

        QueueState(List<Track> tracks, int index, int version) {
            this.tracks = tracks;
            this.index = index;
            this.version = version;
        }
    }

    public static QueueState queueState() {
        PlaybackService svc = instance;
        if (svc == null) {
            return new QueueState(new ArrayList<Track>(), -1, 0);
        }
        synchronized (svc.queue) {
            return new QueueState(new ArrayList<Track>(svc.queue),
                    svc.queueIndex, svc.queueVersion);
        }
    }

    /** Live index of a videoId (first match), or -1. Lets UI re-resolve a
     *  captured track after background queue mutations instead of acting
     *  on a stale adapter position. */
    public static int indexOfVideoId(String videoId) {
        PlaybackService svc = instance;
        if (svc == null || videoId == null) {
            return -1;
        }
        synchronized (svc.queue) {
            return svc.indexOf(videoId);
        }
    }

    public static long currentPositionMs() {
        PlaybackService svc = instance;
        return svc != null && svc.player != null ? svc.player.getCurrentPosition() : 0;
    }

    public static long durationMs() {
        PlaybackService svc = instance;
        return svc != null && svc.player != null ? svc.player.getDuration() : 0;
    }

    /** Buffered-ahead position for the seekbar secondary progress; 0 when unknown. */
    public static long bufferedPositionMs() {
        PlaybackService svc = instance;
        if (svc == null || svc.player == null) {
            return 0;
        }
        long buffered = svc.player.getBufferedPosition();
        return buffered > 0 ? buffered : 0;
    }

    public static void seekToMs(long positionMs) {
        PlaybackService svc = instance;
        if (svc != null && svc.player != null) {
            svc.player.seekTo(positionMs);
        }
    }

    /** Jumps to any item of the logical queue, resolving from that point. */
    public static void playAtQueueIndex(final int index) {
        final PlaybackService svc = instance;
        if (svc == null) {
            return;
        }
        final List<Track> copy;
        synchronized (svc.queue) {
            if (index < 0 || index >= svc.queue.size()) {
                return;
            }
            copy = new ArrayList<Track>(svc.queue);
        }
        int generation = -1;
        if (isOnMainThread()) {
            generation = svc.claimPlayback(copy, index);
        }
        startQueueAsync(svc, copy, index, UserSettingsStore.get().radioSeedEnabled(), generation);
    }

    /** Removes the queue entry; the player window follows when it holds it. */
    public static void removeFromQueue(final int index) {
        final PlaybackService svc = instance;
        if (svc == null) {
            return;
        }
        svc.main.post(new Runnable() {
            @Override
            public void run() {
                svc.removeOnMain(index);
            }
        });
    }

    /** Moves the entry right after the current track, resolving it if needed. */
    public static void playNext(final int index) {
        final PlaybackService svc = instance;
        if (svc == null) {
            return;
        }
        svc.main.post(new Runnable() {
            @Override
            public void run() {
                svc.playNextOnMain(index);
            }
        });
    }

    /** Inserts a track right after the current one, keeping the queue. */
    public static void playNext(final Track track) {
        final PlaybackService svc = instance;
        if (svc == null || !TrackQueue.isPlayable(track)) {
            return;
        }
        svc.main.post(new Runnable() {
            @Override
            public void run() {
                int index;
                synchronized (svc.queue) {
                    index = svc.indexOf(track.videoId);
                }
                if (index >= 0) {
                    svc.playNextOnMain(index);
                } else {
                    svc.insertAfterCurrent(track);
                }
            }
        });
    }

    /** Swaps two adjacent queue entries, keeping the current track playing. */
    public static void moveQueueItem(final int from, final int to) {
        final PlaybackService svc = instance;
        if (svc == null) {
            return;
        }
        svc.main.post(new Runnable() {
            @Override
            public void run() {
                svc.moveOnMain(from, to);
            }
        });
    }

    /** Appends a track to the end of the queue. */
    public static void enqueue(final Track track) {
        final PlaybackService svc = instance;
        if (svc == null || !TrackQueue.isPlayable(track)) {
            return;
        }
        svc.main.post(new Runnable() {
            @Override
            public void run() {
                svc.enqueueOnMain(track);
            }
        });
    }

    /** Inserts a whole list right after the current track, keeping the queue. */
    public static void playNextTracks(final List<Track> tracks) {
        final PlaybackService svc = instance;
        if (svc == null || tracks == null || tracks.isEmpty()) {
            return;
        }
        svc.main.post(new Runnable() {
            @Override
            public void run() {
                boolean empty;
                synchronized (svc.queue) {
                    empty = svc.queue.isEmpty();
                }
                if (empty) {
                    playNow(new ArrayList<Track>(tracks), 0);
                } else {
                    svc.insertTracksAfterCurrent(tracks);
                }
            }
        });
    }

    /** Appends a whole list to the end of the queue. */
    public static void enqueueTracks(final List<Track> tracks) {
        final PlaybackService svc = instance;
        if (svc == null || tracks == null || tracks.isEmpty()) {
            return;
        }
        svc.main.post(new Runnable() {
            @Override
            public void run() {
                boolean empty;
                synchronized (svc.queue) {
                    empty = svc.queue.isEmpty();
                }
                if (empty) {
                    playNow(new ArrayList<Track>(tracks), 0);
                } else {
                    svc.enqueueTracksOnMain(tracks);
                }
            }
        });
    }

    private void insertAfterCurrent(final Track track) {
        final int generation = queueGeneration.get();
        executor.execute(new Runnable() {
            @Override
            public void run() {
                try {
                    StreamInfo info = StreamResolver.resolve(track.videoId);
                    final MediaItem item = toMediaItem(track, info);
                    main.post(new Runnable() {
                        @Override
                        public void run() {
                            synchronized (queue) {
                                if (player == null || generation != queueGeneration.get()
                                        || indexOf(track.videoId) >= 0) {
                                    return;
                                }
                                if (player.getMediaItemCount() == 0) {
                                    queue.clear();
                                    queue.add(track);
                                    playerQueueOffset = 0;
                                    queueIndex = 0;
                                    queueVersion++;
                                    player.setMediaItem(item);
                                    player.prepare();
                                    player.play();
                                    return;
                                }
                                int current = playerQueueOffset
                                        + player.getCurrentMediaItemIndex();
                                int target = Math.min(queue.size(), current + 1);
                                queue.add(target, track);
                                player.addMediaItem(
                                        player.getCurrentMediaItemIndex() + 1, item);
                                queueIndex = playerQueueOffset
                                        + player.getCurrentMediaItemIndex();
                                queueVersion++;
                                Log.i(TAG, "queue insert next: " + track.videoId
                                        + " at=" + target + " size=" + queue.size());
                            }
                            notifyChanged();
                            savePlaybackState(true);
                        }
                    });
                } catch (Exception e) {
                    Log.w(TAG, "play next resolve failed for " + track.videoId + ": " + e);
                }
            }
        });
    }

    private void moveOnMain(int from, int to) {
        synchronized (queue) {
            if (player == null || from < 0 || to < 0
                    || from >= queue.size() || to >= queue.size() || from == to) {
                return;
            }
            int offset = playerQueueOffset;
            int count = player.getMediaItemCount();
            boolean fromInWindow = from >= offset && from < offset + count;
            boolean toInWindow = to >= offset && to < offset + count;
            if (fromInWindow && toInWindow) {
                player.moveMediaItem(from - offset, to - offset);
                Track moved = queue.remove(from);
                queue.add(to, moved);
                queueIndex = offset + player.getCurrentMediaItemIndex();
                queueVersion++;
                Log.i(TAG, "queue swap: " + from + " <-> " + to + " size=" + queue.size());
            } else {
                int current = offset + player.getCurrentMediaItemIndex();
                MediaItem currentItem = count > 0 ? player.getCurrentMediaItem() : null;
                long positionMs = player.getCurrentPosition();
                boolean wasPlaying = player.getPlayWhenReady();
                Track moved = queue.remove(from);
                queue.add(to, moved);
                int newCurrent = current;
                if (from == current) {
                    newCurrent = to;
                } else if (from < current && to >= current) {
                    newCurrent = current - 1;
                } else if (from > current && to <= current) {
                    newCurrent = current + 1;
                }
                int newOffset = offset;
                if (from < offset && to >= offset) {
                    newOffset = offset - 1;
                } else if (from > offset && to <= offset) {
                    newOffset = offset + 1;
                }
                queueIndex = newCurrent;
                if ((fromInWindow || toInWindow) && currentItem != null) {
                    // The move crosses the resolved window: rebuild it around the current track.
                    // Offset first: transition callbacks fire synchronously during
                    // clear/set and recompute queueIndex from it.
                    playerQueueOffset = newCurrent;
                    suppressAdvanceBriefly();
                    player.clearMediaItems();
                    player.setMediaItem(currentItem, positionMs);
                    player.prepare();
                    player.setPlayWhenReady(wasPlaying);
                } else {
                    playerQueueOffset = newOffset;
                }
                queueVersion++;
                Log.i(TAG, "queue move: " + from + " -> " + to + " size=" + queue.size());
            }
        }
        notifyChanged();
        savePlaybackState(true);
        appendNextIfNeeded();
    }

    private void enqueueOnMain(Track track) {
        synchronized (queue) {
            if (player == null || indexOf(track.videoId) >= 0) {
                return;
            }
            queue.add(track);
            queueVersion++;
            Log.i(TAG, "queue append: " + track.videoId + " size=" + queue.size());
        }
        appendNextIfNeeded();
        notifyChanged();
        savePlaybackState(true);
    }

    private void insertTracksAfterCurrent(List<Track> tracks) {
        synchronized (queue) {
            if (player == null || queue.isEmpty()) {
                return;
            }
            List<Track> toInsert = new ArrayList<Track>();
            for (Track track : tracks) {
                if (!TrackQueue.isPlayable(track)
                        || indexOf(track.videoId) >= 0) {
                    continue;
                }
                boolean duplicate = false;
                for (Track pending : toInsert) {
                    if (pending.videoId.equals(track.videoId)) {
                        duplicate = true;
                        break;
                    }
                }
                if (!duplicate) {
                    toInsert.add(track);
                }
            }
            if (toInsert.isEmpty()) {
                return;
            }
            int current;
            if (player.getMediaItemCount() > 0) {
                current = playerQueueOffset + player.getCurrentMediaItemIndex();
            } else {
                current = queueIndex;
            }
            current = Math.max(-1, Math.min(current, queue.size() - 1));
            int target = current + 1;
            queue.addAll(target, toInsert);
            // Resolved window items after current no longer match the
            // logical queue; drop ALL of them so appendNextIfNeeded
            // resolves the inserted head (prior play-next inserts can
            // leave a window of 3+ items: [current, X, oldNext]).
            while (player.getMediaItemCount()
                    > player.getCurrentMediaItemIndex() + 1) {
                player.removeMediaItem(player.getCurrentMediaItemIndex() + 1);
            }
            if (player.getMediaItemCount() > 0) {
                queueIndex = playerQueueOffset + player.getCurrentMediaItemIndex();
            }
            queueVersion++;
            Log.i(TAG, "queue insert tracks next: " + toInsert.size()
                    + " at=" + target + " size=" + queue.size());
        }
        appendNextIfNeeded();
        notifyChanged();
        savePlaybackState(true);
    }

    private void enqueueTracksOnMain(List<Track> tracks) {
        synchronized (queue) {
            if (player == null) {
                return;
            }
            int added = 0;
            for (Track track : tracks) {
                if (!TrackQueue.isPlayable(track)
                        || indexOf(track.videoId) >= 0) {
                    continue;
                }
                queue.add(track);
                added++;
            }
            if (added == 0) {
                return;
            }
            queueVersion++;
            Log.i(TAG, "queue append tracks: " + added + " size=" + queue.size());
        }
        appendNextIfNeeded();
        notifyChanged();
        savePlaybackState(true);
    }

    private void removeOnMain(int index) {
        boolean removedCurrent = false;
        synchronized (queue) {
            if (index < 0 || index >= queue.size() || player == null) {
                return;
            }
            int current = playerQueueOffset + player.getCurrentMediaItemIndex();
            removedCurrent = index == current;
            int mediaIndex = index - playerQueueOffset;
            boolean inWindow = mediaIndex >= 0 && mediaIndex < player.getMediaItemCount();
            queue.remove(index);
            if (index < playerQueueOffset) {
                playerQueueOffset--;
            } else if (inWindow) {
                suppressAdvanceBriefly();
                player.removeMediaItem(mediaIndex);
            }
            if (queue.isEmpty()) {
                queueIndex = -1;
            } else if (index < current) {
                queueIndex = current - 1;
            } else if (index > current) {
                queueIndex = current;
            } else {
                queueIndex = Math.min(current, queue.size() - 1);
            }
            queueVersion++;
        }
        notifyChanged();
        savePlaybackState(true);
        // If the removed track was the last/only window item, the player
        // may now be empty while queueIndex points at a logical successor
        // that was never loaded: resolve it explicitly. Otherwise make
        // sure a fresh lookahead is appended for the new logical next.
        if (player != null && player.getMediaItemCount() == 0) {
            int recoverIndex = -1;
            synchronized (queue) {
                if (queueIndex >= 0 && queueIndex < queue.size()) {
                    recoverIndex = queueIndex;
                }
            }
            if (recoverIndex >= 0 && removedCurrent) {
                playAtQueueIndex(recoverIndex);
                return;
            }
        }
        appendNextIfNeeded();
    }

    private void playNextOnMain(final int index) {
        final Track track;
        final MediaItem existing;
        synchronized (queue) {
            if (index < 0 || index >= queue.size() || player == null) {
                return;
            }
            int current = playerQueueOffset + player.getCurrentMediaItemIndex();
            if (index == current) {
                return;
            }
            track = queue.get(index);
            int mediaIndex = index - playerQueueOffset;
            existing = mediaIndex >= 0 && mediaIndex < player.getMediaItemCount()
                    ? player.getMediaItemAt(mediaIndex) : null;
        }
        if (existing != null) {
            synchronized (queue) {
                moveAfterCurrent(track.videoId, existing);
            }
            notifyChanged();
            savePlaybackState(true);
            return;
        }
        final int generation = queueGeneration.get();
        executor.execute(new Runnable() {
            @Override
            public void run() {
                try {
                    StreamInfo info = StreamResolver.resolve(track.videoId);
                    final MediaItem item = toMediaItem(track, info);
                    main.post(new Runnable() {
                        @Override
                        public void run() {
                            if (generation != queueGeneration.get()) {
                                return; // a newer claim superseded this play-next
                            }
                            synchronized (queue) {
                                moveAfterCurrent(track.videoId, item);
                            }
                            notifyChanged();
                            savePlaybackState(true);
                        }
                    });
                } catch (Exception e) {
                    Log.w(TAG, "play next resolve failed for " + track.videoId + ": " + e);
                }
            }
        });
    }

    /**
     * Main thread, under the queue lock: moves [videoId] (already in the queue)
     * to the position right after the current track, in the queue and in the
     * player window when that window holds it.
     */
    private void moveAfterCurrent(String videoId, MediaItem item) {
        if (player == null) {
            return;
        }
        int from = indexOf(videoId);
        if (from < 0) {
            return;
        }
        int current = playerQueueOffset + player.getCurrentMediaItemIndex();
        if (from == current) {
            return;
        }
        Track track = queue.remove(from);
        int mediaIndex = from - playerQueueOffset;
        boolean inWindow = mediaIndex >= 0 && mediaIndex < player.getMediaItemCount();
        if (from < playerQueueOffset) {
            playerQueueOffset--;
            current--;
        } else if (inWindow) {
            player.removeMediaItem(mediaIndex);
            if (from < current) {
                current--;
            }
        }
        int target = Math.min(queue.size(), current + 1);
        queue.add(target, track);
        int currentMedia = player.getCurrentMediaItemIndex();
        if (target - playerQueueOffset <= player.getMediaItemCount()) {
            player.addMediaItem(currentMedia + 1, item);
        }
        queueIndex = current;
        queueVersion++;
        Log.i(TAG, "queue move: " + videoId + " from=" + from + " to=" + target
                + " current=" + current + " size=" + queue.size());
    }

    private int indexOf(String videoId) {
        for (int i = 0; i < queue.size(); i++) {
            if (queue.get(i).videoId.equals(videoId)) {
                return i;
            }
        }
        return -1;
    }

    public static int repeatMode() {
        PlaybackService svc = instance;
        return svc != null ? svc.userRepeatMode : Player.REPEAT_MODE_OFF;
    }

    public static void setRepeatMode(int mode) {
        PlaybackService svc = instance;
        if (svc != null) {
            svc.userRepeatMode = mode;
            if (svc.player != null) {
                // Native repeat stays OFF: ALL/ONE are handled against the
                // logical queue in the transition/ended paths below.
                svc.player.setRepeatMode(Player.REPEAT_MODE_OFF);
            }
        }
    }

    public static boolean isShuffleEnabled() {
        PlaybackService svc = instance;
        return svc != null && svc.player != null && svc.player.getShuffleModeEnabled();
    }

    public static void setShuffleEnabled(boolean enabled) {
        PlaybackService svc = instance;
        if (svc != null && svc.player != null) {
            svc.player.setShuffleModeEnabled(enabled);
        }
    }

    public static float playbackSpeed() {
        PlaybackService svc = instance;
        return svc != null && svc.player != null
                ? svc.player.getPlaybackParameters().speed : 1f;
    }

    public static void setPlaybackSpeed(float speed) {
        PlaybackService svc = instance;
        if (svc != null && svc.player != null) {
            svc.player.setPlaybackSpeed(speed);
        }
    }

    private static final Handler sleepHandler = new Handler(Looper.getMainLooper());
    private static Runnable sleepRunnable;

    /** Pauses playback after the given number of minutes; 0 cancels. */
    public static void setSleepTimerMinutes(int minutes) {
        cancelSleepTimer();
        if (minutes <= 0) {
            return;
        }
        sleepRunnable = new Runnable() {
            @Override
            public void run() {
                PlaybackService svc = instance;
                if (svc != null && svc.player != null) {
                    svc.player.pause();
                }
                sleepRunnable = null;
            }
        };
        sleepHandler.postDelayed(sleepRunnable, minutes * 60_000L);
    }

    public static void cancelSleepTimer() {
        if (sleepRunnable != null) {
            sleepHandler.removeCallbacks(sleepRunnable);
            sleepRunnable = null;
        }
    }

    private static boolean isSabrContinuationFailure(Throwable error) {
        while (error != null) {
            if (error instanceof SabrSession.ContinuationException) {
                return true;
            }
            error = error.getCause();
        }
        return false;
    }

    private void suppressAdvanceBriefly() {
        suppressAdvanceUntilMs = android.os.SystemClock.uptimeMillis() + 1500;
    }

    /** Timeline exhausted: move to the next logical queue item (or radio). */
    private void advanceAfterEnd() {
        // Transient ENDED from a programmatic clear/set (tap claim, queue
        // rebuild) is not a track end: claim already pointed queueIndex at
        // the tapped track, so advancing here played tapped+1 (the
        // "focus jumps to the next track" bug). Require a real end:
        // last window item, position at the duration.
        if (loadingItem
                || player == null || player.getMediaItemCount() == 0
                || player.getCurrentMediaItemIndex()
                        != player.getMediaItemCount() - 1) {
            return;
        }
        if (android.os.SystemClock.uptimeMillis() < suppressAdvanceUntilMs) {
            // A real track end inside the suppression window must not be
            // lost (STATE_ENDED fires once): re-check after it expires.
            // The re-entry revalidates everything (position at duration
            // etc.), so a transient ENDED still does not advance.
            main.postDelayed(this::advanceAfterEnd, 1600);
            return;
        }
        long duration = player.getDuration();
        if (duration > 2000
                && player.getCurrentPosition() < duration - 1500) {
            return;
        }
        if (userRepeatMode == Player.REPEAT_MODE_ONE) {
            // Single-item window at queue end: loop the current track.
            player.seekTo(0);
            player.play();
            return;
        }
        final int next;
        synchronized (queue) {
            if (queue.isEmpty()) {
                return;
            }
            if (queueIndex + 1 < queue.size()) {
                next = queueIndex + 1;
            } else if (userRepeatMode == Player.REPEAT_MODE_ALL) {
                // Wrap only from the logical end; reaching ENDED early
                // (lookahead append missing) must not skip successors.
                next = 0;
            } else {
                next = -1;
            }
        }
        if (next >= 0) {
            playAtQueueIndex(next);
            return;
        }
        if (UserSettingsStore.get().radioSeedEnabled()) {
            final Track last;
            synchronized (queue) {
                last = queue.get(queue.size() - 1);
            }
            final int generation = queueGeneration.get();
            executor.execute(() -> {
                try {
                    java.util.List<Track> radio =
                            com.ylight.app.innertube.YtMusic.radio(last.videoId);
                    if (generation != queueGeneration.get()) {
                        return; // superseded by a newer claim while fetching
                    }
                    int firstNew = -1;
                    synchronized (queue) {
                        if (generation != queueGeneration.get()) {
                            return;
                        }
                        for (Track t : radio) {
                            if (!containsVideo(t.videoId)) {
                                if (firstNew < 0) {
                                    firstNew = queue.size();
                                }
                                queue.add(t);
                            }
                        }
                        if (firstNew >= 0) {
                            queueVersion++;
                        }
                    }
                    if (firstNew >= 0
                            && generation == queueGeneration.get()) {
                        playAtQueueIndex(firstNew);
                    }
                } catch (Exception e) {
                    Log.w(TAG, "radio continuation failed: " + e);
                }
            });
        }
    }

    private final Player.Listener playerListener = new Player.Listener() {
        @Override
        public void onPlayWhenReadyChanged(boolean playWhenReady, int reason) {
            if (playWhenReady) {
                if (!ensureAudioFocusForPlay()) {
                    main.post(new Runnable() {
                        @Override
                        public void run() {
                            if (player != null && player.getPlayWhenReady()) {
                                player.pause();
                            }
                        }
                    });
                }
            } else if (!focusPaused
                    && reason == Player.PLAY_WHEN_READY_CHANGE_REASON_USER_REQUEST) {
                abandonAudioFocus();
            }
        }

        @Override
        public void onRepeatModeChanged(int repeatMode) {
            // Repeat is manual (userRepeatMode): an external controller
            // (system media controls) must not re-enable native window
            // repeat behind the UI's back.
            if (repeatMode != Player.REPEAT_MODE_OFF && player != null) {
                player.setRepeatMode(Player.REPEAT_MODE_OFF);
            }
        }

        @Override
        public void onPlaybackStateChanged(int state) {
            if (state == Player.STATE_ENDED) {
                advanceAfterEnd();
            }
        }
        @Override
        public void onPlayerError(androidx.media3.common.PlaybackException error) {
            Log.w(TAG, "playback error code=" + error.errorCode + ": " + error, error);
            // Broken local download (corrupt/truncated file): evict the
            // download entry once and re-resolve this track from cache/stream.
            Track cur = currentTrack();
            MediaItem item = player.getCurrentMediaItem();
            if (cur != null && cur.videoId != null && item != null
                    && item.localConfiguration != null
                    && item.localConfiguration.uri != null
                    && ("file".equals(item.localConfiguration.uri.getScheme())
                        || "content".equals(item.localConfiguration.uri.getScheme()))
                    && !evictedDownloads.contains(cur.videoId)) {
                try {
                    String itemPath = item.localConfiguration.uri.getPath();
                    String itemRef = "content".equals(
                            item.localConfiguration.uri.getScheme())
                            ? item.localConfiguration.uri.toString() : itemPath;
                    com.ylight.app.player.DownloadedLibrary downloadedLibrary =
                            AppWiring.downloaded();
                    com.ylight.app.download.DownloadedFile lib = downloadedLibrary != null
                            ? downloadedLibrary.findByVideoId(cur.videoId) : null;
                    boolean sameFile = lib != null && lib.filePath != null
                            && (lib.filePath.equals(itemRef)
                            || lib.filePath.equals(itemPath)
                            || (itemPath != null && new java.io.File(itemPath)
                            .getAbsoluteFile().equals(
                                    new java.io.File(lib.filePath).getAbsoluteFile())));
                    if (sameFile) {
                        evictedDownloads.add(cur.videoId);
                        Log.w(TAG, "evicting broken download, re-resolving: "
                                + cur.videoId);
                        downloadedLibrary.delete(cur.videoId);
                        try {
                            deleteLocalRef(item.localConfiguration.uri, itemPath);
                        } catch (Exception ignored) {
                        }
                        playAtQueueIndex(queueIndex);
                        return;
                    }
                    com.ylight.app.cache.CacheStore cacheStore =
                            com.ylight.app.cache.CacheProvider.get();
                    com.ylight.app.cache.CacheEntry ce =
                            cacheStore != null ? cacheStore.findEntry(cur.videoId) : null;
                    if (ce != null && ce.filePath != null
                            && ce.filePath.equals(itemPath)) {
                        evictedDownloads.add(cur.videoId);
                        Log.w(TAG, "evicting broken cache file, re-resolving: "
                                + cur.videoId);
                        cacheStore.removeEntry(cur.videoId);
                        try {
                            new java.io.File(itemPath).delete();
                        } catch (Exception ignored) {
                        }
                        playAtQueueIndex(queueIndex);
                        return;
                    }
                } catch (Exception e) {
                    Log.w(TAG, "download eviction failed: " + e);
                }
            }
            if (isSabrContinuationFailure(error)) {
                Toast.makeText(PlaybackService.this, com.ylight.app.R.string.stream_failed,
                        Toast.LENGTH_SHORT).show();
                notifyChanged();
                return;
            }
            // Skip to the next resolvable item instead of dying silently.
            if (player.getNextMediaItemIndex() != C.INDEX_UNSET) {
                player.seekToNextMediaItem();
                player.prepare();
                player.play();
            }
        }
    };

    /**
     * Instant tap feedback (main thread only): claim a new generation, swap
     * the logical queue to the tapped track and stop the old playback now.
     * The resolve still happens in the background; its result is dropped if
     * a newer claim superseded it.
     */
    private int claimPlayback(List<Track> tracks, int startIndex) {
        final int generation = queueGeneration.incrementAndGet();
        // TrackQueue drops garbage at insertion, so the raw start index
        // must be remapped into sanitized coordinates before it is used.
        int mapped = TrackQueue.mappedIndex(tracks, startIndex);
        synchronized (queue) {
            queue.clear();
            queue.addAll(tracks);
            queueVersion++;
            queueIndex = queue.isEmpty() ? -1
                    : Math.min(mapped, queue.size() - 1);
            playerQueueOffset = Math.max(0, queueIndex);
        }
        loadingItem = true;
        suppressAdvanceBriefly();
        // A stale in-flight append for the previous queue must not block
        // the new start's lookahead; its completion is generation-guarded.
        resolving = false;
        if (player != null) {
            player.pause();
            player.clearMediaItems();
        }
        notifyChanged();
        savePlaybackState(true);
        return generation;
    }

    public static boolean isLoadingItem() {
        PlaybackService svc = instance;
        return svc != null && svc.loadingItem;
    }

    private static int clampStartIndex(List<Track> tracks, int startIndex) {
        return tracks == null || tracks.isEmpty() || startIndex < 0 || startIndex >= tracks.size()
                ? 0 : startIndex;
    }

    private static boolean isOnMainThread() {
        return Looper.myLooper() == Looper.getMainLooper();
    }

    /** Resolves off the shared executor so rapid taps resolve in parallel; stale results are dropped by generation. */
    private static void startQueueAsync(final PlaybackService svc, final List<Track> tracks,
                                        final int startIndex, final boolean seedRadio,
                                        final int claimedGeneration) {
        if (svc == null) {
            return;
        }
        new Thread(new Runnable() {
            @Override
            public void run() {
                svc.startQueue(tracks, startIndex, seedRadio, claimedGeneration);
            }
        }, "start-queue").start();
    }

    private void startQueue(List<Track> tracks, int startIndex, boolean seedRadio, int claimedGeneration) {
        if (tracks == null || tracks.isEmpty()) {
            return;
        }
        // Sanitize up front so the tapped track, the installed queue and
        // every index below all speak sanitized coordinates; a garbage
        // tapped item resolves to the next playable one instead of failing.
        List<Track> clean = TrackQueue.sanitize(tracks);
        if (clean.isEmpty()) {
            // Claimed path already raised loadingItem/notifyChanged for a
            // queue that turned out to be all garbage: reset like a failed
            // resolve instead of leaving the UI in loading state.
            if (claimedGeneration >= 0) {
                final int gen = claimedGeneration;
                main.post(() -> {
                    if (gen == queueGeneration.get()) {
                        loadingItem = false;
                        notifyChanged();
                    }
                });
            }
            return;
        }
        int mapped = TrackQueue.mappedIndex(tracks, startIndex);
        tracks = clean;
        startIndex = Math.max(0, Math.min(mapped, tracks.size() - 1));
        final int generation = claimedGeneration >= 0
                ? claimedGeneration : queueGeneration.incrementAndGet();
        boolean installedFresh = false;
        synchronized (queue) {
            if (generation != queueGeneration.get()) {
                return; // superseded before this start began
            }
            loadingItem = true;
            // Claimed path already installed this snapshot on main; only
            // replace it when it differs, so queue edits made during the
            // thread-start window are not silently reverted.
            boolean alreadyInstalled = claimedGeneration >= 0
                    && queue.size() == tracks.size();
            if (alreadyInstalled) {
                for (int i = 0; i < tracks.size(); i++) {
                    if (!java.util.Objects.equals(
                            tracks.get(i).videoId, queue.get(i).videoId)) {
                        alreadyInstalled = false;
                        break;
                    }
                }
            }
            if (!alreadyInstalled) {
                queue.clear();
                queue.addAll(tracks);
                // Point the logical current track at the tapped item right
                // away: without a preceding claim (off-main entry points)
                // queueIndex still named the previous track, so the UI
                // showed the old title (or nothing) for the whole resolve.
                queueIndex = Math.min(startIndex, queue.size() - 1);
                installedFresh = true;
                if (claimedGeneration < 0) {
                    queueVersion++;
                }
            }
        }
        if (installedFresh && claimedGeneration < 0) {
            // Unclaimed installs happen on this background thread; listeners
            // must be notified on main (PlayerActivity refreshes views).
            main.post(() -> {
                if (generation == queueGeneration.get()) {
                    notifyChanged();
                }
            });
        }
        final int start = startIndex;
        Track first = tracks.get(start);

        final StreamInfoHolder holder = new StreamInfoHolder();
        try {
            holder.info = StreamResolver.resolve(first.videoId);
        } catch (Exception e) {
            // Reset on main with a generation check: clearing loadingItem
            // directly here could clobber a newer claim's flag.
            main.post(() -> {
                if (generation == queueGeneration.get()) {
                    loadingItem = false;
                    toastError(e);
                }
            });
            return;
        }
        if (generation != queueGeneration.get()) {
            return; // a newer start superseded this one while resolving
        }

        MediaItem item = toMediaItem(first, holder.info);
        main.post(() -> {
            if (generation != queueGeneration.get() || player == null) {
                return;
            }
            // Queue edits during resolve may have moved/removed the tapped
            // track; re-derive its index by identity instead of trusting
            // the captured start position.
            int actualStart;
            synchronized (queue) {
                int found = -1;
                for (int i = 0; i < queue.size(); i++) {
                    if (first.videoId != null
                            && first.videoId.equals(queue.get(i).videoId)) {
                        found = i;
                        break;
                    }
                }
                if (found < 0) {
                    loadingItem = false;
                    notifyChanged();
                    return;
                }
                actualStart = found;
            }
            loadingItem = false;
            queueIndex = actualStart;
            playerQueueOffset = actualStart;
            player.setMediaItem(item);
            player.prepare();
            player.play();
            appendNextIfNeeded();
            savePlaybackState(true);
        });

        // Seed the radio queue in the background.
        if (seedRadio) executor.execute(() -> {
            if (generation != queueGeneration.get()) {
                return;
            }
            try {
                List<Track> radio = com.ylight.app.innertube.YtMusic.radio(first.videoId);
                synchronized (queue) {
                    if (generation != queueGeneration.get()) {
                        return;
                    }
                    for (Track t : radio) {
                        if (!containsVideo(t.videoId)) {
                            queue.add(t);
                        }
                    }
                    queueVersion++;
                }
            } catch (Exception e) {
                Log.w(TAG, "radio fetch failed: " + e);
            }
        });
    }

    private boolean containsVideo(String videoId) {
        for (Track t : queue) {
            if (t.videoId.equals(videoId)) {
                return true;
            }
        }
        return false;
    }

    /** When the player approaches the last window, resolve and append one more. */
    private void appendNextIfNeeded() {
        if (resolving || player == null || loadingItem) {
            return;
        }
        int current = player.getCurrentMediaItemIndex();
        int count = player.getMediaItemCount();
        if (count == 0 || current < count - 1) {
            return; // empty player, or next window already exists
        }
        final int nextQueueIndex = playerQueueOffset + current + 1;
        final Track next;
        final int generationAtDispatch;
        synchronized (queue) {
            if (nextQueueIndex < 0 || nextQueueIndex >= queue.size()) {
                return;
            }
            next = queue.get(nextQueueIndex);
            generationAtDispatch = queueGeneration.get();
            // Set under the lock so a concurrent claim cannot lose it.
            resolving = true;
        }
        executor.execute(() -> {
            try {
                StreamInfo info = StreamResolver.resolve(next.videoId);
                MediaItem item = toMediaItem(next, info);
                if (generationAtDispatch != queueGeneration.get()) {
                    resolving = false;
                    // The new start may already have applied its item;
                    // retry once so its lookahead is not lost.
                    main.post(this::appendNextIfNeeded);
                    return;
                }
                synchronized (queue) {
                    if (nextQueueIndex >= queue.size()
                            || !queue.get(nextQueueIndex).videoId.equals(next.videoId)) {
                        resolving = false;
                        main.post(this::appendNextIfNeeded);
                        return;
                    }
                }
                main.post(() -> {
                    boolean added = false;
                    if (player != null && generationAtDispatch == queueGeneration.get()) {
                        synchronized (queue) {
                            // Revalidate on main: queue mutations since the
                            // executor check (remove/move/insert) must not
                            // let a stale item into the window.
                            int cur = player.getCurrentMediaItemIndex();
                            int want = playerQueueOffset + cur + 1;
                            if (player.getCurrentMediaItemIndex()
                                        == player.getMediaItemCount() - 1
                                    && want >= 0 && want < queue.size()
                                    && next.videoId.equals(queue.get(want).videoId)) {
                                player.addMediaItem(item);
                                added = true;
                            }
                        }
                    }
                    resolving = false;
                    if (!added && generationAtDispatch == queueGeneration.get()) {
                        appendNextIfNeeded();
                    }
                });
            } catch (Exception e) {
                Log.w(TAG, "resolve failed for " + next.videoId + ": " + e);
                resolving = false;
            }
        });
    }

    private MediaItem toMediaItem(Track track, StreamInfo info) {
        com.ylight.app.format.TrackFormat.Lines lines =
                com.ylight.app.ui.TrackFormats.lines(this,
                        com.ylight.app.format.TrackFormat.Surface.NOTIFICATION, track);
        MediaMetadata.Builder meta = new MediaMetadata.Builder()
                .setTitle(lines.title);
        if (lines.subtitle != null) {
            meta.setArtist(lines.subtitle);
        }
        String artUrl = com.ylight.app.ui.TrackAdapter.thumbUrlFor(track);
        if (artUrl != null) {
            // Embed bytes loaded through our own pipeline (network modes +
            // disk cache); an artworkUri would be fetched by the system
            // media notification outside those modes.
            android.graphics.Bitmap artwork =
                    com.ylight.app.ImageLoader.loadBitmapSync(this, artUrl);
            if (artwork != null) {
                java.io.ByteArrayOutputStream out = new java.io.ByteArrayOutputStream();
                artwork.compress(android.graphics.Bitmap.CompressFormat.JPEG, 80, out);
                meta.setArtworkData(out.toByteArray());
            }
        }
        android.os.Bundle extras = new android.os.Bundle();
        extras.putInt("ylight_itag", info.itag);
        extras.putLong("ylight_bitrate", info.bitrate);
        if (info.mimeType != null) {
            extras.putString("ylight_mime", info.mimeType);
        }
        if (info.viaClient != null) {
            extras.putString("ylight_via", info.viaClient);
        }
        extras.putString("ylight_source", sourceKind(info));
        if (info.localPath != null) {
            extras.putString("ylight_path", info.localPath);
        }
        meta.setExtras(extras);
        android.net.Uri uri;
        if (info.sabr != null) {
            com.ylight.app.sabr.SabrRegistry.put(track.videoId, info.sabr);
            uri = com.ylight.app.sabr.SabrStreamDataSource.uriFor(track.videoId);
        } else if (info.localPath != null) {
            uri = localUri(info.localPath);
        } else {
            uri = android.net.Uri.parse(info.url);
            if (info.url != null) {
                if (STREAM_TRACKS.size() > 256) {
                    STREAM_TRACKS.clear();
                }
                STREAM_TRACKS.put(info.url, track);
            }
        }
        return new MediaItem.Builder()
                .setUri(uri)
                .setMediaId(track.videoId)
                .setMimeType(guessContainer(info.mimeType))
                .setMediaMetadata(meta.build())
                .build();
    }

    /**
     * Applies the ReplayGain tags of the new item when it plays from a local
     * file. Tag parsing runs on the playback executor, never on the UI thread;
     * streamed items reset the gain immediately.
     */
    private void applyReplayGain(MediaItem item) {
        com.ylight.app.AppWiring.dsp().resetLoudnessMeter();
        String path = null;
        if (item != null && item.mediaMetadata.extras != null) {
            path = item.mediaMetadata.extras.getString("ylight_path");
        }
        if (path == null) {
            com.ylight.app.AppWiring.dsp().updateReplayGain(0f, 1f);
            return;
        }
        final String file = path;
        executor.execute(new Runnable() {
            @Override
            public void run() {
                final com.ylight.app.dsp.ReplayGainTags.Tags tags =
                        com.ylight.app.dsp.ReplayGainTags.read(new java.io.File(file));
                main.post(new Runnable() {
                    @Override
                    public void run() {
                        com.ylight.app.AppWiring.dsp().updateReplayGain(
                                tags.hasGain ? tags.gainDb : 0f,
                                tags.hasGain ? tags.peak : 1f);
                    }
                });
            }
        });
    }

    /**
     * Opens a local file for playback. Internal files always go direct;
     * public Music/Gramophone files go direct only with all-files access
     * (scoped storage blocks plain File reads of shared media otherwise),
     * falling back to the MediaStore content uri, which needs no permission.
     */
    private android.net.Uri localUri(String path) {
        boolean internal = path.startsWith(getFilesDir().getAbsolutePath());
        boolean direct = internal
                || android.os.Build.VERSION.SDK_INT < 30
                || android.os.Environment.isExternalStorageManager();
        if (!direct) {
            android.net.Uri content = PublicDownloads.uriForPath(this, path);
            if (content != null) {
                return content;
            }
        }
        return android.net.Uri.fromFile(new java.io.File(path));
    }

    private void deleteLocalRef(android.net.Uri uri, String path) {
        try {
            if ("content".equals(uri.getScheme())) {
                getContentResolver().delete(uri, null, null);
            } else {
                new java.io.File(path).delete();
            }
        } catch (Exception ignored) {
        }
    }

    private static String sourceKind(StreamInfo info) {
        if (info.sabr != null) {
            return "sabr";
        }
        if (info.localPath != null) {
            return info.localPath.contains("/cache/") ? "cache" : "file";
        }
        return "net";
    }

    /**
     * Routes sabr:// to the streaming session and everything else to OkHttp.
     * Network reads are also recorded to a temp file as the player pulls
     * them; when the player has read the whole stream (EOF from position 0),
     * the recording is validated and moved into the automatic cache. This
     * replaces the old delayed re-download: no second network pass, no
     * timer, no queue behind bulk cache jobs.
     */
    private static final class RoutingDataSource
            implements androidx.media3.datasource.DataSource {

        private androidx.media3.datasource.DataSource delegate;
        private java.io.OutputStream recordOut;
        private java.io.File recordTemp;
        private Track recordTrack;
        private int recordQuality;
        private long recordBytes;
        private long recordExpected;

        @Override
        public void addTransferListener(androidx.media3.datasource.TransferListener t) {
            // Wired on the delegate after open() selects it.
        }

        @Override
        public long open(androidx.media3.datasource.DataSpec dataSpec)
                throws java.io.IOException {
            String videoId = com.ylight.app.sabr.SabrStreamDataSource
                    .videoIdOf(dataSpec.uri);
            if (videoId != null) {
                delegate = new com.ylight.app.sabr.SabrStreamDataSource(
                        videoId, new com.ylight.app.sabr.SabrSession.PlaybackClock() {
                            @Override
                            public long positionMs() {
                                PlaybackService svc = instance;
                                return svc != null ? svc.playbackClockMs : 0;
                            }
                        });
            } else if ("file".equals(dataSpec.uri.getScheme())) {
                // Downloaded tracks play straight from disk, no network.
                delegate = new androidx.media3.datasource.FileDataSource();
            } else {
                delegate = new OkHttpDataSource.Factory(
                        com.ylight.app.net.YouTubeHttp.get().stream())
                        .createDataSource();
            }
            long opened = delegate.open(dataSpec);
            startRecording(dataSpec, opened);
            return opened;
        }

        @Override
        public int read(byte[] buffer, int offset, int length)
                throws java.io.IOException {
            int read = delegate != null
                    ? delegate.read(buffer, offset, length)
                    : androidx.media3.common.C.RESULT_END_OF_INPUT;
            if (recordOut != null) {
                if (read > 0) {
                    try {
                        recordOut.write(buffer, offset, read);
                        recordBytes += read;
                    } catch (java.io.IOException e) {
                        stopRecording();
                    }
                } else if (read == androidx.media3.common.C.RESULT_END_OF_INPUT) {
                    finishRecording();
                }
            }
            return read;
        }

        @Override
        public android.net.Uri getUri() {
            return delegate != null ? delegate.getUri() : null;
        }

        @Override
        public void close() throws java.io.IOException {
            stopRecording();
            if (delegate != null) {
                delegate.close();
                delegate = null;
            }
        }

        private void startRecording(androidx.media3.datasource.DataSpec dataSpec,
                                    long opened) {
            stopRecording();
            recordExpected = -1;
            if (opened == 0 || dataSpec.position != 0
                    || delegate instanceof androidx.media3.datasource.FileDataSource) {
                return;
            }
            PlaybackService svc = instance;
            if (svc == null) {
                return;
            }
            try {
                Track track = recordTrackFor(dataSpec);
                if (track == null || track.videoId == null
                        || !CacheManager.shouldAutoCache(track)) {
                    return;
                }
                java.io.File dir = CacheManager.cacheDir();
                if (dir == null) {
                    return;
                }
                recordQuality = com.ylight.app.cache.NetworkQuality.tier(svc);
                recordTemp = new java.io.File(dir,
                        track.videoId + ".record.q" + recordQuality + ".tmp");
                recordOut = new java.io.BufferedOutputStream(
                        new java.io.FileOutputStream(recordTemp));
                recordTrack = track;
                recordBytes = 0;
                recordExpected = opened > 0 ? opened : -1;
            } catch (Exception e) {
                Log.w(TAG, "cache recording start failed: " + e);
                stopRecording();
            }
        }

        private Track recordTrackFor(androidx.media3.datasource.DataSpec dataSpec) {
            String sabrId = com.ylight.app.sabr.SabrStreamDataSource
                    .videoIdOf(dataSpec.uri);
            if (sabrId != null) {
                Track queued = trackInQueue(sabrId);
                return queued != null ? queued
                        : new Track(sabrId, null, null, null, null);
            }
            return STREAM_TRACKS.get(dataSpec.uri.toString());
        }

        private Track trackInQueue(String videoId) {
            PlaybackService svc = instance;
            if (svc == null) {
                return null;
            }
            synchronized (svc.queue) {
                for (Track track : svc.queue) {
                    if (videoId.equals(track.videoId)) {
                        return track;
                    }
                }
            }
            return null;
        }

        private void finishRecording() {
            if (recordOut != null) {
                try {
                    recordOut.close();
                } catch (Exception ignored) {
                }
            }
            java.io.File temp = recordTemp;
            Track track = recordTrack;
            long expected = recordExpected;
            long bytes = recordBytes;
            int quality = recordQuality;
            clearRecording();
            if (temp == null || track == null || bytes <= 0
                    || (expected > 0 && bytes != expected)) {
                deleteQuietly(temp);
                return;
            }
            try {
                String mime = ContainerValidator.sniffMimeType(temp);
                if (mime == null) {
                    mime = ContainerValidator.isPlayable(temp, "audio/mp4")
                            ? "audio/mp4" : "audio/webm";
                }
                if (!ContainerValidator.isPlayable(temp, mime)) {
                    String alt = "audio/webm".equals(mime)
                            ? "audio/mp4" : "audio/webm";
                    if (ContainerValidator.isPlayable(temp, alt)) {
                        mime = alt;
                    } else {
                        Log.w(TAG, "recorded cache failed validation: "
                                + track.videoId);
                        deleteQuietly(temp);
                        return;
                    }
                }
                if (!CacheService.publishCacheFile(temp, track.videoId,
                        track.title, track.author, track.thumbnailUrl, mime,
                        quality, 0)) {
                    deleteQuietly(temp);
                    return;
                }
                Log.i(TAG, "recorded cache " + track.videoId
                        + " bytes=" + bytes);
            } catch (Exception e) {
                Log.w(TAG, "recorded cache save failed: " + e);
                deleteQuietly(temp);
            }
        }

        private void stopRecording() {
            if (recordOut != null) {
                try {
                    recordOut.close();
                } catch (Exception ignored) {
                }
            }
            java.io.File temp = recordTemp;
            clearRecording();
            deleteQuietly(temp);
        }

        private void clearRecording() {
            recordOut = null;
            recordTemp = null;
            recordTrack = null;
            recordBytes = 0;
            recordExpected = -1;
        }

        private static void deleteQuietly(java.io.File file) {
            if (file != null) {
                file.delete();
            }
        }
    }

    /** org.json mimeType looks like "audio/webm; codecs=\"opus\"" — keep the base type. */
    private static String guessContainer(String mimeType) {
        if (mimeType == null) {
            return null;
        }
        int semi = mimeType.indexOf(';');
        return semi > 0 ? mimeType.substring(0, semi) : mimeType;
    }

    private static String formatDuration(long durationMs) {
        long totalSeconds = durationMs / 1000;
        long hours = totalSeconds / 3600;
        long minutes = (totalSeconds % 3600) / 60;
        long seconds = totalSeconds % 60;
        return hours > 0
                ? String.format(java.util.Locale.US, "%d:%02d:%02d", hours, minutes, seconds)
                : String.format(java.util.Locale.US, "%d:%02d", minutes, seconds);
    }

    /** Adds the track to Recently played (thumbnail/duration come from the queue). */
    private void recordHistory(MediaItem item) {
        if (item == null || item.mediaId == null || item.mediaId.isEmpty()) {
            return;
        }
        com.ylight.app.library.LibraryRepository repository =
                com.ylight.app.library.LibraryProvider.get();
        if (repository == null) {
            return;
        }
        String title = item.mediaMetadata != null && item.mediaMetadata.title != null
                ? String.valueOf(item.mediaMetadata.title) : null;
        String author = item.mediaMetadata != null && item.mediaMetadata.artist != null
                ? String.valueOf(item.mediaMetadata.artist) : null;
        String thumb = null;
        String durationText = null;
        synchronized (queue) {
            for (Track track : queue) {
                if (item.mediaId.equals(track.videoId)) {
                    if (track.title != null && !track.title.isEmpty()) {
                        title = track.title;
                    }
                    if (track.author != null) {
                        author = track.author;
                    }
                    thumb = track.thumbnailUrl;
                    durationText = track.durationText;
                    break;
                }
            }
        }
        if (durationText == null && player != null) {
            long durationMs = player.getDuration();
            if (durationMs > 0 && durationMs != C.TIME_UNSET) {
                durationText = formatDuration(durationMs);
            }
        }
        repository.addHistory(new com.ylight.app.library.LibraryRepository.Item(
                item.mediaId, title, author, durationText, thumb,
                System.currentTimeMillis()));
    }

    // ------------------------------------------------------- queue persistence

    /** Writes the logical queue and current position; throttled unless forced. */
    private void savePlaybackState(boolean force) {
        if (player == null) {
            return;
        }
        long now = System.currentTimeMillis();
        if (!force && now - lastQueueSaveMs < 5_000) {
            return;
        }
        List<Track> snapshot;
        int index;
        synchronized (queue) {
            snapshot = new ArrayList<Track>(queue);
            index = queueIndex;
        }
        final List<com.ylight.app.library.LibraryRepository.Item> items =
                new ArrayList<com.ylight.app.library.LibraryRepository.Item>();
        for (Track track : snapshot) {
            if (track == null || track.videoId == null || track.videoId.isEmpty()) {
                continue;
            }
            items.add(new com.ylight.app.library.LibraryRepository.Item(
                    track.videoId, track.title, track.author, track.durationText,
                    track.thumbnailUrl, now));
        }
        com.ylight.app.library.LibraryRepository repository =
                com.ylight.app.library.LibraryProvider.get();
        if (repository == null) {
            return;
        }
        if (items.isEmpty()) {
            // Persist the empty queue: otherwise the last non-empty
            // snapshot resurrects on restart after the user cleared it.
            lastQueueSaveMs = now;
            executor.execute(() -> repository.clearQueue());
            return;
        }
        final int current = Math.max(0, Math.min(index, items.size() - 1));
        final long positionMs = Math.max(0, player.getCurrentPosition());
        final boolean playing = player.isPlaying();
        lastQueueSaveMs = now;
        executor.execute(new Runnable() {
            @Override
            public void run() {
                repository.saveQueue(items, current, positionMs, playing);
            }
        });
    }

    /** Restores the queue paused; any explicit start cancels the pending apply. */
    private void restoreQueue() {
        final int generation = queueGeneration.incrementAndGet();
        final com.ylight.app.library.LibraryRepository repository =
                com.ylight.app.library.LibraryProvider.get();
        if (repository == null) {
            return;
        }
        executor.execute(new Runnable() {
            @Override
            public void run() {
                final com.ylight.app.library.LibraryRepository.QueueSnapshot snapshot;
                try {
                    snapshot = repository.queue();
                } catch (RuntimeException e) {
                    Log.w(TAG, "queue restore read failed: " + e);
                    return;
                }
                if (snapshot == null || snapshot.items.isEmpty()) {
                    return;
                }
                main.post(new Runnable() {
                    @Override
                    public void run() {
                        if (player == null || generation != queueGeneration.get()
                                || player.getMediaItemCount() > 0) {
                            return;
                        }
                        final List<Track> tracks = new ArrayList<Track>();
                        for (com.ylight.app.library.LibraryRepository.Item item
                                : snapshot.items) {
                            tracks.add(new Track(item.videoId, item.title, item.author,
                                    item.durationText, item.thumbnailUrl));
                        }
                        // A queue persisted before the TrackQueue invariant
                        // (or by any other writer) may hold garbage ids:
                        // restore only playable items and remap the index.
                        final List<Track> clean = TrackQueue.sanitize(tracks);
                        if (clean.isEmpty()) {
                            // Persist the cleaned state so the garbage
                            // does not resurrect on the next start.
                            savePlaybackState(true);
                            return;
                        }
                        final int current;
                        synchronized (queue) {
                            queue.clear();
                            queue.addAll(clean);
                            current = Math.max(0, Math.min(
                                    TrackQueue.mappedIndex(tracks,
                                            snapshot.currentIndex),
                                    clean.size() - 1));
                            queueIndex = current;
                            playerQueueOffset = current;
                            queueVersion++;
                        }
                        notifyChanged();
                        executor.execute(new Runnable() {
                            @Override
                            public void run() {
                                final Track track;
                                synchronized (queue) {
                                    track = queue.get(current);
                                }
                                try {
                                    StreamInfo info = StreamResolver.resolve(track.videoId);
                                    final MediaItem item = toMediaItem(track, info);
                                    main.post(new Runnable() {
                                        @Override
                                        public void run() {
                                            if (player == null
                                                    || generation != queueGeneration.get()) {
                                                return;
                                            }
                                            synchronized (queue) {
                                                playerQueueOffset = current;
                                                queueIndex = current;
                                            }
                                            player.setMediaItem(item,
                                                    Math.max(0, snapshot.positionMs));
                                            player.prepare();
                                            player.pause();
                                            notifyChanged();
                                            savePlaybackState(true);
                                        }
                                    });
                                } catch (Exception e) {
                                    Log.w(TAG, "queue restore resolve failed: " + e);
                                }
                            }
                        });
                    }
                });
            }
        });
    }

    private void toastError(Exception e) {
        Log.e(TAG, "start failed", e);
        notifyChanged();
    }

    private static final class StreamInfoHolder {
        StreamInfo info;
    }
}
