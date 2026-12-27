package com.ylight.app.lyrics;

import java.io.IOException;
import java.util.List;

import okhttp3.HttpUrl;
import okhttp3.Request;
import okhttp3.Response;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import com.ylight.app.net.YouTubeHttp;

/**
 * LRCLIB lyrics lookup ({@code https://lrclib.net}, no key). Strategy:
 * exact /api/get first; on a miss, /api/search and take the first row with
 * synced lyrics. Every request goes through {@link YouTubeHttp} so the
 * configured proxy applies; the User-Agent names the app as LRCLIB asks.
 */
public final class LyricsClient {

    private static final String BASE = "https://lrclib.net/api";
    private static final String USER_AGENT = "YLight/1.0 (GPL-3.0 Android client)";

    /** A lyrics document: synced lines when present, else plain text lines. */
    public static final class Document {
        /** Human-readable source name ("LRCLIB", "YouTube Music"), null for a miss. */
        public final String source;
        public final List<Lyrics> synced;
        public final List<String> plain;

        Document(List<Lyrics> synced, List<String> plain) {
            this(synced, plain, null);
        }

        Document(List<Lyrics> synced, List<String> plain, String source) {
            this.synced = synced;
            this.plain = plain;
            this.source = source;
        }

        /** A plain-text document from another lyrics source (e.g. YouTube Music). */
        public static Document plain(String source, List<String> lines) {
            return new Document(null, lines, source);
        }

        public boolean isSynced() {
            return synced != null && !synced.isEmpty();
        }

        public boolean isEmpty() {
            return !isSynced() && (plain == null || plain.isEmpty());
        }
    }

    public Document fetch(String track, String artist) throws IOException {
        Document exact = getExact(track, artist);
        if (exact != null && !exact.isEmpty()) {
            return exact;
        }
        return search(track, artist);
    }

    private Document getExact(String track, String artist) throws IOException {
        HttpUrl url = HttpUrl.parse(BASE + "/get")
                .newBuilder()
                .addQueryParameter("track_name", track)
                .addQueryParameter("artist_name", artist)
                .build();
        try (Response response = execute(url)) {
            if (response.code() == 404) {
                return null;
            }
            if (!response.isSuccessful() || response.body() == null) {
                throw new IOException("LRCLIB HTTP " + response.code());
            }
            try {
                return document(new JSONObject(response.body().string()));
            } catch (JSONException e) {
                throw new IOException("LRCLIB bad JSON", e);
            }
        }
    }

    private Document search(String track, String artist) throws IOException {
        HttpUrl url = HttpUrl.parse(BASE + "/search")
                .newBuilder()
                .addQueryParameter("track_name", track)
                .addQueryParameter("artist_name", artist)
                .build();
        try (Response response = execute(url)) {
            if (response.code() == 404) {
                return null;
            }
            if (!response.isSuccessful() || response.body() == null) {
                throw new IOException("LRCLIB HTTP " + response.code());
            }
            JSONArray rows;
            try {
                rows = new JSONArray(response.body().string());
            } catch (JSONException e) {
                throw new IOException("LRCLIB bad JSON", e);
            }
            Document plainFallback = null;
            for (int i = 0; i < rows.length(); i++) {
                JSONObject row = rows.optJSONObject(i);
                if (row == null) {
                    continue;
                }
                Document doc = document(row);
                if (doc.isSynced()) {
                    return doc;
                }
                if (plainFallback == null && !doc.isEmpty()) {
                    plainFallback = doc;
                }
            }
            return plainFallback;
        }
    }

    private static Document document(JSONObject row) {
        String syncedText = row.optString("syncedLyrics", "");
        String plainText = row.optString("plainLyrics", "");
        List<Lyrics> synced = syncedText.isEmpty()
                ? null : Lyrics.parse(syncedText);
        List<String> plain = null;
        if (!plainText.isEmpty()) {
            plain = new java.util.ArrayList<String>();
            for (String line : plainText.split("\\r?\\n")) {
                plain.add(line);
            }
        }
        return new Document(synced, plain, "LRCLIB");
    }

    private static Response execute(HttpUrl url) throws IOException {
        Request request = new Request.Builder()
                .url(url)
                .header("User-Agent", USER_AGENT)
                .header("Accept", "application/json")
                .build();
        return YouTubeHttp.get().lyrics().newCall(request).execute();
    }
}
