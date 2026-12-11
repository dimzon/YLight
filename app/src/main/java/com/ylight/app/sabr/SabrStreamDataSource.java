package com.ylight.app.sabr;

import android.net.Uri;

import androidx.annotation.Nullable;
import androidx.media3.common.C;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.datasource.DataSource;
import androidx.media3.datasource.DataSpec;
import androidx.media3.datasource.TransferListener;

import java.io.IOException;

/**
 * Media3 DataSource over a live SABR session: the extractor pulls bytes at
 * increasing offsets, and the session requests the matching UMP segments on
 * demand. Seeking re-opens at a different absolute offset and the session
 * estimates the corresponding media time.
 */
@UnstableApi
public final class SabrStreamDataSource implements DataSource {

    public static final String SCHEME = "sabr";

    private final String videoId;
    @Nullable
    private final SabrSession.PlaybackClock clock;
    @Nullable
    private SabrSession session;
    private long position;
    @Nullable
    private Uri uri;

    public SabrStreamDataSource(String videoId) {
        this(videoId, null);
    }

    public SabrStreamDataSource(String videoId, @Nullable SabrSession.PlaybackClock clock) {
        this.videoId = videoId;
        this.clock = clock;
    }

    /** Builds a MediaItem-style uri for this scheme. */
    public static Uri uriFor(String videoId) {
        return Uri.parse(SCHEME + ":" + videoId);
    }

    /** Extracts the video id from such an uri (scheme-specific part, case preserved). */
    @Nullable
    public static String videoIdOf(Uri uri) {
        return SCHEME.equals(uri.getScheme()) ? uri.getSchemeSpecificPart() : null;
    }

    @Override
    public void addTransferListener(TransferListener transferListener) {
        // Transfer metrics are not wired.
    }

    @Override
    public long open(DataSpec dataSpec) throws IOException {
        uri = dataSpec.uri;
        SabrBootstrap bootstrap = SabrRegistry.get(videoId);
        if (bootstrap == null) {
            throw new IOException("No SABR bootstrap for " + videoId);
        }
        closeSession();
        session = new SabrSession(bootstrap, clock, reloadToken -> {
            com.ylight.app.innertube.StreamInfo info =
                    com.ylight.app.innertube.YtMusic.resolveAudio(videoId, reloadToken);
            return info.sabr;
        });
        position = dataSpec.position;
        return dataSpec.length != C.LENGTH_UNSET ? dataSpec.length : C.LENGTH_UNSET;
    }

    @Override
    public int read(byte[] buffer, int offset, int length) throws IOException {
        if (session == null) {
            return C.RESULT_END_OF_INPUT;
        }
        int read = session.read(position, buffer, offset, length);
        if (read > 0) {
            position += read;
        }
        return read;
    }

    @Nullable
    @Override
    public Uri getUri() {
        return uri;
    }

    @Override
    public void close() {
        closeSession();
        uri = null;
    }

    private void closeSession() {
        if (session != null) {
            session.close();
            session = null;
        }
    }
}
