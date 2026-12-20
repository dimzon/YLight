package com.ylight.app.pcm;

import com.ylight.app.innertube.Track;

import java.util.function.BooleanSupplier;

/**
 * Opens a decoded PCM stream for a track. Called on a decode worker thread,
 * so implementations may block on network resolution and decoder setup.
 */
public interface PcmSourceFactory {

    /**
     * Opens the track at the requested start position (milliseconds from the
     * beginning of the track). The returned source must be ready to read:
     * sample rate, channels and (when known) duration are valid immediately.
     *
     * @param cancelled cancellation token; implementations should check it
     *                  around blocking resolution and before opening a decoder
     *                  or network session, returning null when already cancelled
     */
    PcmSource open(Track track, long positionMs, BooleanSupplier cancelled)
            throws Exception;
}
