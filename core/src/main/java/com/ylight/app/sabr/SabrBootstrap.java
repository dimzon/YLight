package com.ylight.app.sabr;

/** Everything needed to open one SABR (UMP) streaming session for audio. */
public final class SabrBootstrap {

    /** itag + lastModified + xtags identity of a stream format. */
    public static final class FormatId {
        public final int itag;
        public final long lastModified;
        public final String xtags;

        public FormatId(int itag, long lastModified, String xtags) {
            this.itag = itag;
            this.lastModified = lastModified;
            this.xtags = xtags;
        }
    }

    public final String videoId;
    public final String serverAbrStreamingUrl;
    public final byte[] videoPlaybackUstreamerConfig;
    public final int clientNameId;
    public final String clientVersion;
    public final String userAgent;
    public final String origin;
    public final FormatId audioFormat;
    public final FormatId videoFormat;
    public final int videoHeight;
    public final String audioTrackId;
    public final boolean isDrc;
    /** Audio bitrate: the bandwidth estimate of the ABR request. */
    public final long audioBitrate;
    public final long durationMs;
    /** The player response explicitly identifies this as on-demand media. */
    public final boolean knownVod;
    public final String mimeType;
    /** File extension for the buffered track ("webm" for Opus, "m4a" otherwise). */
    public final String fileExtension;
    /** Visitor this SABR session was created for (empty when unknown). */
    public final String visitorData;
    /** BotGuard PoToken bytes for {@link #visitorData}; null = unattested. */
    public final byte[] poToken;
    /**
     * Music sessions are audio-only: the reference never names a video format
     * in them (no selected or preferred video ids, no discard range), and the
     * attested server rejects a request that does.
     */
    public boolean audioOnly = true;

    public SabrBootstrap(String videoId, String serverAbrStreamingUrl,
                         byte[] videoPlaybackUstreamerConfig, int clientNameId,
                         String clientVersion, String userAgent, String origin,
                         FormatId audioFormat, FormatId videoFormat, int videoHeight,
                         String audioTrackId, boolean isDrc, long audioBitrate,
                         long durationMs,
                         String mimeType, String visitorData, byte[] poToken) {
        this(videoId, serverAbrStreamingUrl, videoPlaybackUstreamerConfig, clientNameId,
                clientVersion, userAgent, origin, audioFormat, videoFormat, videoHeight,
                audioTrackId, isDrc, audioBitrate, durationMs, mimeType, visitorData, poToken,
                false);
    }

    public SabrBootstrap(String videoId, String serverAbrStreamingUrl,
                         byte[] videoPlaybackUstreamerConfig, int clientNameId,
                         String clientVersion, String userAgent, String origin,
                         FormatId audioFormat, FormatId videoFormat, int videoHeight,
                         String audioTrackId, boolean isDrc, long audioBitrate,
                         long durationMs, String mimeType, String visitorData, byte[] poToken,
                         boolean knownVod) {
        this.videoId = videoId;
        this.serverAbrStreamingUrl = serverAbrStreamingUrl;
        this.videoPlaybackUstreamerConfig = videoPlaybackUstreamerConfig;
        this.clientNameId = clientNameId;
        this.clientVersion = clientVersion;
        this.userAgent = userAgent;
        this.origin = origin;
        this.audioFormat = audioFormat;
        this.videoFormat = videoFormat;
        this.videoHeight = videoHeight;
        this.audioTrackId = audioTrackId;
        this.isDrc = isDrc;
        this.audioBitrate = audioBitrate;
        this.durationMs = durationMs;
        this.knownVod = knownVod;
        this.mimeType = mimeType;
        this.fileExtension = mimeType != null && mimeType.contains("webm") ? "webm" : "m4a";
        this.visitorData = visitorData != null ? visitorData : "";
        this.poToken = poToken;
    }
}
