package com.ylight.app.remux;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class DownloadFormatTest {

    @Test
    public void mp4StreamBecomesTaggedM4a() {
        DownloadFormat format = DownloadFormat.of("audio/mp4; codecs=\"mp4a.40.2\"");
        assertEquals("m4a", format.extension);
        assertEquals("audio/mp4; codecs=\"mp4a.40.2\"", format.storageMime);
        assertTrue("m4a remuxes ilst tags", format.remux);
        assertFalse(format.webm);
    }

    @Test
    public void webmStreamBecomesMatroskaAudio() {
        DownloadFormat format = DownloadFormat.of("audio/webm; codecs=\"opus\"");
        assertEquals("mka", format.extension);
        assertEquals("audio/x-matroska", format.storageMime);
        assertTrue("webm remuxes Tags/Attachments", format.remux);
        assertTrue(format.webm);
    }

    @Test
    public void unknownMimeFallsBackToPlainM4a() {
        DownloadFormat format = DownloadFormat.of(null);
        assertEquals("m4a", format.extension);
        assertEquals("audio/mp4", format.storageMime);
        assertFalse("nothing to remux without a known container", format.remux);
        assertFalse(format.webm);

        DownloadFormat audioOnly = DownloadFormat.of("audio/unknown");
        assertEquals("audio/mp4", audioOnly.storageMime);
        assertFalse(audioOnly.remux);
    }
}
