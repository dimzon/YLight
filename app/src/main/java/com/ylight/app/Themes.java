package com.ylight.app;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.view.Window;

/**
 * Theme engine for YLight: theme modes (system / light / dark / AMOLED),
 * preset and custom accent colors, fonts, and the semantic palette.
 *
 * Framework-only; works from the minimum SDK.
 */
public final class Themes {

    public static final int MODE_SYSTEM = 0;
    public static final int MODE_LIGHT = 1;
    public static final int MODE_DARK = 2;
    public static final int MODE_AMOLED = 3;
    public static final int MODE_COUNT = 4;

    /** Accent palette indices (stored in prefs); teal is the default. */
    public static final int ACCENT_TEAL = 0;
    public static final int ACCENT_GOLD = 1;
    public static final int ACCENT_RED = 2;
    public static final int ACCENT_COPPER = 3;
    public static final int ACCENT_COUNT = 4;

    /** Light / dark variants per preset, aligned with the palette preview. */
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

    public static int clampThemeMode(int mode) {
        return mode >= 0 && mode < MODE_COUNT ? mode : MODE_SYSTEM;
    }

    /** Clamps a stored font index into range. */
    public static int clampFont(int index) {
        return index == FONT_PLAY || index == FONT_PT_SANS_NARROW ? index : FONT_SYSTEM;
    }

    /** Clamps a stored accent index into range. */
    public static int clampAccent(int index) {
        return index >= 0 && index < ACCENT_COUNT ? index : ACCENT_TEAL;
    }

    public static Context wrap(Context base) {
        // attachBaseContext runs before onCreate (AppWiring.init), so the
        // in-memory settings handle is still null on the first launch after
        // an install; read the persisted mode directly instead.
        int mode = clampThemeMode(AppWiring.themeModeFromDisk(base));
        if (mode == MODE_SYSTEM) {
            return base;
        }
        Configuration config = new Configuration(base.getResources().getConfiguration());
        boolean night = mode == MODE_DARK || mode == MODE_AMOLED;
        int uiNight = night ? Configuration.UI_MODE_NIGHT_YES : Configuration.UI_MODE_NIGHT_NO;
        config.uiMode = uiNight | (config.uiMode & ~Configuration.UI_MODE_NIGHT_MASK);
        return base.createConfigurationContext(config);
    }

    public static boolean isAmoled(Context context) {
        return clampThemeMode(AppWiring.themeModeFromDisk(context)) == MODE_AMOLED;
    }

    /** Whether the active theme uses dark surfaces (dark, AMOLED or system dark). */
    public static boolean isNight(Context context) {
        int mode = clampThemeMode(AppWiring.themeModeFromDisk(context));
        if (mode == MODE_AMOLED || mode == MODE_DARK) {
            return true;
        }
        if (mode == MODE_LIGHT) {
            return false;
        }
        int uiMode = context.getResources().getConfiguration().uiMode;
        return (uiMode & Configuration.UI_MODE_NIGHT_MASK)
                == Configuration.UI_MODE_NIGHT_YES;
    }

    /** Resolves a custom base color for the given theme polarity. */
    public static int resolveAccent(int baseColor, boolean night, boolean amoled) {
        if (night) {
            int background = amoled ? 0xFF000000 : 0xFF101010;
            return Design.lightenForContrast(baseColor, background, Design.CONTRAST_AA);
        }
        return Design.darkenToLuminance(baseColor, Design.ACCENT_MAX_LUMINANCE);
    }

    /**
     * Resolves the user's accent color for the context's current night
     * mode. Custom colors are derived per polarity (light theme darkens to
     * keep white text readable; dark/AMOLED lightens for contrast).
     */
    public static int accentColor(Context context) {
        boolean night = isNight(context);
        String custom = AppWiring.customAccentHexFromDisk(context);
        if (custom != null && !custom.isEmpty()) {
            int base = Design.parseHex(custom, 0);
            if (base != 0) {
                return resolveAccent(base, night, isAmoled(context));
            }
        }
        int index = clampAccent(AppWiring.accentIndexFromDisk(context));
        return night ? ACCENT_DARK[index] : ACCENT_LIGHT[index];
    }

    /** Best-contrast text/icon color on an accent-filled control. */
    public static int onAccent(Context context) {
        return Design.onColor(accentColor(context));
    }

    /** Low-alpha accent tint for selected rows, chips and focus states. */
    public static int accentSoft(Context context) {
        return Design.withAlpha(accentColor(context), isNight(context) ? 0x2E : 0x1F);
    }

    public static int presetColor(int index, boolean night) {
        int clamped = clampAccent(index);
        return night ? ACCENT_DARK[clamped] : ACCENT_LIGHT[clamped];
    }

    /** Base (light-theme) color of a preset, used by the accent picker. */
    public static int presetBaseColor(int index) {
        return ACCENT_LIGHT[clampAccent(index)];
    }

