package com.ylight.app;

import com.ylight.app.cache.CacheEntry;
import com.ylight.app.cache.CachePolicy;
import com.ylight.app.cache.CacheProvider;
import com.ylight.app.cache.CacheStore;
import com.ylight.app.core.UserSettingsStore;
import com.ylight.app.core.YLog;
import com.ylight.app.innertube.StreamInfo;
import com.ylight.app.innertube.YtMusic;

import java.io.File;
import java.io.IOException;

/** Seam between the player and the extraction layer (swap-friendly per plan). */
public final class StreamResolver {

    private StreamResolver() {
    }

    public static StreamInfo resolve(String videoId) throws IOException {
        // Pinned downloads first: an explicit download always plays offline.
        com.ylight.app.download.LocalDownloads downloads =
                com.ylight.app.download.DownloadedProvider.get();
        com.ylight.app.download.DownloadedFile downloaded =
                downloads != null ? downloads.findByVideoId(videoId) : null;
        if (downloaded != null) {
            File file = new File(downloaded.filePath);
            if (file.exists() && file.length() > 0) {
                return new StreamInfo(videoId, null, file.getPath(), null,
                        0, downloaded.mimeType, 0, downloaded.sizeBytes, "local");
            }
        }

        // Automatic cache: enough when its quality is at least the requested
        // one (0 = high, 1 = medium, 2 = low) and its container matches the
        // download format setting (M4A/AAC vs Opus/WebM). A lower-quality or
        // other-container copy is not used for online playback; it is
        // replaced after this play.
        int requested = UserSettingsStore.get().audioQuality();
        int downloadFormat = UserSettingsStore.get().downloadFormat();
        CacheStore cache = CacheProvider.get();
        CacheEntry cached = cache != null ? cache.findEntry(videoId) : null;
        if (isUsable(cached) && CachePolicy.usable(cached, requested, downloadFormat)) {
            cache.touchEntry(videoId, System.currentTimeMillis());
            YLog.i("StreamResolver", "cache hit " + videoId + " q" + cached.quality);
            return local(videoId, cached);
        }

        try {
            return YtMusic.resolveAudio(videoId);
        } catch (IOException e) {
            // Offline fallback: something is better than nothing, even when
            // the cached copy is below the requested quality.
            if (isUsable(cached)) {
                cache.touchEntry(videoId, System.currentTimeMillis());
                YLog.w("StreamResolver", "network failed, cache fallback "
                        + videoId + " q" + cached.quality);
                return local(videoId, cached);
            }
            throw e;
        }
    }

    /**
     * Usable cached copy of any container, used as a fallback when network
     * playback fails even though the cache has an older format copy.
     */
    public static StreamInfo resolveCachedOnly(String videoId) {
        CacheStore cache = CacheProvider.get();
        CacheEntry cached = cache != null ? cache.findEntry(videoId) : null;
        if (!isUsable(cached)) {
            return null;
        }
        cache.touchEntry(videoId, System.currentTimeMillis());
        YLog.w("StreamResolver", "fallback cache " + videoId + " q" + cached.quality
                + " " + cached.mimeType);
        return local(videoId, cached);
    }

    private static boolean isUsable(CacheEntry entry) {
        if (entry == null || entry.filePath == null) {
            return false;
        }
        File file = new File(entry.filePath);
        return file.exists() && file.length() > 0;
    }

    private static StreamInfo local(String videoId, CacheEntry entry) {
        return new StreamInfo(videoId, null, entry.filePath, null,
                entry.itag, entry.mimeType, 0, entry.sizeBytes, "cache");
    }
}
