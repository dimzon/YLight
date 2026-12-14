package com.ylight.app;

import android.content.Context;
import android.graphics.Typeface;

/**
 * Typefaces for the user-selected UI font (system / Play / PT Sans Narrow).
 * Theme fontFamily handles inflated views; this covers the few places that
 * set typefaces programmatically, which would otherwise reset to sans.
 */
public final class Fonts {

    private Fonts() {
    }

    public static Typeface regular(Context context) {
        int font = Themes.clampFont(AppWiring.fontModeFromDisk(context));
        if (font == Themes.FONT_PLAY) {
            return context.getResources().getFont(R.font.play_regular);
        }
        if (font == Themes.FONT_PT_SANS_NARROW) {
            return context.getResources().getFont(R.font.pt_sans_narrow_regular);
        }
        return Typeface.DEFAULT;
    }

    public static Typeface bold(Context context) {
        int font = Themes.clampFont(AppWiring.fontModeFromDisk(context));
        if (font == Themes.FONT_PLAY) {
            return context.getResources().getFont(R.font.play_bold);
        }
        if (font == Themes.FONT_PT_SANS_NARROW) {
            return context.getResources().getFont(R.font.pt_sans_narrow_bold);
        }
        return Typeface.DEFAULT_BOLD;
    }
}
