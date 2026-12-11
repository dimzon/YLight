package com.ylight.app.lyrics;

import java.util.ArrayList;
import java.util.List;

/**
 * A timestamped lyric line from an LRC document. {@code timeMs} is the line
 * start; word-level (enhanced LRC {@code <mm:ss.xx>}) timings are flattened
 * to the line start, since only line sync is shown.
 */
public final class Lyrics {

    public final long timeMs;
    public final String text;

    public Lyrics(long timeMs, String text) {
        this.timeMs = timeMs;
        this.text = text;
    }

    /** Parses {@code [mm:ss.xx]text} lines; untimed lines are skipped. */
    public static List<Lyrics> parse(String lrc) {
        List<Lyrics> lines = new ArrayList<Lyrics>();
        if (lrc == null || lrc.isEmpty()) {
            return lines;
        }
        for (String raw : lrc.split("\\r?\\n")) {
            int start = 0;
            long timeMs = -1;
            while (start < raw.length() && raw.charAt(start) == '[') {
                int end = raw.indexOf(']', start);
                if (end < 0) {
                    break;
                }
                long parsed = parseTimestamp(raw.substring(start + 1, end));
                if (parsed < 0) {
                    break;
                }
                timeMs = parsed;
                start = end + 1;
            }
            if (timeMs < 0) {
                continue;
            }
            String text = raw.substring(start);
            // Enhanced LRC word tags: <mm:ss.xx>word
            text = text.replaceAll("<\\d{1,3}:\\d{2}(?:\\.\\d{1,3})?>", "");
            lines.add(new Lyrics(timeMs, text.trim()));
        }
        lines.sort((a, b) -> Long.compare(a.timeMs, b.timeMs));
        return lines;
    }

    /** Index of the active line at {@code positionMs}, or -1 before the first. */
    public static int indexAt(List<Lyrics> lines, long positionMs) {
        int lo = 0;
        int hi = lines.size() - 1;
        int found = -1;
        while (lo <= hi) {
            int mid = (lo + hi) >>> 1;
            if (lines.get(mid).timeMs <= positionMs) {
                found = mid;
                lo = mid + 1;
            } else {
                hi = mid - 1;
            }
        }
        return found;
    }

    private static long parseTimestamp(String tag) {
        String[] parts = tag.split(":");
        if (parts.length == 1) {
            return -1;
        }
        try {
            long minutes = Long.parseLong(parts[0].trim());
            String seconds = parts[1].trim();
            int dot = seconds.indexOf('.');
            long secs;
            long millis = 0;
            if (dot >= 0) {
                secs = Long.parseLong(seconds.substring(0, dot));
                String frac = seconds.substring(dot + 1);
                while (frac.length() < 3) {
                    frac += "0";
                }
                millis = Long.parseLong(frac.substring(0, 3));
            } else {
                secs = Long.parseLong(seconds);
            }
            return minutes * 60_000L + secs * 1000L + millis;
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}
