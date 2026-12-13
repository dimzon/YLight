package com.ylight.app;

import com.ylight.app.cache.CacheEntry;
import com.ylight.app.cache.CachePolicy;
import com.ylight.app.cache.CacheProvider;
import com.ylight.app.cache.CacheStore;
import com.ylight.app.core.UserSettingsStore;
import com.ylight.app.core.YLog;
import com.ylight.app.innertube.StreamInfo;
import com.ylight.app.innertube.YtMusic;
import com.ylight.app.library.LibraryProvider;
import com.ylight.app.library.LibraryRepository;

import java.io.File;
import java.io.IOException;

/** Seam between the player and the extraction layer (swap-friendly per plan). */
public final class StreamResolver {

    private StreamResolver() {
    }

    public static StreamInfo resolve(String videoId) throws IOException {
        // Pinned downloads first: an explicit download always plays offline.
        LibraryRepository repository = LibraryProvider.get();
        if (repository != null) {
            LibraryRepository.Item item = repository.findById(videoId);
            if (item != null && item.filePath != null) {
                // Older builds stored a doubled "/Music/Music/Gramophone/"
                // prefix; normalize so those rows resolve to the real file.
                String localPath = item.filePath.replace(
                        "/Music/Music/Gramophone/", "/Music/Gramophone/");
                File file = new File(localPath);
                if (file.exists() && file.length() > 0) {
                    return new StreamInfo(videoId, null, file.getPath(), null,
                            0, item.mimeType, 0, 0, "local");
                }
            }
        }

        // Automatic cache: enough when its quality is at least the requested
        // one (0 = high, 1 = medium, 2 = low). A lower-quality copy is not
        // used for online playback; it is replaced after this play.
        int requested = UserSettingsStore.get().audioQuality();
        CacheStore cache = CacheProvider.get();
        CacheEntry cached = cache != null ? cache.findEntry(videoId) : null;
        if (isUsable(cached) && CachePolicy.sufficient(cached.quality, requested)) {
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
