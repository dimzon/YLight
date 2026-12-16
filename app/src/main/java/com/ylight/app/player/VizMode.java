package com.ylight.app.player;

import com.ylight.app.R;

import java.util.function.Consumer;

/**
 * Registry of visualizer views. Adding a view means: one new constant
 * here (next free id; ids are persisted, never renumber existing ones),
 * one draw method on SpectrumRenderer, one string resource.
 *
 * <p>Palette support: most modes color through the single global
 * accent-derived palette (VizSettings.palette) and report
 * {@link #supportsPalette()} (the default). The classic Winamp views
 * keep their own styles and reference palette instead, the Tiny views
 * have fixed colors, and AVS/MilkDrop take colors from their presets;
 * those override supportsPalette() to false and get no palette option
 * in the OSD. Only the classic views use the per-mode style slots
 * (styleCount/styleName); every other mode reports zero styles.</p>
 */
public enum VizMode {
    BARS(0, R.string.viz_mode_bars, SpectrumRenderer::drawBars),
    FLAME(1, R.string.viz_mode_flame, SpectrumRenderer::drawFlame),
    CURVE(2, R.string.viz_mode_spectrum, SpectrumRenderer::drawCurve),
    SPECTRO(3, R.string.viz_mode_spectro, SpectrumRenderer::drawSpectro),
    WATERFALL(4, R.string.viz_mode_waterfall, SpectrumRenderer::drawWaterfall),
    WAVEFORM(5, R.string.viz_mode_waveform, SpectrumRenderer::drawWaveform),
    VU(6, R.string.viz_mode_vu, SpectrumRenderer::drawVu),
    WINAMP_SPEC(7, R.string.viz_mode_winamp_spec, SpectrumRenderer::drawWinampSpec) {
        @Override
        public boolean isClassic() {
            return true;
        }

        @Override
        public boolean supportsPalette() {
            return false;
        }

        @Override
        public int styleCount() {
            return SpectrumRenderer.CLASSIC_SPEC_STYLE_NAMES.length;
        }

        @Override
        public String styleName(int style) {
            int count = styleCount();
            int index = ((style % count) + count) % count;
            return SpectrumRenderer.CLASSIC_SPEC_STYLE_NAMES[index];
        }
    },
    WINAMP_SCOPE(8, R.string.viz_mode_winamp_scope, SpectrumRenderer::drawWinampScope) {
        @Override
        public boolean isClassic() {
            return true;
        }

        @Override
        public boolean supportsPalette() {
            return false;
        }

        @Override
        public int styleCount() {
            return SpectrumRenderer.CLASSIC_SCOPE_STYLE_NAMES.length;
        }

        @Override
        public String styleName(int style) {
            int count = styleCount();
            int index = ((style % count) + count) % count;
            return SpectrumRenderer.CLASSIC_SCOPE_STYLE_NAMES[index];
        }
    },
    TINYPRINT(9, R.string.viz_mode_tinyprint, SpectrumRenderer::drawTinyPrint) {
        @Override
        public boolean supportsPalette() {
            return false;
        }
    },
    TINYCOMBO(10, R.string.viz_mode_tinycombo, SpectrumRenderer::drawTinyCombo) {
        @Override
        public boolean supportsPalette() {
            return false;
        }
    },
    AVS(11, R.string.viz_mode_avs, SpectrumRenderer::drawAvs) {
        @Override
        public boolean supportsPalette() {
            return false;
        }
    },
    MILK(12, R.string.viz_mode_milk, SpectrumRenderer::drawMilk) {
        @Override
        public boolean supportsPalette() {
            return false;
        }
    },
    VECTOR(13, R.string.viz_mode_vector, SpectrumRenderer::drawVector),
    FEEDBACK(14, R.string.viz_mode_feedback, SpectrumRenderer::drawFeedback),
    TERRAIN(15, R.string.viz_mode_terrain, SpectrumRenderer::drawTerrain),
    FLYOVER(16, R.string.viz_mode_flyover, SpectrumRenderer::drawFlyover),
    DIFFUSION(17, R.string.viz_mode_diffusion, SpectrumRenderer::drawDiffusion),
    AURORA(18, R.string.viz_mode_aurora, SpectrumRenderer::drawAurora),
    ORB(19, R.string.viz_mode_orb, SpectrumRenderer::drawOrb),
    HELIX(20, R.string.viz_mode_helix, SpectrumRenderer::drawHelix),
    SPIRAL(21, R.string.viz_mode_spiral, SpectrumRenderer::drawSpiral),
    WARP(22, R.string.viz_mode_warp, SpectrumRenderer::drawWarp),
    BULB(23, R.string.viz_mode_bulb, SpectrumRenderer::drawBulb),
    JULIA(24, R.string.viz_mode_julia, SpectrumRenderer::drawJulia),
    PULSE_JULIA(25, R.string.viz_mode_julia_pulse, SpectrumRenderer::drawJuliaPulse),
    MANDEL_KNOT(26, R.string.viz_mode_mandel_knot, SpectrumRenderer::drawMandelKnot) {
        @Override
        public boolean supportsPalette() {
            return false;
        }

        @Override
        public boolean isPaletteSeedMode() {
            return true;
        }
    },
    JULIA_SEED(27, R.string.viz_mode_julia_seed, SpectrumRenderer::drawJuliaSeed) {
        @Override
        public boolean supportsPalette() {
            return false;
        }

        @Override
        public boolean isSeedMode() {
            return true;
        }
    },
    PULSE_JULIA_SEED(28, R.string.viz_mode_julia_pulse_seed,
            SpectrumRenderer::drawJuliaPulseSeed) {
        @Override
        public boolean supportsPalette() {
            return false;
        }

        @Override
        public boolean isSeedMode() {
            return true;
        }
    },
    MANDELBROT(29, R.string.viz_mode_mandelbrot, SpectrumRenderer::drawMandelbrot) {
        @Override
        public boolean supportsPalette() {
            return false;
        }

        @Override
        public boolean isPaletteSeedMode() {
            return true;
        }
    },
    COLOR_TUNNEL(30, R.string.viz_mode_color_tunnel,
            SpectrumRenderer::drawColorTunnel) {
        @Override
        public boolean supportsPalette() {
            return false;
        }

        @Override
        public boolean isPaletteSeedMode() {
            return true;
        }
    },
    PLASMA(31, R.string.viz_mode_plasma, SpectrumRenderer::drawPlasma) {
        @Override
        public boolean supportsPalette() {
            return false;
        }

        @Override
        public boolean isPaletteSeedMode() {
            return true;
        }
    },
    PLASMA_CUBE(32, R.string.viz_mode_plasma_cube, SpectrumRenderer::drawPlasmaCube) {
        @Override
        public boolean supportsPalette() {
            return false;
        }

        @Override
        public boolean isPaletteSeedMode() {
            return true;
        }
    },
    MANDEL_KNOT_ANCHORS(33, MANDEL_KNOT),
    JULIA_SEED_ANCHORS(34, JULIA_SEED),
    PULSE_JULIA_SEED_ANCHORS(35, PULSE_JULIA_SEED),
    MANDELBROT_ANCHORS(36, MANDELBROT),
    COLOR_TUNNEL_ANCHORS(37, COLOR_TUNNEL),
    PLASMA_ANCHORS(38, PLASMA),
    PLASMA_CUBE_ANCHORS(39, PLASMA_CUBE),
    CONTAINMENT(40, R.string.viz_mode_containment,
            SpectrumRenderer::drawContainment) {
        @Override
        public boolean supportsPalette() {
            return false;
        }

        @Override
        public boolean isPaletteSeedMode() {
            return true;
        }
    },
    CONTAINMENT_ANCHORS(41, CONTAINMENT),
    CUBIC_FLOWER(42, R.string.viz_mode_cubic_flower, SpectrumRenderer::drawCubicFlower) {
        @Override
        public boolean supportsPalette() {
            return false;
        }
    },
    SQUARE_MINDED(43, R.string.viz_mode_square_minded,
            SpectrumRenderer::drawSquareMinded) {
        @Override
        public boolean supportsPalette() {
            return false;
        }
    },
    CARTOON_TRIP(44, R.string.viz_mode_cartoon_trip,
            SpectrumRenderer::drawCartoonTrip) {
        @Override
        public boolean supportsPalette() {
            return false;
        }
    },
    YAY_DOTS(45, R.string.viz_mode_yay_dots, SpectrumRenderer::drawYayDots) {
        @Override
        public boolean supportsPalette() {
            return false;
        }
    },
    YAY_MK_II(46, R.string.viz_mode_yay_ii, SpectrumRenderer::drawYayMkII) {
        @Override
        public boolean supportsPalette() {
            return false;
        }
    },
    YAY_MK_III(47, R.string.viz_mode_yay_iii, SpectrumRenderer::drawYayMkIII) {
        @Override
        public boolean supportsPalette() {
            return false;
        }
    },
    YAY(48, R.string.viz_mode_yay, SpectrumRenderer::drawYay) {
        @Override
        public boolean supportsPalette() {
            return false;
        }
    };

