package com.ylight.app;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;

import com.ylight.app.cache.CacheManager;
import com.ylight.app.cache.CacheProvider;
import com.ylight.app.cache.NetworkQuality;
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
    private static final String KEY_QUALITY_WIFI = "quality_wifi";
    private static final String KEY_QUALITY_MOBILE = "quality_mobile";
    private static final String KEY_DOWNLOAD_FORMAT = "download_format";
    private static final String KEY_ORIENTATION_MODE = "orientation_mode";
    private static final String KEY_AUDIO_FOCUS_MODE = "audio_focus_mode";
    private static final String KEY_FONT_MODE = "font_mode";
    private static final String KEY_VIZ_OVERLAY = "viz_overlay_enabled";
    private static final String KEY_VIZ_MODE = "viz_mode";
    private static final String KEY_VIZ_BLOOM = "viz_bloom";
    private static final String KEY_VIZ_PALETTE = "viz_palette";
    private static final String KEY_VIZ_PALETTE_SEED = "viz_palette_seed";
    private static final String KEY_VIZ_STYLES = "viz_styles";
    private static final String KEY_CACHE_LIMIT = "cache_limit_bytes";
    private static final String KEY_AUTO_CACHE = "auto_cache";
    private static final String KEY_CACHE_ON_MOBILE = "cache_on_mobile";
    private static final String KEY_THEME_MODE = "theme_mode";
    private static final String KEY_ACCENT_COLOR = "accent_color";
    private static final String KEY_ACCENT_CUSTOM = "accent_color_custom";
    private static final String KEY_NETWORK_MODE = "network_mode";
    private static final String KEY_PROXY_HOST = "proxy_host";
    private static final String KEY_PROXY_PORT = "proxy_port";
    private static final String KEY_RADIO_SEED = "radio_seed_enabled";
    private static final String KEY_PLAYER_INFO = "player_info_overlay";
    private static final String KEY_CONFIRM_PLAY = "confirm_play";
    private static final String KEY_MUSIC_ONLY_FILTER = "music_only_filter";
    private static final String KEY_LYRICS_YTM_FIRST = "lyrics_ytm_first";
    private static final String KEY_NORMALIZE_MODE = "normalize_mode";

    private static final long DEFAULT_CACHE_LIMIT = 4L * 1024 * 1024 * 1024;

    /**
     * WebView-backed BotGuard PoToken provider (isolated in potweb).
     * Set false to disable the feature; delete the package + asset and the
     * install call below to remove it completely.
     */
    private static final boolean ENABLE_PO_TOKEN = true;

    /**
     * Run the TV player's n transform in Rhino (pure Java) instead of an
     * offscreen WebView. Rhino needs the ES5 "ias-tcl" player variant.
     */
    private static final boolean USE_RHINO_N_RUNTIME = false;

    /** The data layer reads preferences through this interface only. */
    private static final com.ylight.app.core.UserSettings CORE_SETTINGS =
            new com.ylight.app.core.UserSettings() {
                @Override
                public int audioQuality() {
                    return AppWiring.audioQuality();
                }

                @Override
                public int qualityWifi() {
                    return AppWiring.qualityWifi();
                }

                @Override
                public int qualityMobile() {
                    return AppWiring.qualityMobile();
                }

                @Override
                public int downloadFormat() {
                    return AppWiring.downloadFormat();
                }

                @Override
                public long cacheLimitBytes() {
                    return AppWiring.cacheLimitBytes();
                }

                @Override
                public boolean autoCacheEnabled() {
                    return AppWiring.autoCacheEnabled();
                }

                @Override
                public boolean cacheOnMobile() {
                    return AppWiring.cacheOnMobile();
                }

                @Override
                public boolean watchHistoryEnabled() {
                    return AppWiring.isYoutubeHistoryEnabled();
                }

                @Override
                public boolean radioSeedEnabled() {
                    return AppWiring.radioSeedEnabled();
                }

                @Override
                public int networkMode() {
                    return AppWiring.networkMode();
                }

                @Override
                public String proxyHost() {
                    return AppWiring.proxyHost();
                }

                @Override
                public String proxyPort() {
                    return AppWiring.proxyPort();
                }
            };

    private static volatile boolean initialized;
    private static SqliteStore store;
    private static LibraryRepository library;
    private static com.ylight.app.player.DownloadedLibrary downloadedLibrary;
    private static SharedPreferences settings;
    private static com.ylight.app.player.DspController dsp;
    private static com.ylight.app.player.VizSettings vizSettings;
    private static SearchHistoryRepository searchHistory;
    private static Context appContext;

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

        appContext = context.getApplicationContext();
        dsp = new com.ylight.app.player.DspController(appContext);
        store = new SqliteStore(appContext);
        library = store;
        LibraryProvider.set(library);
        CacheProvider.set(store);

        settings = appContext.getSharedPreferences("ylight_settings",
                Context.MODE_PRIVATE);
        vizSettings = null;
        migrateQualitySettings();
        applyProxy();
        installCookieStore(appContext);
        searchHistory = store;
        com.ylight.app.core.UserSettingsStore.set(CORE_SETTINGS);
        CacheManager.init(appContext);
        com.ylight.app.scrobble.Scrobbler.init(appContext);
        // Any scrobbles queued while offline go out on startup.
        com.ylight.app.scrobble.Scrobbler.get().flushQueue();
        downloadedLibrary = new com.ylight.app.player.DownloadedLibrary(appContext);
        downloadedLibrary.init();
        if (ENABLE_PO_TOKEN) {
            // The TV player's own n transform.
            if (USE_RHINO_N_RUNTIME) {
                com.ylight.app.innertube.TvPlayerExtras.setPlayerVariant(
                        com.ylight.app.innertube.TvPlayerExtras.VARIANT_TCL_IAS);
                com.ylight.app.innertube.TvPlayerExtras.setMediaUrlProcessor(
                        new com.ylight.app.player.RhinoTvPlayerRuntime(context.getApplicationContext()));
            } else {
                com.ylight.app.innertube.TvPlayerExtras.setMediaUrlProcessor(
                        new com.ylight.app.player.TvPlayerRuntime(context.getApplicationContext()));
            }
            com.ylight.app.potweb.WebViewPoToken.install(context.getApplicationContext());
        }
        resetStealthOnNetworkChange(context.getApplicationContext());
    }

    public static LibraryRepository library() {
        return library;
    }

    public static com.ylight.app.player.DownloadedLibrary downloaded() {
        return downloadedLibrary;
    }

    /** Process-wide DSP settings controller. */
    public static com.ylight.app.player.DspController dsp() {
        return dsp;
    }

    // ----------------------------------------------------------------- proxy

    /** Cookies of the YouTube session, kept between runs (SharedPreferences). */
    private static void installCookieStore(final Context context) {
        final SharedPreferences prefs = context
                .getSharedPreferences("ylight_cookies", Context.MODE_PRIVATE);
        com.ylight.app.innertube.CookieStore.get().install(
                new com.ylight.app.innertube.CookieStore.Persistence() {
                    @Override
                    public byte[] load() {
                        String value = prefs.getString("jar", null);
                        if (value == null || value.isEmpty()) {
                            return null;
                        }
                        return android.util.Base64.decode(value, android.util.Base64.NO_WRAP);
                    }

                    @Override
                    public void save(byte[] data) {
                        prefs.edit().putString("jar",
                                android.util.Base64.encodeToString(data,
                                        android.util.Base64.NO_WRAP)).apply();
                    }
                });
    }

    /**
     * Network mode: 0 system (plain networking, no proxy, no bypass),
     * 1 tricks (YouTube Music access without restrictions; the default),
     * 2 HTTP proxy, 3 SOCKS proxy.
     */
    public static int networkMode() {
        if (settings == null) {
            return com.ylight.app.core.UserSettings.NETWORK_TRICKS;
        }
        return settings.getInt(KEY_NETWORK_MODE,
                com.ylight.app.core.UserSettings.NETWORK_TRICKS);
    }

    public static boolean isProxyMode() {
        int mode = networkMode();
        return mode == com.ylight.app.core.UserSettings.NETWORK_HTTP
                || mode == com.ylight.app.core.UserSettings.NETWORK_SOCKS;
    }

    /** Kept for callers that only care whether some proxy is selected. */
    public static boolean isProxyEnabled() {
        return isProxyMode();
    }

    public static String proxyHost() {
        return settings != null ? settings.getString(KEY_PROXY_HOST, "") : "";
    }

    public static String proxyPort() {
        return settings != null ? settings.getString(KEY_PROXY_PORT, "") : "";
    }

    /**
     * Selects the network mode; host/port are only meaningful for the proxy
     * modes and are kept when switching to them. Clients are dropped so the
     * next request rebuilds them with the new mode.
     */
    public static void setNetworkMode(int mode, String host, String port) {
        if (settings == null) {
            return;
        }
        android.content.SharedPreferences.Editor editor = settings.edit()
                .putInt(KEY_NETWORK_MODE, mode);
        if (host != null) {
            editor.putString(KEY_PROXY_HOST, host.trim());
        }
        if (port != null) {
            editor.putString(KEY_PROXY_PORT, port.trim());
        }
        editor.apply();
        applyProxy();
        com.ylight.app.net.YouTubeHttp.reset();
        com.ylight.app.innertube.InnerTube.reset();
        Log.i("AppWiring", "network mode=" + mode + " " + proxyHost() + ":" + proxyPort());
    }

    /** Legacy entry point kept for the old proxy dialog. */
    public static void setProxy(boolean enabled, String host, String port) {
        setNetworkMode(enabled
                        ? com.ylight.app.core.UserSettings.NETWORK_HTTP
                        : com.ylight.app.core.UserSettings.NETWORK_SYSTEM,
                host, port);
    }

    /**
     * Mirrors the selection into the Java system properties for legacy code
     * paths (the debug download activity). The app clients read the settings
     * directly, not these properties.
     */
    private static void applyProxy() {
        int mode = networkMode();
        boolean http = mode == com.ylight.app.core.UserSettings.NETWORK_HTTP;
        boolean socks = mode == com.ylight.app.core.UserSettings.NETWORK_SOCKS;
        String host = proxyHost();
        String port = proxyPort();
        if ((http || socks) && !host.isEmpty() && !port.isEmpty()) {
            if (http) {
                System.setProperty("http.proxyHost", host);
                System.setProperty("http.proxyPort", port);
                System.setProperty("https.proxyHost", host);
                System.setProperty("https.proxyPort", port);
            } else {
                System.clearProperty("http.proxyHost");
                System.clearProperty("http.proxyPort");
                System.clearProperty("https.proxyHost");
                System.clearProperty("https.proxyPort");
            }
            if (socks) {
                System.setProperty("socksProxyHost", host);
                System.setProperty("socksProxyPort", port);
            } else {
                System.clearProperty("socksProxyHost");
                System.clearProperty("socksProxyPort");
            }
        } else {
            System.clearProperty("http.proxyHost");
            System.clearProperty("http.proxyPort");
            System.clearProperty("https.proxyHost");
            System.clearProperty("https.proxyPort");
            System.clearProperty("socksProxyHost");
            System.clearProperty("socksProxyPort");
        }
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

    /** Effective quality for the active network (playback and auto cache). */
    public static int audioQuality() {
        return NetworkQuality.tier(appContext);
    }

    /** 0 = high, 1 = medium, 2 = low. */
    public static int qualityWifi() {
        return cleanQuality(settings != null
                ? settings.getInt(KEY_QUALITY_WIFI, 0) : 0);
    }

    public static void setQualityWifi(int quality) {
        if (settings != null) {
            settings.edit().putInt(KEY_QUALITY_WIFI, cleanQuality(quality)).apply();
        }
    }

    public static int qualityMobile() {
        return cleanQuality(settings != null
                ? settings.getInt(KEY_QUALITY_MOBILE, 0) : 0);
    }

    public static void setQualityMobile(int quality) {
        if (settings != null) {
            settings.edit().putInt(KEY_QUALITY_MOBILE, cleanQuality(quality)).apply();
        }
    }

    private static int cleanQuality(int quality) {
        return quality == 1 || quality == 2 ? quality : 0;
    }

    /** Global screen-orientation mode index (see {@link #applyOrientation}). */
    public static int orientationMode() {
        return settings != null
                ? Math.max(0, Math.min(10, settings.getInt(KEY_ORIENTATION_MODE, 0)))
                : 0;
    }

    /** Audio focus policy: 0 pause on loss, 1 duck on loss, 2 ignore focus. */
    public static int audioFocusMode() {
        return settings != null
                ? Math.max(0, Math.min(2, settings.getInt(KEY_AUDIO_FOCUS_MODE, 0)))
                : 0;
    }

    public static void setAudioFocusMode(int mode) {
        if (settings != null) {
            settings.edit().putInt(KEY_AUDIO_FOCUS_MODE,
                    Math.max(0, Math.min(2, mode))).apply();
        }
    }

    /** UI font: 0 system, 1 Play, 2 PT Sans Narrow. See {@link Themes}. */
    public static int fontMode() {
        return settings != null
                ? Math.max(0, Math.min(2, settings.getInt(KEY_FONT_MODE, 0)))
                : 0;
    }

    /** Font mode read straight from persisted prefs, for theme selection in onCreate. */
    public static int fontModeFromDisk(android.content.Context context) {
        try {
            return Math.max(0, Math.min(2, context.getSharedPreferences(
                    "ylight_settings", android.content.Context.MODE_PRIVATE)
                    .getInt(KEY_FONT_MODE, 0)));
        } catch (RuntimeException e) {
            return 0;
        }
    }

    public static void setFontMode(int mode) {
        if (settings != null) {
            settings.edit().putInt(KEY_FONT_MODE,
                    Math.max(0, Math.min(2, mode))).apply();
        }
    }

    public static void setOrientationMode(int mode) {
        if (settings != null) {
            settings.edit().putInt(KEY_ORIENTATION_MODE,
                    Math.max(0, Math.min(10, mode))).apply();
        }
    }

    /** Index order: 0 auto, 1 portrait, 2 landscape, 3 reverse portrait,
     *  4 reverse landscape, 5 sensor, 6 sensor portrait,
     *  7 sensor landscape, 8 full sensor, 9 user, 10 locked. */
    public static void applyOrientation(android.app.Activity activity) {
        if (activity == null) {
            return;
        }
        int constant;
        switch (orientationMode()) {
            case 1:
                constant = android.content.pm.ActivityInfo.SCREEN_ORIENTATION_PORTRAIT;
                break;
            case 2:
                constant = android.content.pm.ActivityInfo.SCREEN_ORIENTATION_LANDSCAPE;
                break;
            case 3:
                constant = android.content.pm.ActivityInfo.SCREEN_ORIENTATION_REVERSE_PORTRAIT;
                break;
            case 4:
                constant = android.content.pm.ActivityInfo.SCREEN_ORIENTATION_REVERSE_LANDSCAPE;
                break;
            case 5:
                constant = android.content.pm.ActivityInfo.SCREEN_ORIENTATION_SENSOR;
                break;
            case 6:
                constant = android.content.pm.ActivityInfo.SCREEN_ORIENTATION_SENSOR_PORTRAIT;
                break;
            case 7:
                constant = android.content.pm.ActivityInfo.SCREEN_ORIENTATION_SENSOR_LANDSCAPE;
                break;
            case 8:
                constant = android.content.pm.ActivityInfo.SCREEN_ORIENTATION_FULL_SENSOR;
                break;
            case 9:
                constant = android.content.pm.ActivityInfo.SCREEN_ORIENTATION_USER;
                break;
            case 10:
                constant = android.content.pm.ActivityInfo.SCREEN_ORIENTATION_LOCKED;
                break;
            default:
                constant = android.content.pm.ActivityInfo.SCREEN_ORIENTATION_UNSPECIFIED;
                break;
        }
        activity.setRequestedOrientation(constant);
    }

    /** Automatic cache limit in bytes; 0 disables the cache. */
    public static long cacheLimitBytes() {
        return settings != null
                ? settings.getLong(KEY_CACHE_LIMIT, DEFAULT_CACHE_LIMIT)
                : DEFAULT_CACHE_LIMIT;
    }

    public static void setCacheLimitBytes(long bytes) {
        if (settings != null) {
            settings.edit().putLong(KEY_CACHE_LIMIT, Math.max(0, bytes)).apply();
        }
    }

    public static boolean autoCacheEnabled() {
        return settings == null || settings.getBoolean(KEY_AUTO_CACHE, true);
    }

    public static void setAutoCacheEnabled(boolean enabled) {
        if (settings != null) {
            settings.edit().putBoolean(KEY_AUTO_CACHE, enabled).apply();
        }
    }

    public static boolean cacheOnMobile() {
        return settings != null && settings.getBoolean(KEY_CACHE_ON_MOBILE, false);
    }

    public static void setCacheOnMobile(boolean enabled) {
        if (settings != null) {
            settings.edit().putBoolean(KEY_CACHE_ON_MOBILE, enabled).apply();
        }
    }

    public static boolean radioSeedEnabled() {
        return settings == null || settings.getBoolean(KEY_RADIO_SEED, true);
    }

    public static void setRadioSeedEnabled(boolean enabled) {
        if (settings != null) {
            settings.edit().putBoolean(KEY_RADIO_SEED, enabled).apply();
        }
    }

    public static boolean playerInfoEnabled() {
        return settings != null && settings.getBoolean(KEY_PLAYER_INFO, false);
    }

    public static boolean confirmPlayEnabled() {
        return settings == null || settings.getBoolean(KEY_CONFIRM_PLAY, true);
    }

    public static void setConfirmPlayEnabled(boolean value) {
        if (settings != null) {
            settings.edit().putBoolean(KEY_CONFIRM_PLAY, value).apply();
        }
    }

    /**
     * Music-only display filter for search, home and account library
     * sections. On by default; downloads and local playlists are exempt.
     */
    public static boolean musicOnlyEnabled() {
        return settings == null || settings.getBoolean(KEY_MUSIC_ONLY_FILTER, true);
    }

    public static void setMusicOnlyEnabled(boolean value) {
        if (settings != null) {
            settings.edit().putBoolean(KEY_MUSIC_ONLY_FILTER, value).apply();
        }
    }

    /**
     * Lyrics source order: when on (the default), YouTube Music's own Lyrics
     * tab is tried first - it is always this videoId's own text, while LRCLIB
     * matches by title and can return another song. When off, LRCLIB's synced
     * (timed) document wins for the line highlight, YTM is the fallback.
     */
    public static boolean lyricsYtmFirst() {
        return settings == null || settings.getBoolean(KEY_LYRICS_YTM_FIRST, true);
    }

    public static void setLyricsYtmFirst(boolean value) {
        if (settings != null) {
            settings.edit().putBoolean(KEY_LYRICS_YTM_FIRST, value).apply();
        }
    }

    /**
     * Stream volume normalization level: Off (default), Loud (-11 LUFS),
     * Normal (-14 LUFS, YouTube's target) or Quiet (-19 LUFS). Applied per
     * track from the loudness YouTube measured in the /player response.
     */
    public static int normalizationMode() {
        return settings != null
                ? com.ylight.app.dsp.LoudnessNormalization.clampMode(
                        settings.getInt(KEY_NORMALIZE_MODE, 0))
                : 0;
    }

    public static void setNormalizationMode(int mode) {
        if (settings != null) {
            settings.edit().putInt(KEY_NORMALIZE_MODE,
                    com.ylight.app.dsp.LoudnessNormalization.clampMode(mode)).apply();
        }
    }

    public static void setPlayerInfoEnabled(boolean enabled) {
        if (settings != null) {
            settings.edit().putBoolean(KEY_PLAYER_INFO, enabled).apply();
        }
    }

    public static boolean vizOverlayEnabled() {
        return settings != null && settings.getBoolean(KEY_VIZ_OVERLAY, false);
    }

    public static void setVizOverlayEnabled(boolean enabled) {
        if (settings != null) {
            settings.edit().putBoolean(KEY_VIZ_OVERLAY, enabled).apply();
        }
    }

    public static synchronized com.ylight.app.player.VizSettings vizSettings() {
        if (vizSettings == null) {
            com.ylight.app.player.VizSettings created = loadVizSettings();
            created.setListener(AppWiring::saveVizSettings);
            vizSettings = created;
        }
        return vizSettings;
    }

    /**
     * Loads saved visualizer settings without any legacy migration. If the
     * saved values are missing/incompatible/unparseable, everything is reset
     * to defaults (Bars, bloom on, palette 0, zero styles).
     */
    private static com.ylight.app.player.VizSettings loadVizSettings() {
        int mode = 0;
        int palette = 0;
        boolean bloom = true;
        long paletteSeed = new java.util.Random().nextLong();
        int styleSlots = com.ylight.app.player.VizMode.maxId() + 1;
        int[] styles = new int[styleSlots];
        if (settings != null) {
            try {
                int savedMode = settings.getInt(KEY_VIZ_MODE, 0);
                if (!com.ylight.app.player.VizMode.isValidId(savedMode)) {
                    return resetVizSettings();
                }
                int savedPalette = settings.getInt(KEY_VIZ_PALETTE, 0);
                if (savedPalette < 0 || savedPalette
                        >= com.ylight.app.player.SpectrumRenderer.PALETTE_NAMES.length) {
                    return resetVizSettings();
                }
                String savedStyles = settings.getString(KEY_VIZ_STYLES, null);
                if (savedStyles != null) {
                    String[] parts = savedStyles.split(",", -1);
                    if (parts.length > styleSlots) {
                        return resetVizSettings();
                    }
                    for (int i = 0; i < parts.length; i++) {
                        int value = Integer.parseInt(parts[i].trim());
                        com.ylight.app.player.VizMode def =
                                com.ylight.app.player.VizMode.byIdOrNull(i);
                        if (def == null) {
                            if (value != 0) {
                                return resetVizSettings();
                            }
                            continue;
                        }
                        if (value < 0 || (def.styleCount() > 0
                                && value >= def.styleCount())) {
                            return resetVizSettings();
                        }
                        styles[i] = def.styleCount() > 0 ? value : 0;
                    }
                }
                mode = savedMode;
                palette = savedPalette;
                bloom = settings.getBoolean(KEY_VIZ_BLOOM, true);
                if (settings.contains(KEY_VIZ_PALETTE_SEED)) {
                    paletteSeed = settings.getLong(KEY_VIZ_PALETTE_SEED, 0L);
                }
            } catch (RuntimeException e) {
                return resetVizSettings();
            }
        }
        com.ylight.app.player.VizSettings created =
                new com.ylight.app.player.VizSettings(mode, styles);
        created.bloom = bloom;
        created.setPalette(palette);
        created.setPaletteSeed(paletteSeed);
        return created;
    }

    private static com.ylight.app.player.VizSettings resetVizSettings() {
        int[] styles = new int[com.ylight.app.player.VizMode.maxId() + 1];
        com.ylight.app.player.VizSettings defaults =
                new com.ylight.app.player.VizSettings(0, styles);
        defaults.bloom = true;
        defaults.setPalette(0);
        saveVizSettings(defaults);
        return defaults;
    }

    private static void saveVizSettings(com.ylight.app.player.VizSettings changed) {
        if (settings == null) {
            return;
        }
        StringBuilder joined = new StringBuilder();
        int[] values = changed.stylesCopy();
        for (int i = 0; i < values.length; i++) {
            if (i > 0) {
                joined.append(',');
            }
            joined.append(values[i]);
        }
        settings.edit()
                .putInt(KEY_VIZ_MODE, changed.mode)
                .putString(KEY_VIZ_STYLES, joined.toString())
                .putBoolean(KEY_VIZ_BLOOM, changed.bloom)
                .putInt(KEY_VIZ_PALETTE, changed.palette)
                .putLong(KEY_VIZ_PALETTE_SEED, changed.paletteSeed())
                .apply();
    }

    public static int vizMode() {
        return vizSettings().mode;
    }

    public static void setVizMode(int mode) {
        vizSettings().setMode(mode);
    }

    /** Old builds had one quality for every network; seed both new keys. */
    private static void migrateQualitySettings() {
        if (settings == null || settings.contains(KEY_QUALITY_WIFI)
                || settings.contains(KEY_QUALITY_MOBILE)) {
            return;
        }
        int legacy = cleanQuality(settings.getInt(KEY_AUDIO_QUALITY, 0));
        settings.edit()
                .putInt(KEY_QUALITY_WIFI, legacy)
                .putInt(KEY_QUALITY_MOBILE, legacy)
                .apply();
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

    /** 0 = follow system, 1 = light, 2 = dark, 3 = AMOLED. */
    public static int themeMode() {
        return settings != null
                ? Themes.clampThemeMode(settings.getInt(KEY_THEME_MODE, 0))
                : 0;
    }

    /**
     * Theme mode read straight from the persisted prefs, for
     * {@code attachBaseContext} — which runs before {@link #init} has
     * opened the settings handle, so {@link #themeMode()} still returns
     * the system default there (the reason a chosen light theme silently
     * rendered dark whenever the box itself was in night mode).
     */
    public static int themeModeFromDisk(Context context) {
        try {
            return Themes.clampThemeMode(context.getSharedPreferences(
                    "ylight_settings", Context.MODE_PRIVATE)
                    .getInt(KEY_THEME_MODE, 0));
        } catch (RuntimeException e) {
            return 0;
        }
    }

    public static void setThemeMode(int mode) {
        if (settings != null) {
            settings.edit().putInt(KEY_THEME_MODE,
                    Themes.clampThemeMode(mode)).apply();
        }
    }

    /** Accent palette index; teal (0) by default. See {@link Themes}. */
    public static int accentIndex() {
        return Themes.clampAccent(
                settings != null ? settings.getInt(KEY_ACCENT_COLOR, 0) : 0);
    }

    /**
     * Accent index read straight from persisted prefs, for activity
     * {@code onCreate} theme selection — which can run before
     * {@link #init} has opened the settings handle (same reason as
     * {@link #themeModeFromDisk}).
     */
    public static int accentIndexFromDisk(Context context) {
        try {
            return Themes.clampAccent(context.getSharedPreferences(
                    "ylight_settings", Context.MODE_PRIVATE)
                    .getInt(KEY_ACCENT_COLOR, 0));
        } catch (RuntimeException e) {
            return 0;
        }
    }

    /** Picks a preset accent and clears any custom color. */
    public static void setAccentIndex(int index) {
        if (settings != null) {
            settings.edit().putInt(KEY_ACCENT_COLOR,
                    Themes.clampAccent(index)).remove(KEY_ACCENT_CUSTOM).apply();
        }
    }

    /** Custom accent base color (RRGGBB), or "" when a preset is active. */
    public static String customAccentHex() {
        if (settings == null) {
            return "";
        }
        return normalizeCustomAccent(settings.getString(KEY_ACCENT_CUSTOM, ""));
    }

    /** Custom accent read straight from persisted prefs (for theme selection). */
    public static String customAccentHexFromDisk(Context context) {
        try {
            return normalizeCustomAccent(context.getSharedPreferences(
                    "ylight_settings", Context.MODE_PRIVATE)
                    .getString(KEY_ACCENT_CUSTOM, ""));
        } catch (RuntimeException e) {
            return "";
        }
    }

    /** Stores a custom accent base color; blank or malformed input is ignored. */
    public static void setCustomAccentHex(String hex) {
        String normalized = Design.normalizeHex(hex);
        if (settings != null && normalized != null) {
            settings.edit().putString(KEY_ACCENT_CUSTOM, normalized).apply();
        }
    }

    private static String normalizeCustomAccent(String raw) {
        String normalized = Design.normalizeHex(raw);
        return normalized == null ? "" : normalized;
    }

    /**
     * Drops the clients on a network change so the next request rebuilds them
     * for the currently selected network mode.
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
                                // A queued scrobble goes out once the network is back.
                                com.ylight.app.scrobble.Scrobbler.get().flushQueue();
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
