package com.ylight.app;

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
        // Offline first: a downloaded file plays without touching the network.
        LibraryRepository repository = LibraryProvider.get();
        if (repository != null) {
            LibraryRepository.Item item = repository.findById(videoId);
            if (item != null && item.filePath != null) {
                File file = new File(item.filePath);
                if (file.exists() && file.length() > 0) {
                    return new StreamInfo(videoId, null, file.getPath(), null,
                            0, item.mimeType, 0, 0, "local");
                }
            }
        }
        return YtMusic.resolveAudio(videoId);
    }
}
