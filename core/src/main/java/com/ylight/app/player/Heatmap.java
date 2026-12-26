package com.ylight.app.player;

import org.json.JSONArray;
import org.json.JSONObject;

/**
 * YouTube's "Most replayed" graph: how often each part of a video is watched
 * again, drawn over the seek bar. Only youtube.com's own web client gets it
 * (YouTube Music's next never carries it), for uploads with enough views.
 *
 * <p>Java port of Kinada {@code heatmap.rs} (GPL-3.0): the raw graph mostly
 * shows how many listeners are still there (a falling line), so the falling
 * fit comes off and only the bumps stay as the shape.
 */
public final class Heatmap {

    /** How much of the raw graph's overall shape stays under its highlights. */
    private static final float KEEP = 0.15f;

    /** Standout over the falling fit needed to call a part most replayed. */
    private static final float PEAK_MIN = 0.03f;

    private final float[] points;
    private final float secs;
    private final Float peak;

    Heatmap(float[] points, float secs, Float peak) {
        this.points = points;
        this.secs = secs;
        this.peak = peak;
    }

    /** Evenly spaced along the video, 0 to 1. */
    public float[] points() {
        return points;
    }

    /** The video's length the points span, in seconds. */
    public float secs() {
        return secs;
    }

    /**
     * Where the part replayed most stands out, as a fraction of the way
     * through; null when nothing does (a song played straight through).
     */
    public Float peak() {
        return peak;
    }

    /**
     * Whether the graph was made for a cut of this length (in seconds).
     * Another upload's graph (a longer music video for the song, say) would
     * mark the wrong parts.
     */
    public boolean fits(float secs) {
        return Math.abs(this.secs - secs) <= Math.max(secs * 0.05f, 5f);
    }

    /**
     * Its height {@code t} of the way along (0 to 1): a monotone cubic through
     * the points, so the curve is smooth without rising above or dipping below
     * them in between (Fritsch-Carlson).
     */
    public float at(float t) {
        int n = points.length;
        if (n < 2) {
            return n == 1 ? points[0] : 0f;
        }
        // Each point sits in the middle of its stretch of the video.
        float clamped = Math.max(0f, Math.min(1f, t));
        float x = Math.max(0f, Math.min(n - 1f, clamped * n - 0.5f));
        int i = Math.min((int) x, n - 2);
        float u = x - i;
        float m0 = slope(i);
        float m1 = slope(i + 1);
        float u2 = u * u;
        float u3 = u2 * u;
        float y = (2f * u3 - 3f * u2 + 1f) * points[i]
                + (u3 - 2f * u2 + u) * m0
                + (-2f * u3 + 3f * u2) * points[i + 1]
                + (u3 - u2) * m1;
        return Math.max(0f, Math.min(1f, y));
    }

    private float slope(int k) {
        int n = points.length;
        float a = points[Math.max(0, k - 1)];
        float b = points[Math.min(n - 1, k + 1)];
        float l = points[k] - a;
        float r = b - points[k];
        // Flat at a turn, so it doesn't overshoot.
        if (l * r <= 0f) {
            return 0f;
        }
        return 2f * l * r / (l + r);
    }

    /** The graph in a next response; null when there is none or it is too short. */
    public static Heatmap parse(JSONObject response) {
        if (response == null) {
            return null;
        }
        JSONObject framework = response.optJSONObject("frameworkUpdates");
        JSONObject batch = framework != null
                ? framework.optJSONObject("entityBatchUpdate") : null;
        JSONArray mutations = batch != null ? batch.optJSONArray("mutations") : null;
        JSONObject markersList = null;
        for (int i = 0; mutations != null && i < mutations.length(); i++) {
            JSONObject mutation = mutations.optJSONObject(i);
            JSONObject payload = mutation != null
                    ? mutation.optJSONObject("payload") : null;
            JSONObject entity = payload != null
                    ? payload.optJSONObject("macroMarkersListEntity") : null;
            JSONObject list = entity != null
                    ? entity.optJSONObject("markersList") : null;
            if (list != null
                    && "MARKER_TYPE_HEATMAP".equals(list.optString("markerType"))) {
                markersList = list;
                break;
            }
        }
        Heatmap modern = parseModern(markersList);
        return modern != null ? modern : parseLegacy(response);
    }

    private static Heatmap parseModern(JSONObject markersList) {
        if (markersList == null) {
            return null;
        }
        JSONArray markers = markersList.optJSONArray("markers");
        if (markers == null || markers.length() == 0) {
            return null;
        }
        float[] raw = new float[markers.length()];
        for (int i = 0; i < raw.length; i++) {
            JSONObject marker = markers.optJSONObject(i);
            float value = marker != null ? num(marker.opt("intensityScoreNormalized")) : Float.NaN;
            raw[i] = Float.isNaN(value) ? 0f : value;
        }
        JSONObject last = markers.optJSONObject(markers.length() - 1);
        if (last == null) {
            return null;
        }
        float start = num(last.opt("startMillis"));
        float duration = num(last.opt("durationMillis"));
        if (Float.isNaN(start) || Float.isNaN(duration)) {
            return null;
        }
        return shape(raw, (start + duration) / 1000f);
    }

