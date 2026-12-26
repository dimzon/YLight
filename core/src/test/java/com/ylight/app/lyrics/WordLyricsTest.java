package com.ylight.app.lyrics;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

/** JVM tests for word-synced TTML lyrics (KB-13a/b). */
public class WordLyricsTest {

    private static final String TTML =
            "<tt xmlns=\"http://www.w3.org/ns/ttml\" itunes:timing=\"Word\">"
                    + "<body><div>"
                    + "<p begin=\"0:09.777\" end=\"0:12.151\">"
                    + "<span begin=\"0:09.777\" end=\"0:09.973\">The</span> "
                    + "<span begin=\"0:09.973\" end=\"0:10.330\">club</span> "
                    + "<span begin=\"0:10.330\" end=\"0:10.616\">isn't</span>"
                    + "</p>"
                    + "<p begin=\"0:12.151\" end=\"0:14.109\">"
                    + "<span begin=\"0:12.151\" end=\"0:12.500\">best</span> "
                    + "<span begin=\"0:12.500\" end=\"0:13.000\">place</span>"
                    + "</p>"
                    + "</div></body></tt>";

    @Test
    public void parsesLinesAndWords() {
        WordLyrics lyrics = WordLyrics.parseTtml(TTML);
        assertNotNull(lyrics);
        assertEquals(2, lyrics.lines.size());

        WordLyrics.Line first = lyrics.lines.get(0);
        assertEquals(9_777, first.startMs);
        assertEquals(12_151, first.endMs);
        assertEquals(3, first.words.size());
        assertEquals("The club isn't", first.text());
        assertEquals("The", first.words.get(0).text);
        assertEquals(9_777, first.words.get(0).startMs);
        assertEquals(9_973, first.words.get(0).endMs);
    }

    @Test
    public void findsActiveLineAndWord() {
        WordLyrics lyrics = WordLyrics.parseTtml(TTML);
        assertNotNull(lyrics);
        assertEquals(-1, lyrics.lineIndexAt(5_000));
        assertEquals(0, lyrics.lineIndexAt(9_800));
        assertEquals(1, lyrics.lineIndexAt(12_200));

        WordLyrics.Line first = lyrics.lines.get(0);
        assertEquals(0, first.wordIndexAt(9_800));  // "The"
        assertEquals(1, first.wordIndexAt(10_000)); // "club"
        assertEquals(2, first.wordIndexAt(10_400)); // "isn't"
    }

    @Test
    public void parsesTimeFormats() {
        assertEquals(9_777, WordLyrics.parseTime("0:09.777"));
        assertEquals(12_151, WordLyrics.parseTime("0:12.151"));
        assertEquals(75_000, WordLyrics.parseTime("1:15"));
        assertEquals(3_725_000, WordLyrics.parseTime("1:02:05"));
        assertEquals(1_500, WordLyrics.parseTime("1.5"));
        assertEquals(-1, WordLyrics.parseTime("abc"));
        assertEquals(-1, WordLyrics.parseTime(null));
    }

    @Test
    public void decodesEntitiesInWords() {
        String ttml = "<tt><body><div>"
                + "<p begin=\"0:01.000\" end=\"0:02.000\">"
                + "<span begin=\"0:01.000\" end=\"0:01.500\">R&amp;B</span> "
                + "<span begin=\"0:01.500\" end=\"0:02.000\">&lt;soul&gt;</span>"
                + "</p></div></body></tt>";
        WordLyrics lyrics = WordLyrics.parseTtml(ttml);
        assertNotNull(lyrics);
        assertEquals("R&B", lyrics.lines.get(0).words.get(0).text);
        assertEquals("<soul>", lyrics.lines.get(0).words.get(1).text);
    }

    @Test
    public void returnsNullWhenNoTimedLines() {
        assertNull(WordLyrics.parseTtml(""));
        assertNull(WordLyrics.parseTtml(null));
        assertNull(WordLyrics.parseTtml("<tt><body>plain text</body></tt>"));
        assertNull(WordLyrics.parseTtml("<p>no timing</p>"));
    }

    @Test
    public void parsesRealUnisonShape() {
        // A trimmed real Unison TTML (itunes:timing="Word", composer namespace).
        String ttml = "<tt xmlns=\"http://www.w3.org/ns/ttml\" "
                + "xmlns:itunes=\"http://music.apple.com/lyric-ttml-internal\" "
                + "ttp:timeBase=\"media\" xml:lang=\"en\" itunes:timing=\"Word\">"
                + "<body><div>"
                + "<p begin=\"0:09.777\" end=\"0:12.151\" itunes:key=\"L1\">"
                + "<span begin=\"0:09.777\" end=\"0:09.973\">The</span> "
                + "<span begin=\"0:09.973\" end=\"0:10.330\">club</span>"
                + "</p></div></body></tt>";
        WordLyrics lyrics = WordLyrics.parseTtml(ttml);
        assertNotNull(lyrics);
        assertEquals(1, lyrics.lines.size());
        assertEquals(2, lyrics.lines.get(0).words.size());
    }
}