    public final int id;
    public final int labelRes;

    private final Consumer<SpectrumRenderer> drawer;
    private final VizMode anchorBase;

    VizMode(int id, int labelRes, Consumer<SpectrumRenderer> drawer) {
        this.id = id;
        this.labelRes = labelRes;
        this.drawer = drawer;
        this.anchorBase = null;
    }

    VizMode(int id, VizMode anchorBase) {
        this.id = id;
        this.labelRes = anchorBase.labelRes;
        this.drawer = anchorBase.drawer;
        this.anchorBase = anchorBase;
    }

    public boolean usesAnchorPalette() {
        return anchorBase != null;
    }

    public VizMode baseMode() {
        return usesAnchorPalette() ? anchorBase : this;
    }

    public void draw(SpectrumRenderer renderer) {
        drawer.accept(renderer);
    }

    public boolean isClassic() {
        return false;
    }

    /** True when the mode colors through the global accent palette. */
    public boolean supportsPalette() {
        return !usesAnchorPalette();
    }

    /**
     * True for the seed copies: fixed original palette, and the
     * palette button reseeds the fractal seed instead of cycling.
     */
    public boolean isSeedMode() {
        return usesAnchorPalette() && anchorBase.isSeedMode();
    }

    /**
     * True for modes whose OSD palette button reseeds the shared
     * 256-color palette instead of cycling the global palette.
     */
    public boolean isPaletteSeedMode() {
        return usesAnchorPalette() && anchorBase.isPaletteSeedMode();
    }

    /** Per-mode own styles; only the classic views have any. */
    public int styleCount() {
        return 0;
    }

    public boolean hasStyles() {
        return styleCount() > 0;
    }

    public String styleName(int style) {
        // Only modes with own styles (the classic views) override this.
        return "";
    }

    public static VizMode byId(int id) {
        VizMode[] all = values();
        if (id < 0 || id >= all.length || all[id].id != id) {
            return BARS;
        }
        return all[id];
    }
}
