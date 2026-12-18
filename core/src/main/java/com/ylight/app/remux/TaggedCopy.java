package com.ylight.app.remux;

import com.ylight.app.core.YLog;

import java.io.File;

/**
 * The one place that turns a raw audio stream into a tagged file:
 * container decision (DownloadFormat) plus remuxer invocation. Callers
 * only pick file names and handle the untagged fallback themselves.
 */
public final class TaggedCopy {

    private static final String TAG = "TaggedCopy";

    private TaggedCopy() {
    }

    /** True when this stream's container supports tag writing. */
    public static boolean supportsTagging(String streamMime) {
        return DownloadFormat.of(streamMime).remux;
    }

    /**
     * Remuxes {@code source} into {@code target} with tags, keeping the
     * audio bytes as-is. Returns target, or null when the container does
     * not support tagging or the remux failed (target is removed; the
     * caller falls back to the untagged original).
     */
    public static File remux(File source, File target, String streamMime,
                             RemuxMetadata metadata) {
        DownloadFormat format = DownloadFormat.of(streamMime);
        if (!format.remux || metadata == null || metadata.isEmpty()) {
            return null;
        }
        try {
            if (format.webm) {
                WebmRemuxer.remux(source, target, metadata);
            } else {
                M4aRemuxer.remux(source, target, metadata);
            }
            return target.length() > 0 ? target : null;
        } catch (Exception e) {
            YLog.w(TAG, "remux failed, keeping original: " + e);
            target.delete();
            return null;
        }
    }
}
