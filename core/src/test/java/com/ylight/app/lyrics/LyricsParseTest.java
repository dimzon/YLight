package com.ylight.app.lyrics;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import java.io.File;
import java.nio.file.Files;
import java.util.List;

import org.junit.Test;

public class LyricsParseTest {

    @Test
    public void parsesTimestampsAndSorts() {
        String lrc = "[00:11.70]second line\n"
                + "[00:06.04]first line\n"
                + "[ti:metadata]\n"
                + "no timestamp here\n"
                + "[00:23.43]third line\n";
        List<Lyrics> lines = Lyrics.parse(lrc);
        assertEquals(3, lines.size());
        assertEquals(6040L, lines.get(0).timeMs);
        assertEquals("first line", lines.get(0).text);
        assertEquals(11700L, lines.get(1).timeMs);
        assertEquals(23430L, lines.get(2).timeMs);
    }

    @Test
    public void stripsWordTags() {
        List<Lyrics> lines = Lyrics.parse("[00:01.00]<00:01.20>Hel<00:01.50>lo\n");
        assertEquals(1, lines.size());
        assertEquals("Hello", lines.get(0).text);
    }

    @Test
    public void indexAtBinarySearch() {
        List<Lyrics> lines = Lyrics.parse(
                "[00:01.00]a\n[00:05.00]b\n[00:09.00]c\n");
        assertEquals(-1, Lyrics.indexAt(lines, 0));
        assertEquals(0, Lyrics.indexAt(lines, 1000));
        assertEquals(0, Lyrics.indexAt(lines, 4999));
        assertEquals(1, Lyrics.indexAt(lines, 5000));
        assertEquals(2, Lyrics.indexAt(lines, 120_000));
    }

    @Test
    public void titleSplitCleansOfficialVideo() {
        TitleSplit split = TitleSplit.from(
                "Adele - Hello (Official Music Video)", "AdeleVEVO");
        assertEquals("Hello", split.track);
        assertEquals("Adele", split.artist);

        TitleSplit plain = TitleSplit.from("Hello", "Adele - Topic");
        assertEquals("Hello", plain.track);
        assertEquals("Adele", plain.artist);

        TitleSplit prefixed = TitleSplit.from("Adele - Rolling in the Deep",
                "");
        assertEquals("Rolling in the Deep", prefixed.track);
        assertEquals("Adele", prefixed.artist);
    }

    @Test
    public void titleSplitKeepsDashWhenPrefixIsNotTheArtist() {
        // Regression: an unconditional " - " split turned
        // "Earth - Song" by Adele into track "Song".
        TitleSplit split = TitleSplit.from("Earth - Song", "Adele");
        assertEquals("Earth - Song", split.track);
        assertEquals("Adele", split.artist);

        // Same when the author carries the - Topic suffix.
        TitleSplit topic = TitleSplit.from("Song - Part 2",
                "Some Artist - Topic");
        assertEquals("Song - Part 2", topic.track);
        assertEquals("Some Artist", topic.artist);

        // ...but a prefix that IS the author still splits.
        TitleSplit match = TitleSplit.from("Adele - Hello", "AdeleVEVO");
        assertEquals("Hello", match.track);
        assertEquals("Adele", match.artist);
    }

    @Test
    public void cacheRoundTrip() throws Exception {
        File dir = Files.createTempDirectory("lyrics-cache").toFile();
        LyricsCache cache = new LyricsCache(dir);
        List<Lyrics> synced = Lyrics.parse("[00:06.04]Hello, it's me\n[00:11.70]next\n");
        LyricsClient.Document doc = new LyricsClient.Document(synced, null);
        cache.save("WjqYTpE6Qdg", doc);

        LyricsClient.Document loaded = cache.load("WjqYTpE6Qdg");
        assertTrue(loaded.isSynced());
        assertEquals(2, loaded.synced.size());
        assertEquals(6040L, loaded.synced.get(0).timeMs);
        assertEquals("Hello, it's me", loaded.synced.get(0).text);

        // A known miss round-trips as an empty document, not null.
        cache.save("missing1", new LyricsClient.Document(null, null));
        LyricsClient.Document miss = cache.load("missing1");
        assertTrue(miss != null && miss.isEmpty());
        assertTrue(cache.load("never-seen") == null);
    }

    @Test
    public void cacheKeepsYtmPlainSourceSeparate() throws Exception {
        File dir = Files.createTempDirectory("lyrics-cache-ytm").toFile();
        LyricsCache cache = new LyricsCache(dir);
        java.util.List<String> lines = new java.util.ArrayList<String>();
        lines.add("We're no strangers to love");
        lines.add("You know the rules and so do I");
        LyricsClient.Document ytm = LyricsClient.Document.plain("YouTube Music", lines);
        cache.save("dQw4w9WgXcQ", ytm);

        LyricsClient.Document loaded = cache.load("dQw4w9WgXcQ");
        assertTrue(loaded != null && !loaded.isSynced());
        assertEquals("YouTube Music", loaded.source);
        assertEquals(2, loaded.plain.size());
        assertEquals("We're no strangers to love", loaded.plain.get(0));

        // An LRCLIB plain document stays plain/LRCLIB, not YTM.
        LyricsClient.Document lrc = LyricsClient.Document.plain("LRCLIB", lines);
        cache.save("lrcplain1", lrc);
        LyricsClient.Document lrcLoaded = cache.load("lrcplain1");
        assertEquals("LRCLIB", lrcLoaded.source);
    }
}
