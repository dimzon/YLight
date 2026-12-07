package com.ylight.app;

import com.ylight.app.innertube.StreamInfo;
import com.ylight.app.innertube.YtMusic;

import java.io.IOException;

/** Seam between the player and the extraction layer (swap-friendly per plan). */
public final class StreamResolver {

    private StreamResolver() {
    }

    public static StreamInfo resolve(String videoId) throws IOException {
        return YtMusic.resolveAudio(videoId);
    }
}
