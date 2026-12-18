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

    @Test
    public void playlistLinks() {
        assertEquals("PLFgquLnL59alCl_2TQvOiD5Vgm1hCaGSI", DeepLinks.playlistId(
                "https://www.youtube.com/playlist?list=PLFgquLnL59alCl_2TQvOiD5Vgm1hCaGSI"));
        assertEquals("OLAK5uy_lWgSnYtucoR7Y", DeepLinks.playlistId(
                "https://music.youtube.com/playlist?list=OLAK5uy_lWgSnYtucoR7Y"));
        assertEquals("MPREb_9XuvvNYHzQi", DeepLinks.playlistId(
                "https://music.youtube.com/playlist?list=MPREb_9XuvvNYHzQi"));
        // Other params may surround list=.
        assertEquals("PL1234567890", DeepLinks.playlistId(
                "https://music.youtube.com/playlist?si=abc&list=PL1234567890&feature=share"));
        // Shared text around the link still parses.
        assertEquals("PL1234567890", DeepLinks.playlistId(
                "Плейлист: https://music.youtube.com/playlist?list=PL1234567890"));
    }

    @Test
    public void watchWithListIsNotAPlaylistLink() {
        // The video part of a watch link wins; no playlist-only handling.
        assertNull(DeepLinks.playlistId(
                "https://music.youtube.com/watch?v=dQw4w9WgXcQ&list=RDAMVMdQw4w9WgXcQ"));
        assertNull(DeepLinks.playlistId("just some text"));
        assertNull(DeepLinks.playlistId(null));
        assertNull(DeepLinks.playlistId("https://youtu.be/dQw4w9WgXcQ"));
    }
}
