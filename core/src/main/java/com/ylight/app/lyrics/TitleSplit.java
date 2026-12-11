package com.ylight.app.lyrics;

import java.util.regex.Pattern;

/**
 * Splits a YouTube Music title/author pair into an LRCLIB query: the track
 * name without the official-video clutter, and the channel/author without
 * the "VEVO" / "- Topic" suffixes. LRCLIB's exact /api/get answers 404 for
 * suffixed artists, so cleaning is what makes the direct hit common.
 */
public final class TitleSplit {

    private static final Pattern VIDEO_SUFFIX = Pattern.compile(
            "\\s*[-–—]\\s*(official\\s+)?(music\\s+)?video.*$",
            Pattern.CASE_INSENSITIVE);
    private static final Pattern BRACKETS = Pattern.compile(
            "\\s*[\\(\\[][^\\(\\)\\[\\]]*\\b(official|lyrics?|audio|hd|4k|remaster\\w*|visualizer)\\b[^\\(\\)\\[\\]]*[\\)\\]]",
            Pattern.CASE_INSENSITIVE);
    private static final Pattern AUTHOR_SUFFIX = Pattern.compile(
            "\\s*(-\\s*Topic|VEVO)\\s*$", Pattern.CASE_INSENSITIVE);

    public final String track;
    public final String artist;

    private TitleSplit(String track, String artist) {
        this.track = track;
        this.artist = artist;
    }

    /**
     * @param title  a track title, usually "Artist - Song (&quot;Official
     *               Music Video&quot;)"
     * @param author the channel/author, may be null
     */
    public static TitleSplit from(String title, String author) {
        String track = title != null ? title.trim() : "";
        String artist = author != null ? author.trim() : "";

        // "Artist - Song": split on the FIRST " - " only when the prefix
        // could be the artist, i.e. the author field is empty, or the prefix
        // matches the author (modulo the VEVO/-Topic suffixes stripped
        // below). Splitting unconditionally broke titles that contain a
        // dash themselves ("Earth - Song" by Adele became track "Song").
        int dash = track.indexOf(" - ");
        if (dash > 0) {
            String prefix = track.substring(0, dash).trim();
            if (artist.isEmpty()) {
                artist = prefix;
                track = track.substring(dash + 3).trim();
            } else if (sameArtist(prefix, artist)) {
                track = track.substring(dash + 3).trim();
            }
        }

        track = VIDEO_SUFFIX.matcher(track).replaceAll("");
        track = BRACKETS.matcher(track).replaceAll("");
        track = track.replaceAll("\\s{2,}", " ").trim();

        artist = AUTHOR_SUFFIX.matcher(artist).replaceAll("").trim();
        // Keep the first named artist: "&", "," and "feat." lists rarely
        // match an LRCLIB row exactly.
        int cut = artist.length();
        for (String sep : new String[]{" & ", ",", " feat.", " ft."}) {
            int at = indexOfIgnoreCase(artist, sep);
            if (at >= 0 && at < cut) {
                cut = at;
            }
        }
        artist = artist.substring(0, cut).trim();
        if (track.isEmpty()) {
            track = title != null ? title.trim() : "";
        }
        return new TitleSplit(track, artist);
    }

    /** Prefix-vs-author match ignoring case and the VEVO/-Topic suffixes. */
    private static boolean sameArtist(String prefix, String author) {
        String a = AUTHOR_SUFFIX.matcher(author.trim()).replaceAll("").trim();
        String p = AUTHOR_SUFFIX.matcher(prefix).replaceAll("").trim();
        return p.equalsIgnoreCase(a);
    }

    private static int indexOfIgnoreCase(String text, String needle) {
        int max = text.length() - needle.length();
        for (int i = 0; i <= max; i++) {
            if (text.regionMatches(true, i, needle, 0, needle.length())) {
                return i;
            }
        }
        return -1;
    }
}
