package com.ylight.app.library;

import com.ylight.app.innertube.Track;

import java.util.List;

/**
 * Exports a playlist's track metadata in its original order, as CSV or JSON.
 * Pure string building; the caller owns where the text goes.
 *
 * <p>CSV cells that look like a spreadsheet formula (=, +, -, @ at the start,
 * or a leading tab/newline) are prefixed with a quote so a spreadsheet opens
 * them as text, not as a formula (CSV injection). Ported from ytm-rs/Aeri
 * (Kinada) playlist_export.rs.
 */
public final class PlaylistExport {

    private PlaylistExport() {
    }

    /** CSV: one row per track (position, title, artist, duration, url). */
    public static String toCsv(List<Track> tracks) {
        StringBuilder out = new StringBuilder();
        out.append("position,title,artist,duration,url\r\n");
        int position = 0;
        for (Track track : tracks) {
            position++;
            out.append(position);
            csvField(out, track.title);
            csvField(out, track.author);
            csvField(out, track.durationText);
            csvField(out, track.videoId != null
                    ? "https://music.youtube.com/watch?v=" + track.videoId : "");
            out.append("\r\n");
        }
        return out.toString();
    }

    private static void csvField(StringBuilder out, String field) {
        String value = field != null ? field : "";
        out.append(",\"");
        if (formulaLike(value)) {
            out.append('\'');
        }
        out.append(value.replace("\"", "\"\""));
        out.append('"');
    }

    /** A cell a spreadsheet would run as a formula: prefix it as text. */
    static boolean formulaLike(String cell) {
        if (cell == null || cell.isEmpty()) {
            return false;
        }
        char first = cell.charAt(0);
        if (first == '=' || first == '+' || first == '@' || first == '\t'
                || first == '\r' || first == '\n') {
            return true;
        }
        // A leading '-' only counts when a digit follows (a number, not a title).
        return first == '-' && cell.length() > 1 && Character.isDigit(cell.charAt(1));
    }

    /** JSON: the playlist's tracks with their metadata, pretty-printed. */
    public static String toJson(String title, List<Track> tracks) {
        StringBuilder out = new StringBuilder();
        out.append("{\n  \"title\": ").append(jsonString(title)).append(",\n")
                .append("  \"tracks\": [\n");
        for (int i = 0; i < tracks.size(); i++) {
            Track track = tracks.get(i);
            out.append("    {\n")
                    .append("      \"position\": ").append(i + 1).append(",\n")
                    .append("      \"title\": ").append(jsonString(track.title)).append(",\n")
                    .append("      \"artist\": ").append(jsonString(track.author)).append(",\n")
                    .append("      \"duration\": ").append(jsonString(track.durationText)).append(",\n")
                    .append("      \"url\": ").append(jsonString(track.videoId != null
                            ? "https://music.youtube.com/watch?v=" + track.videoId : null))
                    .append('\n');
            out.append("    }").append(i + 1 < tracks.size() ? ",\n" : "\n");
        }
        out.append("  ]\n}\n");
        return out.toString();
    }

    private static String jsonString(String value) {
        if (value == null) {
            return "null";
        }
        StringBuilder out = new StringBuilder("\"");
        for (int i = 0; i < value.length(); i++) {
            char c = value.charAt(i);
            switch (c) {
                case '"':
                    out.append("\\\"");
                    break;
                case '\\':
                    out.append("\\\\");
                    break;
                case '\n':
                    out.append("\\n");
                    break;
                case '\r':
                    out.append("\\r");
                    break;
                case '\t':
                    out.append("\\t");
                    break;
                default:
                    if (c < 0x20) {
                        out.append(String.format("\\u%04x", (int) c));
                    } else {
                        out.append(c);
                    }
            }
        }
        out.append('"');
        return out.toString();
    }
}
