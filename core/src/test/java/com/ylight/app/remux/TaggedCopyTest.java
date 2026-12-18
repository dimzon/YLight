package com.ylight.app.remux;

import org.junit.Test;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

/** JVM tests for the single tagged-copy entry point. */
public class TaggedCopyTest {

    private static final String M4A = "remux/sample.m4a";
    private static final String WEBM = "remux/sample.webm";
    private static final byte[] COVER = {9, 8, 7, 6, 5};

    private static byte[] resource(String name) throws Exception {
        InputStream stream = TaggedCopyTest.class.getClassLoader()
                .getResourceAsStream(name);
        assertNotNull("fixture not found: " + name, stream);
        java.io.ByteArrayOutputStream out = new java.io.ByteArrayOutputStream();
        byte[] buffer = new byte[8192];
        int read;
        while ((read = stream.read(buffer)) != -1) {
            out.write(buffer, 0, read);
        }
        return out.toByteArray();
    }

    private static File temp(byte[] data) throws Exception {
        File file = File.createTempFile("ylight-tagged-copy", ".bin");
        file.deleteOnExit();
        FileOutputStream out = new FileOutputStream(file);
        try {
            out.write(data);
        } finally {
            out.close();
        }
        return file;
    }

    private static byte[] readFile(File file) throws Exception {
        FileInputStream in = new FileInputStream(file);
        try {
            java.io.ByteArrayOutputStream out = new java.io.ByteArrayOutputStream();
            byte[] buffer = new byte[8192];
            int read;
            while ((read = in.read(buffer)) != -1) {
                out.write(buffer, 0, read);
            }
            return out.toByteArray();
        } finally {
            in.close();
        }
    }

    @Test
    public void mp4StreamProducesTaggedM4a() throws Exception {
        File in = temp(resource(M4A));
        File out = new File(in.getAbsolutePath() + ".out");
        File result = TaggedCopy.remux(in, out,
                "audio/mp4; codecs=\"mp4a.40.2\"",
                new RemuxMetadata("T", "A", null, COVER, false, "dQw4w9WgXcQ"));
        assertNotNull("mp4 remux must succeed", result);
        assertEquals(out, result);
        assertTrue("tagged copy is bigger than the raw stream",
                readFile(out).length > readFile(in).length);
    }

    @Test
    public void webmStreamProducesTaggedMka() throws Exception {
        File in = temp(resource(WEBM));
        File out = new File(in.getAbsolutePath() + ".out");
        File result = TaggedCopy.remux(in, out,
                "audio/webm; codecs=\"opus\"",
                new RemuxMetadata("T", "A", null, COVER, false, "dQw4w9WgXcQ"));
        assertNotNull("webm remux must succeed", result);
        assertEquals(out, result);
        assertTrue("tagged copy is bigger than the raw stream",
                readFile(out).length > readFile(in).length);
    }

    @Test
    public void unsupportedContainerIsRefused() throws Exception {
        File in = temp(resource(WEBM));
        File out = new File(in.getAbsolutePath() + ".out");
        assertNull(TaggedCopy.remux(in, out, "audio/unknown",
                new RemuxMetadata("T", "A", null, COVER, false, "dQw4w9WgXcQ")));
        assertFalse("no output may appear for an unsupported container",
                out.exists());
        assertTrue(TaggedCopy.supportsTagging("audio/mp4; codecs=\"mp4a.40.2\""));
        assertTrue(TaggedCopy.supportsTagging("audio/webm; codecs=\"opus\""));
        assertFalse(TaggedCopy.supportsTagging("audio/unknown"));
        assertFalse(TaggedCopy.supportsTagging(null));
    }

    @Test
    public void emptyMetadataIsRefused() throws Exception {
        File in = temp(resource(M4A));
        File out = new File(in.getAbsolutePath() + ".out");
        assertNull(TaggedCopy.remux(in, out, "audio/mp4; codecs=\"mp4a.40.2\"",
                new RemuxMetadata(null, null, null, null, false, null)));
        assertFalse(out.exists());
    }

    @Test
    public void failedRemuxRemovesOutput() throws Exception {
        // Garbage input cannot be parsed as mp4: the gate must clean up.
        File in = temp(new byte[]{1, 2, 3, 4, 5, 6, 7, 8});
        File out = new File(in.getAbsolutePath() + ".out");
        assertNull(TaggedCopy.remux(in, out, "audio/mp4; codecs=\"mp4a.40.2\"",
                new RemuxMetadata("T", "A", null, COVER, false, "dQw4w9WgXcQ")));
        assertFalse(out.exists());
    }
}
