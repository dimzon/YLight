package com.ylight.app.lyrics;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/**
 * On-disk lyrics cache: one small file per track under a directory the app
 * owns, named by videoId. Synced lines are stored as LRC (timestamped);
 * plain lines are prefixed so the two never mix. A loaded document keeps
 * the same shape {@link LyricsClient.Document} returns.
 */
public final class LyricsCache {

    private static final String SYNCED_PREFIX = "[synced]\n";
    private static final String PLAIN_PREFIX = "[plain]\n";
    private static final String YTM_PREFIX = "[ytm]\n";
    private static final String MISS_PREFIX = "[miss]\n";
    private static final String NETEASE_SYNCED_PREFIX = "[netease-synced]\n";
    private static final String NETEASE_PLAIN_PREFIX = "[netease-plain]\n";
    private static final String LYRICSOVH_PREFIX = "[lyricsovh]\n";
    private static final String WORD_PREFIX = "[word]\n";
    private static final String SOURCE_LRCLIB = "LRCLIB";
    private static final String SOURCE_YTM = "YouTube Music";
    private static final String SOURCE_NETEASE = "NetEase";
    private static final String SOURCE_LYRICSOVH = "lyrics.ovh";

    private final File dir;

    public LyricsCache(File dir) {
        this.dir = dir;
    }

    /** Word-synced lyrics saved earlier, or null when the cache has none. */
    public synchronized WordLyrics loadWords(String videoId) {
        File file = fileFor(videoId);
        if (file == null || !file.isFile()) {
            return null;
        }
        try {
            String text = new String(Files.readAllBytes(file.toPath()),
                    StandardCharsets.UTF_8);
            if (!text.startsWith(WORD_PREFIX)) {
                return null;
            }
            JSONObject root = new JSONObject(text.substring(WORD_PREFIX.length()));
            JSONArray lines = root.optJSONArray("lines");
            if (lines == null) {
                return null;
            }
            List<WordLyrics.Line> parsed = new ArrayList<WordLyrics.Line>();
            for (int i = 0; i < lines.length(); i++) {
                JSONObject line = lines.optJSONObject(i);
                if (line == null) {
                    continue;
                }
                JSONArray wordsJson = line.optJSONArray("words");
                List<WordLyrics.Word> words = new ArrayList<WordLyrics.Word>();
                if (wordsJson != null) {
                    for (int j = 0; j < wordsJson.length(); j++) {
                        JSONObject word = wordsJson.optJSONObject(j);
                        if (word == null) {
                            continue;
                        }
                        words.add(new WordLyrics.Word(
                                word.optLong("s", 0L), word.optLong("e", 0L),
                                word.optString("t", "")));
                    }
                }
                parsed.add(new WordLyrics.Line(
                        line.optLong("s", 0L), line.optLong("e", 0L), words));
            }
            return new WordLyrics(parsed);
        } catch (Exception e) {
            return null;
        }
    }

    /** Saves word-synced lyrics, replacing any cached document for the track. */
    public synchronized void saveWords(String videoId, WordLyrics words) {
        File file = fileFor(videoId);
        if (file == null || words == null) {
            return;
        }
        try {
            if (dir != null && !dir.exists()) {
                dir.mkdirs();
            }
            JSONObject root = new JSONObject();
            JSONArray lines = new JSONArray();
            for (WordLyrics.Line line : words.lines) {
                JSONObject lineJson = new JSONObject();
                lineJson.put("s", line.startMs);
                lineJson.put("e", line.endMs);
                JSONArray wordsJson = new JSONArray();
                for (WordLyrics.Word word : line.words) {
                    JSONObject wordJson = new JSONObject();
                    wordJson.put("s", word.startMs);
                    wordJson.put("e", word.endMs);
                    wordJson.put("t", word.text);
                    wordsJson.put(wordJson);
                }
                lineJson.put("words", wordsJson);
                lines.put(lineJson);
            }
            root.put("lines", lines);
            Files.write(file.toPath(),
                    (WORD_PREFIX + root.toString()).getBytes(StandardCharsets.UTF_8));
        } catch (IOException e) {
            // Cache is best-effort; a failed write just refetches next time.
        } catch (JSONException e) {
            // Best-effort cache: ignore malformed data.
        }
    }

