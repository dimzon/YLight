package com.ylight.app.player;

import org.json.JSONObject;
import org.junit.Test;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

/** JVM tests for the "Most replayed" graph (port of Kinada heatmap.rs). */
public class HeatmapTest {

    /** Mr. Brightside's song version (m2zUrruKjDQ, 3:43), rounded. */
    private static final float[] BRIGHTSIDE = {
            1.0f, 0.7f, 0.7f, 0.71f, 0.7f, 0.69f, 0.69f, 0.68f, 0.68f, 0.69f,
            0.68f, 0.68f, 0.68f, 0.68f, 0.68f, 0.68f, 0.67f, 0.65f, 0.65f, 0.64f,
            0.64f, 0.65f, 0.66f, 0.66f, 0.68f, 0.7f, 0.73f, 0.72f, 0.71f, 0.69f,
            0.67f, 0.66f, 0.64f, 0.62f, 0.6f, 0.58f, 0.56f, 0.55f, 0.53f, 0.55f,
            0.5f, 0.49f, 0.48f, 0.49f, 0.48f, 0.47f, 0.47f, 0.46f, 0.46f, 0.46f,
            0.46f, 0.45f, 0.45f, 0.46f, 0.45f, 0.45f, 0.45f, 0.44f, 0.43f, 0.43f,
            0.43f, 0.43f, 0.43f, 0.43f, 0.43f, 0.44f, 0.45f, 0.46f, 0.45f, 0.45f,
            0.44f, 0.43f, 0.42f, 0.41f, 0.43f, 0.39f, 0.37f, 0.36f, 0.35f, 0.32f,
            0.3f, 0.29f, 0.28f, 0.27f, 0.26f, 0.25f, 0.24f, 0.23f, 0.22f, 0.21f,
            0.2f, 0.23f, 0.21f, 0.16f, 0.14f, 0.12f, 0.09f, 0.06f, 0.02f, 0.0f};

    /** Strobe's song version (9P5gQXslrR0, 10:35): the drop at 6:40. */
    private static final float[] STROBE = {
            0.59f, 0.43f, 0.44f, 0.45f, 0.46f, 0.46f, 0.46f, 0.46f, 0.46f, 0.47f,
            0.47f, 0.47f, 0.48f, 0.47f, 0.48f, 0.48f, 0.48f, 0.48f, 0.49f, 0.49f,
            0.49f, 0.5f, 0.5f, 0.5f, 0.51f, 0.51f, 0.52f, 0.52f, 0.51f, 0.52f,
            0.52f, 0.53f, 0.54f, 0.54f, 0.54f, 0.55f, 0.56f, 0.58f, 0.6f, 0.6f,
            0.59f, 0.6f, 0.61f, 0.62f, 0.63f, 0.63f, 0.64f, 0.66f, 0.66f, 0.68f,
            0.69f, 0.72f, 0.75f, 0.78f, 0.83f, 0.88f, 0.89f, 0.9f, 0.92f, 0.92f,
            0.93f, 0.94f, 0.95f, 0.96f, 0.99f, 1.0f, 0.99f, 0.9f, 0.84f, 0.81f,
            0.78f, 0.74f, 0.71f, 0.68f, 0.65f, 0.63f, 0.6f, 0.58f, 0.56f, 0.54f,
            0.52f, 0.48f, 0.45f, 0.43f, 0.4f, 0.38f, 0.35f, 0.33f, 0.3f, 0.27f,
            0.23f, 0.21f, 0.18f, 0.16f, 0.14f, 0.13f, 0.11f, 0.09f, 0.06f, 0.04f,
            0.02f, 0.0f};

    private static String readResource(String name) throws Exception {
        InputStream stream = HeatmapTest.class.getClassLoader()
                .getResourceAsStream(name);
        assertNotNull("fixture not found: " + name, stream);
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        byte[] buffer = new byte[16 * 1024];
        int read;
        while ((read = stream.read(buffer)) != -1) {
            out.write(buffer, 0, read);
        }
        return new String(out.toByteArray(), StandardCharsets.UTF_8);
    }

    @Test
    public void parsesTheGraphFromWebNext() throws Exception {
        // Real WEB next fixture: markers have string start/duration and double score.
        Heatmap heatmap = Heatmap.parse(new JSONObject(readResource("web-next.json")));
        assertNotNull(heatmap);
        assertEquals(100, heatmap.points().length);
        assertEquals(205.0f, heatmap.secs(), 0.01f);
        assertTrue(heatmap.fits(205.0f));
        assertTrue(heatmap.fits(208.0f));
        assertFalse(heatmap.fits(260.0f));
        for (float point : heatmap.points()) {
            assertTrue("point " + point, point >= 0f && point <= 1f);
        }
    }

