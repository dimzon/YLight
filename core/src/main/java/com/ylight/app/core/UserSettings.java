package com.ylight.app.core;

/**
 * User preferences the data layer consumes. Implemented by the app's storage
 * (SharedPreferences) at the composition root; UI only writes stored values
 * and never calls into the network/data classes directly. Pure Java so the
 * logic stays JVM-testable.
 */
public interface UserSettings {

    int QUALITY_HIGH = 0;
    int QUALITY_MEDIUM = 1;
    int QUALITY_LOW = 2;

    /** Network stack: plain system networking, no app-level proxy or bypass. */
    int NETWORK_SYSTEM = 0;
    /** YouTube Music access without restrictions (DoH + ClientHello tricks); the default. */
    int NETWORK_TRICKS = 1;
    /** Everything through an HTTP CONNECT proxy. */
    int NETWORK_HTTP = 2;
    /** Everything through a SOCKS proxy. */
    int NETWORK_SOCKS = 3;

    /** How the app reaches the network; see the NETWORK_* constants. */
    default int networkMode() {
        return NETWORK_TRICKS;
    }

    /** Proxy endpoint for NETWORK_HTTP / NETWORK_SOCKS. */
    default String proxyHost() {
        return "";
    }

    default String proxyPort() {
        return "";
    }

    /** Download container: M4A/AAC with ilst tags, or MKA/Opus in Matroska. */
    int DOWNLOAD_M4A = 0;
    int DOWNLOAD_MKA = 1;

    /** Effective quality for the current network (see qualityWifi/Mobile). */
    int audioQuality();

    int qualityWifi();

    int qualityMobile();

    int downloadFormat();

    /** Hard limit for the automatic cache; 0 disables it. */
    long cacheLimitBytes();

    boolean autoCacheEnabled();

    /** Allow automatic caching while on a cellular network. */
    boolean cacheOnMobile();

    /** Report plays to the YouTube account (server-side watch history). */
    boolean watchHistoryEnabled();

    /** Append radio-similar tracks to the queue on normal playback. */
    default boolean radioSeedEnabled() {
        return true;
    }

    UserSettings DEFAULTS = new UserSettings() {
        @Override
        public int audioQuality() {
            return QUALITY_HIGH;
        }

        @Override
        public int qualityWifi() {
            return QUALITY_HIGH;
        }

        @Override
        public int qualityMobile() {
            return QUALITY_HIGH;
        }

        @Override
        public int downloadFormat() {
            return DOWNLOAD_M4A;
        }

        @Override
        public long cacheLimitBytes() {
            return 4L * 1024 * 1024 * 1024;
        }

        @Override
        public boolean autoCacheEnabled() {
            return true;
        }

        @Override
        public boolean cacheOnMobile() {
            return false;
        }

        @Override
        public boolean watchHistoryEnabled() {
            return false;
        }
    };
}
