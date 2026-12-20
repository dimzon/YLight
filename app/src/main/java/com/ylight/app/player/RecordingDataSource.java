package com.ylight.app.player;

import android.content.Context;
import android.net.Uri;
import android.util.Log;

import androidx.media3.common.C;
import androidx.media3.datasource.DataSource;
import androidx.media3.datasource.DataSpec;
import androidx.media3.datasource.TransferListener;

import com.ylight.app.cache.CacheManager;
import com.ylight.app.cache.CachePolicy;
import com.ylight.app.cache.NetworkQuality;
import com.ylight.app.core.UserSettingsStore;
import com.ylight.app.innertube.Track;

import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/**
 * Delegating DataSource that records the bytes of a track pulled from
 * network/SABR from position 0 to EOF and publishes a validated copy to the
 * automatic cache (same behaviour as the former ExoPlayer routing source).
 */
final class RecordingDataSource implements DataSource {

    private static final String TAG = "PcmRecord";

    private final Context context;
    private final Track track;
    private final DataSource delegate;

    private OutputStream recordOut;
    private File recordTemp;
    private int recordQuality;
    private long recordBytes;
    private long recordExpected;

    RecordingDataSource(Context context, Track track, DataSource delegate) {
        this.context = context.getApplicationContext();
        this.track = track;
        this.delegate = delegate;
    }

    @Override
    public void addTransferListener(TransferListener transferListener) {
        delegate.addTransferListener(transferListener);
    }

    @Override
    public long open(DataSpec dataSpec) throws IOException {
        long opened = delegate.open(dataSpec);
        startRecording(dataSpec, opened);
        return opened;
    }

    @Override
    public int read(byte[] buffer, int offset, int length) throws IOException {
        int read = delegate.read(buffer, offset, length);
        if (recordOut != null) {
            if (read > 0) {
                try {
                    recordOut.write(buffer, offset, read);
                    recordBytes += read;
                } catch (IOException e) {
                    stopRecording();
                }
            } else if (read == C.RESULT_END_OF_INPUT) {
                finishRecording();
            }
        }
        return read;
    }

    @Override
    public Uri getUri() {
        return delegate.getUri();
    }

    @Override
    public void close() throws IOException {
        stopRecording();
        delegate.close();
    }

    private void startRecording(DataSpec dataSpec, long opened) {
        stopRecording();
        recordExpected = -1;
        if (opened == 0 || dataSpec.position != 0 || track == null
                || track.videoId == null || !CacheManager.shouldAutoCache(track)) {
            return;
        }
        try {
            File dir = CacheManager.cacheDir();
            if (dir == null) {
                return;
            }
            recordQuality = NetworkQuality.tier(context);
            // Unique per recording: two sources for the same track can overlap
            // (restore + start), and a shared path would let one close delete
            // the other's file.
            recordTemp = File.createTempFile(
                    track.videoId + ".record.q" + recordQuality + ".", ".tmp", dir);
            recordOut = new BufferedOutputStream(new FileOutputStream(recordTemp));
            recordBytes = 0;
            recordExpected = opened > 0 ? opened : -1;
        } catch (Exception e) {
            Log.w(TAG, "cache recording start failed: " + e);
            stopRecording();
        }
    }

    private void finishRecording() {
        if (recordOut != null) {
            try {
                recordOut.close();
            } catch (Exception ignored) {
            }
        }
        File temp = recordTemp;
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
                    Log.w(TAG, "recorded cache failed validation: " + track.videoId);
                    deleteQuietly(temp);
                    return;
                }
            }
            if (!CachePolicy.matchesFormatMime(mime,
                    UserSettingsStore.get().downloadFormat())) {
                Log.i(TAG, "recorded cache skipped " + track.videoId + ": "
                        + mime + " is not the configured format");
                deleteQuietly(temp);
                return;
            }
            if (!CacheService.publishCacheFile(temp, track.videoId,
                    track.title, track.author, track.thumbnailUrl, mime,
                    quality, 0)) {
                deleteQuietly(temp);
                return;
            }
            Log.i(TAG, "recorded cache " + track.videoId + " bytes=" + bytes);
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
        File temp = recordTemp;
        clearRecording();
        deleteQuietly(temp);
    }

    private void clearRecording() {
        recordOut = null;
        recordTemp = null;
        recordBytes = 0;
        recordExpected = -1;
    }

    private static void deleteQuietly(File file) {
        if (file != null) {
            file.delete();
        }
    }
}
