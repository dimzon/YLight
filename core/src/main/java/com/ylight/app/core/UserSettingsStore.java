package com.ylight.app.core;

/**
 * Process-wide holder for the user settings implementation. Wired once by the
 * app's composition root; defaults apply on the JVM and before init.
 */
public final class UserSettingsStore {

    private static volatile UserSettings settings = UserSettings.DEFAULTS;

    private UserSettingsStore() {
    }

    public static void set(UserSettings value) {
        settings = value != null ? value : UserSettings.DEFAULTS;
    }

    public static UserSettings get() {
        return settings;
    }
}
