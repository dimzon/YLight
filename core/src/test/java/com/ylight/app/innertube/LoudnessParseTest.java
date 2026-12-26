package com.ylight.app.innertube;

import org.json.JSONObject;
import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

/** JVM tests for reading loudness out of a /player response (KB-04). */
public class LoudnessParseTest {

    @Test
    public void formatLoudnessWins() throws Exception {
        JSONObject response = new JSONObject();
        JSONObject format = new JSONObject("{\"loudnessDb\": 6.86}");
        assertEquals(6.86f, YtMusic.loudnessDb(response, format), 1e-4f);
        // The live fixture value (audio formats all carried loudnessDb 6.86).
        JSONObject fixture = new JSONObject(
                "{\"itag\":251,\"loudnessDb\":6.85}");
        assertEquals(6.85f, YtMusic.loudnessDb(response, fixture), 1e-4f);
    }

    @Test
    public void fallsBackToPlayerConfigAudioConfig() throws Exception {
        JSONObject response = new JSONObject(
                "{\"playerConfig\":{\"audioConfig\":{"
                        + "\"trackAbsoluteLoudnessLkfs\":-7.14,"
                        + "\"loudnessTargetLkfs\":-14}}}");
        // -7.14 - (-14) = +6.86 dB relative to the target.
        assertEquals(6.86f, YtMusic.loudnessDb(response, new JSONObject()), 1e-4f);

        JSONObject perceptual = new JSONObject(
                "{\"playerConfig\":{\"audioConfig\":{"
                        + "\"perceptualLoudnessDb\":-20}}}");
        // No target stated: the -14 LUFS default applies (-6 dB).
        assertEquals(-6f, YtMusic.loudnessDb(perceptual, null), 1e-4f);
    }

    @Test
    public void unknownWhenNoLoudnessInResponse() throws Exception {
        assertTrue(Float.isNaN(YtMusic.loudnessDb(new JSONObject(), new JSONObject())));
        assertTrue(Float.isNaN(YtMusic.loudnessDb(null, null)));
        // A format-level null is not a value.
        JSONObject nullFormat = new JSONObject("{\"loudnessDb\":null}");
        assertTrue(Float.isNaN(YtMusic.loudnessDb(new JSONObject(), nullFormat)));
    }
}
