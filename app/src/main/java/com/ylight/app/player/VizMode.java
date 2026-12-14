package com.ylight.app.player;

import com.ylight.app.R;

import java.util.function.Consumer;

/**
 * Registry of visualizer views. Adding a view means: one new constant
 * here (next free id; ids are persisted, never renumber existing ones),
 * one draw method on SpectrumRenderer, one string resource. The
 * fullscreen activity builds its mode buttons from values(), and every
 * renderer dispatches through byId(), so a new mode attaches everywhere
 * (fullscreen, overlay, persisted settings) from this one place.
 */
public enum VizMode {
    BARS(0, R.string.viz_mode_bars, SpectrumRenderer::drawBars) {
        @Override
        public int styleCount() {
            return SpectrumRenderer.BARS_STYLE_NAMES.length;
        }

        @Override
        public String styleName(int style) {
            int count = styleCount();
            int index = ((style % count) + count) % count;
            return SpectrumRenderer.BARS_STYLE_NAMES[index];
        }
    },
    FLAME(1, R.string.viz_mode_flame, SpectrumRenderer::drawFlame) {
        @Override
        public int styleCount() {
            return SpectrumRenderer.FLAME_STYLE_NAMES.length;
        }

        @Override
        public String styleName(int style) {
            int count = styleCount();
            int index = ((style % count) + count) % count;
            return SpectrumRenderer.FLAME_STYLE_NAMES[index];
        }
    },
    CURVE(2, R.string.viz_mode_spectrum, SpectrumRenderer::drawCurve) {
        @Override
        public int styleCount() {
            return SpectrumRenderer.BARS_STYLE_NAMES.length;
        }

        @Override
        public String styleName(int style) {
            int count = styleCount();
            int index = ((style % count) + count) % count;
            return SpectrumRenderer.BARS_STYLE_NAMES[index];
        }
    },
    SPECTRO(3, R.string.viz_mode_spectro, SpectrumRenderer::drawSpectro) {
        @Override
        public int styleCount() {
            return SpectrumRenderer.BARS_STYLE_NAMES.length;
        }

        @Override
        public String styleName(int style) {
            int count = styleCount();
            int index = ((style % count) + count) % count;
            return SpectrumRenderer.BARS_STYLE_NAMES[index];
        }
    },
    WATERFALL(4, R.string.viz_mode_waterfall, SpectrumRenderer::drawWaterfall) {
        @Override
        public int styleCount() {
            return SpectrumRenderer.BARS_STYLE_NAMES.length;
        }

        @Override
        public String styleName(int style) {
            int count = styleCount();
            int index = ((style % count) + count) % count;
            return SpectrumRenderer.BARS_STYLE_NAMES[index];
        }
    },
    WAVEFORM(5, R.string.viz_mode_waveform, SpectrumRenderer::drawWaveform) {
        @Override
        public int styleCount() {
            return SpectrumRenderer.BARS_STYLE_NAMES.length;
        }

        @Override
        public String styleName(int style) {
            int count = styleCount();
            int index = ((style % count) + count) % count;
            return SpectrumRenderer.BARS_STYLE_NAMES[index];
        }
    },
    VU(6, R.string.viz_mode_vu, SpectrumRenderer::drawVu) {
        @Override
        public int styleCount() {
            return SpectrumRenderer.BARS_STYLE_NAMES.length;
        }

        @Override
        public String styleName(int style) {
            int count = styleCount();
            int index = ((style % count) + count) % count;
            return SpectrumRenderer.BARS_STYLE_NAMES[index];
        }
    },
    WINAMP_SPEC(7, R.string.viz_mode_winamp_spec, SpectrumRenderer::drawWinampSpec) {
        @Override
        public boolean isClassic() {
            return true;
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
        public int styleCount() {
            return 1;
        }

        @Override
        public String styleName(int style) {
            return "VOICEPRINT";
        }
    },
    TINYCOMBO(10, R.string.viz_mode_tinycombo, SpectrumRenderer::drawTinyCombo) {
        @Override
        public int styleCount() {
            return 1;
        }

        @Override
        public String styleName(int style) {
            return "ANALYZER+SCOPE";
        }
    },
    AVS(11, R.string.viz_mode_avs, SpectrumRenderer::drawAvs) {
        @Override
        public int styleCount() {
            return 1;
        }

        @Override
        public String styleName(int style) {
            return "AUTO";
        }
    },
    MILK(12, R.string.viz_mode_milk, SpectrumRenderer::drawMilk) {
        @Override
        public int styleCount() {
            return 1;
        }

        @Override
        public String styleName(int style) {
            return "AUTO";
        }
    },
    VECTOR(13, R.string.viz_mode_vector, SpectrumRenderer::drawVector) {
        @Override
        public int styleCount() {
            return SpectrumRenderer.BARS_STYLE_NAMES.length;
        }

        @Override
        public String styleName(int style) {
            int count = styleCount();
            int index = ((style % count) + count) % count;
            return SpectrumRenderer.BARS_STYLE_NAMES[index];
        }
    },
    FEEDBACK(14, R.string.viz_mode_feedback, SpectrumRenderer::drawFeedback) {
        @Override
        public int styleCount() {
            return SpectrumRenderer.BARS_STYLE_NAMES.length;
        }

        @Override
        public String styleName(int style) {
            int count = styleCount();
            int index = ((style % count) + count) % count;
            return SpectrumRenderer.BARS_STYLE_NAMES[index];
        }
    },
    TERRAIN(15, R.string.viz_mode_terrain, SpectrumRenderer::drawTerrain) {
        @Override
        public int styleCount() {
            return SpectrumRenderer.BARS_STYLE_NAMES.length;
        }

        @Override
        public String styleName(int style) {
            int count = styleCount();
            int index = ((style % count) + count) % count;
            return SpectrumRenderer.BARS_STYLE_NAMES[index];
        }
    },
    FLYOVER(16, R.string.viz_mode_flyover, SpectrumRenderer::drawFlyover) {
        @Override
        public int styleCount() {
            return SpectrumRenderer.BARS_STYLE_NAMES.length;
        }

        @Override
        public String styleName(int style) {
            int count = styleCount();
            int index = ((style % count) + count) % count;
            return SpectrumRenderer.BARS_STYLE_NAMES[index];
        }
    },
    DIFFUSION(17, R.string.viz_mode_diffusion, SpectrumRenderer::drawDiffusion) {
        @Override
        public int styleCount() {
            return SpectrumRenderer.BARS_STYLE_NAMES.length;
        }

        @Override
        public String styleName(int style) {
            int count = styleCount();
            int index = ((style % count) + count) % count;
            return SpectrumRenderer.BARS_STYLE_NAMES[index];
        }
    },
    AURORA(18, R.string.viz_mode_aurora, SpectrumRenderer::drawAurora) {
        @Override
        public int styleCount() {
            return SpectrumRenderer.BARS_STYLE_NAMES.length;
        }

        @Override
        public String styleName(int style) {
            int count = styleCount();
            int index = ((style % count) + count) % count;
            return SpectrumRenderer.BARS_STYLE_NAMES[index];
        }
    },
    ORB(19, R.string.viz_mode_orb, SpectrumRenderer::drawOrb) {
        @Override
        public int styleCount() {
            return SpectrumRenderer.BARS_STYLE_NAMES.length;
        }

        @Override
        public String styleName(int style) {
            int count = styleCount();
            int index = ((style % count) + count) % count;
            return SpectrumRenderer.BARS_STYLE_NAMES[index];
        }
    },
    HELIX(20, R.string.viz_mode_helix, SpectrumRenderer::drawHelix) {
        @Override
        public int styleCount() {
            return SpectrumRenderer.BARS_STYLE_NAMES.length;
        }

        @Override
        public String styleName(int style) {
            int count = styleCount();
            int index = ((style % count) + count) % count;
            return SpectrumRenderer.BARS_STYLE_NAMES[index];
        }
    },
    SPIRAL(21, R.string.viz_mode_spiral, SpectrumRenderer::drawSpiral) {
        @Override
        public int styleCount() {
            return SpectrumRenderer.BARS_STYLE_NAMES.length;
        }

        @Override
        public String styleName(int style) {
            int count = styleCount();
            int index = ((style % count) + count) % count;
            return SpectrumRenderer.BARS_STYLE_NAMES[index];
        }
    },
    WARP(22, R.string.viz_mode_warp, SpectrumRenderer::drawWarp) {
        @Override
        public int styleCount() {
            return SpectrumRenderer.BARS_STYLE_NAMES.length;
        }

        @Override
        public String styleName(int style) {
            int count = styleCount();
            int index = ((style % count) + count) % count;
            return SpectrumRenderer.BARS_STYLE_NAMES[index];
        }
    },
    BULB(23, R.string.viz_mode_bulb, SpectrumRenderer::drawBulb) {
        @Override
        public int styleCount() {
            return SpectrumRenderer.BARS_STYLE_NAMES.length;
        }

        @Override
        public String styleName(int style) {
            int count = styleCount();
            int index = ((style % count) + count) % count;
            return SpectrumRenderer.BARS_STYLE_NAMES[index];
        }
    },
    JULIA(24, R.string.viz_mode_julia, SpectrumRenderer::drawJulia) {
        @Override
        public int styleCount() {
            return SpectrumRenderer.BARS_STYLE_NAMES.length;
        }

        @Override
        public String styleName(int style) {
            int count = styleCount();
            int index = ((style % count) + count) % count;
            return SpectrumRenderer.BARS_STYLE_NAMES[index];
        }
    };

    public final int id;
    public final int labelRes;

    private final Consumer<SpectrumRenderer> drawer;

    VizMode(int id, int labelRes, Consumer<SpectrumRenderer> drawer) {
        this.id = id;
        this.labelRes = labelRes;
        this.drawer = drawer;
    }

    public void draw(SpectrumRenderer renderer) {
        drawer.accept(renderer);
    }

    public boolean isClassic() {
        return false;
    }

    public int styleCount() {
        return SpectrumRenderer.THEME_NAMES.length;
    }

    public boolean hasStyles() {
        return styleCount() > 0;
    }

    public String styleName(int style) {
        int count = styleCount();
        int index = ((style % count) + count) % count;
        return SpectrumRenderer.THEME_NAMES[index];
    }

    public static VizMode byId(int id) {
        VizMode[] all = values();
        if (id < 0 || id >= all.length || all[id].id != id) {
            return BARS;
        }
        return all[id];
    }
}
