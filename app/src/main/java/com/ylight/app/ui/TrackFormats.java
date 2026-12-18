package com.ylight.app.ui;

import android.content.Context;
import android.content.SharedPreferences;

import com.ylight.app.R;
import com.ylight.app.format.TrackFormat;
import com.ylight.app.innertube.Track;

/**
 * Reads the display settings and hands every surface its {@link TrackFormat.Spec}.
 *
 * This is the single place where surfaces can diverge later: today all of
 * them share the same two preferences, but {@link #specFor} already receives
 * the surface, so per-surface keys can be added here without touching the
 * adapter, the player, the mini-player or the notification code.
 */
public final class TrackFormats {

    public static final String PREFS = "ylight_settings";
    public static final String KEY_MODE = "track_format";
    public static final String KEY_TITLE_LINES = "track_title_lines";

    public static final int LINES_ONE = 0;
    public static final int LINES_TWO = 1;
    public static final int LINES_MARQUEE = 2;

    /** Modes in the order the settings dialog lists them (pref stores the index). */
    public static final TrackFormat.Mode[] MODES = {
            TrackFormat.Mode.TITLE_ARTIST,
            TrackFormat.Mode.TITLE_ONLY,
            TrackFormat.Mode.ARTIST_TITLE,
            TrackFormat.Mode.TITLE_ARTIST_DURATION,
            TrackFormat.Mode.TITLE_ALBUM
    };

    private TrackFormats() {
    }

    public static TrackFormat.Spec specFor(Context context, TrackFormat.Surface surface) {
        int mode = mode(context);
        int lines = titleLines(context);
        TrackFormat.Spec shared = new TrackFormat.Spec(
                modeOf(mode),
                lines == LINES_TWO ? 2 : 1,
                lines == LINES_MARQUEE);
        // Every surface uses the shared format for now. When one needs its
        // own, branch here and read a surface-specific key.
        switch (surface) {
            case LIST:
            case PLAYER:
            case MINI_PLAYER:
            case NOTIFICATION:
            default:
                return shared;
        }
    }

    /** Formats a track for one surface with the current settings. */
    public static TrackFormat.Lines lines(Context context,
                                          TrackFormat.Surface surface, Track track) {
        return TrackFormat.format(track, specFor(context, surface));
    }

    public static int mode(Context context) {
        int stored = prefs(context).getInt(KEY_MODE, 0);
        return stored >= 0 && stored < MODES.length ? stored : 0;
    }

    public static void setMode(Context context, int mode) {
        prefs(context).edit().putInt(KEY_MODE,
                mode >= 0 && mode < MODES.length ? mode : 0).apply();
    }

    public static TrackFormat.Mode modeOf(int index) {
        return MODES[index >= 0 && index < MODES.length ? index : 0];
    }

    public static int titleLines(Context context) {
        int stored = prefs(context).getInt(KEY_TITLE_LINES, LINES_ONE);
        return stored >= LINES_ONE && stored <= LINES_MARQUEE ? stored : LINES_ONE;
    }

    public static void setTitleLines(Context context, int lines) {
        prefs(context).edit().putInt(KEY_TITLE_LINES,
                lines >= LINES_ONE && lines <= LINES_MARQUEE ? lines : LINES_ONE).apply();
    }

    /** Resource id of a mode's label in the settings dialog. */
    public static int modeLabel(int index) {
        switch (modeOf(index)) {
            case TITLE_ONLY:
                return R.string.track_format_title_only;
            case ARTIST_TITLE:
                return R.string.track_format_artist_title;
            case TITLE_ARTIST_DURATION:
                return R.string.track_format_title_artist_duration;
            case TITLE_ALBUM:
                return R.string.track_format_title_album;
            case TITLE_ARTIST:
            default:
                return R.string.track_format_title_artist;
        }
    }

    /** Resource id of a title-length option label. */
    public static int linesLabel(int lines) {
        switch (lines) {
            case LINES_TWO:
                return R.string.track_title_lines_two;
            case LINES_MARQUEE:
                return R.string.track_title_lines_marquee;
            case LINES_ONE:
            default:
                return R.string.track_title_lines_one;
        }
    }

    private static SharedPreferences prefs(Context context) {
        return context.getSharedPreferences(PREFS, Context.MODE_PRIVATE);
    }
}
