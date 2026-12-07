package com.ylight.app.remux;

/**
 * Pure decision for a finished download: which container extension, which
 * MIME to store in the index, and whether the remuxer should run. Kept in
 * core so it is JVM-testable; the Android service only performs the IO.
 */
public final class DownloadFormat {

    public static final String EXTENSION_M4A = "m4a";
    public static final String EXTENSION_MKA = "mka";
    public static final String MIME_M4A = "audio/mp4";
    public static final String MIME_MKA = "audio/x-matroska";

    public final String extension;
    public final String storageMime;
    public final boolean remux;
    public final boolean webm;

    private DownloadFormat(String extension, String storageMime,
                           boolean remux, boolean webm) {
        this.extension = extension;
        this.storageMime = storageMime;
        this.remux = remux;
        this.webm = webm;
    }

    /** Maps the resolved stream MIME to the stored container. */
    public static DownloadFormat of(String streamMime) {
        boolean webm = streamMime != null && streamMime.contains("webm");
        if (webm) {
            // Matroska audio: WebmRemuxer appends Tags + Attachments.
            return new DownloadFormat(EXTENSION_MKA, MIME_MKA, true, true);
        }
        boolean mp4 = streamMime != null && streamMime.contains("mp4");
        return new DownloadFormat(EXTENSION_M4A,
                mp4 ? streamMime : MIME_M4A, mp4, false);
    }
}
