package com.ylight.app.innertube;

import org.junit.After;
import org.junit.Test;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;

public class TvPlayerExtrasMediaUrlTest {

    private static final String PLAYER = "https://www.youtube.com/s/player/abc/tv-player-es6-tcl.vflset/tv-player-es6-tcl.js";

    private static TvPlayerExtras.Build build() {
        return new TvPlayerExtras.Build("abc", PLAYER, "player source", 1, null);
    }

    @After
    public void clearProcessor() {
        TvPlayerExtras.setMediaUrlProcessor(null);
    }

    @Test
    public void replacesOnlyTheNValueAndKeepsEveryOtherByte() throws Exception {
        List<String> calls = new ArrayList<String>();
        TvPlayerExtras.setMediaUrlProcessor((url, source, input) -> {
            calls.add(url + "|" + source + "|" + input);
            return "prepared_n-1";
        });
        String url = "https://rr1.googlevideo.com/videoplayback?sig=a%3D&n=abc%2B&x=%20%2f&y=z#frag";
        assertEquals("https://rr1.googlevideo.com/videoplayback?sig=a%3D&n=prepared_n-1&x=%20%2f&y=z#frag",
                TvPlayerExtras.prepareStreamUrl(url, build()));
        assertEquals(1, calls.size());
        assertEquals(PLAYER + "|player source|abc+", calls.get(0));
    }

    @Test
    public void leavesUrlsWithoutNAlone() throws Exception {
        TvPlayerExtras.setMediaUrlProcessor((url, source, input) -> {
            throw new AssertionError("processor must not run");
        });
        String url = "https://rr1.googlevideo.com/videoplayback?sig=a%3D&x=%20";
        assertEquals(url, TvPlayerExtras.prepareStreamUrl(url, build()));
    }

    @Test
    public void withoutAProcessorTheIssuedAddressIsUsedAsIs() throws Exception {
        String url = "https://rr1.googlevideo.com/videoplayback?n=abc";
        assertEquals(url, TvPlayerExtras.prepareStreamUrl(url, build()));
    }

    @Test
    public void rejectsAnInvalidPreparedValue() {
        TvPlayerExtras.setMediaUrlProcessor((url, source, input) -> "bad&value");
        assertThrows(IOException.class, () -> TvPlayerExtras.prepareStreamUrl(
                "https://rr1.googlevideo.com/videoplayback?n=abc", build()));
    }
}
