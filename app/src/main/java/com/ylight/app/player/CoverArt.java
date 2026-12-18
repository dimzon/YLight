package com.ylight.app.player;

import android.util.Log;

import com.ylight.app.innertube.InnerTube;

import okhttp3.Request;
import okhttp3.Response;

/**
 * Shared cover fetch for tagging (pinned downloads and cache share copies).
 * Plain transport via the single client factory: thumbnails are static
 * files, not API calls, and need no tricks.
 */
public final class CoverArt {

    private static final String TAG = "CoverArt";

    private CoverArt() {
    }

    /** hqdefault.jpg bytes for the video, or null (cap 512 KiB, JPEG only). */
    public static byte[] fetch(String videoId) {
        Request request = new Request.Builder()
                .url("https://i.ytimg.com/vi/" + videoId + "/hqdefault.jpg")
                .build();
        try {
            Response response = InnerTube.plainClient().newCall(request).execute();
            try {
                if (!response.isSuccessful() || response.body() == null) {
                    return null;
                }
                if (response.body().contentLength() > 512 * 1024) {
                    return null;
                }
                byte[] data = response.body().bytes();
                if (data.length < 2 || (data[0] & 0xFF) != 0xFF
                        || (data[1] & 0xFF) != 0xD8) {
                    return null;
                }
                return data;
            } finally {
                response.close();
            }
        } catch (Exception e) {
            Log.w(TAG, "cover fetch failed: " + e);
            return null;
        }
    }
}
