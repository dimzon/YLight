package com.ylight.app;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Extracts a YouTube video id and /playlist?list= id from URLs and shared
 * text (ACTION_SEND). Pure Java, no Android Uri dependency; tested on the JVM.
 */
public final class DeepLinks {

    /** youtu.be/<id>, watch?v=<id>, /shorts/<id>, /embed/<id>, /live/<id>. */
    private static final Pattern VIDEO_ID = Pattern.compile(
            "(?:youtu\\.be/|[?&]v=|/shorts/|/embed/|/live/)([A-Za-z0-9_-]{11})");

    /** The list parameter of a /playlist link: PL..., VL..., MPREb_... */
    private static final Pattern LIST_ID = Pattern.compile(
            "[?&]list=([A-Za-z0-9_-]+)");

    private static final String PLAYLIST_PATH = "/playlist";

    /** A bare video id: exactly 11 chars of [A-Za-z0-9_-]. */
    private static final Pattern VIDEO_ID_EXACT = Pattern.compile("[A-Za-z0-9_-]{11}");

    /** True when the text is exactly one bare video id (no prefix, no browse id). */
    public static boolean isVideoId(String videoId) {
        return videoId != null && VIDEO_ID_EXACT.matcher(videoId).matches();
    }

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

    /**
     * Returns the {@code list} id of a {@code /playlist?list=<id>} link, or
     * null. Watch links ({@code watch?v=...&list=...}) deliberately yield
     * null: their video part wins in {@link #videoId(String)}.
     */
    public static String playlistId(String text) {
        if (text == null || text.isEmpty()) {
            return null;
        }
        int path = text.indexOf(PLAYLIST_PATH);
        if (path < 0) {
            return null;
        }
        Matcher matcher = LIST_ID.matcher(text.substring(path));
        return matcher.find() ? matcher.group(1) : null;
    }
}