    /** Nearest preset for framework widgets when a custom accent is active. */
    public static int nearestAccentIndex(int color, boolean night) {
        int[] palette = night ? ACCENT_DARK : ACCENT_LIGHT;
        int best = 0;
        long bestDistance = Long.MAX_VALUE;
        for (int i = 0; i < palette.length; i++) {
            long dr = android.graphics.Color.red(color) - android.graphics.Color.red(palette[i]);
            long dg = android.graphics.Color.green(color) - android.graphics.Color.green(palette[i]);
            long db = android.graphics.Color.blue(color) - android.graphics.Color.blue(palette[i]);
            long distance = dr * dr + dg * dg + db * db;
            if (distance < bestDistance) {
                bestDistance = distance;
                best = i;
            }
        }
        return best;
    }

    /**
     * Theme style for the current accent and font. Framework widgets
     * (dialogs, ripples, untinted controls) follow the nearest preset when a
     * custom accent is active; our own views use {@link #accentColor}.
     */
    public static int accentThemeRes(Context context) {
        int accent = clampAccent(AppWiring.accentIndexFromDisk(context));
        String custom = AppWiring.customAccentHexFromDisk(context);
        if (custom != null && !custom.isEmpty()) {
            int base = Design.parseHex(custom, 0);
            if (base != 0) {
                accent = nearestAccentIndex(base, isNight(context));
            }
        }
        int font = clampFont(AppWiring.fontModeFromDisk(context));
        return font == FONT_SYSTEM ? ACCENT_THEMES[accent] : FONT_THEMES[font - 1][accent];
    }

    /** Applies the theme style, AMOLED overlay and system bars to an Activity. */
    public static void apply(Activity activity) {
        activity.setTheme(accentThemeRes(activity));
        if (isAmoled(activity)) {
            activity.getTheme().applyStyle(R.style.ThemeOverlay_YLight_Amoled, true);
        }
        Window window = activity.getWindow();
        window.setStatusBarColor(statusBarColor(activity));
    }

    /**
     * Status bar color: accent in light mode, window background in dark and
     * AMOLED modes (a bright strip glares against near-black content).
     */
    public static int statusBarColor(Context context) {
        return isNight(context) ? windowBg(context) : accentColor(context);
    }

    // ---------------------------------------------------------- semantic palette

    /** Screen/window background. */
    public static int windowBg(Context context) {
        if (isAmoled(context)) {
            return 0xFF000000;
        }
        return isNight(context) ? 0xFF101010 : 0xFFFFFFFF;
    }

    /** Card / panel background. */
    public static int cardBg(Context context) {
        if (isAmoled(context)) {
            return 0xFF121212;
        }
        return isNight(context) ? 0xFF202022 : 0xFFF1F3F3;
    }

    /** Bottom navigation / mini-player bar background. */
    public static int tabBg(Context context) {
        if (isAmoled(context)) {
            return 0xFF0A0A0A;
        }
        return isNight(context) ? 0xFF1C1C1C : 0xFFF2F2F2;
    }

    /** Elevated surfaces (dialogs, menus). */
    public static int elevatedBg(Context context) {
        if (isAmoled(context)) {
            return 0xFF1B1B1B;
        }
        return isNight(context) ? 0xFF2A2B2D : 0xFFF7F8F8;
    }

    /** Input fields and segmented-control backgrounds. */
    public static int fieldBg(Context context) {
        if (isAmoled(context)) {
            return 0xFF1C1C1C;
        }
        return isNight(context) ? 0xFF2B2C2E : 0xFFE9EBEB;
    }

    public static int textPrimary(Context context) {
        return isNight(context) ? 0xFFF2F2F2 : 0xFF212121;
    }

    public static int textSecondary(Context context) {
        if (isAmoled(context)) {
            return 0xFFA6A6A6;
        }
        return isNight(context) ? 0xFFA9ADAB : 0xFF6E7371;
    }

    public static int dividerColor(Context context) {
        if (isAmoled(context)) {
            return 0x1FFFFFFF;
        }
        return isNight(context) ? 0x24FFFFFF : 0x1F000000;
    }

    public static int dividerSolid(Context context) {
        if (isAmoled(context)) {
            return 0xFF2E2E2E;
        }
        return isNight(context) ? 0xFF3A3B3D : 0xFFD8DADA;
    }

    public static int trackColor(Context context) {
        if (isAmoled(context)) {
            return 0xFF343434;
        }
        return isNight(context) ? 0xFF3F4241 : 0xFFC8CFCD;
    }

    public static int tabInactive(Context context) {
        return isNight(context) ? 0xFF9A9A9A : 0xFF8A8A8A;
    }

    public static int danger(Context context) {
        return isNight(context) ? 0xFFFF8A8A : 0xFFB23B3B;
    }

    public static int playerIcon(Context context) {
        return isNight(context) ? 0xFFFFFFFF : 0xFF212121;
    }

    public static int ok(Context context) {
        return isNight(context) ? 0xFF7BD8AE : 0xFF2E7D5B;
    }
}
