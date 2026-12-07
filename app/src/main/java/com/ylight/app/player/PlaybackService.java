package com.ylight.app.player;

import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;

import androidx.annotation.Nullable;
import androidx.media3.common.AudioAttributes;
import androidx.media3.common.C;
import androidx.media3.common.MediaItem;
import androidx.media3.common.MediaMetadata;
import androidx.media3.common.Player;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.source.DefaultMediaSourceFactory;
import androidx.media3.session.MediaSession;
import androidx.media3.session.MediaSessionService;

import com.ylight.app.StreamResolver;
import com.ylight.app.innertube.StreamInfo;
import com.ylight.app.innertube.Track;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * Foreground playback service. Owns the ExoPlayer instance and the track
 * queue; resolves googlevideo URLs lazily (one item ahead) on a worker
 * thread. Media streams go through the local KVN CONNECT proxy, so TLS to
 * googlevideo is fragmented the same way as API traffic.
 */
public final class PlaybackService extends MediaSessionService {

    public static final String TAG = "PlaybackService";

    private static volatile PlaybackService instance;

    private MediaSession session;
    private ExoPlayer player;
    private final List<Track> queue = new ArrayList<Track>();
    private int queueIndex = -1;
    private boolean resolving;
    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    private final Handler main = new Handler(Looper.getMainLooper());
    /** Playback position cached on the main thread for the SABR loader thread. */
    private volatile long playbackClockMs;

