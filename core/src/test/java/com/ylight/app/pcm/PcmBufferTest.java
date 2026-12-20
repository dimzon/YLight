package com.ylight.app.pcm;

import org.junit.Test;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public final class PcmBufferTest {

    @Test
    public void wrapsAroundPreservingInterleavedSamples() {
        PcmBuffer buffer = new PcmBuffer(3);
        float[] in = {1, 2, 3, 4, 5, 6, 7, 8}; // 4 frames stereo
        // Write in two chunks so the ring wraps.
        assertTrue(buffer.put(new float[]{1, 2, 3, 4}, 0, 2));
        assertEquals(2, buffer.framesAvailable());
        float[] out = new float[6];
        assertEquals(2, buffer.read(out, 0, 2));
        assertTrue(buffer.put(new float[]{5, 6, 7, 8}, 0, 2));
        assertEquals(2, buffer.framesAvailable());
        assertEquals(2, buffer.read(out, 0, 10));
        assertEquals(5f, out[0], 0f);
        assertEquals(6f, out[1], 0f);
        assertEquals(7f, out[2], 0f);
        assertEquals(8f, out[3], 0f);
        assertTrue(buffer.put(new float[]{9, 10, 11, 12, 13, 14}, 0, 3));
        assertEquals(3, buffer.framesAvailable());
        assertEquals(3, buffer.read(out, 0, 3));
        assertEquals(9f, out[0], 0f);
        assertEquals(14f, out[5], 0f);
    }

    @Test
    public void putBlocksWhenFullAndWakesOnRead() throws Exception {
        final PcmBuffer buffer = new PcmBuffer(2);
        assertTrue(buffer.put(new float[]{1, 2, 3, 4}, 0, 2));
        final CountDownLatch done = new CountDownLatch(1);
        final AtomicBoolean result = new AtomicBoolean();
        Thread writer = new Thread(new Runnable() {
            @Override
            public void run() {
                result.set(buffer.put(new float[]{5, 6}, 0, 1));
                done.countDown();
            }
        });
        writer.start();
        Thread.sleep(30);
        assertFalse("writer must block on a full buffer",
                done.await(10, TimeUnit.MILLISECONDS));
        float[] out = new float[4];
        assertEquals(2, buffer.read(out, 0, 2));
        assertTrue(done.await(2, TimeUnit.SECONDS));
        assertTrue(result.get());
        assertEquals(1, buffer.framesAvailable());
        assertEquals(1, buffer.read(out, 0, 10));
        assertEquals(5f, out[0], 0f);
        assertEquals(6f, out[1], 0f);
    }

    @Test
    public void closeUnblocksWaitingWriter() throws Exception {
        final PcmBuffer buffer = new PcmBuffer(1);
        assertTrue(buffer.put(new float[]{1, 2}, 0, 1));
        final AtomicBoolean result = new AtomicBoolean(true);
        Thread writer = new Thread(new Runnable() {
            @Override
            public void run() {
                result.set(buffer.put(new float[]{3, 4}, 0, 1));
            }
        });
        writer.start();
        Thread.sleep(20);
        buffer.close();
        writer.join(2000);
        assertFalse(writer.isAlive());
        assertFalse(result.get());
    }

    @Test
    public void eosAndErrorFlagsSurviveBufferedFrames() {
        PcmBuffer buffer = new PcmBuffer(4);
        assertTrue(buffer.put(new float[]{1, 2}, 0, 1));
        RuntimeException failure = new RuntimeException("boom");
        buffer.markError(failure);
        buffer.markEos();
        assertTrue(buffer.hasError());
        assertTrue(buffer.isEos());
        float[] out = new float[2];
        assertEquals(1, buffer.read(out, 0, 1));
        assertEquals(0, buffer.read(out, 0, 1));
    }
}
