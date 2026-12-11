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
}
