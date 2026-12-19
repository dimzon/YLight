package com.ylight.app.download;

/** Process-wide file-backed downloads catalog, wired by the app. */
public final class DownloadedProvider {

    private static volatile LocalDownloads downloads;

    private DownloadedProvider() {
    }

    public static void set(LocalDownloads value) {
        downloads = value;
    }

    public static LocalDownloads get() {
        return downloads;
    }
}
