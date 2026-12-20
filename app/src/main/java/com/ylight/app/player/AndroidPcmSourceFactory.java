package com.ylight.app.player;

import android.content.Context;
import android.net.Uri;

import androidx.media3.common.C;
import androidx.media3.datasource.ContentDataSource;
import androidx.media3.datasource.DataSource;
import androidx.media3.datasource.FileDataSource;

import com.ylight.app.StreamResolver;
import com.ylight.app.cache.CachePolicy;
import com.ylight.app.core.UserSettingsStore;
import com.ylight.app.innertube.StreamInfo;
import com.ylight.app.innertube.Track;
import com.ylight.app.net.YouTubeHttp;
import com.ylight.app.pcm.PcmSource;
import com.ylight.app.pcm.PcmSourceFactory;
import com.ylight.app.sabr.SabrRegistry;
import com.ylight.app.sabr.SabrSession;
import com.ylight.app.sabr.SabrStreamDataSource;

import java.io.File;
import java.io.IOException;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.BooleanSupplier;

/**
 * Android implementation of {@link PcmSourceFactory}: resolves a track
 * through {@link StreamResolver} and opens a Media3 Extractor + MediaCodec
 * PCM source over the shared routing stack (local file, auto cache, direct
 * HTTP, or live SABR). Also records network/SABR playback into the automatic
 * cache while reading.
 */
public final class AndroidPcmSourceFactory implements PcmSourceFactory {

    public interface PositionClock {
        /** Audible playback position of this track, ms (for SABR pacing). */
        long positionMs(Track track);
    }

    public interface ResolveListener {
        /** Called on a decode worker thread after StreamResolver finishes. */
        void onSourceResolved(Track track, StreamInfo info);
    }

    private final Context context;
    private PositionClock clock;
    private volatile ResolveListener resolveListener;
    private final Map<String, StreamInfo> resolved = new ConcurrentHashMap<String, StreamInfo>();
    private final Map<String, StreamInfo> pendingResolved = new ConcurrentHashMap<String, StreamInfo>();
    private final Map<String, SourceFormat> formats = new ConcurrentHashMap<String, SourceFormat>();

    /** Playing format metadata reported by the extractor/decoder. */
    static final class SourceFormat {
        final int bitrate;
        final String codecs;
        final String sampleMimeType;
        final int sampleRate;

        SourceFormat(int bitrate, String codecs, String sampleMimeType, int sampleRate) {
            this.bitrate = bitrate;
            this.codecs = codecs;
            this.sampleMimeType = sampleMimeType;
            this.sampleRate = sampleRate;
        }
    }

    public AndroidPcmSourceFactory(Context context) {
        this.context = context.getApplicationContext();
    }

    public void setPositionClock(PositionClock clock) {
        this.clock = clock;
    }

    public void setResolveListener(ResolveListener listener) {
        this.resolveListener = listener;
    }

    /** Last resolved StreamInfo for a track, or null if not resolved yet. */
    public StreamInfo resolvedInfo(String videoId) {
        return videoId == null ? null : resolved.get(videoId);
    }

    /** Format reported by the decoder for the last opened source, or null. */
    public SourceFormat formatInfo(String videoId) {
        return videoId == null ? null : formats.get(videoId);
    }

    /** Forces the next open of this track to use an already resolved stream. */
    public void useResolved(String videoId, StreamInfo info) {
        if (videoId != null && info != null) {
            pendingResolved.put(videoId, info);
        }
    }