    public synchronized LyricsClient.Document load(String videoId) {
        File file = fileFor(videoId);
        if (file == null || !file.isFile()) {
            return null;
        }
        try {
            String text = new String(Files.readAllBytes(file.toPath()),
                    StandardCharsets.UTF_8);
            if (text.startsWith(MISS_PREFIX)) {
                return new LyricsClient.Document(null, null, null);
            }
            if (text.startsWith(NETEASE_SYNCED_PREFIX)) {
                List<Lyrics> lines = Lyrics.parse(
                        text.substring(NETEASE_SYNCED_PREFIX.length()));
                return new LyricsClient.Document(lines, null, SOURCE_NETEASE);
            }
            if (text.startsWith(NETEASE_PLAIN_PREFIX)) {
                List<String> lines = new ArrayList<String>();
                for (String line : text.substring(NETEASE_PLAIN_PREFIX.length())
                        .split("\\r?\\n", -1)) {
                    lines.add(line);
                }
                return new LyricsClient.Document(null, lines, SOURCE_NETEASE);
            }
            if (text.startsWith(LYRICSOVH_PREFIX)) {
                List<String> lines = new ArrayList<String>();
                for (String line : text.substring(LYRICSOVH_PREFIX.length())
                        .split("\\r?\\n", -1)) {
                    lines.add(line);
                }
                return new LyricsClient.Document(null, lines, SOURCE_LYRICSOVH);
            }
            if (text.startsWith(SYNCED_PREFIX)) {
                List<Lyrics> lines = Lyrics.parse(
                        text.substring(SYNCED_PREFIX.length()));
                return new LyricsClient.Document(lines, null, SOURCE_LRCLIB);
            }
            if (text.startsWith(PLAIN_PREFIX)) {
                List<String> lines = new ArrayList<String>();
                for (String line : text.substring(PLAIN_PREFIX.length())
                        .split("\\r?\\n", -1)) {
                    lines.add(line);
                }
                return new LyricsClient.Document(null, lines, SOURCE_LRCLIB);
            }
            if (text.startsWith(YTM_PREFIX)) {
                List<String> lines = new ArrayList<String>();
                String[] parts = text.substring(YTM_PREFIX.length())
                        .split("\\r?\\n", -1);
                for (int i = 0; i < parts.length; i++) {
                    // save() terminates every line with '\n': drop the empty tail.
                    if (i == parts.length - 1 && parts[i].isEmpty()) {
                        continue;
                    }
                    lines.add(parts[i]);
                }
                return new LyricsClient.Document(null, lines, SOURCE_YTM);
            }
        } catch (IOException e) {
            return null;
        }
        return null;
    }

    public synchronized void save(String videoId, LyricsClient.Document doc) {
        File file = fileFor(videoId);
        if (file == null) {
            return;
        }
        try {
            if (dir != null && !dir.exists()) {
                dir.mkdirs();
            }
            StringBuilder out = new StringBuilder();
            if (doc != null && doc.isSynced()) {
                out.append(SOURCE_NETEASE.equals(doc.source)
                        ? NETEASE_SYNCED_PREFIX : SYNCED_PREFIX);
                for (Lyrics line : doc.synced) {
                    out.append(formatTimestamp(line.timeMs))
                            .append(line.text).append('\n');
                }
            } else if (doc != null && doc.plain != null && !doc.plain.isEmpty()) {
                if (SOURCE_YTM.equals(doc.source)) {
                    out.append(YTM_PREFIX);
                } else if (SOURCE_NETEASE.equals(doc.source)) {
                    out.append(NETEASE_PLAIN_PREFIX);
                } else if (SOURCE_LYRICSOVH.equals(doc.source)) {
                    out.append(LYRICSOVH_PREFIX);
                } else {
                    out.append(PLAIN_PREFIX);
                }
                for (String line : doc.plain) {
                    out.append(line).append('\n');
                }
            } else {
                out.append(MISS_PREFIX);
            }
            Files.write(file.toPath(), out.toString().getBytes(StandardCharsets.UTF_8));
        } catch (IOException e) {
            // Cache is best-effort; a failed write just refetches next time.
        }
    }

    private File fileFor(String videoId) {
        if (dir == null || videoId == null || videoId.isEmpty()
                || videoId.contains("/") || videoId.contains("\\")
                || videoId.contains("..")) {
            return null;
        }
        return new File(dir, videoId + ".lrc");
    }

    private static String formatTimestamp(long timeMs) {
        long minutes = timeMs / 60_000L;
        long seconds = (timeMs % 60_000L) / 1000L;
        long millis = timeMs % 1000L;
        return String.format("[%02d:%02d.%02d]", minutes, seconds, millis / 10);
    }
}
