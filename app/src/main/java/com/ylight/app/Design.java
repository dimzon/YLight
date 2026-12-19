package com.ylight.app;

import android.graphics.Color;

import java.util.Locale;

/**
 * Shared design tokens and WCAG color math for the YLight design system.
 * Spacing/radii mirror values/dimens.xml; palette roles live in Themes.
 */
public final class Design {

    // Spacing scale (dp) — keep in sync with values/dimens.xml.
    public static final float SPACE_2 = 2f;
    public static final float SPACE_4 = 4f;
    public static final float SPACE_8 = 8f;
    public static final float SPACE_12 = 12f;
    public static final float SPACE_16 = 16f;
    public static final float SPACE_24 = 24f;
    public static final float SPACE_32 = 32f;

    // Corner radii (dp).
    public static final float RADIUS_BUTTON = 10f;
    public static final float RADIUS_CARD = 14f;
    public static final float RADIUS_DIALOG = 16f;
    public static final float RADIUS_SHEET = 20f;
    public static final float RADIUS_PILL = 999f;

    /** The lightest accent allowed in the light theme so white text stays readable. */
    public static final double ACCENT_MAX_LUMINANCE = 0.30;
    /** WCAG AA contrast for body text and UI controls. */
    public static final double CONTRAST_AA = 4.5;
    public static final int INK_ON_LIGHT_ACCENT = 0xFF06201E;
    public static final int WHITE = 0xFFFFFFFF;

    private Design() {
    }

    public static int withAlpha(int color, int alpha) {
        return (color & 0x00FFFFFF) | ((alpha & 0xFF) << 24);
    }

    public static int opaque(int color) {
        return color | 0xFF000000;
    }

    /** WCAG relative luminance of an opaque color. */
    public static double luminance(int color) {
        return 0.2126 * linear(Color.red(color))
                + 0.7152 * linear(Color.green(color))
                + 0.0722 * linear(Color.blue(color));
    }

    private static double linear(int channel) {
        double v = channel / 255.0;
        return v <= 0.04045 ? v / 12.92 : Math.pow((v + 0.055) / 1.055, 2.4);
    }

    /** WCAG contrast ratio between two colors (1..21). */
    public static double contrastRatio(int first, int second) {
        double a = luminance(first);
        double b = luminance(second);
        double hi = Math.max(a, b);
        double lo = Math.min(a, b);
        return (hi + 0.05) / (lo + 0.05);
    }

    /**
     * Darkens an accent (same hue) until its relative luminance is at most
     * {@code maxLuminance}. Used for the light theme so white text on accent
     * controls stays readable.
     */
    public static int darkenToLuminance(int color, double maxLuminance) {
        int opaque = opaque(color);
        if (luminance(opaque) <= maxLuminance) {
            return opaque;
        }
        double lo = 0;
        double hi = 1;
        for (int i = 0; i < 18; i++) {
            double mid = (lo + hi) / 2;
            int scaled = scale(opaque, mid);
            if (luminance(scaled) <= maxLuminance) {
                lo = mid;
            } else {
                hi = mid;
            }
        }
        return scale(opaque, lo);
    }

    private static int scale(int color, double factor) {
        return 0xFF000000
                | (Math.min(255, Math.round(Color.red(color) * (float) factor)) << 16)
                | (Math.min(255, Math.round(Color.green(color) * (float) factor)) << 8)
                | Math.min(255, Math.round(Color.blue(color) * (float) factor));
    }

    /**
     * Lightens an accent toward white until it has {@code ratio} contrast
     * against {@code background}. Used for dark and AMOLED themes.
     */
    public static int lightenForContrast(int color, int background, double ratio) {
        int opaque = opaque(color);
        int bg = opaque(background);
        if (contrastRatio(opaque, bg) >= ratio) {
            return opaque;
        }
        int white = WHITE;
        if (contrastRatio(white, bg) < ratio) {
            return white;
        }
        double lo = 0;
        double hi = 1;
        for (int i = 0; i < 18; i++) {
            double mid = (lo + hi) / 2;
            int mixed = mix(opaque, white, mid);
            if (contrastRatio(mixed, bg) >= ratio) {
                hi = mid;
            } else {
                lo = mid;
            }
        }
        return mix(opaque, white, hi);
    }

