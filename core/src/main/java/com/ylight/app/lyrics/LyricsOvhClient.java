package com.ylight.app.lyrics;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.json.JSONException;
import org.json.JSONObject;

import okhttp3.HttpUrl;
import okhttp3.Request;
import okhttp3.Response;

import com.ylight.app.net.YouTubeHttp;

/**
 * lyrics.ovh plain-text fallback: GET /v1/{artist}/{title} returns
 * {"lyrics":"..."}. Keyless and small, but plain only and strict matching.
 */
public final class LyricsOvhClient {

    static final String SOURCE = "lyrics.ovh";
    private static final String BASE = "https://api.lyrics.ovh";
    private static final String USER_AGENT = "YLight/1.0 (GPL-3.0 Android client)";

    public LyricsClient.Document fetch(String track, String artist) throws IOException {
        String song = track != null ? track.trim() : "";
        String performer = artist != null ? artist.trim() : "";
        if (song.isEmpty() || performer.isEmpty()) {
            return null;
        }
        HttpUrl url = HttpUrl.parse(BASE).newBuilder()
                .addPathSegment("v1")
                .addPathSegment(performer)
                .addPathSegment(song)
                .build();
        Request request = new Request.Builder()
                .url(url)
                .header("User-Agent", USER_AGENT)
                .header("Accept", "application/json")
                .build();
        try (Response response = YouTubeHttp.get().lyrics().newCall(request).execute()) {
            if (response.code() == 404) {
                return null;
            }
            if (!response.isSuccessful() || response.body() == null) {
                throw new IOException("lyrics.ovh HTTP " + response.code());
            }
            try {
                return parseResponse(new JSONObject(response.body().string()));
            } catch (JSONException e) {
                throw new IOException("lyrics.ovh bad JSON", e);
            }
        }
    }

    static LyricsClient.Document parseResponse(JSONObject body) {
        if (body == null) {
            return null;
        }
        String text = body.optString("lyrics", "");
        if (text == null || text.trim().isEmpty()) {
            return null;
        }
        List<String> lines = new ArrayList<String>();
        for (String line : text.split("\\r?\\n")) {
            String trimmed = line.trim();
            if (!trimmed.isEmpty()) {
                lines.add(trimmed);
            }
        }
        if (lines.isEmpty()) {
            return null;
        }
        return new LyricsClient.Document(null, lines, SOURCE);
    }
}
