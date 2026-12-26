package com.ylight.app.innertube;

import org.json.JSONObject;
import org.junit.Test;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

/**
 * JVM tests for the artist page (KB-10): the immersive header (name,
 * listeners, radio seed) and its content shelves. Fixture is a live guest
 * response captured on the wire (Culture Club, UC...).
 */
public class ArtistParseTest {

    private static String readResource(String name) throws Exception {
        InputStream stream = ArtistParseTest.class.getClassLoader()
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
    public void parsesArtistHeader() throws Exception {
        JSONObject page = new JSONObject(readResource("artist.json"));
        YtMusic.ArtistPage artist = YtMusic.parseArtist(page);

        assertEquals("title", "Culture Club", artist.title);
        assertNotNull("radio seed", artist.radioPlaylistId);
        assertTrue("radio is a mix", artist.radioPlaylistId.startsWith("RD"));
        assertEquals("channel id", "UCdfnMLE8x991WuXK-3SRgNQ", artist.channelId);
    }

    @Test
    public void parsesArtistShelves() throws Exception {
        JSONObject page = new JSONObject(readResource("artist.json"));
        YtMusic.ArtistPage artist = YtMusic.parseArtist(page);

        assertFalse("shelves", artist.shelves.isEmpty());

        // First shelf is Top songs: track rows, not cards.
        YtMusic.RelatedShelf top = artist.shelves.get(0);
        assertEquals("Top songs", top.title);
        assertFalse("top tracks", top.tracks.isEmpty());
        assertTrue("top is songs", top.cards.isEmpty());
        assertNotNull(top.tracks.get(0).videoId);

        // Albums carousel: card rows with album browse ids.
        YtMusic.RelatedShelf albums = null;
        for (YtMusic.RelatedShelf shelf : artist.shelves) {
            if ("Albums".equals(shelf.title)) {
                albums = shelf;
            }
        }
        assertNotNull("albums shelf", albums);
        assertFalse("album cards", albums.cards.isEmpty());
        YtMusic.MixCard album = albums.cards.get(0);
        assertNotNull("album browse id", album.browseId);
        assertTrue("album id", album.browseId.startsWith("MPRE"));
    }

    @Test
    public void toleratesMissingHeader() {
        YtMusic.ArtistPage artist = YtMusic.parseArtist(new JSONObject());
        assertTrue(artist.shelves.isEmpty());
    }
}
