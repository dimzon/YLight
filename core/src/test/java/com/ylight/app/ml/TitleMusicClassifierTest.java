package com.ylight.app.ml;

import org.junit.Test;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class TitleMusicClassifierTest {
    private static byte[] modelBytes(int buckets, float bias, float scale, byte fill) {
        ByteBuffer buffer = ByteBuffer.allocate(16 + buckets).order(ByteOrder.LITTLE_ENDIAN);
        buffer.put(new byte[]{'R', 'T', 'M', '1'});
        buffer.putInt(buckets);
        buffer.putFloat(bias);
        buffer.putFloat(scale);
        for (int i = 0; i < buckets; i++) {
            buffer.put(fill);
        }
        return buffer.array();
    }

    @Test
    public void zeroWeightsReturnBiasProbability() throws Exception {
        TitleMusicClassifier classifier = new TitleMusicClassifier(
                modelBytes(1024, 0f, 1f, (byte) 0));

        assertEquals(0.5f, classifier.predictProbability("Any title", "Any author"), 0.0001f);
        assertTrue(classifier.isMusic("Any title", "Any author"));
    }

    @Test(expected = IOException.class)
    public void truncatedModelIsRejected() throws Exception {
        new TitleMusicClassifier(new byte[]{'R', 'T', 'M', '1'});
    }

    @Test
    public void bundledModelScoresObviousMusicAndNonMusicTitles() throws Exception {
        TitleMusicClassifier classifier = TitleMusicClassifier.loadBundled();

        assertTrue(classifier.predictProbability(
                "Metallica — Enter Sandman (Official Music Video)", "Metallica") > 0.8f);
        assertTrue(classifier.predictProbability(
                "Лекции по истории России. Часть 1", "Научный канал") < 0.5f);
    }
}