    public static int mix(int first, int second, double amount) {
        double t = Math.max(0, Math.min(1, amount));
        int r = Math.round(Color.red(first) + (Color.red(second) - Color.red(first)) * (float) t);
        int g = Math.round(Color.green(first) + (Color.green(second) - Color.green(first)) * (float) t);
        int b = Math.round(Color.blue(first) + (Color.blue(second) - Color.blue(first)) * (float) t);
        return 0xFF000000 | (r << 16) | (g << 8) | b;
    }

    /** Text/icon color with the best contrast on an accent-filled control. */
    public static int onColor(int accent) {
        int opaque = opaque(accent);
        return contrastRatio(WHITE, opaque) >= contrastRatio(INK_ON_LIGHT_ACCENT, opaque)
                ? WHITE : INK_ON_LIGHT_ACCENT;
    }

    /** Normalizes RRGGBB (with optional #) to uppercase, or null when malformed. */
    public static String normalizeHex(String raw) {
        if (raw == null) {
            return null;
        }
        String value = raw.trim();
        if (value.startsWith("#")) {
            value = value.substring(1);
        }
        if (value.length() != 6) {
            return null;
        }
        for (int i = 0; i < value.length(); i++) {
            char c = value.charAt(i);
            boolean digit = c >= '0' && c <= '9';
            boolean upper = c >= 'A' && c <= 'F';
            boolean lower = c >= 'a' && c <= 'f';
            if (!digit && !upper && !lower) {
                return null;
            }
        }
        return value.toUpperCase(Locale.US);
    }

    public static int parseHex(String hex, int fallback) {
        String normalized = normalizeHex(hex);
        if (normalized == null) {
            return fallback;
        }
        try {
            return (int) Long.parseLong(normalized, 16) | 0xFF000000;
        } catch (NumberFormatException e) {
            return fallback;
        }
    }

    public static String hexString(int color) {
        return String.format(Locale.US, "%06X", color & 0x00FFFFFF);
    }

    /** RGB to HSV: hue 0..360, saturation/value 0..1. */
    public static float[] rgbToHsv(int color) {
        float r = Color.red(color) / 255f;
        float g = Color.green(color) / 255f;
        float b = Color.blue(color) / 255f;
        float max = Math.max(r, Math.max(g, b));
        float min = Math.min(r, Math.min(g, b));
        float delta = max - min;
        float h = 0f;
        if (delta != 0f) {
            if (max == r) {
                h = ((g - b) / delta) % 6f;
            } else if (max == g) {
                h = (b - r) / delta + 2f;
            } else {
                h = (r - g) / delta + 4f;
            }
            h *= 60f;
            if (h < 0f) {
                h += 360f;
            }
        }
        return new float[]{h, max == 0f ? 0f : delta / max, max};
    }

    /** HSV (hue 0..360, saturation/value 0..1) to opaque ARGB. */
    public static int hsvToColor(float hue, float saturation, float value) {
        float h = ((hue % 360f) + 360f) % 360f;
        float s = Math.max(0f, Math.min(1f, saturation));
        float v = Math.max(0f, Math.min(1f, value));
        float c = v * s;
        float x = c * (1f - Math.abs((h / 60f) % 2f - 1f));
        float m = v - c;
        float r = 0f;
        float g = 0f;
        float b = 0f;
        if (h < 60f) {
            r = c; g = x;
        } else if (h < 120f) {
            r = x; g = c;
        } else if (h < 180f) {
            g = c; b = x;
        } else if (h < 240f) {
            g = x; b = c;
        } else if (h < 300f) {
            r = x; b = c;
        } else {
            r = c; b = x;
        }
        int ri = Math.round((r + m) * 255f);
        int gi = Math.round((g + m) * 255f);
        int bi = Math.round((b + m) * 255f);
        return 0xFF000000 | (ri << 16) | (gi << 8) | bi;
    }
}
