package com.ylight.app.lyrics;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import okhttp3.HttpUrl;
import okhttp3.Request;
import okhttp3.Response;

import com.ylight.app.net.YouTubeHttp;

/**
 * NetEase Cloud Music public search/lyric endpoints. Used as a reliable
 * synced-lyrics source when the Cloudflare-hosted providers are throttled
 * (the NetEase network is not affected by the 16 KB freeze). Unofficial web
 * API; no key. Returns LRC synced lines (or plain text when no timestamps).
 */
public final class NetEaseClient {

    static final String SOURCE = "NetEase";
    private static final String BASE = "https://music.163.com";
    private static final String USER_AGENT = "YLight/1.0 (GPL-3.0 Android client)";

    public LyricsClient.Document fetch(String track, String artist) throws IOException {
        String query = join(track, artist);
        if (query.isEmpty()) {
            return null;
        }
        HttpUrl searchUrl = HttpUrl.parse(BASE + "/api/cloudsearch/pc").newBuilder()
                .addQueryParameter("s", query)
                .addQueryParameter("type", "1")
                .addQueryParameter("limit", "5")
                .addQueryParameter("offset", "0")
                .build();
        long songId = parseSongId(getJson(searchUrl), track, artist);
        if (songId <= 0) {
            return null;
        }
        HttpUrl lyricUrl = HttpUrl.parse(BASE + "/api/song/lyric").newBuilder()
                .addQueryParameter("id", Long.toString(songId))
                .addQueryParameter("lv", "1")
                .addQueryParameter("kv", "1")
                .addQueryParameter("tv", "-1")
                .build();
        return parseLyric(getJson(lyricUrl));
    }

    private static String join(String a, String b) {
        String left = a != null ? a.trim() : "";
        String right = b != null ? b.trim() : "";
        if (left.isEmpty()) {
            return right;
        }
        if (right.isEmpty()) {
            return left;
        }
        return left + " " + right;
    }

    private static JSONObject getJson(HttpUrl url) throws IOException {
        Request request = new Request.Builder()
                .url(url)
                .header("User-Agent", USER_AGENT)
                .header("Accept", "application/json")
                .header("Referer", "https://music.163.com/")
                .build();
        try (Response response = YouTubeHttp.get().lyrics().newCall(request).execute()) {
            if (response.code() == 404) {
                return null;
            }
            if (!response.isSuccessful() || response.body() == null) {
                throw new IOException("NetEase HTTP " + response.code());
            }
            String text = response.body().string();
            try {
                return new JSONObject(text);
            } catch (JSONException e) {
                throw new IOException("NetEase bad JSON", e);
            }
        }
    }

    /** Picks the best matching song id from a cloudsearch response. */
    static long parseSongId(JSONObject root, String track, String artist) {
        if (root == null) {
            return -1;
        }
        JSONObject result = root.optJSONObject("result");
        JSONArray songs = result != null ? result.optJSONArray("songs") : null;
        if (songs == null) {
            return -1;
        }
        long bestId = -1;
        int bestScore = -1;
        for (int i = 0; i < songs.length(); i++) {
            JSONObject song = songs.optJSONObject(i);
            if (song == null) {
                continue;
            }
            long id = song.optLong("id", -1);
            if (id <= 0) {
                continue;
            }
            int titleScore = matchName(song.optString("name", ""), track);
            if (titleScore == 0) {
                continue;
            }
            int artistScore = matchArtists(song, artist);
            int score = titleScore * 100 + artistScore;
            if (score > bestScore) {
                bestScore = score;
                bestId = id;
            }
        }
        return bestId;
    }

    /** Parses a song/lyric response into an LRC synced or plain document. */
    static LyricsClient.Document parseLyric(JSONObject root) {
        if (root == null) {
            return null;
        }
        JSONObject lrc = root.optJSONObject("lrc");
        String raw = lrc != null ? lrc.optString("lyric", "") : "";
        if (raw == null || raw.trim().isEmpty()) {
            return null;
        }
        List<Lyrics> synced = Lyrics.parse(raw);
        if (!synced.isEmpty()) {
            return new LyricsClient.Document(synced, null, SOURCE);
        }
        List<String> plain = new ArrayList<String>();
        for (String line : raw.split("\\r?\\n")) {
            String text = line.replaceAll("\\[[^\\]]*\\]", "").trim();
            if (!text.isEmpty()) {
                plain.add(text);
            }
        }
        if (plain.isEmpty()) {
            return null;
        }
        return new LyricsClient.Document(null, plain, SOURCE);
    }

    private static int matchArtists(JSONObject song, String artist) {
        String wanted = normalize(artist);
        if (wanted.isEmpty()) {
            return 0;
        }
        JSONArray artists = song.optJSONArray("ar");
        if (artists == null) {
            artists = song.optJSONArray("artists");
        }
        if (artists == null) {
            return 0;
        }
        int best = 0;
        for (int i = 0; i < artists.length(); i++) {
            JSONObject entry = artists.optJSONObject(i);
            String name = entry != null ? entry.optString("name", "") : "";
            String candidate = normalize(name);
            if (candidate.isEmpty()) {
                continue;
            }
            if (candidate.equals(wanted)) {
                return 10;
            }
            if (candidate.contains(wanted) || wanted.contains(candidate)) {
                best = Math.max(best, 5);
            }
        }
        return best;
    }

    private static int matchName(String candidate, String wanted) {
        String a = normalize(candidate);
        String b = normalize(wanted);
        if (a.isEmpty() || b.isEmpty()) {
            return 0;
        }
        if (a.equals(b)) {
            return 3;
        }
        if (b.length() >= 3 && a.contains(b)) {
            return 2;
        }
        if (a.length() >= 3 && b.contains(a)) {
            return 1;
        }
        return 0;
    }

    private static String normalize(String text) {
        if (text == null) {
            return "";
        }
        String lower = text.toLowerCase(Locale.US).replace('ё', 'е');
        StringBuilder out = new StringBuilder(lower.length());
        boolean space = false;
        for (int i = 0; i < lower.length(); i++) {
            char c = lower.charAt(i);
            if (Character.isLetterOrDigit(c)) {
                out.append(c);
                space = false;
            } else if (!space && out.length() > 0) {
                out.append(' ');
                space = true;
            }
        }
        return out.toString().trim();
    }
}
