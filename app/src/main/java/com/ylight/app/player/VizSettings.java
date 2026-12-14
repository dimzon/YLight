package com.ylight.app.player;

import java.util.Arrays;

/**
 * Shared visualizer state: the active mode plus one style slot per mode.
 * Style parameters belong to the individual visualizers (a theme for the
 * themed views, a coloring style for the Winamp ones), so they are stored
 * per mode id, never as one global theme/style. The single instance owned
 * by AppWiring is handed to every SpectrumRenderer (fullscreen activity
 * and player overlay), so changes apply in both surfaces at once.
 * Persistence is AppWiring's job via {@link Listener}.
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

    private final int[] styles;
    private Listener listener;

    public VizSettings(int mode, int[] styles) {
        this.mode = clampMode(mode);
        this.styles = new int[VizMode.values().length];
        if (styles != null) {
            for (int i = 0; i < Math.min(styles.length, this.styles.length); i++) {
                this.styles[i] = clampStyle(VizMode.values()[i], styles[i]);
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
        int max = VizMode.values().length - 1;
        return Math.max(0, Math.min(max, mode));
    }

    private static int clampStyle(VizMode modeDef, int style) {
        int count = modeDef.styleCount();
        if (count <= 0) {
            return 0;
        }
        return Math.max(0, Math.min(count - 1, style));
    }
}
