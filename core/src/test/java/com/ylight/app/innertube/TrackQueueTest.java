package com.ylight.app.innertube;

import org.junit.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

/**
 * The queue invariant: only bare 11-char video ids enter. Pseudo-rows from
 * unified UI lists ("channel:UC...", "server:VL...", "album:MPRE...") and
 * browse ids must never reach the stored queue.
 */
public class TrackQueueTest {

    private static Track track(String videoId) {
        return new Track(videoId, "title", "author", null, null);
    }

    @Test
    public void keepsValidIds() {
        assertTrue(TrackQueue.isPlayable(track("dQw4w9WgXcQ")));
        assertTrue(TrackQueue.isPlayable(track("abcXYZ09_-1")));
        assertTrue(TrackQueue.isPlayableVideoId("dQw4w9WgXcQ"));
    }

    @Test
    public void rejectsGarbage() {
        assertFalse(TrackQueue.isPlayable(null));
        assertFalse(TrackQueue.isPlayable(track(null)));
        assertFalse(TrackQueue.isPlayable(track("")));
        assertFalse(TrackQueue.isPlayable(track("channel:UCwNoBkSn4w8l4olCKDCTplQ")));
        assertFalse(TrackQueue.isPlayable(track("server:VLPLtL2G6uONzuBNU-VjF3fWeFWCeUWD14yc")));
        assertFalse(TrackQueue.isPlayable(track("album:MPREb9qK8y2s0vN1r")));
        assertFalse(TrackQueue.isPlayable(track("playlist:local-1")));
        assertFalse(TrackQueue.isPlayable(track("mix:dQw4w9WgXcQ")));
        assertFalse(TrackQueue.isPlayable(track("new_playlist:")));
        assertFalse(TrackQueue.isPlayable(track("VLPLtL2G6uONzuBNU-VjF3fWeFWCeUWD14yc")));
        assertFalse(TrackQueue.isPlayable(track("PLtL2G6uONzuBNU-VjF3fWeFWCeUWD14yc")));
        assertFalse(TrackQueue.isPlayable(track("UCwNoBkSn4w8l4olCKDCTplQ")));
        assertFalse(TrackQueue.isPlayable(track("MPREb9qK8y2s0vN1rX4")));
        assertFalse(TrackQueue.isPlayable(track("RDdQw4w9WgXcQ")));
        assertFalse(TrackQueue.isPlayable(track("dQw4w9WgXc")));   // 10 chars
        assertFalse(TrackQueue.isPlayable(track("dQw4w9WgXcQQ"))); // 12 chars
        assertFalse(TrackQueue.isPlayable(track("dQw4w9WgXc!")));  // bad char
        assertFalse(TrackQueue.isPlayableVideoId(null));
    }

    @Test
    public void addIgnoresGarbage() {
        TrackQueue queue = new TrackQueue();
        assertTrue(queue.add(track("dQw4w9WgXcQ")));
        assertFalse(queue.add(track("channel:UCwNoBkSn4w8l4olCKDCTplQ")));
        assertFalse(queue.add(null));
        assertEquals(1, queue.size());
        assertEquals("dQw4w9WgXcQ", queue.get(0).videoId);
    }

    @Test
    public void indexedAddIgnoresGarbage() {
        TrackQueue queue = new TrackQueue();
        queue.add(track("aaaaaaaaaaa"));
        queue.add(0, track("server:VLPLxxxx"));
        queue.add(1, track("bbbbbbbbbbb"));
        assertEquals(2, queue.size());
        assertEquals("aaaaaaaaaaa", queue.get(0).videoId);
        assertEquals("bbbbbbbbbbb", queue.get(1).videoId);
    }

    @Test
    public void addAllFiltersAndPreservesOrder() {
        TrackQueue queue = new TrackQueue();
        boolean changed = queue.addAll(Arrays.asList(
                track("channel:UCwNoBkSn4w8l4olCKDCTplQ"),
                track("aaaaaaaaaaa"),
                null,
                track(""),
                track("bbbbbbbbbbb")));
        assertTrue(changed);
        assertEquals(2, queue.size());
        assertEquals("aaaaaaaaaaa", queue.get(0).videoId);
        assertEquals("bbbbbbbbbbb", queue.get(1).videoId);
    }

    @Test
    public void indexedAddAllFilters() {
        TrackQueue queue = new TrackQueue();
        queue.add(track("aaaaaaaaaaa"));
        queue.addAll(1, Arrays.asList(
                track("mix:ccccccccccc"),
                track("bbbbbbbbbbb"),
                track("ccccccccccc")));
        assertEquals(3, queue.size());
        assertEquals("bbbbbbbbbbb", queue.get(1).videoId);
        assertEquals("ccccccccccc", queue.get(2).videoId);
    }

    @Test
    public void constructorFilters() {
        TrackQueue queue = new TrackQueue(Arrays.asList(
                track("album:MPRExxxx"), track("aaaaaaaaaaa")));
        assertEquals(1, queue.size());
    }

    @Test
    public void sanitizeNullAndEmpty() {
        assertTrue(TrackQueue.sanitize(null).isEmpty());
        assertTrue(TrackQueue.sanitize(new ArrayList<Track>()).isEmpty());
        assertEquals(0, TrackQueue.mappedIndex(null, 3));
    }

    @Test
    public void mappedIndexCountsOnlyPlayableBefore() {
        List<Track> raw = Arrays.asList(
                track("channel:UCwNoBkSn4w8l4olCKDCTplQ"), // garbage
                track("aaaaaaaaaaa"),                      // valid -> clean 0
                track(""),                                 // garbage
                track("bbbbbbbbbbb"));                     // valid -> clean 1
        assertEquals(0, TrackQueue.mappedIndex(raw, 0));
        assertEquals(0, TrackQueue.mappedIndex(raw, 1));
        assertEquals(1, TrackQueue.mappedIndex(raw, 2));
        assertEquals(1, TrackQueue.mappedIndex(raw, 3));
        // Past the end: counts every playable item (callers clamp).
        assertEquals(2, TrackQueue.mappedIndex(raw, 4));
        assertEquals(2, TrackQueue.mappedIndex(raw, 99));
        assertEquals(0, TrackQueue.mappedIndex(raw, -1));
    }

    @Test
    public void duplicatesKept() {
        // Dedupe is the callers' policy, not the queue invariant's.
        TrackQueue queue = new TrackQueue();
        queue.add(track("aaaaaaaaaaa"));
        queue.add(track("aaaaaaaaaaa"));
        assertEquals(2, queue.size());
    }
}
