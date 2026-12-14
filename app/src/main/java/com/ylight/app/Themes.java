package com.ylight.app;

import android.content.Context;
import android.content.res.Configuration;

/**
 * Applies the user theme preference (system/light/dark) by overriding the
 * base context uiMode, which makes the -night resource qualifiers and the
 * dark theme parent resolve accordingly. Framework-only; works back to
 * the minimum SDK. Activities call this from attachBaseContext.
 */
public final class Themes {

    public static final int MODE_SYSTEM = 0;
    public static final int MODE_LIGHT = 1;
    public static final int MODE_DARK = 2;

    /** Accent palette indices (stored in prefs); teal is the default. */
    public static final int ACCENT_TEAL = 0;
    public static final int ACCENT_GOLD = 1;
    public static final int ACCENT_RED = 2;
    public static final int ACCENT_COPPER = 3;
    public static final int ACCENT_COUNT = 4;

    // Light / dark variants per accent, aligned with the palette preview.
    private static final int[] ACCENT_LIGHT = {
            0xFF0E7C7B, 0xFF9A6B14, 0xFFE62117, 0xFFA0522D};
    private static final int[] ACCENT_DARK = {
            0xFF2EC4B6, 0xFFE3B341, 0xFFFF5252, 0xFFE0915F};

    // Per-accent theme styles (Theme.YLight + colorAccent override).
    private static final int[] ACCENT_THEMES = {
            R.style.Theme_YLight_AccentTeal, R.style.Theme_YLight_AccentGold,
            R.style.Theme_YLight_AccentRed, R.style.Theme_YLight_AccentCopper};

    /** Font choices (stored in prefs); system is the default. */
    public static final int FONT_SYSTEM = 0;
    public static final int FONT_PLAY = 1;
    public static final int FONT_PT_SANS_NARROW = 2;

    // FONT_THEMES[font - 1][accent]: accent parent + fontFamily override.
    private static final int[][] FONT_THEMES = {
            {R.style.Theme_YLight_AccentTeal_Play, R.style.Theme_YLight_AccentGold_Play,
                    R.style.Theme_YLight_AccentRed_Play, R.style.Theme_YLight_AccentCopper_Play},
            {R.style.Theme_YLight_AccentTeal_PTNarrow, R.style.Theme_YLight_AccentGold_PTNarrow,
                    R.style.Theme_YLight_AccentRed_PTNarrow, R.style.Theme_YLight_AccentCopper_PTNarrow},
    };

    private Themes() {
    }

    public static Context wrap(Context base) {
        // attachBaseContext runs before onCreate (AppWiring.init), so the
        // in-memory settings handle is still null on the first launch after
        // an install; read the persisted mode directly instead.
        int mode = AppWiring.themeModeFromDisk(base);
        if (mode == MODE_SYSTEM) {
            return base;
        }
        Configuration config = new Configuration(base.getResources().getConfiguration());
        int night = mode == MODE_DARK
                ? Configuration.UI_MODE_NIGHT_YES : Configuration.UI_MODE_NIGHT_NO;
        config.uiMode = night | (config.uiMode & ~Configuration.UI_MODE_NIGHT_MASK);
        return base.createConfigurationContext(config);
    }

    /** Clamps a stored font index into range. */
    public static int clampFont(int index) {
        return index == FONT_PLAY || index == FONT_PT_SANS_NARROW ? index : FONT_SYSTEM;
    }

    /** Clamps a stored accent index into range. */
    public static int clampAccent(int index) {
        return index >= 0 && index < ACCENT_COUNT ? index : ACCENT_TEAL;
    }

    /**
     * Resolves the user's accent color for the context's current night
     * mode. Activities run on the wrapped context from {@link #wrap}, so
     * the configuration already reflects a forced light/dark choice.
     */
    public static int accentColor(Context context) {
        int index = clampAccent(AppWiring.accentIndexFromDisk(context));
        int uiMode = context.getResources().getConfiguration().uiMode;
        boolean night = (uiMode & Configuration.UI_MODE_NIGHT_MASK)
                == Configuration.UI_MODE_NIGHT_YES;
        return night ? ACCENT_DARK[index] : ACCENT_LIGHT[index];
    }

    /**
     * Status bar color: accent in light mode (defines the top edge on
     * white), window background in night mode (seamless with the dark UI -
     * a bright accent strip glares against near-black content; the dark
     * accent shades are deliberately brighter for visibility elsewhere).
     */
    public static int statusBarColor(Context context) {
        int uiMode = context.getResources().getConfiguration().uiMode;
        boolean night = (uiMode & Configuration.UI_MODE_NIGHT_MASK)
                == Configuration.UI_MODE_NIGHT_YES;
        return night ? context.getColor(R.color.window_bg) : accentColor(context);
    }

    /**
     * Theme style for the current accent (Theme.YLight with the matching
     * {@code colorAccent}). Activities call {@code setTheme} with this in
     * {@code onCreate} before setContentView so framework widgets —
     * switches, dialogs, seekbar defaults — follow the chosen accent.
     * Read from disk because onCreate can run before AppWiring.init.
     */
    public static int accentThemeRes(Context context) {
        int accent = clampAccent(AppWiring.accentIndexFromDisk(context));
        int font = clampFont(AppWiring.fontModeFromDisk(context));
        return font == FONT_SYSTEM ? ACCENT_THEMES[accent] : FONT_THEMES[font - 1][accent];
    }
}
