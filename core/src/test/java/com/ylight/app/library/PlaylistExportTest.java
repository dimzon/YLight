package com.ylight.app.library;

import com.ylight.app.innertube.Track;

import org.junit.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

/** JVM tests for the playlist CSV/JSON export (KB-12c). */
public class PlaylistExportTest {

    private static List<Track> tracks(String... titles) {
        List<Track> out = new ArrayList<Track>();
        for (String t : titles) {
            out.add(new Track("id_" + t, t, "Artist", "3:00", null));
        }
        return out;
    }

    @Test
    public void csvEscapesQuotesCommasAndNewlines() {
        List<Track> tracks = new ArrayList<Track>();
        tracks.add(new Track("v1", "Say \"Hi\", then\ngo", "A, B", "1:00", null));
        String csv = PlaylistExport.toCsv(tracks);
        // Quotes doubled, the whole field quoted, newline kept inside.
        assertTrue(csv.contains("\"Say \"\"Hi\"\", then\ngo\""));
        assertTrue(csv.contains("\"A, B\""));
        assertTrue(csv.startsWith("position,title,artist,duration,url\r\n"));
    }

    @Test
    public void csvKeepsFormulasAsText() {
        List<Track> tracks = tracks("=HYPERLINK(\"http://x\")", "+1, Plain", "'@me", "-2", "-x");
        String csv = PlaylistExport.toCsv(tracks);
        String[] lines = csv.split("\r\n");
        // =, +, @ and a leading -digit are prefixed with a quote; "-x" is not.
        assertTrue(lines[1].contains("\"'=HYPERLINK"));
        assertTrue(lines[2].contains("\"'+1, Plain\""));
        assertTrue(lines[3].contains("\"''@me\"") || lines[3].contains("\"'@me\""));
        assertTrue(lines[4].contains("\"'-2\""));
        assertTrue(lines[5].contains("\"-x\""));
    }

    @Test
    public void formulaLikeDetection() {
        assertTrue(PlaylistExport.formulaLike("=1"));
        assertTrue(PlaylistExport.formulaLike("+1"));
        assertTrue(PlaylistExport.formulaLike("@x"));
        assertTrue(PlaylistExport.formulaLike("-2"));
        assertTrue(PlaylistExport.formulaLike("\tx"));
        assertFalse(PlaylistExport.formulaLike("Song - Remix"));
        assertFalse(PlaylistExport.formulaLike("-x"));
        assertFalse(PlaylistExport.formulaLike(""));
        assertFalse(PlaylistExport.formulaLike(null));
    }

    @Test
    public void jsonIsValidAndOrdered() {
        List<Track> tracks = tracks("One", "Two");
        String json = PlaylistExport.toJson("My List", tracks);
        assertTrue(json.contains("\"title\": \"My List\""));
        assertTrue(json.contains("\"position\": 1"));
        assertTrue(json.contains("\"position\": 2"));
        assertTrue(json.contains("https://music.youtube.com/watch?v=id_One"));
        // Order preserved.
        assertTrue(json.indexOf("id_One") < json.indexOf("id_Two"));
        // Escaping.
        List<Track> special = new ArrayList<Track>();
        special.add(new Track("v", "a\"b\\c", null, null, null));
        String esc = PlaylistExport.toJson(null, special);
        assertTrue(esc.contains("a\\\"b\\\\c"));
        assertTrue(esc.contains("\"title\": null"));
    }
}
