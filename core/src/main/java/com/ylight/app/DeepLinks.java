package com.ylight.app;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Extracts a YouTube video id from URLs and shared text (ACTION_SEND).
 * Pure Java, no Android Uri dependency; tested on the JVM.
 */
public final class DeepLinks {

    /** youtu.be/<id>, watch?v=<id>, /shorts/<id>, /embed/<id>, /live/<id>. */
    private static final Pattern VIDEO_ID = Pattern.compile(
            "(?:youtu\\.be/|[?&]v=|/shorts/|/embed/|/live/)([A-Za-z0-9_-]{11})");

    private DeepLinks() {
    }

    /** Returns the first valid video id in the text, or null. */
    public static String videoId(String text) {
        if (text == null || text.isEmpty()) {
            return null;
        }
        Matcher matcher = VIDEO_ID.matcher(text);
        return matcher.find() ? matcher.group(1) : null;
    }
}
