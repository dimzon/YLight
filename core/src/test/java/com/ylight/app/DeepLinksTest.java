package com.ylight.app;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;

/** JVM tests for deeplink/share URL parsing. */
public class DeepLinksTest {

    @Test
    public void watchUrls() {
        assertEquals("dQw4w9WgXcQ",
                DeepLinks.videoId("https://www.youtube.com/watch?v=dQw4w9WgXcQ"));
        assertEquals("dQw4w9WgXcQ",
                DeepLinks.videoId("https://music.youtube.com/watch?v=dQw4w9WgXcQ&list=RDAMVM"));
        assertEquals("dQw4w9WgXcQ",
                DeepLinks.videoId("https://m.youtube.com/watch?v=dQw4w9WgXcQ&feature=share"));
    }

    @Test
    public void shortAndPathUrls() {
        assertEquals("dQw4w9WgXcQ", DeepLinks.videoId("https://youtu.be/dQw4w9WgXcQ?t=42"));
        assertEquals("dQw4w9WgXcQ",
                DeepLinks.videoId("https://www.youtube.com/shorts/dQw4w9WgXcQ"));
        assertEquals("dQw4w9WgXcQ",
                DeepLinks.videoId("https://www.youtube.com/live/dQw4w9WgXcQ"));
        assertEquals("dQw4w9WgXcQ",
                DeepLinks.videoId("https://www.youtube.com/embed/dQw4w9WgXcQ"));
    }

    @Test
    public void sharedTextAndGarbage() {
        assertEquals("dQw4w9WgXcQ", DeepLinks.videoId(
                "Посмотри это видео: https://youtu.be/dQw4w9WgXcQ — рекомендую"));
        assertNull(DeepLinks.videoId("just some text without a link"));
        assertNull(DeepLinks.videoId("https://youtu.be/short"));
        assertNull(DeepLinks.videoId(null));
    }
}
