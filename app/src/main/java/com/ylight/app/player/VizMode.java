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
 * have fixed colors, and the GL AVS preset ports take colors from their
 * ported presets; those override supportsPalette() to false and get no
 * palette option in the OSD. Only the classic views use the per-mode
 * style slots (styleCount/styleName); every other mode reports zero
 * styles.</p>
 *
 * <p>Ids are persisted; removed ids (11 native AVS, 12 native MilkDrop)
 * stay unused and must never be reused or renumbered.</p>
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
    },
    NEON_COASTER(49, R.string.viz_mode_neon_coaster,
            SpectrumRenderer::drawNeonCoaster) {
        @Override
        public boolean supportsPalette() {
            return false;
        }
    },
    MT_DOOM(50, R.string.viz_mode_mt_doom, SpectrumRenderer::drawMtDoom) {
        @Override
        public boolean supportsPalette() {
            return false;
        }
    },
    BRAINBUG(51, R.string.viz_mode_brainbug, SpectrumRenderer::drawBrainbug) {
        @Override
        public boolean supportsPalette() {
            return false;
        }
    },
    MT_FIRE(52, R.string.viz_mode_mt_fire, SpectrumRenderer::drawMtFire) {
        @Override
        public boolean supportsPalette() {
            return false;
        }
    },
    MERCURY(53, R.string.viz_mode_mercury, SpectrumRenderer::drawMercury) {
        @Override
        public boolean supportsPalette() {
            return false;
        }
    },
    CHINOOK(54, R.string.viz_mode_chinook, SpectrumRenderer::drawChinook) {
        @Override
        public boolean supportsPalette() {
            return false;
        }
    },
    SPEED(55, R.string.viz_mode_speed, SpectrumRenderer::drawSpeed) {
        @Override
        public boolean supportsPalette() {
            return false;
        }
    },
    SEISMO(56, R.string.viz_mode_seismo, SpectrumRenderer::drawSeismo) {
        @Override
        public boolean supportsPalette() {
            return false;
        }
    },
    GOLDEN(57, R.string.viz_mode_golden, SpectrumRenderer::drawGolden) {
        @Override
        public boolean supportsPalette() {
            return false;
        }
    },
    DREAMTIME(58, R.string.viz_mode_dreamtime, SpectrumRenderer::drawDreamtime) {
        @Override
        public boolean supportsPalette() {
            return false;
        }
    },
    GACE(59, R.string.viz_mode_gace, SpectrumRenderer::drawGace) {
        @Override
        public boolean supportsPalette() {
            return false;
        }
    },
    SILK(60, R.string.viz_mode_silk, SpectrumRenderer::drawSilk) {
        @Override
        public boolean supportsPalette() {
            return false;
        }
    },
    FRACTAL(61, R.string.viz_mode_fractal, SpectrumRenderer::drawFractal) {
        @Override
        public boolean supportsPalette() {
            return false;
        }
    },
    CHECKERS(62, R.string.viz_mode_checkers, SpectrumRenderer::drawCheckers) {
        @Override
        public boolean supportsPalette() {
            return false;
        }
    },
    ALIEN(63, R.string.viz_mode_alien, SpectrumRenderer::drawAlien) {
        @Override
        public boolean supportsPalette() {
            return false;
        }
    },
    RETROSQUARES(64, R.string.viz_mode_retrosquares, SpectrumRenderer::drawRetrosquares) {
        @Override
        public boolean supportsPalette() {
            return false;
        }
    },
    ZEROG(65, R.string.viz_mode_zerog, SpectrumRenderer::drawZeroG) {
        @Override
        public boolean supportsPalette() {
            return false;
        }
    },
    ODOUR(66, R.string.viz_mode_odour, SpectrumRenderer::drawOdour) {
        @Override
        public boolean supportsPalette() {
            return false;
        }
    },
    AQUA(67, R.string.viz_mode_aqua, SpectrumRenderer::drawAqua) {
        @Override
        public boolean supportsPalette() {
            return false;
        }
    },
    GEOMETRIC(68, R.string.viz_mode_geometric, SpectrumRenderer::drawGeometric) {
        @Override
        public boolean supportsPalette() {
            return false;
        }
    },
    FURY(69, R.string.viz_mode_fury, SpectrumRenderer::drawFury) {
        @Override
        public boolean supportsPalette() {
            return false;
        }
    },
    DEADWORLD(70, R.string.viz_mode_deadworld, SpectrumRenderer::drawDeadWorld) {
        @Override
        public boolean supportsPalette() {
            return false;
        }
    },
    SPIRO(71, R.string.viz_mode_spiro, SpectrumRenderer::drawSpiro) {
        @Override
        public boolean supportsPalette() {
            return false;
        }
    },
    WARM_FREEFORM(72, R.string.viz_mode_warmfreeform, SpectrumRenderer::drawWarmFreeform) {
        @Override
        public boolean supportsPalette() {
            return false;
        }
    },
    ADREALINE(73, R.string.viz_mode_adrealine, SpectrumRenderer::drawAdrealine) {
        @Override
        public boolean supportsPalette() {
            return false;
        }
    },
    BRAINSTORM(74, R.string.viz_mode_brainstorm, SpectrumRenderer::drawBrainstorm) {
        @Override
        public boolean supportsPalette() {
            return false;
        }
    },
    MOLECULES(75, R.string.viz_mode_molecules, SpectrumRenderer::drawMolecules) {
        @Override
        public boolean supportsPalette() {
            return false;
        }
    },
    UPWARD_CURRENT(76, R.string.viz_mode_upward, SpectrumRenderer::drawUpwardCurrent) {
        @Override
        public boolean supportsPalette() {
            return false;
        }
    },
    JELLOCUBE(77, R.string.viz_mode_jellocube, SpectrumRenderer::drawJelloCube) {
        @Override
        public boolean supportsPalette() {
            return false;
        }
    },
    JULIA_WARP(78, R.string.viz_mode_julia_warp, SpectrumRenderer::drawJuliaWarp) {
        @Override
        public boolean supportsPalette() {
            return false;
        }

        @Override
        public boolean isSeedMode() {
            return true;
        }
    },
    SHADOW_GALAXY(79, R.string.viz_mode_shadow_galaxy,
            SpectrumRenderer::drawShadowGalaxy) {
        @Override
        public boolean supportsPalette() {
            return false;
        }
    },
    VORTEX_GALAXY(80, R.string.viz_mode_vortex_galaxy,
            SpectrumRenderer::drawVortexGalaxy) {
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

    /** True for the seed copies: fixed original palette, and the
     *  palette button reseeds the fractal seed instead of cycling. */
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

    private static final VizMode[] BY_ID = buildByIdTable();

    private static VizMode[] buildByIdTable() {
        int max = 0;
        for (VizMode m : values()) {
            if (m.id > max) {
                max = m.id;
            }
        }
        VizMode[] table = new VizMode[max + 1];
        for (VizMode m : values()) {
            table[m.id] = m;
        }
        return table;
    }

    /** Largest persisted mode id; also the style-slot table size minus one. */
    public static int maxId() {
        return BY_ID.length - 1;
    }

    public static VizMode byIdOrNull(int id) {
        return id >= 0 && id < BY_ID.length ? BY_ID[id] : null;
    }

    public static boolean isValidId(int id) {
        return byIdOrNull(id) != null;
    }

    public static VizMode byId(int id) {
        VizMode found = byIdOrNull(id);
        return found != null ? found : BARS;
    }
}
