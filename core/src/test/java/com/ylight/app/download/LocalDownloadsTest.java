package com.ylight.app.download;

import com.ylight.app.remux.RemuxMetadata;
import com.ylight.app.remux.TaggedCopy;

import org.junit.Test;

import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

public class LocalDownloadsTest {

    private static File copyResource(String resource, File target) throws Exception {
        InputStream in = LocalDownloadsTest.class.getClassLoader()
                .getResourceAsStream(resource);
        assertNotNull("fixture not found: " + resource, in);
        FileOutputStream out = new FileOutputStream(target);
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
        return target;
    }

    @Test
    public void scansRootsRefreshAndDropsDeletedFiles() throws Exception {
        File publicDir = new File(System.getProperty("java.io.tmpdir"),
                "ylight-downloads-" + System.nanoTime());
        File internalDir = new File(publicDir, "internal");
        assertTrue(publicDir.mkdirs());
        assertTrue(internalDir.mkdirs());
        File tagged = new File(publicDir, "Alice [qNu5UvsRNI8].mka");
        File raw = new File(internalDir, "Fallback [dQw4w9WgXcQ].m4a");
        try {
            File sourceWebm = copyResource("remux/sample.webm",
                    new File(publicDir, "source.webm"));
            assertNotNull(TaggedCopy.remux(sourceWebm, tagged,
                    "audio/webm; codecs=\"opus\"",
                    new RemuxMetadata("Alicia", "Artist", "Album",
                            new byte[]{1, 2, 3}, false, "qNu5UvsRNI8")));
            sourceWebm.delete();
            copyResource("remux/sample.m4a", raw);

            LocalDownloads downloads = new LocalDownloads(publicDir, internalDir);
            downloads.refresh();
            assertEquals(2, downloads.list().size());

            DownloadedFile alice = downloads.findByVideoId("qNu5UvsRNI8");
            assertNotNull(alice);
            assertEquals("Alicia", alice.title);
            assertEquals("Artist", alice.author);
            assertEquals("audio/x-matroska", alice.mimeType);
            assertTrue(alice.durationText() != null);

            DownloadedFile fallback = downloads.findByVideoId("dQw4w9WgXcQ");
            assertNotNull(fallback);
            assertEquals("Fallback [dQw4w9WgXcQ]", fallback.title);
            assertEquals("audio/mp4", fallback.mimeType);

            Set<String> ids = new HashSet<String>(Arrays.asList(
                    "qNu5UvsRNI8", "dQw4w9WgXcQ", "missing"));
            assertEquals(new HashSet<String>(Arrays.asList(
                    "qNu5UvsRNI8", "dQw4w9WgXcQ")),
                    downloads.videoIds(ids));

            assertTrue(raw.delete());
            downloads.refresh();
            assertEquals(1, downloads.list().size());
            assertNull(downloads.findByVideoId("dQw4w9WgXcQ"));
            assertNotNull(downloads.findByVideoId("qNu5UvsRNI8"));
        } finally {
            tagged.delete();
            raw.delete();
            internalDir.delete();
            publicDir.delete();
        }
    }
}
