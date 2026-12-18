package com.ylight.app.format;

import com.ylight.app.innertube.Track;

/**
 * One place that turns a {@link Track} into the two text lines a list row,
 * the player, the mini-player or the media notification shows.
 *
 * The surface is passed in by every caller even though the current
 * settings are shared: when a surface needs its own format later, only
 * {@code TrackFormats.specFor} changes, not the call sites.
 *
 * Only fields the source actually provided are used - no part of the
 * title is re-split or guessed.
 */
public final class TrackFormat {

    /** Where the formatted lines are going to be shown. */
    public enum Surface {
        LIST,
        PLAYER,
        MINI_PLAYER,
        NOTIFICATION
    }

    /** How the available parts are composed into the row. */
    public enum Mode {
        /** Title on the first line, artist/server subtitle on the second. */
        TITLE_ARTIST,
        /** Title only, no second line. */
        TITLE_ONLY,
        /** "Artist - Title" on the first line, no second line. */
        ARTIST_TITLE,
        /** Title, then artist and duration on the second line. */
        TITLE_ARTIST_DURATION,
        /** Title, then the album (falls back to the artist when unknown). */
        TITLE_ALBUM
    }

    /** Everything the renderer needs to know about one surface's format. */
    public static final class Spec {
        public final Mode mode;
        /** How many lines the title may use (1 or 2). */
        public final int titleLines;
        /** Whether the title scrolls instead of being ellipsized. */
        public final boolean marquee;

        public Spec(Mode mode, int titleLines, boolean marquee) {
            this.mode = mode != null ? mode : Mode.TITLE_ARTIST;
            this.titleLines = titleLines < 2 ? 1 : 2;
            this.marquee = marquee;
        }

        public static Spec defaults() {
            return new Spec(Mode.TITLE_ARTIST, 1, false);
        }
    }

    /** The two text lines; {@code subtitle} is null when the mode has none. */
    public static final class Lines {
        public final String title;
        public final String subtitle;

        Lines(String title, String subtitle) {
            this.title = title;
            this.subtitle = subtitle;
        }
    }

    private static final String SEPARATOR = " · ";

    private TrackFormat() {
    }

    public static Lines format(Track track, Spec spec) {
        Spec effective = spec != null ? spec : Spec.defaults();
        String title = nonBlank(track != null ? track.title : null);
        if (title == null) {
            title = nonBlank(track != null ? track.videoId : null);
        }
        if (title == null) {
            title = "";
        }
        String author = nonBlank(track != null ? track.author : null);
        String album = nonBlank(track != null ? track.album : null);
        String duration = nonBlank(track != null ? track.durationText : null);

        String subtitle;
        switch (effective.mode) {
            case TITLE_ONLY:
                subtitle = null;
                break;
            case ARTIST_TITLE:
                if (author != null) {
                    title = author + " - " + title;
                }
                subtitle = null;
                break;
            case TITLE_ARTIST_DURATION:
                subtitle = join(author, duration);
                break;
            case TITLE_ALBUM:
                subtitle = album != null ? album : author;
                break;
            case TITLE_ARTIST:
            default:
                subtitle = author;
                break;
        }
        return new Lines(title, subtitle);
    }

    private static String join(String left, String right) {
        if (left == null) {
            return right;
        }
        if (right == null) {
            return left;
        }
        return left + SEPARATOR + right;
    }

    private static String nonBlank(String value) {
        if (value == null) {
            return null;
        }
        String trimmed = value.trim();
        return trimmed.isEmpty() ? null : trimmed;
    }
}
