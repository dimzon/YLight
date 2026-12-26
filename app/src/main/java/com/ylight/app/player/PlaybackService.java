package com.ylight.app.player;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.ServiceConnection;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.PowerManager;
import android.os.SystemClock;
import android.util.Log;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.media3.common.C;
import androidx.media3.common.MediaItem;
import androidx.media3.common.MediaMetadata;
import androidx.media3.common.PlaybackParameters;
import androidx.media3.common.Player;
import androidx.media3.session.MediaSession;
import androidx.media3.session.MediaSessionService;

import com.ylight.app.AppWiring;
import com.ylight.app.StreamResolver;
import com.ylight.app.core.UserSettingsStore;
import com.ylight.app.dsp.DspSettings;
import com.ylight.app.dsp.LoudnessNormalization;
import com.ylight.app.dsp.PartitionedConvolver;
import com.ylight.app.innertube.PlaybackTracking;
import com.ylight.app.innertube.StreamInfo;
import com.ylight.app.innertube.Track;
import com.ylight.app.innertube.TrackQueue;
import com.ylight.app.library.DitheredShuffle;
import com.ylight.app.pcm.PcmSourceFactory;
import com.ylight.app.pcm.PlaybackEngine;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * Foreground playback service. Owns the queue, the PCM engine and its
 * AudioTrack writer. Tracks are decoded by {@link AndroidPcmSourceFactory}
 * (Extractor + MediaCodec) into lookahead PCM buffers; the engine performs
 * gapless/crossfade transitions, DSP and the spectrum tap.
 */
public final class PlaybackService extends MediaSessionService {

    public static final String TAG = "PlaybackService";
    private static final String CHANNEL_ID = "ylight_playback";
    private static final int NOTIFICATION_ID = 1001;

    /**
     * Keeps the service alive while an activity is started without using
     * startService(), which Android rejects when an activity resumes from the
     * background before the process is marked visible.
     */
    public static final class Connection implements ServiceConnection {
        private final Context context;
        private boolean bound;

        public Connection(Context context) {
            this.context = context;
        }

        public void bind() {
            if (bound) {
                return;
            }
            bound = context.bindService(
                    new Intent(context, PlaybackService.class), this,
                    Context.BIND_AUTO_CREATE);
        }

        public void unbind() {
            if (!bound) {
                return;
            }
            bound = false;
            context.unbindService(this);
        }

        @Override
        public void onServiceConnected(ComponentName name, IBinder service) {
        }

        @Override
        public void onServiceDisconnected(ComponentName name) {
        }
    }

    private static volatile PlaybackService instance;
    private static volatile boolean playingCache;

    private static final int FOCUS_PAUSE = 0;
    private static final int FOCUS_DUCK = 1;
    private static final int FOCUS_IGNORE = 2;

    private AudioManager audioManager;
    private AudioFocusRequest audioFocusRequest;
    private int audioFocusGainType;
    private boolean focusPaused;
    private boolean ducked;
    private float outputVolume = 1f;

    private MediaSession session;
    private YLightPlayer sessionPlayer;
    private SessionPlayer sessionNavPlayer;
    private AndroidPcmSourceFactory sourceFactory;
    private PlaybackEngine engine;
    private PcmOutputWriter output;
    private DspController dspController;
    private HeadTracker headTracker;
    private PowerManager.WakeLock wakeLock;
    private WifiManager.WifiLock wifiLock;

    private DspSettings appliedDsp;
    private PartitionedConvolver[] appliedBanks;
    private PartitionedConvolver[] appliedHrir;
    private float appliedYaw;
    private boolean appliedLoudness;

    private final Handler main = new Handler(Looper.getMainLooper());
    private final ExecutorService executor = Executors.newSingleThreadExecutor(
            daemonFactory("pb-meta"));
    private ExecutorService decodeExecutor;

    /** Logical queue; TrackQueue drops non-playable items at insertion. */
    private final List<Track> queue = new TrackQueue();
    private int queueIndex = -1;
    private int queueVersion;
    private int userRepeatMode = Player.REPEAT_MODE_OFF;
    private boolean shuffleEnabled;
    /**
     * Dithered shuffle order: a permutation of queue indices, starting from
     * the track that was playing when it was built. Rebuilt whenever the
     * queue changes. Null when shuffle is off or the order is stale.
     */
    private int[] shuffleOrder;
    private final java.util.Random random = new java.util.Random();
    private final AtomicInteger queueGeneration = new AtomicInteger();

    private volatile boolean loadingItem;
    private long loadingStartPositionMs;
    private volatile boolean playWhenReady;
    private long playbackClockMs;
    private long lastHistoryReportMs;
    private long lastScrobbleTickMs;
    /** The A-B loop of the playing track; null when there is none. */
    private com.ylight.app.player.AbLoop abLoop;
    private long lastQueueSaveMs;
    private boolean radioContinuing;
    private MediaItem currentMediaItem;
    private String lastReplayGainVideoId;
    private final java.util.Set<String> evictedDownloads =
            java.util.Collections.synchronizedSet(new java.util.HashSet<String>());
    private float playbackSpeed = 1f;
    private PlaybackParameters playbackParameters = PlaybackParameters.DEFAULT;
    private boolean debugHeadYawRegistered;
    private boolean noisyReceiverRegistered;
    private boolean released;

    // ------------------------------------------------------------ listeners

    private final Runnable updateHeadTracking = new Runnable() {
        @Override
        public void run() {
            if (headTracker == null) {
                return;
            }
            DspSettings dsp = AppWiring.dsp().settings();
            boolean track = dsp.binauralEnabled && dsp.headTrackingEnabled
                    && !dsp.isDirect() && isPlayingActive();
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
            main.post(new Runnable() {
                @Override
                public void run() {
                    syncDsp();
                    updateHeadTracking.run();
                }
            });
        }
    };

    private final BroadcastReceiver debugHeadYawReceiver = new BroadcastReceiver() {
        @Override
        public void onReceive(Context context, Intent intent) {
            float yaw = intent.getFloatExtra("yaw", 0f);
            AppWiring.dsp().setHeadYawDeg(yaw);
            syncDsp();
        }
    };

    private final BroadcastReceiver becomingNoisyReceiver = new BroadcastReceiver() {
        @Override
        public void onReceive(Context context, Intent intent) {
            if (AudioManager.ACTION_AUDIO_BECOMING_NOISY.equals(intent.getAction())) {
                pauseInternal(true);
            }
        }
    };

