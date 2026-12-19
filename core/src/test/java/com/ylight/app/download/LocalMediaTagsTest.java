package com.ylight.app.download;

import com.ylight.app.remux.RemuxMetadata;
import com.ylight.app.remux.TaggedCopy;

import org.junit.Test;

import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;

import static org.junit.Assert.assertArrayEquals;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

public class LocalMediaTagsTest {

    private static final byte[] COVER = {9, 8, 7, 6, 5};

    private static File fixture(String resource) throws Exception {
        InputStream in = LocalMediaTagsTest.class.getClassLoader()
                .getResourceAsStream(resource);
        assertNotNull("fixture not found: " + resource, in);
        File file = File.createTempFile("ylight-tags", ".bin");
        file.deleteOnExit();
        FileOutputStream out = new FileOutputStream(file);
        try {
            byte[] buffer = new byte[8192];
            int read;
            while ((read = in.read(buffer)) != -1) {
                out.write(buffer, 0, read);
            }
        } finally {
            out.close();
            in.close();
        }
        return file;
    }

    @Test
    public void readsM4aTagsDurationAndCover() throws Exception {
        File in = fixture("remux/sample.m4a");
        File out = new File(in.getAbsolutePath() + ".tagged.m4a");
        File tagged = TaggedCopy.remux(in, out, "audio/mp4; codecs=\"mp4a.40.2\"",
                new RemuxMetadata("T", "A", "Al", COVER, false, "dQw4w9WgXcQ"));
        assertNotNull(tagged);
        LocalMediaTags.Info info = LocalMediaTags.read(tagged, true);
        assertEquals("dQw4w9WgXcQ", info.videoId);
        assertEquals("T", info.title);
        assertEquals("A", info.artist);
        assertEquals("Al", info.album);
        assertEquals("audio/mp4", info.mimeType);
        assertArrayEquals(COVER, info.cover);
        assertEquals("image/jpeg", info.coverMime);
        assertTrue(info.durationMs >= 0);
        LocalMediaTags.Info noCover = LocalMediaTags.read(tagged, false);
        assertNull(noCover.cover);
    }

    @Test
    public void readsMatroskaTagsDurationAndCover() throws Exception {
        File in = fixture("remux/sample.webm");
        File out = new File(in.getAbsolutePath() + ".tagged.mka");
        File tagged = TaggedCopy.remux(in, out, "audio/webm; codecs=\"opus\"",
                new RemuxMetadata("T", "A", "Al", COVER, false, "dQw4w9WgXcQ"));
        assertNotNull(tagged);
        LocalMediaTags.Info info = LocalMediaTags.read(tagged, true);
        assertEquals("dQw4w9WgXcQ", info.videoId);
        assertEquals("T", info.title);
        assertEquals("A", info.artist);
        assertEquals("Al", info.album);
        assertEquals("audio/x-matroska", info.mimeType);
        assertArrayEquals(COVER, info.cover);
        assertEquals("image/jpeg", info.coverMime);
        assertTrue("duration read from Segment Info", info.durationMs > 0);
        assertNotNull(info.durationText());
    }
}
