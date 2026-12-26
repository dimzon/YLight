package com.ylight.app.player;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

/** JVM tests for the A-B repeat rules (KB-15b). */
public class AbLoopTest {

    @Test
    public void completesOnlyWithBothEndsLongEnough() {
        AbLoop loop = new AbLoop("v1");
        assertFalse(loop.isComplete());
        loop.setStart(10_000);
        assertFalse(loop.isComplete());
        loop.setEnd(20_000);
        assertTrue(loop.isComplete());
        assertEquals(Long.valueOf(10_000), loop.startMs());
        assertEquals(Long.valueOf(20_000), loop.endMs());
    }

    @Test
    public void tooShortStretchIsNoLoop() {
        AbLoop loop = new AbLoop("v1");
        loop.setStart(10_000);
        loop.setEnd(10_100); // 100 ms < MIN_LEN_MS: the start is dropped
        assertNull(loop.startMs());
        assertFalse(loop.isComplete());
    }

    @Test
    public void seekTargetOnlyAtTheEndOfACompleteLoop() {
        AbLoop loop = new AbLoop("v1");
        loop.setStart(10_000);
        loop.setEnd(20_000);
        assertEquals(-1, loop.seekTargetMs(0));
        assertEquals(-1, loop.seekTargetMs(15_000));
        assertEquals(-1, loop.seekTargetMs(19_999));
        assertEquals(10_000, loop.seekTargetMs(20_000));
        assertEquals(10_000, loop.seekTargetMs(25_000));
        // Incomplete loop never seeks.
        loop.clear();
        assertEquals(-1, loop.seekTargetMs(20_000));
    }

    @Test
    public void settingAnEndBeforeTheStartDropsTheStart() {
        AbLoop loop = new AbLoop("v1");
        loop.setStart(30_000);
        loop.setEnd(5_000);
        assertNull(loop.startMs());
        assertFalse(loop.isComplete());
    }
}
