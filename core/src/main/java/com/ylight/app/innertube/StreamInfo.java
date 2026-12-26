package com.ylight.app.innertube;

/**
 * A resolved playable audio source: either a direct googlevideo URL or a
 * locally buffered SABR file. No transcoding either way.
 */
public final class StreamInfo {

    public final String videoId;
    /** Direct stream URL, when the client returned one. */
    public final String url;
    /** Local file for buffered tracks. */
    public final String localPath;
    /** Live SABR session parameters, when the source streams through UMP. */
    public final com.ylight.app.sabr.SabrBootstrap sabr;
    public final int itag;
    public final String mimeType;
    public final long bitrate;
    public final long contentLength;
    /** Which InnerTube client produced this source (diagnostics). */
    public final String viaClient;
    /**
     * The track's measured loudness relative to YouTube's -14 LUFS target,
     * in dB (positive = louder than target); NaN when the response did not
     * carry it (local files, older responses).
     */
    public final float loudnessDb;

    public StreamInfo(String videoId, String url, String localPath,
                      com.ylight.app.sabr.SabrBootstrap sabr, int itag, String mimeType,
                      long bitrate, long contentLength, String viaClient) {
        this(videoId, url, localPath, sabr, itag, mimeType, bitrate, contentLength,
                viaClient, Float.NaN);
    }

    public StreamInfo(String videoId, String url, String localPath,
                      com.ylight.app.sabr.SabrBootstrap sabr, int itag, String mimeType,
                      long bitrate, long contentLength, String viaClient,
                      float loudnessDb) {
        this.videoId = videoId;
        this.url = url;
        this.localPath = localPath;
        this.sabr = sabr;
        this.itag = itag;
        this.mimeType = mimeType;
        this.bitrate = bitrate;
        this.contentLength = contentLength;
        this.viaClient = viaClient;
        this.loudnessDb = loudnessDb;
    }
}