    @Override
    public PcmSource open(Track track, long positionMs, BooleanSupplier cancelled)
            throws Exception {
        if (track == null || track.videoId == null) {
            throw new IOException("invalid track");
        }
        if (isCancelled(cancelled)) {
            return null;
        }
        StreamInfo info = pendingResolved.remove(track.videoId);
        if (info == null) {
            info = StreamResolver.resolve(track.videoId);
        }
        if (isCancelled(cancelled)) {
            android.util.Log.i("PcmSource", "open cancelled " + track.videoId
                    + " pos=" + positionMs);
            return null;
        }
        android.util.Log.i("PcmSource", "open " + track.videoId + " pos=" + positionMs
                + (info.localPath != null ? " local=" + info.localPath
                : info.sabr != null ? " sabr" : " http"));
        resolved.put(track.videoId, info);
        if (resolved.size() > 64) {
            resolved.clear();
            resolved.put(track.videoId, info);
        }
        ResolveListener listener = resolveListener;
        if (listener != null) {
            listener.onSourceResolved(track, info);
        }
        final AndroidPcmSource.DataSourceProvider provider = buildProvider(track, info);
        if (isCancelled(cancelled)) {
            return null;
        }
        AndroidPcmSource source = new AndroidPcmSource(track, provider, positionMs);
        if (isCancelled(cancelled)) {
            source.close();
            return null;
        }
        formats.put(track.videoId, new SourceFormat(source.formatBitrate(),
                source.formatCodecs(), source.formatSampleMimeType(),
                source.sampleRate()));
        if (formats.size() > 64) {
            formats.clear();
            formats.put(track.videoId, new SourceFormat(source.formatBitrate(),
                    source.formatCodecs(), source.formatSampleMimeType(),
                    source.sampleRate()));
        }
        return source;
    }

    private static boolean isCancelled(BooleanSupplier cancelled) {
        return cancelled != null && cancelled.getAsBoolean();
    }

    private AndroidPcmSource.DataSourceProvider buildProvider(final Track track,
                                                              final StreamInfo info) {
        if (info.localPath != null) {
            final Uri uri = localUri(info.localPath);
            return new AndroidPcmSource.DataSourceProvider() {
                @Override
                public DataSource create() {
                    if ("content".equals(uri.getScheme())) {
                        return new ContentDataSource(context);
                    }
                    return new FileDataSource();
                }

                @Override
                public Uri uri() {
                    return uri;
                }
            };
        }
        if (info.sabr != null) {
            SabrRegistry.put(track.videoId, info.sabr);
            final Uri uri = SabrStreamDataSource.uriFor(track.videoId);
            return new AndroidPcmSource.DataSourceProvider() {
                @Override
                public DataSource create() {
                    DataSource sabr = new SabrStreamDataSource(track.videoId,
                            new SabrSession.PlaybackClock() {
                                @Override
                                public long positionMs() {
                                    PositionClock c = clock;
                                    if (c == null) {
                                        return 0L;
                                    }
                                    long value = c.positionMs(track);
                                    return Math.max(0L, value);
                                }
                            });
                    if (!shouldRecord(info)) {
                        return sabr;
                    }
                    return new RecordingDataSource(context, track, sabr);
                }

                @Override
                public Uri uri() {
                    return uri;
                }
            };
        }
        if (info.url != null) {
            final Uri uri = Uri.parse(info.url);
            return new AndroidPcmSource.DataSourceProvider() {
                @Override
                public DataSource create() {
                    DataSource http = new OkHttpDataSource.Factory(
                            YouTubeHttp.get().stream()).createDataSource();
                    if (!shouldRecord(info)) {
                        return http;
                    }
                    return new RecordingDataSource(context, track, http);
                }

                @Override
                public Uri uri() {
                    return uri;
                }
            };
        }
        throw new IllegalArgumentException("StreamInfo has no playable source for "
                + track.videoId);
    }

    /**
     * Write-through cache must follow the download format setting. A known
     * mismatch (e.g. Opus fallback while M4A is configured) is not recorded.
     */
    private static boolean shouldRecord(StreamInfo info) {
        if (info.mimeType == null || info.mimeType.isEmpty()) {
            return true;
        }
        return CachePolicy.matchesFormatMime(info.mimeType,
                UserSettingsStore.get().downloadFormat());
    }

    /**
     * Opens a local file/URI for decoding. Internal files always go direct;
     * public Music/Gramophone files go direct only with all-files access and
     * fall back to the MediaStore content URI otherwise.
     */
    private Uri localUri(String path) {
        boolean internal = path.startsWith(context.getFilesDir().getAbsolutePath());
        boolean direct = internal
                || android.os.Build.VERSION.SDK_INT < 30
                || android.os.Environment.isExternalStorageManager();
        if (!direct) {
            Uri content = PublicDownloads.uriForPath(context, path);
            if (content != null) {
                return content;
            }
        }
        return Uri.fromFile(new File(path));
    }
}
