package com.ylight.app.dsp;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Parser for AutoEq-style parametric EQ text:
 *
 * <pre>
 * Preamp: -6.2 dB
 * Filter 1: ON PK Fc 105 Hz Gain -2.1 dB Q 0.70
 * Filter 2: ON HS Fc 10000 Hz Gain 3.0 dB Q 0.70
 * </pre>
 */
public final class AutoEq {

    private static final Pattern PREAMP =
            Pattern.compile("Preamp:\\s*(-?[0-9.]+)\\s*dB", Pattern.CASE_INSENSITIVE);
    private static final Pattern FILTER = Pattern.compile(
            "Filter\\s+\\d+:\\s*(ON|OFF)\\s+(\\w+)\\s+Fc\\s+([0-9.]+)\\s*Hz"
                    + "\\s+Gain\\s+(-?[0-9.]+)\\s*dB\\s+Q\\s+([0-9.]+)",
            Pattern.CASE_INSENSITIVE);

    private AutoEq() {
    }

    public static final class Profile {
        public final float preampDb;
        public final EqBand[] bands;

        Profile(float preampDb, EqBand[] bands) {
            this.preampDb = preampDb;
            this.bands = bands;
        }
    }

    public static Profile parse(String text) {
        if (text == null) {
            throw new IllegalArgumentException("text");
        }
        float preamp = 0f;
        Matcher preampMatcher = PREAMP.matcher(text);
        if (preampMatcher.find()) {
            preamp = Float.parseFloat(preampMatcher.group(1));
        }

        List<EqBand> bands = new ArrayList<>();
        Matcher m = FILTER.matcher(text);
        while (m.find()) {
            if (!"ON".equalsIgnoreCase(m.group(1))) {
                continue;
            }
            EqBand.Type type = type(m.group(2));
            if (type == null) {
                continue;
            }
            float freq = Float.parseFloat(m.group(3));
            float gain = Float.parseFloat(m.group(4));
            float q = Float.parseFloat(m.group(5));
            bands.add(new EqBand(type, freq, gain, q));
        }
        return new Profile(preamp, bands.toArray(new EqBand[0]));
    }

    private static EqBand.Type type(String token) {
        String t = token.toUpperCase(java.util.Locale.US);
        if (t.equals("PK") || t.equals("PEAK")) {
            return EqBand.Type.PEAK;
        }
        if (t.equals("LS") || t.equals("LSC") || t.equals("LSQ")
                || t.equals("LOW_SHELF")) {
            return EqBand.Type.LOW_SHELF;
        }
        if (t.equals("HS") || t.equals("HSC") || t.equals("HSQ")
                || t.equals("HIGH_SHELF")) {
            return EqBand.Type.HIGH_SHELF;
        }
        if (t.equals("LP") || t.equals("LPQ") || t.equals("LOW_PASS")) {
            return EqBand.Type.LOW_PASS;
        }
        if (t.equals("HP") || t.equals("HPQ") || t.equals("HIGH_PASS")) {
            return EqBand.Type.HIGH_PASS;
        }
        if (t.equals("BP")) {
            return EqBand.Type.BAND_PASS;
        }
        if (t.equals("NO") || t.equals("NOTCH")) {
            return EqBand.Type.NOTCH;
        }
        return null;
    }
}