    private final Runnable clockTicker = new Runnable() {
        @Override
        public void run() {
            if (player != null) {
                playbackClockMs = player.getCurrentPosition();
            }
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
        instance = this;
        com.ylight.app.AppWiring.init(this);

        // sabr:// uris stream through live UMP sessions; http(s) through the
        // same KVN-fitted OkHttp client as the API.
        androidx.media3.datasource.DataSource.Factory dataSourceFactory =
                new androidx.media3.datasource.DataSource.Factory() {
                    @Override
                    public androidx.media3.datasource.DataSource createDataSource() {
                        return new RoutingDataSource();
                    }
                };

        player = new ExoPlayer.Builder(this)
                .setMediaSourceFactory(new DefaultMediaSourceFactory(dataSourceFactory))
                .setAudioAttributes(
                        new AudioAttributes.Builder()
                                .setUsage(C.USAGE_MEDIA)
                                .setContentType(C.AUDIO_CONTENT_TYPE_MUSIC)
                                .build(),
                        true /* handleAudioFocus */)
                .setHandleAudioBecomingNoisy(true)
                .setWakeMode(C.WAKE_MODE_NETWORK)
                .build();
        player.addListener(playerListener);
        main.post(clockTicker);

        session = new MediaSession.Builder(this, player).build();

        player.addListener(new Player.Listener() {
            @Override
            public void onIsPlayingChanged(boolean isPlaying) {
                notifyChanged();
            }

            @Override
            public void onMediaItemTransition(@Nullable MediaItem mediaItem, int reason) {
                queueIndex = player.getCurrentMediaItemIndex();
                appendNextIfNeeded();
                notifyChanged();
            }
        });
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
        instance = null;
        main.removeCallbacks(clockTicker);
        if (session != null) {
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
        svc.executor.execute(new Runnable() {
            @Override
            public void run() {
                svc.startQueue(tracks, startIndex);
            }
        });
    }

    public static boolean isPlaying() {
        PlaybackService svc = instance;
        return svc != null && svc.player != null && svc.player.isPlaying();
    }

    public static String currentTitle() {
        PlaybackService svc = instance;
        if (svc == null || svc.player == null) {
            return null;
        }
        MediaItem item = svc.player.getCurrentMediaItem();
        return item == null || item.mediaMetadata == null
                ? null : String.valueOf(item.mediaMetadata.title);
    }

    public static void togglePlayPause() {
        PlaybackService svc = instance;
        if (svc == null || svc.player == null) {
            return;
        }
        if (svc.player.isPlaying()) {
            svc.player.pause();
        } else {
            svc.player.play();
        }
    }

    private final Player.Listener playerListener = new Player.Listener() {
        @Override
        public void onPlayerError(androidx.media3.common.PlaybackException error) {
            Log.w(TAG, "playback error: " + error);
            // Skip to the next resolvable item instead of dying silently.
            if (player.getNextMediaItemIndex() != C.INDEX_UNSET) {
                player.seekToNextMediaItem();
                player.prepare();
                player.play();
            }
        }
    };

    private void startQueue(List<Track> tracks, int startIndex) {
        queue.clear();
        queue.addAll(tracks);
        queueIndex = startIndex;
        Track first = tracks.get(startIndex);

        final StreamInfoHolder holder = new StreamInfoHolder();
        try {
            holder.info = StreamResolver.resolve(first.videoId);
        } catch (Exception e) {
            main.post(() -> toastError(e));
            return;
        }

        MediaItem item = toMediaItem(first, holder.info);
        main.post(() -> {
            player.setMediaItem(item);
            player.prepare();
            player.play();
        });

        // Seed the radio queue in the background.
        executor.execute(() -> {
            try {
                List<Track> radio = com.ylight.app.innertube.YtMusic.radio(first.videoId);
                synchronized (queue) {
                    for (Track t : radio) {
                        if (!containsVideo(t.videoId)) {
                            queue.add(t);
                        }
                    }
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
        if (resolving || player == null) {
            return;
        }
        int current = player.getCurrentMediaItemIndex();
        if (current < player.getMediaItemCount() - 1) {
            return; // next window already exists
        }
        int nextQueueIndex = current + 1;
        synchronized (queue) {
            if (nextQueueIndex >= queue.size()) {
                return;
            }
        }
        resolving = true;
        final Track next;
        synchronized (queue) {
            next = queue.get(nextQueueIndex);
        }
        executor.execute(() -> {
            try {
                StreamInfo info = StreamResolver.resolve(next.videoId);
                MediaItem item = toMediaItem(next, info);
                main.post(() -> {
                    if (player != null) {
                        player.addMediaItem(item);
                    }
                    resolving = false;
                });
            } catch (Exception e) {
                Log.w(TAG, "resolve failed for " + next.videoId + ": " + e);
                resolving = false;
            }
        });
    }

    private static MediaItem toMediaItem(Track track, StreamInfo info) {
        MediaMetadata.Builder meta = new MediaMetadata.Builder()
                .setTitle(track.title != null ? track.title : info.videoId);
        if (track.author != null) {
            meta.setArtist(track.author);
        }
        android.net.Uri uri;
        if (info.sabr != null) {
            com.ylight.app.sabr.SabrRegistry.put(track.videoId, info.sabr);
            uri = com.ylight.app.sabr.SabrStreamDataSource.uriFor(track.videoId);
        } else if (info.localPath != null) {
            uri = android.net.Uri.fromFile(new java.io.File(info.localPath));
        } else {
            uri = android.net.Uri.parse(info.url);
        }
        return new MediaItem.Builder()
                .setUri(uri)
                .setMediaId(track.videoId)
                .setMimeType(guessContainer(info.mimeType))
                .setMediaMetadata(meta.build())
                .build();
    }

    /** Routes sabr:// to the streaming session and everything else to OkHttp. */
    private static final class RoutingDataSource
            implements androidx.media3.datasource.DataSource {

        private androidx.media3.datasource.DataSource delegate;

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
            } else {
                delegate = new OkHttpDataSource.Factory().createDataSource();
            }
            return delegate.open(dataSpec);
        }

        @Override
        public int read(byte[] buffer, int offset, int length)
                throws java.io.IOException {
            return delegate != null
                    ? delegate.read(buffer, offset, length)
                    : androidx.media3.common.C.RESULT_END_OF_INPUT;
        }

        @Override
        public android.net.Uri getUri() {
            return delegate != null ? delegate.getUri() : null;
        }

        @Override
        public void close() throws java.io.IOException {
            if (delegate != null) {
                delegate.close();
                delegate = null;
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

    private void toastError(Exception e) {
        Log.e(TAG, "start failed", e);
        notifyChanged();
    }

    private static final class StreamInfoHolder {
        StreamInfo info;
    }
}