    private final Runnable clockTicker = new Runnable() {
        @Override
        public void run() {
            if (released) {
                return;
            }
            if (engine != null) {
                engine.tick();
                playbackClockMs = engine.positionMs();
                syncDsp();
                if (loadingItem && engine.activeTrack() != null
                        && (engine.durationMs() > 0
                        || engine.bufferedPositionMs() > loadingStartPositionMs
                        || engine.isEnded())) {
                    loadingItem = false;
                    notifyChanged();
                    syncSession();
                }
                long decodedDurationMs = engine.durationMs();
                if (decodedDurationMs > 0) {
                    com.ylight.app.scrobble.Scrobbler.get().onDurationKnown(decodedDurationMs);
                    Track current = currentTrack();
                    if (current != null && (current.durationText == null
                            || current.durationText.isEmpty())
                            && updateQueueTrackDuration(current.videoId, decodedDurationMs)) {
                        notifyChanged();
                        savePlaybackState(true);
                    }
                }
                savePlaybackState(false);
                if (isPlayingActive()
                        && System.currentTimeMillis() - lastHistoryReportMs >= 60_000) {
                    Track track = currentTrack();
                    if (track != null && track.videoId != null) {
                        lastHistoryReportMs = System.currentTimeMillis();
                        final String videoId = track.videoId;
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
            // A-B repeat: past the end of a complete loop, seek back to its start.
            if (abLoop != null && abLoop.isComplete() && engine != null) {
                long seekTarget = abLoop.seekTargetMs(engine.positionMs());
                if (seekTarget >= 0) {
                    final long target = seekTarget;
                    output.flushAndRun(new Runnable() {
                        @Override
                        public void run() {
                            engine.seek(target);
                        }
                    }, playWhenReady);
                }
            }
            updateHeadTracking.run();
            // ListenBrainz heard-time tick: every ~2 s is fine, the rule
            // (half length or 4 min) doesn't need the 250 ms rate.
            if (System.currentTimeMillis() - lastScrobbleTickMs >= 2_000) {
                lastScrobbleTickMs = System.currentTimeMillis();
                com.ylight.app.scrobble.Scrobbler.get().tick();
            }
            main.postDelayed(this, 250);
        }
    };

    private final PlaybackEngine.Listener engineListener = new PlaybackEngine.Listener() {
        @Override
        public void onTrackChanged(final Track track, final long positionMs) {
            Log.i(TAG, "engine track changed: "
                    + (track != null ? track.videoId : null) + " pos=" + positionMs);
            main.post(new Runnable() {
                @Override
                public void run() {
                    onEngineTrackChanged(track, positionMs);
                }
            });
        }

        @Override
        public void onTrackError(final Track track, final Throwable error) {
            Log.w(TAG, "engine track error: "
                    + (track != null ? track.videoId : null) + " " + error);
            main.post(new Runnable() {
                @Override
                public void run() {
                    onEngineTrackError(track, error);
                }
            });
        }

        @Override
        public void onBufferingChanged(final boolean buffering) {
            main.post(new Runnable() {
                @Override
                public void run() {
                    notifyChanged();
                    syncSession();
                }
            });
        }

        @Override
        public void onEnded() {
            main.post(new Runnable() {
                @Override
                public void run() {
                    onEngineEnded();
                }
            });
        }

        @Override
        public void onFadeStarted(long fadeFrames) {
            Log.i(TAG, "crossfade started fadeFrames=" + fadeFrames);
        }
    };

    private final YLightPlayer.Callbacks sessionCallbacks = new YLightPlayer.Callbacks() {
        @Override
        public boolean isPlayWhenReady() {
            return playWhenReady;
        }

        @Override
        public int playbackState() {
            return sessionPlaybackState();
        }

        @Override
        public boolean isLoading() {
            return loadingItem
                    || (playWhenReady && engine != null && engine.isBuffering());
        }

        @Override
        public int repeatMode() {
            return userRepeatMode;
        }

        @Override
        public boolean isShuffleEnabled() {
            return shuffleEnabled;
        }

        @Override
        public long positionMs() {
            return engine != null ? engine.positionMs() : 0L;
        }

        @Override
        public long durationMs() {
            return engine != null ? engine.durationMs() : -1L;
        }

        @Override
        public long bufferedPositionMs() {
            return engine != null ? engine.bufferedPositionMs() : 0L;
        }

        @Override
        public MediaItem mediaItem() {
            return currentMediaItem;
        }

        @Override
        public float volume() {
            return outputVolume;
        }

        @Override
        public PlaybackParameters playbackParameters() {
            return playbackParameters;
        }

        @Override
        public void onPlay() {
            playInternal();
        }

        @Override
        public void onPause() {
            pauseInternal(true);
        }

        @Override
        public void onSeekTo(long positionMs) {
            seekToMs(positionMs);
        }

        @Override
        public void onStop() {
            stopPlayback(true);
        }

        @Override
        public void onRelease() {
        }

        @Override
        public void onVolumeChange(float volume) {
            outputVolume = Math.max(0f, Math.min(1f, volume));
            applyOutputVolume();
        }

        @Override
        public void onPlaybackParametersChange(PlaybackParameters parameters) {
            setPlaybackParametersInternal(parameters);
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
        List<Listener> copy;
        synchronized (listeners) {
            copy = new ArrayList<Listener>(listeners);
        }
        for (Listener l : copy) {
            l.onChanged();
        }
    }

    private void syncSession() {
        playingCache = isPlayingActive();
        if (sessionPlayer != null) {
            sessionPlayer.invalidate();
        }
    }

    private static ThreadFactory daemonFactory(final String prefix) {
        return new ThreadFactory() {
            private final AtomicInteger next = new AtomicInteger();

            @Override
            public Thread newThread(Runnable r) {
                Thread t = new Thread(r, prefix + "-" + next.incrementAndGet());
                t.setDaemon(true);
                return t;
            }
        };
    }

    // ------------------------------------------------------------ lifecycle

    @Override
    public void onCreate() {
        super.onCreate();
        released = false;
        instance = this;
        AppWiring.init(this);
        dspController = AppWiring.dsp();
        dspController.setAudioChannels(PlaybackEngine.CHANNELS);
        sourceFactory = new AndroidPcmSourceFactory(this);
        decodeExecutor = Executors.newCachedThreadPool(daemonFactory("pcm-decode"));
        PlaybackEngine.Config config = new PlaybackEngine.Config();
        config.clockMs = new java.util.function.LongSupplier() {
            @Override
            public long getAsLong() {
                return SystemClock.elapsedRealtime();
            }
        };
        engine = new PlaybackEngine(sourceFactory, decodeExecutor, config, engineListener);
        sourceFactory.setPositionClock(new AndroidPcmSourceFactory.PositionClock() {
            @Override
            public long positionMs(Track track) {
                PlaybackEngine e = engine;
                if (e == null || track == null) {
                    return 0L;
                }
                Track active = e.activeTrack();
                if (active != null && track.videoId != null
                        && track.videoId.equals(active.videoId)) {
                    return e.positionMs();
                }
                return 0L;
            }
        });
        sourceFactory.setResolveListener(new AndroidPcmSourceFactory.ResolveListener() {
            @Override
            public void onSourceResolved(final Track track, final StreamInfo info) {
                main.post(new Runnable() {
                    @Override
                    public void run() {
                        Track active = currentTrack();
                        if (active != null && track != null
                                && active.videoId != null
                                && active.videoId.equals(track.videoId)
                                && !active.videoId.equals(lastReplayGainVideoId)) {
                            lastReplayGainVideoId = active.videoId;
                            applyReplayGain(info);
                        }
                    }
                });
            }
        });
        output = new PcmOutputWriter(engine);
        output.start();
        output.pause();
        headTracker = new HeadTracker(this);
        dspController.addListener(dspListener);
        appliedDsp = null;
        syncDsp();

        // Restore DSP resources off the main thread (the engine picks up new
        // convolver banks on the periodic sync).
        executor.execute(new Runnable() {
            @Override
            public void run() {
                AppWiring.dsp().restoreImpulseResponse();
                AppWiring.dsp().restoreHrirProfile();
            }
        });

        if ((getApplicationInfo().flags
                & android.content.pm.ApplicationInfo.FLAG_DEBUGGABLE) != 0) {
            IntentFilter filter = new IntentFilter("com.ylight.app.DEBUG_HEAD_YAW");
            if (Build.VERSION.SDK_INT >= 33) {
                registerReceiver(debugHeadYawReceiver, filter,
                        Context.RECEIVER_EXPORTED);
            } else {
                registerReceiver(debugHeadYawReceiver, filter);
            }
            debugHeadYawRegistered = true;
        }
        IntentFilter noisy = new IntentFilter(AudioManager.ACTION_AUDIO_BECOMING_NOISY);
        if (Build.VERSION.SDK_INT >= 33) {
            registerReceiver(becomingNoisyReceiver, noisy, Context.RECEIVER_EXPORTED);
        } else {
            registerReceiver(becomingNoisyReceiver, noisy);
        }
        noisyReceiverRegistered = true;

        ensureForeground();

        setMediaNotificationProvider(
                new androidx.media3.session.DefaultMediaNotificationProvider.Builder(this)
                        .setNotificationId(NOTIFICATION_ID)
                        .setChannelId(CHANNEL_ID)
                        .setChannelName(com.ylight.app.R.string.playback_channel)
                        .build());
        sessionPlayer = new YLightPlayer(Looper.getMainLooper(), sessionCallbacks);
        sessionNavPlayer = new SessionPlayer(sessionPlayer, new SessionPlayer.Nav() {
            @Override
            public boolean hasNext() {
                PlaybackService svc = PlaybackService.this;
                Track current = currentTrack();
                return current != null && svc.engine != null
                        && (svc.engine.nextTrack() != null
                        || svc.computeNextIndex(svc.queueIndex) >= 0);
            }

            @Override
            public boolean hasPrevious() {
                PlaybackService svc = PlaybackService.this;
                synchronized (svc.queue) {
                    if (svc.queue.isEmpty()) {
                        return false;
                    }
                    return svc.queueIndex > 0
                            || svc.userRepeatMode == Player.REPEAT_MODE_ALL
                            || (svc.engine != null && svc.engine.positionMs() > 0);
                }
            }

            @Override
            public void skipNext() {
                PlaybackService.skipNext();
            }

            @Override
            public void skipPrevious() {
                PlaybackService.skipPrevious();
            }
        });
        android.app.TaskStackBuilder stackBuilder = android.app.TaskStackBuilder.create(this)
                .addNextIntent(new Intent(this, com.ylight.app.MainActivity.class))
                .addNextIntent(new Intent(this, PlayerActivity.class));
        PendingIntent sessionActivity = stackBuilder.getPendingIntent(0,
                PendingIntent.FLAG_IMMUTABLE | PendingIntent.FLAG_UPDATE_CURRENT);
        session = new MediaSession.Builder(this, sessionNavPlayer)
                .setSessionActivity(sessionActivity)
                .build();
        addSession(session);

        restoreQueue();
        main.post(clockTicker);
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

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        // Do not post the placeholder here: it shares NOTIFICATION_ID with
        // Media3's media notification and would replace the media player card.
        return super.onStartCommand(intent, flags, startId);
    }

    @Nullable
    @Override
    public MediaSession onGetSession(MediaSession.ControllerInfo controllerInfo) {
        return session;
    }

    @Override
    public void onTaskRemoved(@Nullable Intent rootIntent) {
        if (!playWhenReady || !hasQueue()) {
            stopSelf();
        }
    }

    @Override
    public void onDestroy() {
        released = true;
        flushTracking(engine != null ? engine.positionMs() : playbackClockMs);
        savePlaybackState(true);
        queueGeneration.incrementAndGet();
        instance = null;
        playingCache = false;
        stopForeground(true);
        if (debugHeadYawRegistered) {
            unregisterReceiver(debugHeadYawReceiver);
            debugHeadYawRegistered = false;
        }
        if (noisyReceiverRegistered) {
            unregisterReceiver(becomingNoisyReceiver);
            noisyReceiverRegistered = false;
        }
        dspController.removeListener(dspListener);
        if (headTracker != null) {
            headTracker.stop();
        }
        main.removeCallbacks(clockTicker);
        abandonAudioFocus();
        releaseWakeLock();
        if (output != null) {
            output.release();
        }
        if (engine != null) {
            engine.stop();
        }
        if (session != null) {
            removeSession(session);
            session.release();
            session = null;
        }
        sessionPlayer = null;
        if (decodeExecutor != null) {
            decodeExecutor.shutdownNow();
        }
        executor.shutdown();
        super.onDestroy();
    }

    // ------------------------------------------------------------ DSP sync

    private void syncDsp() {
        if (engine == null || dspController == null) {
            return;
        }
        DspSettings settings = dspController.settings();
        if (appliedDsp != settings) {
            appliedDsp = settings;
            engine.setDspSettings(settings);
        }
        PartitionedConvolver[] banks = dspController.preparedConvolvers();
        PartitionedConvolver[] hrir = dspController.preparedHrir();
        float yaw = dspController.headYawDeg();
        if (banks != appliedBanks || hrir != appliedHrir || yaw != appliedYaw) {
            appliedBanks = banks;
            appliedHrir = hrir;
            appliedYaw = yaw;
            engine.commitDspBanks(banks, hrir, yaw);
        }
        boolean metering = dspController.isLoudnessMetering();
        if (metering != appliedLoudness) {
            appliedLoudness = metering;
            engine.setLoudnessMetering(metering);
        }
        if (metering) {
            dspController.setMomentaryLufs(engine.momentaryLufs());
        }
        engine.setCrossfadeMs(effectiveCrossfadeMs());
    }

    private int effectiveCrossfadeMs() {
        if (dspController == null) {
            return 0;
        }
        DspSettings s = dspController.settings();
        if (s.direct || userRepeatMode == Player.REPEAT_MODE_ONE) {
            return 0;
        }
        return s.crossfadeMs;
    }

    // ------------------------------------------------------------ queue/next

    private int computeNextIndex(int fromIndex) {
        synchronized (queue) {
            if (queue.isEmpty() || fromIndex < 0 || fromIndex >= queue.size()) {
                return -1;
            }
            if (userRepeatMode == Player.REPEAT_MODE_ONE) {
                return fromIndex;
            }
            if (shuffleEnabled && queue.size() > 1) {
                ensureShuffleOrderLocked(fromIndex);
                int pos = shufflePositionLocked(fromIndex);
                if (pos + 1 < shuffleOrder.length) {
                    return shuffleOrder[pos + 1];
                }
                if (userRepeatMode == Player.REPEAT_MODE_ALL) {
                    // A fresh dithered pass from the track that just played
                    // (so the first of the new pass isn't its artist).
                    shuffleOrder = DitheredShuffle.order(queue, fromIndex,
                            nextShuffleSeed());
                    return shuffleOrder.length > 1 ? shuffleOrder[1] : fromIndex;
                }
                return -1;
            }
            int next = fromIndex + 1;
            if (next < queue.size()) {
                return next;
            }
            if (userRepeatMode == Player.REPEAT_MODE_ALL) {
                return 0;
            }
            return -1;
        }
    }

    /** Rebuilds the shuffle order when missing or stale; caller holds the queue lock. */
    private void ensureShuffleOrderLocked(int fromIndex) {
        if (shuffleOrder != null && shuffleOrder.length == queue.size()
                && shufflePositionLocked(fromIndex) >= 0) {
            return;
        }
        shuffleOrder = DitheredShuffle.order(queue, fromIndex, nextShuffleSeed());
    }

    private int shufflePositionLocked(int index) {
        if (shuffleOrder == null) {
            return -1;
        }
        for (int i = 0; i < shuffleOrder.length; i++) {
            if (shuffleOrder[i] == index) {
                return i;
            }
        }
        return -1;
    }

    private long nextShuffleSeed() {
        return System.nanoTime() ^ random.nextLong();
    }

    private void refreshNext() {
        if (engine == null) {
            return;
        }
        engine.setCrossfadeMs(effectiveCrossfadeMs());
        Track next = null;
        int nextIndex = computeNextIndex(queueIndex);
        if (nextIndex >= 0) {
            synchronized (queue) {
                if (nextIndex < queue.size()) {
                    next = queue.get(nextIndex);
                }
            }
        }
        engine.setNext(next);
    }

    private int indexOfVideoIdLocked(String videoId) {
        if (videoId == null) {
            return -1;
        }
        for (int i = 0; i < queue.size(); i++) {
            if (videoId.equals(queue.get(i).videoId)) {
                return i;
            }
        }
        return -1;
    }

    private boolean containsVideoLocked(String videoId) {
        return indexOfVideoIdLocked(videoId) >= 0;
    }

    // ------------------------------------------------------------ playback

    private static void runOnMain(Runnable action) {
        PlaybackService svc = instance;
        if (svc == null) {
            return;
        }
        svc.main.post(action);
    }

    private static int clampStartIndex(List<Track> tracks, int startIndex) {
        return tracks == null || tracks.isEmpty() || startIndex < 0
                || startIndex >= tracks.size() ? 0 : startIndex;
    }

    private int sessionPlaybackState() {
        if (loadingItem) {
            return Player.STATE_BUFFERING;
        }
        if (engine == null || engine.activeTrack() == null) {
            return Player.STATE_IDLE;
        }
        if (engine.isEnded()) {
            return Player.STATE_ENDED;
        }
        if (engine.isBuffering()) {
            return Player.STATE_BUFFERING;
        }
        long duration = engine.durationMs();
        if (duration <= 0 && engine.bufferedPositionMs() <= engine.positionMs()) {
            return Player.STATE_BUFFERING;
        }
        return Player.STATE_READY;
    }

    public static void playNow(final List<Track> tracks, final int startIndex) {
        final PlaybackService svc = instance;
        if (svc == null) {
            Log.w(TAG, "Service not running; start it first");
            return;
        }
        svc.main.post(new Runnable() {
            @Override
            public void run() {
                svc.startQueueOnMain(tracks, clampStartIndex(tracks, startIndex),
                        UserSettingsStore.get().radioSeedEnabled(), -1);
            }
        });
    }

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
        svc.main.post(new Runnable() {
            @Override
            public void run() {
                svc.startQueueOnMain(tracks, 0, false, -1);
            }
        });
    }

    public static void requestRadio(final Context context, final Track track) {
        requestRadio(context, track, 0);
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
        svc.main.post(new Runnable() {
            @Override
            public void run() {
                final PlaybackEngine eng = svc.engine;
                final Track active = eng != null ? eng.activeTrack() : null;
                if (active != null && track.videoId.equals(active.videoId)
                        && svc.playWhenReady && !eng.isEnded()) {
                    Track queued = svc.currentTrack();
                    final Track seed = queued != null
                            && track.videoId.equals(queued.videoId) ? queued : track;
                    final int generation = svc.queueGeneration.incrementAndGet();
                    svc.executor.execute(new Runnable() {
                        @Override
                        public void run() {
                            svc.loadRadioKeepingCurrent(seed, generation);
                        }
                    });
                    return;
                }
                final int generation = svc.claimPlayback(
                        Collections.singletonList(track), 0);
                svc.executor.execute(new Runnable() {
                    @Override
                    public void run() {
                        final List<Track> queue = new ArrayList<Track>();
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
                        svc.main.post(new Runnable() {
                            @Override
                            public void run() {
                                if (generation != svc.queueGeneration.get()) {
                                    return;
                                }
                                if (!queue.isEmpty()) {
                                    svc.startQueueOnMain(queue, 0, false, generation);
                                } else {
                                    svc.loadingItem = false;
                                    svc.notifyChanged();
                                    svc.syncSession();
                                }
                            }
                        });
                    }
                });
            }
        });
    }

    /** Executor thread: fetches radio without touching the active playback. */
    private void loadRadioKeepingCurrent(final Track seed, final int generation) {
        final List<Track> radio;
        try {
            radio = com.ylight.app.innertube.YtMusic.radio(seed.videoId);
        } catch (Exception e) {
            Log.w(TAG, "radio fetch failed for " + seed.videoId + ": " + e);
            return;
        }
        final List<Track> nextQueue = new ArrayList<Track>();
        nextQueue.add(seed);
        java.util.Set<String> seen = new java.util.HashSet<String>();
        seen.add(seed.videoId);
        for (Track t : radio) {
            if (!TrackQueue.isPlayable(t) || !seen.add(t.videoId)) {
                continue;
            }
            nextQueue.add(t);
        }
        if (nextQueue.size() <= 1) {
            Log.w(TAG, "radio returned no new tracks for " + seed.videoId);
            return;
        }
        main.post(new Runnable() {
            @Override
            public void run() {
                applyRadioQueueKeepingCurrent(nextQueue, seed.videoId, generation);
            }
        });
    }

    /** Main thread: replaces the queue around the still-playing current track. */
    private void applyRadioQueueKeepingCurrent(List<Track> tracks, String currentVideoId,
                                               int generation) {
        if (generation != queueGeneration.get()) {
            return;
        }
        PlaybackEngine eng = engine;
        Track active = eng != null ? eng.activeTrack() : null;
        if (active == null || active.videoId == null
                || !active.videoId.equals(currentVideoId)) {
            return;
        }
        List<Track> clean = TrackQueue.sanitize(tracks);
        if (clean.isEmpty() || !currentVideoId.equals(clean.get(0).videoId)) {
            return;
        }
        if (eng.isEnded()) {
            queueGeneration.incrementAndGet();
            startQueueOnMain(clean, 0, false, -1);
            return;
        }
        queueGeneration.incrementAndGet();
        synchronized (queue) {
            queue.clear();
            queue.addAll(clean);
            queueIndex = 0;
            shuffleOrder = null;
            queueVersion++;
        }
        radioContinuing = false;
        refreshNext();
        notifyChanged();
        syncSession();
        savePlaybackState(true);
    }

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
        svc.main.post(new Runnable() {
            @Override
            public void run() {
                final int generation = svc.claimPlayback(
                        Collections.singletonList(track), 0);
                svc.executor.execute(new Runnable() {
                    @Override
                    public void run() {
                        final List<Track> queue = new ArrayList<Track>();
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
                        svc.main.post(new Runnable() {
                            @Override
                            public void run() {
                                if (generation != svc.queueGeneration.get()) {
                                    return;
                                }
                                if (!queue.isEmpty()) {
                                    svc.startQueueOnMain(queue, 0, false, generation);
                                } else {
                                    svc.loadingItem = false;
                                    svc.notifyChanged();
                                    svc.syncSession();
                                }
                            }
                        });
                    }
                });
            }
        });
    }

    /** Main thread: install and start a queue. */
    private void startQueueOnMain(List<Track> tracks, int startIndex,
                                  boolean seedRadio, int expectedGeneration) {
        List<Track> clean = TrackQueue.sanitize(tracks);
        if (clean.isEmpty()) {
            if (expectedGeneration >= 0 && expectedGeneration == queueGeneration.get()) {
                loadingItem = false;
                notifyChanged();
                syncSession();
            }
            return;
        }
        int mapped = TrackQueue.mappedIndex(tracks, startIndex);
        int index = Math.max(0, Math.min(mapped, clean.size() - 1));
        final int generation;
        if (expectedGeneration >= 0) {
            if (expectedGeneration != queueGeneration.get()) {
                return;
            }
            generation = expectedGeneration;
        } else {
            generation = queueGeneration.incrementAndGet();
        }
        radioContinuing = false;
        synchronized (queue) {
            queue.clear();
            queue.addAll(clean);
            queueIndex = index;
            shuffleOrder = null;
            queueVersion++;
        }
        Track first;
        synchronized (queue) {
            first = queue.get(queueIndex);
        }
        startFreshTrack(first, true);
        if (seedRadio) {
            startRadioSeedAsync(first.videoId, generation);
        }
        notifyChanged();
        savePlaybackState(true);
    }

    /** Main thread: claims a queue and stops old playback immediately. */
    private int claimPlayback(List<Track> tracks, int startIndex) {
        final int generation = queueGeneration.incrementAndGet();
        radioContinuing = false;
        List<Track> clean = TrackQueue.sanitize(tracks);
        int mapped = TrackQueue.mappedIndex(tracks, startIndex);
        synchronized (queue) {
            queue.clear();
            queue.addAll(clean);
            shuffleOrder = null;
            queueVersion++;
            queueIndex = queue.isEmpty() ? -1
                    : Math.min(mapped, queue.size() - 1);
        }
        loadingItem = true;
        loadingStartPositionMs = 0L;
        lastReplayGainVideoId = null;
        if (engine != null && engine.activeTrack() != null) {
            flushTracking(engine.positionMs());
        }
        playWhenReady = false;
        releaseWakeLock();
        abandonAudioFocus();
        output.pause();
        engine.stop();
        engine.setNext(null);
        currentMediaItem = null;
        syncSession();
        notifyChanged();
        savePlaybackState(true);
        return generation;
    }

    private void startTrackInternal(final Track track, final long positionMs,
                                    final boolean autoPlay) {
        if (track == null) {
            return;
        }
        loadingItem = true;
        loadingStartPositionMs = Math.max(0L, positionMs);
        lastReplayGainVideoId = null;
        radioContinuing = false;
        Log.i(TAG, "startTrack " + track.videoId + " pos=" + positionMs
                + " autoPlay=" + autoPlay + " fadeMs=" + effectiveCrossfadeMs());
        currentMediaItem = buildMediaItem(track);
        engine.resetLoudnessMeter();
        if (dspController != null) {
            dspController.updateReplayGain(0f, 1f);
        }
        final Track next = nextTrackForCurrent();
        final int fadeMs = effectiveCrossfadeMs();
        output.pause();
        output.flushAndRun(new Runnable() {
            @Override
            public void run() {
                engine.setCrossfadeMs(fadeMs);
                engine.startTrack(track, positionMs);
                engine.setNext(next);
            }
        }, false);
        if (autoPlay) {
            if (ensureAudioFocusForPlay()) {
                playWhenReady = true;
                output.play();
                acquireWakeLock();
            } else {
                playWhenReady = false;
                output.pause();
            }
        } else {
            playWhenReady = false;
            output.pause();
        }
        StreamInfo info = sourceFactory.resolvedInfo(track.videoId);
        if (info != null) {
            lastReplayGainVideoId = track.videoId;
            applyReplayGain(info);
        }
        syncSession();
    }

    private Track nextTrackForCurrent() {
        int nextIndex = computeNextIndex(queueIndex);
        if (nextIndex < 0) {
            return null;
        }
        synchronized (queue) {
            return nextIndex < queue.size() ? queue.get(nextIndex) : null;
        }
    }

    private void startRadioSeedAsync(final String videoId, final int generation) {
        executor.execute(new Runnable() {
            @Override
            public void run() {
                try {
                    final List<Track> radio = com.ylight.app.innertube.YtMusic.radio(videoId);
                    main.post(new Runnable() {
                        @Override
                        public void run() {
                            if (generation != queueGeneration.get()) {
                                return;
                            }
                            boolean changed = false;
                            synchronized (queue) {
                                for (Track t : radio) {
                                    if (!containsVideoLocked(t.videoId)) {
                                        queue.add(t);
                                        changed = true;
                                    }
                                }
                                if (changed) {
                                    shuffleOrder = null;
                                    queueVersion++;
                                }
                            }
                            if (changed) {
                                refreshNext();
                                notifyChanged();
                                savePlaybackState(true);
                            }
                        }
                    });
                } catch (Exception e) {
                    Log.w(TAG, "radio fetch failed: " + e);
                }
            }
        });
    }

    private void onEngineTrackChanged(Track track, long positionMs) {
        if (track == null) {
            return;
        }
        boolean loop = userRepeatMode == Player.REPEAT_MODE_ONE;
        int found = -1;
        synchronized (queue) {
            found = indexOfVideoIdLocked(track.videoId);
        }
        if (found >= 0) {
            queueIndex = found;
        }
        loadingItem = false;
        loadingStartPositionMs = Math.max(0L, positionMs);
        long decodedDurationMs = engine.durationMs();
        if (decodedDurationMs > 0) {
            updateQueueTrackDuration(track.videoId, decodedDurationMs);
        }
        currentMediaItem = buildMediaItem(track);
        engine.resetLoudnessMeter();
        if (dspController != null) {
            dspController.updateReplayGain(0f, 1f);
        }
        lastReplayGainVideoId = null;
        StreamInfo info = sourceFactory.resolvedInfo(track.videoId);
        if (info != null) {
            lastReplayGainVideoId = track.videoId;
            applyReplayGain(info);
        }
        if (!loop) {
            recordHistory(track);
            lastHistoryReportMs = System.currentTimeMillis();
            final String videoId = track.videoId;
            executor.execute(new Runnable() {
                @Override
                public void run() {
                    PlaybackTracking.start(videoId, 0f);
                }
            });
        }
        // The A-B loop belongs to its track: a new track drops it.
        if (abLoop != null && track.videoId != null
                && !track.videoId.equals(abLoop.videoId())) {
            abLoop = null;
        }
        // ListenBrainz: a new active track becomes the scrobble candidate.
        // Length is known after the decoder reports it; pass what we have.
        long lengthMs = decodedDurationMs > 0 ? decodedDurationMs : -1;
        com.ylight.app.scrobble.Scrobbler.get().onTrackStarted(track,
                lengthMs > 0 ? lengthMs : null);
        refreshNext();
        notifyChanged();
        syncSession();
        savePlaybackState(true);
    }

    /**
     * Starts a track as a new listening item: records history and starts the
     * server-side watch record like the old ExoPlayer transition path.
     */
    private void startFreshTrack(final Track track, final boolean autoPlay) {
        if (track == null) {
            return;
        }
        startTrackInternal(track, 0L, autoPlay);
        recordHistory(track);
        lastHistoryReportMs = System.currentTimeMillis();
        final String videoId = track.videoId;
        executor.execute(new Runnable() {
            @Override
            public void run() {
                PlaybackTracking.start(videoId, 0f);
            }
        });
    }

    /** Fills a queue item's missing duration once the decoder reports it. */
    private boolean updateQueueTrackDuration(String videoId, long durationMs) {
        if (videoId == null || durationMs <= 0) {
            return false;
        }
        String text = formatDuration(durationMs);
        synchronized (queue) {
            int index = indexOfVideoIdLocked(videoId);
            if (index < 0) {
                return false;
            }
            Track track = queue.get(index);
            if (track.durationText != null && !track.durationText.isEmpty()) {
                return false;
            }
            queue.set(index, track.withDuration(text));
            queueVersion++;
            return true;
        }
    }

    private void onEngineTrackError(Track track, Throwable error) {
        loadingItem = false;
        Track active = engine != null ? engine.activeTrack() : null;
        if (active != null && track != null && track.videoId != null
                && track.videoId.equals(active.videoId)) {
            if (engine != null) {
                flushTracking(engine.positionMs());
            }
            // Broken local download/cache: evict it once and re-resolve the
            // track from network/cache instead of dying on it forever.
            if (evictBrokenLocal(track)) {
                Log.w(TAG, "evicted broken local file, re-resolving: " + track.videoId);
                startFreshTrack(track, playWhenReady);
                notifyChanged();
                syncSession();
                savePlaybackState(true);
                return;
            }
            StreamInfo cached = StreamResolver.resolveCachedOnly(track.videoId);
            if (cached != null) {
                Log.w(TAG, "network playback failed, using cached copy: "
                        + track.videoId);
                sourceFactory.useResolved(track.videoId, cached);
                startFreshTrack(track, playWhenReady);
                notifyChanged();
                syncSession();
                savePlaybackState(true);
                return;
            }
            if (isSabrContinuationFailure(error)) {
                Toast.makeText(this, com.ylight.app.R.string.stream_failed,
                        Toast.LENGTH_SHORT).show();
                stopPlayback(true);
                notifyChanged();
                return;
            }
            toastError(error);
            int next = computeNextIndex(queueIndex);
            if (next >= 0) {
                playQueueFrom(next, false);
            } else {
                stopPlayback(true);
            }
        } else {
            // Next track failed to open/decode: use an older cached copy if
            // one exists, otherwise try the one after it.
            if (track != null && track.videoId != null) {
                evictBrokenLocal(track);
                StreamInfo cached = StreamResolver.resolveCachedOnly(track.videoId);
                if (cached != null) {
                    Log.w(TAG, "next track failed, using cached copy: " + track.videoId);
                    sourceFactory.useResolved(track.videoId, cached);
                    engine.setNext(null);
                    engine.setNext(track);
                    notifyChanged();
                    syncSession();
                    return;
                }
                int failedIndex;
                synchronized (queue) {
                    failedIndex = indexOfVideoIdLocked(track.videoId);
                }
                if (failedIndex >= 0) {
                    int after = computeNextIndex(failedIndex);
                    if (after >= 0 && after != failedIndex) {
                        synchronized (queue) {
                            if (after < queue.size()) {
                                engine.setNext(queue.get(after));
                            }
                        }
                    } else {
                        engine.setNext(null);
                    }
                }
            }
            notifyChanged();
            syncSession();
        }
    }

    private void flushTracking(long positionMs) {
        final float positionSec = Math.max(0f, positionMs / 1000f);
        executor.execute(new Runnable() {
            @Override
            public void run() {
                PlaybackTracking.flush(positionSec);
            }
        });
    }

    private static boolean isSabrContinuationFailure(Throwable error) {
        while (error != null) {
            if (error instanceof com.ylight.app.sabr.SabrSession.ContinuationException) {
                return true;
            }
            error = error.getCause();
        }
        return false;
    }

    private boolean evictBrokenLocal(Track track) {
        if (track == null || track.videoId == null || sourceFactory == null
                || evictedDownloads.contains(track.videoId)) {
            return false;
        }
        StreamInfo info = sourceFactory.resolvedInfo(track.videoId);
        if (info == null || info.localPath == null) {
            return false;
        }
        String path = info.localPath;
        try {
            com.ylight.app.player.DownloadedLibrary downloadedLibrary =
                    AppWiring.downloaded();
            com.ylight.app.download.DownloadedFile lib = downloadedLibrary != null
                    ? downloadedLibrary.findByVideoId(track.videoId) : null;
            if (lib != null && lib.filePath != null && sameFilePath(lib.filePath, path)) {
                evictedDownloads.add(track.videoId);
                Log.w(TAG, "evicting broken download, re-resolving: " + track.videoId);
                downloadedLibrary.delete(track.videoId);
                deleteLocalFile(path);
                return true;
            }
            com.ylight.app.cache.CacheStore cacheStore =
                    com.ylight.app.cache.CacheProvider.get();
            com.ylight.app.cache.CacheEntry entry = cacheStore != null
                    ? cacheStore.findEntry(track.videoId) : null;
            if (entry != null && entry.filePath != null
                    && sameFilePath(entry.filePath, path)) {
                evictedDownloads.add(track.videoId);
                Log.w(TAG, "evicting broken cache file, re-resolving: " + track.videoId);
                cacheStore.removeEntry(track.videoId);
                com.ylight.app.cache.CacheManager.notifyChanged();
                deleteLocalFile(path);
                return true;
            }
        } catch (Exception e) {
            Log.w(TAG, "download eviction failed: " + e);
        }
        return false;
    }

    private static boolean sameFilePath(String a, String b) {
        if (a == null || b == null) {
            return false;
        }
        if (a.equals(b)) {
            return true;
        }
        try {
            return new java.io.File(a).getAbsoluteFile()
                    .equals(new java.io.File(b).getAbsoluteFile());
        } catch (RuntimeException e) {
            return false;
        }
    }

    private void deleteLocalFile(String path) {
        try {
            android.net.Uri content = PublicDownloads.uriForPath(this, path);
            if (content != null) {
                getContentResolver().delete(content, null, null);
            }
        } catch (Exception ignored) {
        }
        try {
            new java.io.File(path).delete();
        } catch (Exception ignored) {
        }
    }

    private void onEngineEnded() {
        if (!playWhenReady && engine != null && !engine.isEnded()) {
            return;
        }
        if (engine != null && engine.activeTrack() != null) {
            flushTracking(engine.positionMs());
        }
        if (userRepeatMode == Player.REPEAT_MODE_ONE) {
            Track current = currentTrack();
            if (current != null) {
                startTrackInternal(current, 0L, playWhenReady);
            }
            return;
        }
        if (UserSettingsStore.get().radioSeedEnabled() && !radioContinuing) {
            final Track last = currentTrack();
            if (last != null && last.videoId != null) {
                radioContinuing = true;
                final int generation = queueGeneration.get();
                executor.execute(new Runnable() {
                    @Override
                    public void run() {
                        final List<Track> radio;
                        try {
                            radio = com.ylight.app.innertube.YtMusic.radio(last.videoId);
                        } catch (Exception e) {
                            Log.w(TAG, "radio continuation failed: " + e);
                            main.post(new Runnable() {
                                @Override
                                public void run() {
                                    radioContinuing = false;
                                    finishPlaybackEnded();
                                }
                            });
                            return;
                        }
                        main.post(new Runnable() {
                            @Override
                            public void run() {
                                radioContinuing = false;
                                if (generation != queueGeneration.get()) {
                                    return;
                                }
                                int firstNew = -1;
                                synchronized (queue) {
                                    for (Track t : radio) {
                                        if (!containsVideoLocked(t.videoId)) {
                                            if (firstNew < 0) {
                                                firstNew = queue.size();
                                            }
                                            queue.add(t);
                                        }
                                    }
                                    if (firstNew >= 0) {
                                        shuffleOrder = null;
                                        queueVersion++;
                                    }
                                }
                                if (firstNew >= 0) {
                                    notifyChanged();
                                    savePlaybackState(true);
                                    playQueueFrom(firstNew, false);
                                } else {
                                    finishPlaybackEnded();
                                }
                            }
                        });
                    }
                });
                return;
            }
        }
        finishPlaybackEnded();
    }

    private void finishPlaybackEnded() {
        playWhenReady = false;
        output.pause();
        releaseWakeLock();
        abandonAudioFocus();
        syncSession();
        notifyChanged();
        savePlaybackState(true);
    }

    // --------------------------------------------------------------- focus

    private void postFocusChange(final int change) {
        main.post(new Runnable() {
            @Override
            public void run() {
                handleFocusChange(change);
            }
        });
    }

    private void handleFocusChange(int change) {
        if (engine == null) {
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
                    applyOutputVolume();
                } else if (playWhenReady || output.isPaused() == false) {
                    focusPaused = true;
                    pauseInternal(false);
                }
                break;
            case AudioManager.AUDIOFOCUS_LOSS:
                restoreVolume();
                focusPaused = false;
                pauseInternal(true);
                break;
            case AudioManager.AUDIOFOCUS_GAIN:
                restoreVolume();
                if (focusPaused) {
                    focusPaused = false;
                    playInternalNoFocus();
                }
                break;
            default:
                break;
        }
    }

    private void applyOutputVolume() {
        if (output != null) {
            output.setVolume(ducked ? outputVolume * 0.2f : outputVolume);
        }
    }

    private void restoreVolume() {
        if (ducked) {
            ducked = false;
            applyOutputVolume();
        }
    }

    private void playInternal() {
        if (!ensureAudioFocusForPlay()) {
            return;
        }
        playWhenReady = true;
        if (engine.activeTrack() == null && queueIndex >= 0) {
            Track track;
            synchronized (queue) {
                track = queueIndex < queue.size() ? queue.get(queueIndex) : null;
            }
            if (track != null) {
                startTrackInternal(track, loadingStartPositionMs, true);
                notifyChanged();
                return;
            }
        }
        output.play();
        acquireWakeLock();
        syncSession();
        notifyChanged();
        savePlaybackState(true);
    }

    private void playInternalNoFocus() {
        playWhenReady = true;
        if (engine.activeTrack() == null && queueIndex >= 0) {
            Track track;
            synchronized (queue) {
                track = queueIndex < queue.size() ? queue.get(queueIndex) : null;
            }
            if (track != null) {
                startTrackInternal(track, loadingStartPositionMs, true);
                return;
            }
        }
        output.play();
        acquireWakeLock();
        com.ylight.app.scrobble.Scrobbler.get().onPlayingChanged(true);
        syncSession();
        notifyChanged();
        savePlaybackState(true);
    }

    private void pauseInternal(boolean abandonFocus) {
        if (engine != null && engine.activeTrack() != null) {
            flushTracking(engine.positionMs());
        }
        playWhenReady = false;
        com.ylight.app.scrobble.Scrobbler.get().onPlayingChanged(false);
        output.pause();
        releaseWakeLock();
        if (abandonFocus) {
            abandonAudioFocus();
        }
        syncSession();
        notifyChanged();
        savePlaybackState(true);
    }

    private void stopPlayback(boolean abandonFocus) {
        if (engine != null && engine.activeTrack() != null) {
            flushTracking(engine.positionMs());
        }
        com.ylight.app.scrobble.Scrobbler.get().onTrackEnded();
        playWhenReady = false;
        loadingItem = false;
        output.pause();
        engine.stop();
        engine.setNext(null);
        releaseWakeLock();
        if (abandonFocus) {
            abandonAudioFocus();
        }
        syncSession();
        notifyChanged();
        savePlaybackState(true);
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
            android.media.AudioAttributes attrs =
                    new android.media.AudioAttributes.Builder()
                            .setUsage(android.media.AudioAttributes.USAGE_MEDIA)
                            .setContentType(android.media.AudioAttributes.CONTENT_TYPE_MUSIC)
                            .build();
            AudioManager.OnAudioFocusChangeListener listener =
                    new AudioManager.OnAudioFocusChangeListener() {
                        @Override
                        public void onAudioFocusChange(int change) {
                            postFocusChange(change);
                        }
                    };
            audioFocusRequest = new AudioFocusRequest.Builder(gainType)
                    .setAudioAttributes(attrs)
                    .setOnAudioFocusChangeListener(listener)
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
                if (svc.playWhenReady && !svc.ensureAudioFocusForPlay()) {
                    svc.pauseInternal(false);
                }
            }
        });
    }

    private void acquireWakeLock() {
        try {
            if (wakeLock == null) {
                PowerManager pm = (PowerManager) getSystemService(Context.POWER_SERVICE);
                if (pm != null) {
                    wakeLock = pm.newWakeLock(PowerManager.PARTIAL_WAKE_LOCK,
                            "ylight:playback");
                    wakeLock.setReferenceCounted(false);
                }
            }
            if (wakeLock != null && !wakeLock.isHeld()) {
                wakeLock.acquire();
            }
        } catch (RuntimeException ignored) {
        }
        try {
            if (wifiLock == null) {
                WifiManager wm = (WifiManager) getApplicationContext()
                        .getSystemService(Context.WIFI_SERVICE);
                if (wm != null) {
                    wifiLock = wm.createWifiLock(WifiManager.WIFI_MODE_FULL_HIGH_PERF,
                            "ylight:playback");
                    wifiLock.setReferenceCounted(false);
                }
            }
            if (wifiLock != null && !wifiLock.isHeld()) {
                wifiLock.acquire();
            }
        } catch (RuntimeException ignored) {
        }
    }

    private void releaseWakeLock() {
        try {
            if (wakeLock != null && wakeLock.isHeld()) {
                wakeLock.release();
            }
        } catch (RuntimeException ignored) {
        }
        try {
            if (wifiLock != null && wifiLock.isHeld()) {
                wifiLock.release();
            }
        } catch (RuntimeException ignored) {
        }
    }

    // ----------------------------------------------------------- public API

    public static boolean isPlaying() {
        PlaybackService svc = instance;
        return svc != null && svc.isPlayingActive();
    }

    private boolean isPlayingActive() {
        if (!playWhenReady || engine == null || engine.activeTrack() == null) {
            return false;
        }
        if (loadingItem || engine.isEnded() || engine.isBuffering()) {
            return false;
        }
        return output != null && !output.isPaused();
    }

    public static boolean isPlayingCached() {
        return instance != null && playingCache;
    }

    public static int audioSessionId() {
        PlaybackService svc = instance;
        return svc != null && svc.output != null ? svc.output.audioSessionId() : 0;
    }

    public static boolean copySpectrumLevels(float[] out) {
        PlaybackService svc = instance;
        return svc != null && svc.engine != null
                && svc.engine.spectrum().copyLevels(out);
    }

    public static long spectrumUpdatedMs() {
        PlaybackService svc = instance;
        return svc != null && svc.engine != null
                ? svc.engine.spectrum().updatedMs() : 0;
    }

    public static boolean copyWaveform(float[] out) {
        PlaybackService svc = instance;
        return svc != null && svc.engine != null
                && svc.engine.spectrum().copyWaveform(out);
    }

    public static boolean copyStereoWaveform(float[] out) {
        PlaybackService svc = instance;
        return svc != null && svc.engine != null
                && svc.engine.spectrum().copyStereoWaveform(out);
    }

    public static long vuUpdatedMs() {
        PlaybackService svc = instance;
        return svc != null && svc.engine != null
                ? svc.engine.spectrum().vuUpdatedMs() : 0;
    }

    public static boolean copyVuDb(float[] out) {
        PlaybackService svc = instance;
        return svc != null && svc.engine != null
                && svc.engine.spectrum().copyVuDb(out);
    }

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
        if (svc.currentMediaItem != null && svc.currentMediaItem.mediaMetadata != null
                && svc.currentMediaItem.mediaMetadata.title != null) {
            return String.valueOf(svc.currentMediaItem.mediaMetadata.title);
        }
        Track current = currentTrack();
        if (current == null) {
            return null;
        }
        return current.title != null ? current.title : current.videoId;
    }

    public static boolean isBuffering() {
        PlaybackService svc = instance;
        return svc != null && svc.playWhenReady && svc.engine != null
                && svc.engine.isBuffering();
    }

    public static boolean isLoadingItem() {
        PlaybackService svc = instance;
        // A restored track is prepared while paused: the UI shows Play, not
        // Pause, until playback is actually requested.
        return svc != null && svc.loadingItem && svc.playWhenReady;
    }

    public static void togglePlayPause() {
        final PlaybackService svc = instance;
        if (svc == null) {
            return;
        }
        svc.main.post(new Runnable() {
            @Override
            public void run() {
                svc.togglePlayPauseOnMain();
            }
        });
    }

    private void togglePlayPauseOnMain() {
        if (loadingItem && engine.activeTrack() == null) {
            queueGeneration.incrementAndGet();
            loadingItem = false;
            playWhenReady = false;
            output.pause();
            notifyChanged();
            syncSession();
            return;
        }
        if (engine.activeTrack() == null) {
            Track track = currentTrack();
            if (track != null) {
                startTrackInternal(track, loadingStartPositionMs, true);
                notifyChanged();
            }
            return;
        }
        if (engine.isEnded()) {
            Track track = currentTrack();
            if (track != null) {
                startTrackInternal(track, 0L, true);
                notifyChanged();
            }
            return;
        }
        if (playWhenReady) {
            pauseInternal(true);
        } else {
            playInternal();
        }
    }

    public static void skipNext() {
        final PlaybackService svc = instance;
        if (svc == null) {
            return;
        }
        svc.main.post(new Runnable() {
            @Override
            public void run() {
                svc.skipNextOnMain();
            }
        });
    }

    private void skipNextOnMain() {
        Track next = engine.nextTrack();
        int nextIndex = computeNextIndex(queueIndex);
        if (next != null && nextIndex >= 0) {
            synchronized (queue) {
                if (nextIndex < queue.size()
                        && queue.get(nextIndex).videoId.equals(next.videoId)) {
                    output.flushAndRun(new Runnable() {
                        @Override
                        public void run() {
                            engine.skipToNext();
                        }
                    }, playWhenReady);
                    return;
                }
            }
        }
        if (nextIndex >= 0) {
            playQueueFrom(nextIndex, false);
        }
    }

    public static void skipPrevious() {
        final PlaybackService svc = instance;
        if (svc == null) {
            return;
        }
        svc.main.post(new Runnable() {
            @Override
            public void run() {
                svc.skipPreviousOnMain();
            }
        });
    }

    private void skipPreviousOnMain() {
        if (engine.positionMs() > 3_000) {
            seekToMs(0L);
            return;
        }
        int prev = -1;
        synchronized (queue) {
            if (!queue.isEmpty()) {
                if (shuffleEnabled && queue.size() > 1) {
                    ensureShuffleOrderLocked(queueIndex);
                    int pos = shufflePositionLocked(queueIndex);
                    if (pos > 0) {
                        prev = shuffleOrder[pos - 1];
                    } else if (userRepeatMode == Player.REPEAT_MODE_ALL) {
                        prev = shuffleOrder[shuffleOrder.length - 1];
                    }
                } else if (queueIndex > 0) {
                    prev = queueIndex - 1;
                } else if (userRepeatMode == Player.REPEAT_MODE_ALL) {
                    prev = queue.size() - 1;
                }
            }
        }
        if (prev >= 0) {
            playQueueFrom(prev, false);
        } else {
            seekToMs(0L);
        }
    }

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

    public static android.os.Bundle currentSourceExtras() {
        PlaybackService svc = instance;
        if (svc == null || svc.sourceFactory == null) {
            return null;
        }
        Track track = currentTrack();
        if (track == null || track.videoId == null) {
            return null;
        }
        StreamInfo info = svc.sourceFactory.resolvedInfo(track.videoId);
        if (info == null) {
            return null;
        }
        android.os.Bundle extras = new android.os.Bundle();
        extras.putInt("ylight_itag", info.itag);
        extras.putLong("ylight_bitrate", info.bitrate);
        if (info.mimeType != null) {
            extras.putString("ylight_mime", baseMime(info.mimeType));
            String codec = codecFromMime(info.mimeType);
            if (codec != null) {
                extras.putString("ylight_codec", codec);
            }
        }
        if (info.viaClient != null) {
            extras.putString("ylight_via", info.viaClient);
        }
        extras.putString("ylight_source", sourceKind(info));
        if (info.localPath != null) {
            extras.putString("ylight_path", info.localPath);
        }
        // Same overlay fill as main's former fillFromCurrentFormat: the
        // playing format knows bitrate/codec when a local resolve does not.
        AndroidPcmSourceFactory.SourceFormat format =
                svc.sourceFactory.formatInfo(track.videoId);
        if (format != null) {
            if (extras.getLong("ylight_bitrate", 0) == 0 && format.bitrate > 0) {
                extras.putLong("ylight_bitrate", format.bitrate);
            }
            if (format.codecs != null && !format.codecs.isEmpty()) {
                extras.putString("ylight_codec", format.codecs);
            }
            if (format.sampleRate > 0) {
                extras.putInt("ylight_sample_rate", format.sampleRate);
            }
            String mime = extras.getString("ylight_mime", "");
            if (format.sampleMimeType != null && !format.sampleMimeType.isEmpty()
                    && (mime.isEmpty() || isContainerMime(mime))) {
                extras.putString("ylight_mime", format.sampleMimeType);
            }
        }
        if (extras.getLong("ylight_bitrate", 0) == 0) {
            String path = extras.getString("ylight_path", null);
            long durationMs = svc.engine != null ? svc.engine.durationMs() : -1;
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
                } else if (lower.endsWith(".mka") || lower.endsWith(".webm")
                        || lower.endsWith(".opus")) {
                    extras.putString("ylight_mime", "audio/webm");
                }
            }
        }
        return extras;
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

    private static String baseMime(String mime) {
        if (mime == null) {
            return "";
        }
        int semi = mime.indexOf(';');
        return semi > 0 ? mime.substring(0, semi).trim() : mime.trim();
    }

    private static String codecFromMime(String mime) {
        if (mime == null) {
            return null;
        }
        int idx = mime.indexOf("codecs=");
        if (idx < 0) {
            return null;
        }
        String c = mime.substring(idx + 7).trim();
        if (c.startsWith("\"")) {
            c = c.substring(1);
        }
        if (c.endsWith("\"")) {
            c = c.substring(0, c.length() - 1);
        }
        return c;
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

    public static int indexOfVideoId(String videoId) {
        PlaybackService svc = instance;
        if (svc == null || videoId == null) {
            return -1;
        }
        synchronized (svc.queue) {
            return svc.indexOfVideoIdLocked(videoId);
        }
    }

    public static long currentPositionMs() {
        PlaybackService svc = instance;
        return svc != null && svc.engine != null ? svc.engine.positionMs() : 0;
    }

    public static long durationMs() {
        PlaybackService svc = instance;
        if (svc == null || svc.engine == null) {
            return 0;
        }
        long d = svc.engine.durationMs();
        return d > 0 ? d : 0;
    }

    public static long bufferedPositionMs() {
        PlaybackService svc = instance;
        return svc != null && svc.engine != null ? svc.engine.bufferedPositionMs() : 0;
    }

    public static void seekToMs(final long positionMs) {
        final PlaybackService svc = instance;
        if (svc == null) {
            return;
        }
        svc.main.post(new Runnable() {
            @Override
            public void run() {
                svc.seekToMsOnMain(positionMs);
            }
        });
    }

    private void seekToMsOnMain(long positionMs) {
        if (engine.activeTrack() == null) {
            loadingStartPositionMs = Math.max(0L, positionMs);
            return;
        }
        final long target = Math.max(0L, positionMs);
        output.flushAndRun(new Runnable() {
            @Override
            public void run() {
                engine.seek(target);
            }
        }, playWhenReady);
        loadingStartPositionMs = target;
        syncSession();
        notifyChanged();
        savePlaybackState(true);
    }

    public static void playAtQueueIndex(final int index) {
        final PlaybackService svc = instance;
        if (svc == null) {
            return;
        }
        svc.main.post(new Runnable() {
            @Override
            public void run() {
                synchronized (svc.queue) {
                    svc.shuffleOrder = null;
                }
                svc.playQueueFrom(index, true);
            }
        });
    }

    private void playQueueFrom(int index, boolean seedRadio) {
        synchronized (queue) {
            if (index < 0 || index >= queue.size()) {
                return;
            }
            queueIndex = index;
        }
        final int generation = queueGeneration.incrementAndGet();
        radioContinuing = false;
        Track first;
        synchronized (queue) {
            first = queue.get(queueIndex);
        }
        startFreshTrack(first, true);
        if (seedRadio) {
            startRadioSeedAsync(first.videoId, generation);
        }
        notifyChanged();
        savePlaybackState(true);
    }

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

    private void removeOnMain(int index) {
        boolean wasCurrent;
        boolean empty;
        synchronized (queue) {
            if (index < 0 || index >= queue.size()) {
                return;
            }
            wasCurrent = index == queueIndex;
            queue.remove(index);
            if (queue.isEmpty()) {
                queueIndex = -1;
                empty = true;
            } else if (wasCurrent) {
                queueIndex = Math.min(index, queue.size() - 1);
                empty = false;
            } else {
                if (index < queueIndex) {
                    queueIndex--;
                }
                empty = false;
            }
            shuffleOrder = null;
            queueVersion++;
        }
        if (wasCurrent) {
            if (empty) {
                stopPlayback(true);
            } else {
                Track track;
                synchronized (queue) {
                    track = queue.get(queueIndex);
                }
                startFreshTrack(track, playWhenReady);
            }
        } else {
            refreshNext();
        }
        notifyChanged();
        syncSession();
        savePlaybackState(true);
    }

    public static void playNext(final int index) {
        final PlaybackService svc = instance;
        if (svc == null) {
            return;
        }
        svc.main.post(new Runnable() {
            @Override
            public void run() {
                svc.moveAfterCurrent(index);
            }
        });
    }

    private void moveAfterCurrent(int index) {
        boolean changed = false;
        synchronized (queue) {
            if (index < 0 || index >= queue.size() || queueIndex < 0
                    || index == queueIndex) {
                return;
            }
            int current = queueIndex;
            Track track = queue.remove(index);
            if (index < current) {
                current--;
            }
            int target = Math.min(queue.size(), current + 1);
            queue.add(target, track);
            queueIndex = current;
            shuffleOrder = null;
            queueVersion++;
            changed = true;
        }
        if (changed) {
            refreshNext();
            notifyChanged();
            syncSession();
            savePlaybackState(true);
        }
    }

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
                    index = svc.indexOfVideoIdLocked(track.videoId);
                }
                if (index >= 0) {
                    svc.moveAfterCurrent(index);
                } else {
                    boolean empty;
                    synchronized (svc.queue) {
                        empty = svc.queue.isEmpty();
                        if (empty) {
                            svc.queue.add(track);
                            svc.queueIndex = 0;
                        } else {
                            int target = Math.min(svc.queue.size(), svc.queueIndex + 1);
                            svc.queue.add(target, track);
                        }
                        svc.shuffleOrder = null;
                        svc.queueVersion++;
                    }
                    if (empty) {
                        svc.playQueueFrom(0, false);
                    } else {
                        svc.refreshNext();
                        notifyChanged();
                        svc.syncSession();
                        svc.savePlaybackState(true);
                    }
                }
            }
        });
    }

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

    private void moveOnMain(int from, int to) {
        synchronized (queue) {
            if (from < 0 || to < 0 || from >= queue.size() || to >= queue.size()
                    || from == to) {
                return;
            }
            int current = queueIndex;
            Track moved = queue.remove(from);
            queue.add(to, moved);
            if (current == from) {
                queueIndex = to;
            } else if (from < current && to >= current) {
                queueIndex = current - 1;
            } else if (from > current && to <= current) {
                queueIndex = current + 1;
            }
            shuffleOrder = null;
            queueVersion++;
        }
        refreshNext();
        notifyChanged();
        syncSession();
        savePlaybackState(true);
    }

    public static void enqueue(final Track track) {
        final PlaybackService svc = instance;
        if (svc == null || !TrackQueue.isPlayable(track)) {
            return;
        }
        svc.main.post(new Runnable() {
            @Override
            public void run() {
                svc.enqueueOnMain(Collections.singletonList(track));
            }
        });
    }

    private void enqueueOnMain(List<Track> tracks) {
        boolean changed = false;
        synchronized (queue) {
            for (Track track : tracks) {
                if (!TrackQueue.isPlayable(track)
                        || containsVideoLocked(track.videoId)) {
                    continue;
                }
                queue.add(track);
                changed = true;
            }
            if (changed) {
                shuffleOrder = null;
                queueVersion++;
            }
        }
        if (changed) {
            refreshNext();
            notifyChanged();
            syncSession();
            savePlaybackState(true);
        }
    }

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
                    svc.startQueueOnMain(new ArrayList<Track>(tracks), 0,
                            UserSettingsStore.get().radioSeedEnabled(), -1);
                } else {
                    svc.insertTracksAfterCurrent(tracks);
                }
            }
        });
    }

    private void insertTracksAfterCurrent(List<Track> tracks) {
        boolean changed = false;
        synchronized (queue) {
            if (queue.isEmpty() || queueIndex < 0) {
                return;
            }
            List<Track> toInsert = new ArrayList<Track>();
            for (Track track : tracks) {
                if (!TrackQueue.isPlayable(track)
                        || containsVideoLocked(track.videoId)) {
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
            int target = Math.min(queue.size(), queueIndex + 1);
            queue.addAll(target, toInsert);
            shuffleOrder = null;
            queueVersion++;
            changed = true;
        }
        if (changed) {
            refreshNext();
            notifyChanged();
            syncSession();
            savePlaybackState(true);
        }
    }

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
                    svc.startQueueOnMain(new ArrayList<Track>(tracks), 0,
                            UserSettingsStore.get().radioSeedEnabled(), -1);
                } else {
                    svc.enqueueOnMain(tracks);
                }
            }
        });
    }

    public static int repeatMode() {
        PlaybackService svc = instance;
        return svc != null ? svc.userRepeatMode : Player.REPEAT_MODE_OFF;
    }

    public static void setRepeatMode(final int mode) {
        final PlaybackService svc = instance;
        if (svc == null) {
            return;
        }
        svc.main.post(new Runnable() {
            @Override
            public void run() {
                svc.userRepeatMode = mode;
                svc.refreshNext();
                svc.syncSession();
                notifyChanged();
                svc.savePlaybackState(true);
            }
        });
    }

    public static boolean isShuffleEnabled() {
        PlaybackService svc = instance;
        return svc != null && svc.shuffleEnabled;
    }

    public static void setShuffleEnabled(final boolean enabled) {
        final PlaybackService svc = instance;
        if (svc == null) {
            return;
        }
        svc.main.post(new Runnable() {
            @Override
            public void run() {
                svc.shuffleEnabled = enabled;
                synchronized (svc.queue) {
                    svc.shuffleOrder = null;
                }
                svc.refreshNext();
                svc.syncSession();
                notifyChanged();
                svc.savePlaybackState(true);
            }
        });
    }

    /** The A-B loop of the playing track, or null when there is none. */
    public static com.ylight.app.player.AbLoop abLoop() {
        PlaybackService svc = instance;
        return svc != null ? svc.abLoop : null;
    }

    /** Sets the A point of the playing track's loop at the current position. */
    public static void setAbLoopStart() {
        setAbLoopPoint(true);
    }

    /** Sets the B point of the playing track's loop at the current position. */
    public static void setAbLoopEnd() {
        setAbLoopPoint(false);
    }

    /** Clears the A-B loop of the playing track. */
    public static void clearAbLoop() {
        final PlaybackService svc = instance;
        if (svc == null) {
            return;
        }
        svc.main.post(new Runnable() {
            @Override
            public void run() {
                svc.abLoop = null;
                svc.notifyChanged();
            }
        });
    }

    private static void setAbLoopPoint(final boolean start) {
        final PlaybackService svc = instance;
        if (svc == null || svc.engine == null) {
            return;
        }
        svc.main.post(new Runnable() {
            @Override
            public void run() {
                Track track = currentTrack();
                if (track == null || track.videoId == null) {
                    return;
                }
                if (svc.abLoop == null || !track.videoId.equals(svc.abLoop.videoId())) {
                    svc.abLoop = new com.ylight.app.player.AbLoop(track.videoId);
                }
                long position = svc.engine.positionMs();
                if (start) {
                    svc.abLoop.setStart(position);
                } else {
                    svc.abLoop.setEnd(position);
                }
                svc.notifyChanged();
            }
        });
    }

    /**
     * Re-applies stream loudness normalization to the playing track right
     * away (called when the user changes the normalization level mid-track).
     */
    public static void reapplyLoudnessNormalization() {
        final PlaybackService svc = instance;
        if (svc == null) {
            return;
        }
        svc.main.post(new Runnable() {
            @Override
            public void run() {
                if (svc.dspController == null || svc.sourceFactory == null) {
                    return;
                }
                Track track = currentTrack();
                if (track == null || track.videoId == null) {
                    return;
                }
                StreamInfo info = svc.sourceFactory.resolvedInfo(track.videoId);
                float gainDb = LoudnessNormalization.gainDb(
                        info != null ? info.loudnessDb : Float.NaN,
                        AppWiring.normalizationMode());
                svc.dspController.updateNormalizationGain(
                        Float.isNaN(gainDb) ? 0f : gainDb);
            }
        });
    }

    public static float playbackSpeed() {
        PlaybackService svc = instance;
        return svc != null ? svc.playbackSpeed : 1f;
    }

    public static void setPlaybackSpeed(final float speed) {
        final PlaybackService svc = instance;
        if (svc == null) {
            return;
        }
        svc.main.post(new Runnable() {
            @Override
            public void run() {
                svc.setPlaybackParametersInternal(new PlaybackParameters(speed));
            }
        });
    }

    private void setPlaybackParametersInternal(PlaybackParameters parameters) {
        if (parameters == null) {
            return;
        }
        playbackParameters = parameters;
        playbackSpeed = parameters.speed;
        if (output != null) {
            output.setSpeed(parameters.speed, parameters.pitch);
        }
        syncSession();
        notifyChanged();
        savePlaybackState(false);
    }

    private static final Handler sleepHandler = new Handler(Looper.getMainLooper());
    private static Runnable sleepRunnable;

    public static void setSleepTimerMinutes(int minutes) {
        cancelSleepTimer();
        if (minutes <= 0) {
            return;
        }
        sleepRunnable = new Runnable() {
            @Override
            public void run() {
                PlaybackService svc = instance;
                if (svc != null) {
                    svc.pauseInternal(true);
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

    // ----------------------------------------------------------- metadata

    private MediaItem buildMediaItem(Track track) {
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
            android.graphics.Bitmap artwork =
                    com.ylight.app.ImageLoader.loadBitmapSync(this, artUrl);
            if (artwork != null) {
                java.io.ByteArrayOutputStream out = new java.io.ByteArrayOutputStream();
                artwork.compress(android.graphics.Bitmap.CompressFormat.JPEG, 80, out);
                meta.setArtworkData(out.toByteArray());
            }
        }
        return new MediaItem.Builder()
                .setUri("ylight://track/" + (track.videoId != null ? track.videoId : ""))
                .setMediaId(track.videoId != null ? track.videoId : "")
                .setMediaMetadata(meta.build())
                .build();
    }

    private void applyReplayGain(StreamInfo info) {
        engine.resetLoudnessMeter();
        if (dspController != null) {
            dspController.resetLoudnessMeter();
            // Stream loudness normalization (KB-04): from the measured
            // loudness YouTube put in the /player response; 0 when off,
            // unknown (local files) or not applicable.
            float gainDb = LoudnessNormalization.gainDb(
                    info != null ? info.loudnessDb : Float.NaN,
                    AppWiring.normalizationMode());
            dspController.updateNormalizationGain(
                    Float.isNaN(gainDb) ? 0f : gainDb);
            if (info != null && !Float.isNaN(info.loudnessDb)) {
                Log.i(TAG, "normalization: loudness " + info.loudnessDb
                        + " dB -> gain " + (Float.isNaN(gainDb) ? 0f : gainDb)
                        + " dB (mode " + AppWiring.normalizationMode() + ")");
            }
        }
        String path = info != null ? info.localPath : null;
        if (path == null) {
            if (dspController != null) {
                dspController.updateReplayGain(0f, 1f);
            }
            return;
        }
        final String file = path;
        final String videoId = info.videoId;
        executor.execute(new Runnable() {
            @Override
            public void run() {
                final com.ylight.app.dsp.ReplayGainTags.Tags tags =
                        com.ylight.app.dsp.ReplayGainTags.read(new java.io.File(file));
                main.post(new Runnable() {
                    @Override
                    public void run() {
                        Track current = currentTrack();
                        if (current == null || current.videoId == null
                                || !current.videoId.equals(videoId)) {
                            return;
                        }
                        if (dspController != null) {
                            dspController.updateReplayGain(
                                    tags.hasGain ? tags.gainDb : 0f,
                                    tags.hasGain ? tags.peak : 1f);
                        }
                    }
                });
            }
        });
    }

    private void recordHistory(Track track) {
        if (track == null || track.videoId == null || track.videoId.isEmpty()) {
            return;
        }
        com.ylight.app.library.LibraryRepository repository =
                com.ylight.app.library.LibraryProvider.get();
        if (repository == null) {
            return;
        }
        String durationText = track.durationText;
        if (durationText == null && engine != null && engine.durationMs() > 0) {
            durationText = formatDuration(engine.durationMs());
        }
        repository.addHistory(new com.ylight.app.library.LibraryRepository.Item(
                track.videoId, track.title, track.author, durationText,
                track.thumbnailUrl, System.currentTimeMillis()));
    }

    private static String formatDuration(long durationMs) {
        long totalSeconds = durationMs / 1000;
        long hours = totalSeconds / 3600;
        long minutes = (totalSeconds % 3600) / 60;
        long seconds = totalSeconds % 60;
        return hours > 0
                ? String.format(java.util.Locale.US, "%d:%02d:%02d",
                hours, minutes, seconds)
                : String.format(java.util.Locale.US, "%d:%02d", minutes, seconds);
    }

    private void toastError(Throwable e) {
        Log.e(TAG, "start failed", e);
        Toast.makeText(this, com.ylight.app.R.string.stream_failed,
                Toast.LENGTH_SHORT).show();
        notifyChanged();
        syncSession();
    }

    // ------------------------------------------------------ queue persistence

    private void savePlaybackState(boolean force) {
        if (engine == null) {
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
            lastQueueSaveMs = now;
            executor.execute(new Runnable() {
                @Override
                public void run() {
                    repository.clearQueue();
                }
            });
            return;
        }
        final int current = Math.max(0, Math.min(index, items.size() - 1));
        final long positionMs = Math.max(0L, engine.positionMs());
        final boolean playing = playWhenReady;
        lastQueueSaveMs = now;
        executor.execute(new Runnable() {
            @Override
            public void run() {
                repository.saveQueue(items, current, positionMs, playing);
            }
        });
    }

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
                        if (engine == null || generation != queueGeneration.get()
                                || engine.activeTrack() != null || !queue.isEmpty()) {
                            return;
                        }
                        List<Track> tracks = new ArrayList<Track>();
                        for (com.ylight.app.library.LibraryRepository.Item item
                                : snapshot.items) {
                            tracks.add(new Track(item.videoId, item.title, item.author,
                                    item.durationText, item.thumbnailUrl));
                        }
                        List<Track> clean = TrackQueue.sanitize(tracks);
                        if (clean.isEmpty()) {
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
                            shuffleOrder = null;
                            queueVersion++;
                        }
                        Track track;
                        synchronized (queue) {
                            track = queue.get(current);
                        }
                        notifyChanged();
                        startTrackInternal(track, Math.max(0L, snapshot.positionMs), false);
                        notifyChanged();
                        syncSession();
                        savePlaybackState(true);
                    }
                });
            }
        });
    }
}
