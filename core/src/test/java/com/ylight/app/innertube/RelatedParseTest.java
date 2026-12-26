package com.ylight.app.innertube;

import org.json.JSONObject;
import org.junit.Test;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

/**
 * JVM tests for the Related surface (KB-01): the watch-next Related tab id
 * (MPTR...) and the shelves of its browse page. Fixture is a live guest
 * response captured on the wire (Rick Astley - Never Gonna Give You Up).
 */
public class RelatedParseTest {

    private static String readResource(String name) throws Exception {
        InputStream stream = RelatedParseTest.class.getClassLoader()
                .getResourceAsStream(name);
        assertNotNull("fixture not found: " + name, stream);
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        byte[] buffer = new byte[16 * 1024];
        int read;
        while ((read = stream.read(buffer)) != -1) {
            out.write(buffer, 0, read);
        }
        return new String(out.toByteArray(), StandardCharsets.UTF_8);
    }

    @Test
    public void findsRelatedTabBrowseId() throws Exception {
        JSONObject next = new JSONObject(readResource("next-related.json"));
        String browseId = YtMusic.relatedBrowseId(next);
        assertNotNull("MPTR tab", browseId);
        assertTrue("browse id", browseId.startsWith("MPTR"));
    }

    @Test
    public void ignoresNonRelatedTabs() {
        JSONObject next = new JSONObject();
        // No tabs at all -> no browse id, never a crash.
        assertNull(YtMusic.relatedBrowseId(next));

        JSONObject tabs = new JSONObject(
                "{\"contents\":{\"singleColumnMusicWatchNextResultsRenderer\":"
                        + "{\"tabbedRenderer\":{\"watchNextTabbedResultsRenderer\":"
                        + "{\"tabs\":["
                        + "{\"tabRenderer\":{\"title\":\"Lyrics\",\"endpoint\":"
                        + "{\"browseEndpoint\":{\"browseId\":\"MPLYabc\"}}}},"
                        + "{\"tabRenderer\":{\"title\":\"Up next\"}}"
                        + "]}}}}}}");
        // Only an MPLY (Lyrics) tab: not Related.
        assertNull(YtMusic.relatedBrowseId(tabs));
    }

    @Test
    public void parsesRelatedShelves() throws Exception {
        JSONObject page = new JSONObject(readResource("related.json"));
        List<YtMusic.RelatedShelf> shelves = YtMusic.parseRelated(page);

        // Live fixture: "You might also like", "Recommended playlists",
        // "Other performances", "Similar artists", artist shelf. The
        // musicDescriptionShelfRenderer section yields no carousel.
        assertEquals("shelves", 5, shelves.size());

        YtMusic.RelatedShelf songs = shelves.get(0);
        assertEquals("You might also like", songs.title);
        assertFalse("song rows", songs.tracks.isEmpty());
        assertTrue("no cards on a song shelf", songs.cards.isEmpty());
        Track first = songs.tracks.get(0);
        assertNotNull("track id", first.videoId);
        assertFalse("track id", first.videoId.isEmpty());
        assertNotNull("track title", first.title);

        YtMusic.RelatedShelf playlists = shelves.get(1);
        assertEquals("Recommended playlists", playlists.title);
        assertTrue("no tracks on a card shelf", playlists.tracks.isEmpty());
        assertFalse("card rows", playlists.cards.isEmpty());
        YtMusic.MixCard card = playlists.cards.get(0);
        assertNotNull("card browse id", card.browseId);
        assertFalse("card browse id", card.browseId.isEmpty());

        // Every parsed shelf holds at least one row.
        for (YtMusic.RelatedShelf shelf : shelves) {
            assertFalse("empty shelf", shelf.isEmpty());
            assertNotNull("shelf title", shelf.title);
        }
    }

    @Test
    public void toleratesMissingSections() {
        assertTrue(YtMusic.parseRelated(new JSONObject()).isEmpty());
    }
}
