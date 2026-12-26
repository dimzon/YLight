package com.ylight.app.lyrics;

import java.util.ArrayList;
import java.util.List;

/**
 * Word-synced lyrics: lines made of timed words. Parsed from Apple-style TTML
 * (itunes:timing="Word"), the shape Unison and the Better Lyrics API serve.
 *
 * <p>A line carries its own start/end plus the words inside it, each with its
 * own start/end, so the UI can light the exact word being sung. Lines without
 * word timing still work (the whole line lights at once).
 */
public final class WordLyrics {

    /** One timed word inside a line. */
    public static final class Word {
        public final long startMs;
        public final long endMs;
        public final String text;

        public Word(long startMs, long endMs, String text) {
            this.startMs = startMs;
            this.endMs = endMs;
            this.text = text;
        }
    }

    /** One line: its own span and the words inside it. */
    public static final class Line {
        public final long startMs;
        public final long endMs;
        public final List<Word> words;

        public Line(long startMs, long endMs, List<Word> words) {
            this.startMs = startMs;
            this.endMs = endMs;
            this.words = words;
        }

        /** The line's text: its words joined with spaces. */
        public String text() {
            StringBuilder out = new StringBuilder();
            for (int i = 0; i < words.size(); i++) {
                if (i > 0) {
                    out.append(' ');
                }
                out.append(words.get(i).text);
            }
            return out.toString();
        }

        /** The word active at {@code positionMs}, or -1 (between words/before). */
        public int wordIndexAt(long positionMs) {
            int found = -1;
            for (int i = 0; i < words.size(); i++) {
                if (words.get(i).startMs <= positionMs) {
                    found = i;
                } else {
                    break;
                }
            }
            return found;
        }
    }

    public final List<Line> lines;

    public WordLyrics(List<Line> lines) {
        this.lines = lines;
    }

    public boolean isEmpty() {
        return lines == null || lines.isEmpty();
    }

    /** The line active at {@code positionMs}, or -1 before the first. */
    public int lineIndexAt(long positionMs) {
        int lo = 0;
        int hi = lines.size() - 1;
        int found = -1;
        while (lo <= hi) {
            int mid = (lo + hi) >>> 1;
            if (lines.get(mid).startMs <= positionMs) {
                found = mid;
                lo = mid + 1;
            } else {
                hi = mid - 1;
            }
        }
        return found;
    }

    /**
     * Parses Apple-style TTML (itunes:timing="Word"): {@code <p begin end>} lines
     * holding {@code <span begin end>word</span>} words. Times are m:ss.mmm or
     * h:mm:ss.mmm. Returns null when the document has no timed lines.
     */
    public static WordLyrics parseTtml(String ttml) {
        if (ttml == null || ttml.isEmpty()) {
            return null;
        }
        List<Line> lines = new ArrayList<Line>();
        // <p ... begin=".." end=".." ...> ... </p>
        java.util.regex.Pattern linePattern = java.util.regex.Pattern.compile(
                "<p\\b[^>]*?begin=\"([^\"]+)\"[^>]*?end=\"([^\"]+)\"[^>]*>(.*?)</p>",
                java.util.regex.Pattern.DOTALL);
        java.util.regex.Pattern wordPattern = java.util.regex.Pattern.compile(
                "<span\\b[^>]*?begin=\"([^\"]+)\"[^>]*?end=\"([^\"]+)\"[^>]*>(.*?)</span>",
                java.util.regex.Pattern.DOTALL);
        java.util.regex.Matcher lineMatcher = linePattern.matcher(ttml);
        while (lineMatcher.find()) {
            long lineStart = parseTime(lineMatcher.group(1));
            long lineEnd = parseTime(lineMatcher.group(2));
            String body = lineMatcher.group(3);
            List<Word> words = new ArrayList<Word>();
            java.util.regex.Matcher wordMatcher = wordPattern.matcher(body);
            while (wordMatcher.find()) {
                long wordStart = parseTime(wordMatcher.group(1));
                long wordEnd = parseTime(wordMatcher.group(2));
                String text = decodeEntities(wordMatcher.group(3)).trim();
                if (wordStart >= 0 && !text.isEmpty()) {
                    words.add(new Word(wordStart, wordEnd, text));
                }
            }
            if (!words.isEmpty()) {
                lines.add(new Line(lineStart, lineEnd, words));
            }
        }
        if (lines.isEmpty()) {
            return null;
        }
        lines.sort((a, b) -> Long.compare(a.startMs, b.startMs));
        return new WordLyrics(lines);
    }

    /** m:ss.mmm, h:mm:ss.mmm or plain seconds, to ms; -1 when unparseable. */
    static long parseTime(String value) {
        if (value == null) {
            return -1;
        }
        String s = value.trim();
        try {
            double seconds = 0;
            if (s.contains(":")) {
                // h:mm:ss.mmm or m:ss.mmm: each part shifts the accumulator.
                for (String part : s.split(":")) {
                    seconds = seconds * 60 + Double.parseDouble(part);
                }
            } else {
                seconds = Double.parseDouble(s);
            }
            return Math.round(seconds * 1000.0);
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private static String decodeEntities(String text) {
        return text.replace("&amp;", "&").replace("&lt;", "<")
                .replace("&gt;", ">").replace("&quot;", "\"")
                .replace("&apos;", "'").replace("&#39;", "'");
    }
}
