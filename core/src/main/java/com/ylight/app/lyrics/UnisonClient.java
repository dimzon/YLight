package com.ylight.app.lyrics;

import java.io.IOException;

import okhttp3.HttpUrl;
import okhttp3.Request;
import okhttp3.Response;

import org.json.JSONException;
import org.json.JSONObject;

import com.ylight.app.net.YouTubeHttp;

/**
 * Unison, the community lyrics service (unison.betterlyrics.org): a plain GET
 * by video id or by song+artist, answering Apple-style TTML with word-level
 * timing. Every request goes through {@link YouTubeHttp} so the configured
 * proxy/network mode applies.
 */
public final class UnisonClient {

    private static final String API = "https://unison.betterlyrics.org/lyrics";
    private static final String USER_AGENT = "YLight/1.0 (GPL-3.0 Android client)";

    /** Word-synced lyrics for a video id, or null when Unison has none. */
    public WordLyrics byVideoId(String videoId) throws IOException {
        if (videoId == null || videoId.isEmpty()) {
            return null;
        }
        HttpUrl url = HttpUrl.parse(API).newBuilder()
                .addQueryParameter("v", videoId)
                .build();
        return fetch(url);
    }

    /** Word-synced lyrics by song and artist names, or null. */
    public WordLyrics bySongArtist(String song, String artist) throws IOException {
        if (song == null || song.isEmpty() || artist == null || artist.isEmpty()) {
            return null;
        }
        HttpUrl url = HttpUrl.parse(API).newBuilder()
                .addQueryParameter("song", song)
                .addQueryParameter("artist", artist)
                .build();
        return fetch(url);
    }

    private WordLyrics fetch(HttpUrl url) throws IOException {
        Request request = new Request.Builder()
                .url(url)
                .header("User-Agent", USER_AGENT)
                .header("Accept", "application/json")
                .build();
        try (Response response = YouTubeHttp.get().execute(request)) {
            if (!response.isSuccessful() || response.body() == null) {
                // 404 = no lyrics for this; anything else is a real failure.
                if (response.code() == 404) {
                    return null;
                }
                throw new IOException("Unison HTTP " + response.code());
            }
            try {
                JSONObject body = new JSONObject(response.body().string());
                if (!body.optBoolean("success", false)) {
                    return null;
                }
                JSONObject data = body.optJSONObject("data");
                String ttml = data != null ? data.optString("lyrics", null) : null;
                return ttml != null ? WordLyrics.parseTtml(ttml) : null;
            } catch (JSONException e) {
                return null;
            }
        }
    }
}