    @Test
    public void parsesLegacyPlayerOverlayHeatmap() throws Exception {
        StringBuilder markers = new StringBuilder();
        for (int i = 0; i < 10; i++) {
            if (i > 0) {
                markers.append(',');
            }
            markers.append("{\"heatMarkerRenderer\":{\"timeRangeStartMillis\":")
                    .append(i * 1000)
                    .append(",\"markerDurationMillis\":1000,"
                            + "\"heatMarkerIntensityScoreNormalized\":").append(i == 5 ? 1.0 : 0.2)
                    .append("}}");
        }
        JSONObject response = new JSONObject(
                "{\"playerOverlays\":{\"playerOverlayRenderer\":{"
                        + "\"decoratedPlayerBarRenderer\":{\"decoratedPlayerBarRenderer\":{"
                        + "\"playerBar\":{\"multiMarkersPlayerBarRenderer\":{\"markersMap\":["
                        + "{\"value\":{\"heatmap\":{\"heatmapRenderer\":{\"heatMarkers\":["
                        + markers + "]}}}}]}}}}}}}");
        Heatmap heatmap = Heatmap.parse(response);
        assertNotNull(heatmap);
        assertEquals(10, heatmap.points().length);
        assertEquals(10.0f, heatmap.secs(), 0.01f);
        assertNotNull(heatmap.peak());
    }

    @Test
    public void videoWithoutGraphHasNone() throws Exception {
        assertNull(Heatmap.parse(new JSONObject("{\"contents\":{}}")));
        assertNull(Heatmap.parse(new JSONObject(
                "{\"frameworkUpdates\":{\"entityBatchUpdate\":{\"mutations\":["
                        + "{\"payload\":{\"macroMarkersListEntity\":{\"markersList\":"
                        + "{\"markerType\":\"MARKER_TYPE_TIMESTAMPS\",\"markers\":[]}}}}]}}}")));
    }

    @Test
    public void chorusStandsOutOfTheSlope() {
        Heatmap heatmap = Heatmap.shape(BRIGHTSIDE, 223.0f);
        assertNotNull(heatmap);
        Float peak = heatmap.peak();
        assertNotNull(peak);
        assertTrue("peak " + peak, peak >= 0.23f && peak <= 0.30f);
        assertTrue(heatmap.at(0.265f) > heatmap.at(0.1f));
    }

    @Test
    public void dropIsThePeak() {
        Heatmap heatmap = Heatmap.shape(STROBE, 635.0f);
        assertNotNull(heatmap);
        Float peak = heatmap.peak();
        assertNotNull(peak);
        float at = peak * 635.0f;
        assertTrue("peak at " + at, at >= 380.0f && at <= 420.0f);
    }

    @Test
    public void straightThroughSongHasNoPeak() {
        float[] falling = new float[100];
        for (int i = 0; i < falling.length; i++) {
            falling[i] = 1.0f - i / 100.0f;
        }
        Heatmap heatmap = Heatmap.shape(falling, 200.0f);
        assertNotNull(heatmap);
        assertNull(heatmap.peak());
    }

    @Test
    public void riseToTheLastMomentIsNoPeak() {
        float[] rising = new float[100];
        for (int i = 0; i < rising.length; i++) {
            rising[i] = i < 97 ? 0.3f : 1.0f;
        }
        Heatmap heatmap = Heatmap.shape(rising, 200.0f);
        assertNotNull(heatmap);
        assertNull(heatmap.peak());
    }

    @Test
    public void curveGoesThroughThePointsWithoutOvershooting() {
        Heatmap heatmap = new Heatmap(new float[]{0f, 0f, 1f, 1f, 0.2f}, 10f, null);
        // Through each point's middle.
        assertEquals(1.0f, heatmap.at(0.5f), 1e-5f);
        assertEquals(0.2f, heatmap.at(0.9f), 1e-5f);
        for (int i = 0; i <= 100; i++) {
            float v = heatmap.at(i / 100f);
            assertTrue("v " + v, v >= 0f && v <= 1f);
        }
        // Flat between two equal points.
        assertEquals(0f, heatmap.at(0.15f), 1e-5f);
    }

    @Test
    public void tooShortGraphIsRejected() {
        assertNull(Heatmap.shape(new float[7], 10f));
        assertNull(Heatmap.shape(BRIGHTSIDE, 0f));
    }
}
