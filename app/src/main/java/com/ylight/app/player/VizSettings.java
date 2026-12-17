package com.ylight.app.player;

import java.util.Arrays;

/**
 * Shared visualizer state: the active mode, ONE global palette variant
 * (accent-derived in the renderer, shared by every palette-supporting
 * mode; switching modes never resets it), and one style slot per mode
 * used only by modes with their own styles (the classic Winamp views).
 * The single instance owned by AppWiring is handed to every
 * SpectrumRenderer (fullscreen activity and player overlay), so changes
 * apply in both surfaces at once. Persistence is AppWiring's job via
 * {@link Listener}.
 */
public final class VizSettings {

    public interface Listener {
        void onChanged(VizSettings settings);
    }

    public volatile int mode;

    /** Bloom post-processing toggle (renderer-side, all modes). */
    public volatile boolean bloom = true;

    public void setBloom(boolean value) {
        if (value != bloom) {
            bloom = value;
            notifyChanged();
        }
    }

    /**
     * Global palette variant index (see SpectrumRenderer.PALETTE_NAMES).
     * Generated from the current accent color in the renderer, so it
     * follows app theme changes automatically; shared by all
     * palette-supporting modes.
     */
    public volatile int palette;

    public void setPalette(int value) {
        int clamped = clampPalette(value);
        if (clamped != palette) {
            palette = clamped;
            notifyChanged();
        }
    }

    private static int clampPalette(int value) {
        int count = SpectrumRenderer.PALETTE_NAMES.length;
        return Math.max(0, Math.min(count - 1, value));
    }

    private final java.util.Random paletteSeedRandom = new java.util.Random();
    private volatile long paletteSeed;

    /** Shared seed of the RANDOM palette variant (consistent across surfaces). */
    public long paletteSeed() {
        return paletteSeed;
    }

    public void setPaletteSeed(long seed) {
        paletteSeed = seed;
    }

    /** Rerolls the shared RANDOM palette seed and persists it. */
    public void rerollPaletteSeed() {
        paletteSeed = paletteSeedRandom.nextLong();
        notifyChanged();
    }

    /**
     * Cycles the global palette variant: 0..N-2 standard variants, then
     * RANDOM (which gets a fresh seed), then wraps back to 0 (ACCENT).
     */
    public void nextPalette() {
        stepPalette(1);
    }

    /** Reverse of {@link #nextPalette()} (RANDOM when wrapping below 0). */
    public void previousPalette() {
        stepPalette(-1);
    }

    private void stepPalette(int direction) {
        int count = SpectrumRenderer.PALETTE_NAMES.length;
        int next = (palette + direction + count) % count;
        boolean changed = false;
        if (next == count - 1) {
            paletteSeed = paletteSeedRandom.nextLong();
            changed = true;
        }
        if (next != palette) {
            palette = next;
            changed = true;
        }
        if (changed) {
            notifyChanged();
        }
    }

    private final int[] styles;
    private Listener listener;

    public VizSettings(int mode, int[] styles) {
        this.mode = clampMode(mode);
        this.paletteSeed = paletteSeedRandom.nextLong();
        this.styles = new int[VizMode.maxId() + 1];
        if (styles != null) {
            int count = Math.min(styles.length, this.styles.length);
            for (int i = 0; i < count; i++) {
                VizMode def = VizMode.byIdOrNull(i);
                if (def != null) {
                    this.styles[i] = clampStyle(def, styles[i]);
                }
            }
        }
    }

    public synchronized void setListener(Listener listener) {
        this.listener = listener;
    }

    public void setMode(int mode) {
        int value = clampMode(mode);
        if (value != this.mode) {
            this.mode = value;
            notifyChanged();
        }
    }

    public int styleOf(VizMode modeDef) {
        return styles[modeDef.id];
    }

    public int[] stylesCopy() {
        return Arrays.copyOf(styles, styles.length);
    }

    public void setStyleOf(VizMode modeDef, int style) {
        int value = clampStyle(modeDef, style);
        if (value != styles[modeDef.id]) {
            styles[modeDef.id] = value;
            notifyChanged();
        }
    }

    private void notifyChanged() {
        Listener current;
        synchronized (this) {
            current = listener;
        }
        if (current != null) {
            current.onChanged(this);
        }
    }

    private static int clampMode(int mode) {
        return VizMode.isValidId(mode) ? mode : 0;
    }

    private static int clampStyle(VizMode modeDef, int style) {
        int count = modeDef.styleCount();
        if (count <= 0) {
            return 0;
        }
        return Math.max(0, Math.min(count - 1, style));
    }
}
