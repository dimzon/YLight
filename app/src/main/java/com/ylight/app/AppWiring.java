package com.ylight.app;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;

import com.ylight.app.core.Storage;
import com.ylight.app.core.YLog;
import com.ylight.app.data.SqliteStore;
import com.ylight.app.innertube.LoginManager;
import com.ylight.app.library.LibraryProvider;
import com.ylight.app.library.LibraryRepository;
import com.ylight.app.search.SearchHistoryRepository;

/** Wires the pure-Java core to Android facilities (logging, storage). */
public final class AppWiring {

    private static final String KEY_YOUTUBE_HISTORY = "youtube_history_enabled";
    private static final String KEY_AUDIO_QUALITY = "audio_quality";
    private static final String KEY_DOWNLOAD_FORMAT = "download_format";
    private static final String KEY_THEME_MODE = "theme_mode";

    /**
     * WebView-backed BotGuard PoToken provider (isolated in potweb).
     * Set false to disable the feature; delete the package + asset and the
     * install call below to remove it completely.
     */
    private static final boolean ENABLE_PO_TOKEN = true;

    /** The data layer reads preferences through this interface only. */
    private static final com.ylight.app.core.UserSettings CORE_SETTINGS =
            new com.ylight.app.core.UserSettings() {
                @Override
                public int audioQuality() {
                    return AppWiring.audioQuality();
                }

                @Override
                public int downloadFormat() {
                    return AppWiring.downloadFormat();
                }

                @Override
                public boolean watchHistoryEnabled() {
                    return AppWiring.isYoutubeHistoryEnabled();
                }
            };

    private static volatile boolean initialized;
    private static SqliteStore store;
    private static LibraryRepository library;
    private static SharedPreferences settings;
    private static SearchHistoryRepository searchHistory;

    private AppWiring() {
    }

    public static void init(Context context) {
        if (initialized) {
            return;
        }
        initialized = true;

        YLog.setSink(new YLog.Sink() {
            @Override
            public void i(String tag, String message) {
                Log.i(tag, message);
            }

            @Override
            public void w(String tag, String message) {
                Log.w(tag, message);
            }

            @Override
            public void w(String tag, String message, Throwable throwable) {
                Log.w(tag, message, throwable);
            }

            @Override
            public void d(String tag, String message) {
                Log.d(tag, message);
            }

            @Override
            public void e(String tag, String message) {
                Log.e(tag, message);
            }
        });

        LoginManager.init(new PrefsStorage(
                context.getApplicationContext()
                        .getSharedPreferences("ylight_auth", Context.MODE_PRIVATE)));

        store = new SqliteStore(context.getApplicationContext());
        library = store;
        LibraryProvider.set(library);

        settings = context.getApplicationContext()
                .getSharedPreferences("ylight_settings", Context.MODE_PRIVATE);
        searchHistory = store;
        com.ylight.app.core.UserSettingsStore.set(CORE_SETTINGS);
        if (ENABLE_PO_TOKEN) {
            com.ylight.app.potweb.WebViewPoToken.install(context.getApplicationContext());
        }
        resetStealthOnNetworkChange(context.getApplicationContext());
    }

    public static LibraryRepository library() {
        return library;
    }

    public static SearchHistoryRepository searchHistory() {
        return searchHistory;
    }

    /**
     * Whether plays are reported to the YouTube account (server-side history).
     * Local "Recently played" is kept regardless of this flag.
     */
    public static boolean isYoutubeHistoryEnabled() {
        return settings != null && settings.getBoolean(KEY_YOUTUBE_HISTORY, false);
    }

    public static void setYoutubeHistoryEnabled(boolean value) {
        if (settings != null) {
            settings.edit().putBoolean(KEY_YOUTUBE_HISTORY, value).apply();
        }
    }

    /** 0 = high, 1 = medium, 2 = low (playback only; downloads stay best). */
    public static int audioQuality() {
        return settings != null ? settings.getInt(KEY_AUDIO_QUALITY, 0) : 0;
    }

    public static void setAudioQuality(int quality) {
        if (settings != null) {
            settings.edit().putInt(KEY_AUDIO_QUALITY, quality).apply();
        }

    }

    /** 0 = M4A/AAC, 1 = MKA/Opus (Matroska with tags + cover). */
    public static int downloadFormat() {
        return settings != null ? settings.getInt(KEY_DOWNLOAD_FORMAT, 0) : 0;
    }

    public static void setDownloadFormat(int format) {
        if (settings != null) {
            settings.edit().putInt(KEY_DOWNLOAD_FORMAT, format).apply();
        }

    }

    /** 0 = follow system, 1 = light, 2 = dark. */
    public static int themeMode() {
        return settings != null ? settings.getInt(KEY_THEME_MODE, 0) : 0;
    }

    public static void setThemeMode(int mode) {
        if (settings != null) {
            settings.edit().putInt(KEY_THEME_MODE, mode).apply();
        }
    }

    /**
     * Automatic stealth (Rutorushka-style): start each network on the direct
     * path and let InnerTube promote KVN after the first failure.
     */
    private static void resetStealthOnNetworkChange(Context context) {
        try {
            android.net.ConnectivityManager manager =
                    (android.net.ConnectivityManager) context.getSystemService(
                            Context.CONNECTIVITY_SERVICE);
            if (manager != null) {
                manager.registerDefaultNetworkCallback(
                        new android.net.ConnectivityManager.NetworkCallback() {
                            @Override
                            public void onAvailable(android.net.Network network) {
                                com.ylight.app.innertube.InnerTube.get().resetStealth();
                            }
                        });
            }
        } catch (Exception e) {
            Log.w("AppWiring", "network callback unavailable: " + e);
        }
    }

    private static final class PrefsStorage implements Storage {
        private final SharedPreferences prefs;

        PrefsStorage(SharedPreferences prefs) {
            this.prefs = prefs;
        }

        @Override
        public String get(String key) {
            return prefs.getString(key, null);
        }

        @Override
        public void put(String key, String value) {
            prefs.edit().putString(key, value).apply();
        }

        @Override
        public void remove(String key) {
            prefs.edit().remove(key).apply();
        }
    }
}