    /**
     * Older watch-page shape: playerOverlays...multiMarkersPlayerBarRenderer
     * .markersMap[].value.heatmap.heatmapRenderer.heatMarkers[]
     * (timeRangeStartMillis/markerDurationMillis/heatMarkerIntensityScoreNormalized).
     */
    private static Heatmap parseLegacy(JSONObject response) {
        JSONObject overlays = response.optJSONObject("playerOverlays");
        JSONObject overlay = overlays != null
                ? overlays.optJSONObject("playerOverlayRenderer") : null;
        JSONObject bar = overlay != null
                ? overlay.optJSONObject("decoratedPlayerBarRenderer") : null;
        JSONObject inner = bar != null
                ? bar.optJSONObject("decoratedPlayerBarRenderer") : null;
        JSONObject playerBar = inner != null ? inner.optJSONObject("playerBar") : null;
        JSONObject multi = playerBar != null
                ? playerBar.optJSONObject("multiMarkersPlayerBarRenderer") : null;
        JSONArray map = multi != null ? multi.optJSONArray("markersMap") : null;
        if (map == null) {
            return null;
        }
        for (int m = 0; m < map.length(); m++) {
            JSONObject entry = map.optJSONObject(m);
            JSONObject value = entry != null ? entry.optJSONObject("value") : null;
            JSONObject heatmap = value != null ? value.optJSONObject("heatmap") : null;
            JSONObject renderer = heatmap != null
                    ? heatmap.optJSONObject("heatmapRenderer") : null;
            JSONArray heatMarkers = renderer != null
                    ? renderer.optJSONArray("heatMarkers") : null;
            if (heatMarkers == null || heatMarkers.length() == 0) {
                continue;
            }
            float[] raw = new float[heatMarkers.length()];
            for (int i = 0; i < raw.length; i++) {
                JSONObject wrapper = heatMarkers.optJSONObject(i);
                JSONObject marker = wrapper != null
                        ? wrapper.optJSONObject("heatMarkerRenderer") : null;
                float v = marker != null
                        ? num(marker.opt("heatMarkerIntensityScoreNormalized")) : Float.NaN;
                raw[i] = Float.isNaN(v) ? 0f : v;
            }
            JSONObject lastWrapper = heatMarkers.optJSONObject(heatMarkers.length() - 1);
            JSONObject last = lastWrapper != null
                    ? lastWrapper.optJSONObject("heatMarkerRenderer") : null;
            if (last == null) {
                continue;
            }
            float start = num(last.opt("timeRangeStartMillis"));
            float duration = num(last.opt("markerDurationMillis"));
            if (Float.isNaN(start) || Float.isNaN(duration)) {
                continue;
            }
            Heatmap heatmapResult = shape(raw, (start + duration) / 1000f);
            if (heatmapResult != null) {
                return heatmapResult;
            }
        }
        return null;
    }

    private static float num(Object value) {
        if (value instanceof Number) {
            return ((Number) value).floatValue();
        }
        if (value instanceof String) {
            try {
                return Float.parseFloat((String) value);
            } catch (NumberFormatException ignored) {
                return Float.NaN;
            }
        }
        return Float.NaN;
    }

    static Heatmap shape(float[] raw, float secs) {
        int n = raw.length;
        if (n < 8 || !Float.isFinite(secs) || secs <= 0f) {
            return null;
        }
        for (float v : raw) {
            if (!Float.isFinite(v)) {
                return null;
            }
        }
        // The first moments are everyone pressing play: they say nothing.
        float[] y = raw.clone();
        float start = Math.min(y[2], y[3]);
        y[0] = start;
        y[1] = start;
        y[2] = start;
        // A light blur, so one stretch's noise isn't a spike.
        float[] blurred = new float[n];
        for (int i = 0; i < n; i++) {
            blurred[i] = (y[Math.max(0, i - 1)] + 2f * y[i]
                    + y[Math.min(n - 1, i + 1)]) / 4f;
        }
        float[] base = fallingFit(blurred);
        float[] over = new float[n];
        float[] mixed = new float[n];
        for (int i = 0; i < n; i++) {
            over[i] = blurred[i] - base[i];
            mixed[i] = over[i] + KEEP * blurred[i];
        }
        float lo = Float.MAX_VALUE;
        float hi = -Float.MAX_VALUE;
        for (float v : mixed) {
            lo = Math.min(lo, v);
            hi = Math.max(hi, v);
        }
        // A nearly flat graph stays nearly flat rather than blown up.
        float span = Math.max(hi - lo, 0.15f);
        float[] points = new float[n];
        for (int i = 0; i < n; i++) {
            points[i] = (mixed[i] - lo) / span;
        }
        // Not at the very end: a graph that climbs to the last moment is
        // people letting the video run into the next, not a part replayed.
        int best = -1;
        float bestOver = -Float.MAX_VALUE;
        for (int i = 0; i < n - 4; i++) {
            if (over[i] > bestOver) {
                bestOver = over[i];
                best = i;
            }
        }
        Float peak = best >= 0 && bestOver >= PEAK_MIN
                ? (best + 0.5f) / n : null;
        return new Heatmap(points, secs, peak);
    }

    /** The closest fit to y that never rises (pool adjacent violators). */
    private static float[] fallingFit(float[] y) {
        int n = y.length;
        float[] sums = new float[n];
        int[] counts = new int[n];
        int top = 0;
        for (float v : y) {
            sums[top] = v;
            counts[top] = 1;
            top++;
            while (top >= 2
                    && sums[top - 2] / counts[top - 2] < sums[top - 1] / counts[top - 1]) {
                sums[top - 2] += sums[top - 1];
                counts[top - 2] += counts[top - 1];
                top--;
            }
        }
        float[] out = new float[n];
        int at = 0;
        for (int i = 0; i < top; i++) {
            float mean = sums[i] / counts[i];
            for (int j = 0; j < counts[i]; j++) {
                out[at++] = mean;
            }
        }
        return out;
    }
}
