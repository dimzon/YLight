package com.ylight.app.innertube;

/**
 * InnerTube client identities. Data mirrors yt-dlp's public client table
 * (December 2026): android_vr / android / ios still serve direct googlevideo
 * URLs without a po_token, so they come first for playback; WEB_REMIX is the
 * YouTube Music identity used for search/browse/next.
 */
public final class InnerTubeClients {

    /** Immutable InnerTube client description. */
    public static final class Client {
        public final String key;            // internal id
        public final String clientName;     // InnerTube context clientName
        public final String clientVersion;  // InnerTube context clientVersion
        public final String userAgent;      // null = OkHttp default
        public final String host;           // API host
        public final String clientIndex;    // X-YouTube-Client-Name, null = omit
        public final Integer androidSdkVersion;
        public final String deviceModel;
        public final int clientId;          // numeric client id used by SABR requests

        Client(String key, String clientName, String clientVersion, String userAgent,
               String host, String clientIndex, Integer androidSdkVersion, String deviceModel,
               int clientId) {
            this.key = key;
            this.clientName = clientName;
            this.clientVersion = clientVersion;
            this.userAgent = userAgent;
            this.host = host;
            this.clientIndex = clientIndex;
            this.androidSdkVersion = androidSdkVersion;
            this.deviceModel = deviceModel;
            this.clientId = clientId;
        }
    }

    public static final Client ANDROID_VR = new Client(
            "ANDROID_VR", "ANDROID_VR", "1.65.10",
            "com.google.android.apps.youtube.vr.oculus/1.65.10 (Linux; U; Android 12L; eureka-user Build/MR1.211001.001; gzip)",
            "youtubei.googleapis.com", "28", 32, "Quest 3", 28);

    public static final Client ANDROID = new Client(
            "ANDROID", "ANDROID", "21.26.364",
            "com.google.android.youtube/21.26.364 (Linux; U; Android 11) gzip",
            "youtubei.googleapis.com", "3", 30, null, 3);

    public static final Client IOS = new Client(
            "IOS", "IOS", "21.26.4",
            "com.google.ios.youtube/21.26.4 (iPhone16,2; U; CPU iOS 18_3_2 like Mac OS X;)",
            "youtubei.googleapis.com", "5", null, "iPhone16,2", 5);

    public static final Client WEB_REMIX = new Client(
            "WEB_REMIX", "WEB_REMIX", "1.20260707.12.00",
            "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/131.0.0.0 Safari/537.36",
            "music.youtube.com", "67", null, null, 67);

    /** Web client for anonymous web endpoints. */
    public static final Client WEB = new Client(
            "WEB", "WEB", "2.20260708.00.00",
            "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/131.0.0.0 Safari/537.36",
            "www.youtube.com", "1", null, null, 1);

    /**
     * The exact web client SmartTube uses for its second player request: the
     * same version and user agent it sends, so the headers match the body.
     */
    public static final Client WEB_PLAYER = new Client(
            "WEB", "WEB", "2.20260907.06.00",
            "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/124.0.0.0 Safari/537.36",
            "www.youtube.com", "1", null, null, 1);

    /**
     * TV client for authenticated requests: bearer tokens work with TV
     * clients (web clients expect SAPISIDHASH cookies). Same UA/Referer pair
     * SmartTube uses.
     */
    public static final Client TVHTML5 = new Client(
            "TVHTML5", "TVHTML5", "7.20260901.15.00",
            "Mozilla/5.0 (Linux armeabi-v7a; Android 7.1.2; Fire OS 6.0) Cobalt/22.lts.3.306369-gold (unlike Gecko) v8/8.8.278.8-jit gles Starboard/13, Amazon_ATV_mediatek8695_2019/NS6294 (Amazon, AFTMM, Wireless) com.amazon.firetv.youtube/22.3.r2.v66.0",
            "www.youtube.com", "7", null, null, 7);

    /**
     * Old embedded TV client: the only one that still serves full SABR
     * streams without BotGuard attestation (SmartTube's current playback
     * client; observed on a fresh guest install, 2026-12).
     */
    public static final Client TVHTML5_SIMPLY = new Client(
            "TVHTML5_SIMPLY", "TVHTML5_SIMPLY", "1.0",
            "Mozilla/5.0 (Linux armeabi-v7a; Android 7.1.2; Fire OS 6.0) Cobalt/22.lts.3.306369-gold (unlike Gecko) v8/8.8.278.8-jit gles Starboard/13, Amazon_ATV_mediatek8695_2019/NS6294 (Amazon, AFTMM, Wireless) com.amazon.firetv.youtube/22.3.r2.v66.0",
            "www.youtube.com", "74", null, null, 74);

    /**
     * Embedded TV player client: unlike TVHTML5 it accepts the TV bearer on
     * playlist/create and playlist/delete (verified on the wire; the same
     * identity ytnative uses for those two endpoints).
     */
    public static final Client TVHTML5_EMBEDDED = new Client(
            "TVHTML5_EMBEDDED", "TVHTML5_SIMPLY_EMBEDDED_PLAYER", "2.0",
            "Mozilla/5.0 (ChromiumStylePlatform) Cobalt/25.lts.30.1034943-gold (unlike Gecko), Unknown_TV_Unknown_0/Unknown (Unknown, Unknown)",
            "www.youtube.com", "85", null, null, 85);

    /** iOS YouTube Producer: SABR responses carry no attestation status. */
    public static final Client IOS_PRODUCER = new Client(
            "IOS_PRODUCER", "IOS_PRODUCER", "0.147.945",
            "com.google.ios.youtubeproducer/0.147.945 (iPhone16,2; U; CPU iOS 18_3_2 like Mac OS X;)",
            "youtubei.googleapis.com", "92", null, "iPhone16,2", 92);

    /** Fallback order for playback extraction (direct URL, then SABR). */
    public static final Client[] PLAYBACK_ORDER = { IOS_PRODUCER, IOS, ANDROID_VR, WEB_REMIX };

    /**
     * Direct-URL order for cache downloads: ANDROID_VR is left out because
     * its googlevideo URLs answer 403 with our headers, while ANDROID serves
     * both containers (including Opus/WebM) with direct URLs.
     */
    public static final Client[] CACHE_DIRECT_ORDER = { IOS_PRODUCER, IOS, ANDROID, WEB_REMIX };

    /** Identity for YouTube Music data APIs (search/browse/next). */
    public static final Client MUSIC = WEB_REMIX;

    /** Client by its diagnostic key, or null. */
    public static Client byKey(String key) {
        Client[] all = { IOS_PRODUCER, IOS, ANDROID, ANDROID_VR, WEB_REMIX,
                WEB, WEB_PLAYER, TVHTML5, TVHTML5_SIMPLY, TVHTML5_EMBEDDED };
        for (Client client : all) {
            if (client.key.equals(key)) {
                return client;
            }
        }
        return null;
    }

    private InnerTubeClients() {
    }
}
