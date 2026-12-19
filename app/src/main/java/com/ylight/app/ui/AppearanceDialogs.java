package com.ylight.app.ui;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.TextView;

import com.ylight.app.AppWiring;
import com.ylight.app.Design;
import com.ylight.app.R;
import com.ylight.app.Themes;

import java.util.Locale;

/**
 * Design-system dialogs for Settings → Appearance: theme mode (including
 * AMOLED), accent color (presets + custom HSV/hex picker with live contrast
 * checks) and font. Framework-only views; no AppCompat/Material dependency.
 */
final class AppearanceDialogs {

    private AppearanceDialogs() {
    }

    private interface PresetClick {
        void onPreset(int index);
    }

    // ---------------------------------------------------------- theme

    static void showTheme(final Activity activity) {
        final View content = LayoutInflater.from(activity)
                .inflate(R.layout.dialog_picker, null, false);
        final Dialog dialog = createDialog(activity, content);
        ((TextView) content.findViewById(R.id.picker_dialog_title))
                .setText(R.string.settings_theme);
        final LinearLayout list = content.findViewById(R.id.picker_options);
        styleButtons(activity, content.findViewById(R.id.picker_cancel),
                content.findViewById(R.id.picker_done));

        final int original = AppWiring.themeMode();
        final int[] pending = {original};
        final LayoutInflater inflater = LayoutInflater.from(activity);
        final int[] titles = {
                R.string.theme_system, R.string.theme_light,
                R.string.theme_dark, R.string.theme_amoled};
        final int[] subs = {
                R.string.theme_system_sub, R.string.theme_light_sub,
                R.string.theme_dark_sub, R.string.theme_amoled_sub};
        for (int i = 0; i < titles.length; i++) {
            final int mode = i;
            View row = inflater.inflate(R.layout.item_picker_option, list, false);
            row.setTag(mode);
            View swatch = row.findViewById(R.id.picker_option_swatch);
            swatch.setVisibility(View.VISIBLE);
            swatch.setBackground(themeSwatch(activity, mode));
            ((TextView) row.findViewById(R.id.picker_option_title)).setText(titles[mode]);
            ((TextView) row.findViewById(R.id.picker_option_sub)).setText(subs[mode]);
            row.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    pending[0] = mode;
                    styleOptionRows(activity, list, pending[0]);
                }
            });
            list.addView(row);
        }
        styleOptionRows(activity, list, pending[0]);

        content.findViewById(R.id.picker_cancel).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dialog.dismiss();
            }
        });
        content.findViewById(R.id.picker_done).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dialog.dismiss();
                if (pending[0] != original) {
                    AppWiring.setThemeMode(pending[0]);
                    activity.recreate();
                }
            }
        });
        presentShell(activity, dialog);
    }

    private static GradientDrawable themeSwatch(Activity activity, int mode) {
        GradientDrawable shape = new GradientDrawable();
        shape.setCornerRadius(dp(activity, 8));
        if (mode == Themes.MODE_SYSTEM) {
            shape.setOrientation(GradientDrawable.Orientation.LEFT_RIGHT);
            shape.setColors(new int[]{0xFFFFFFFF, 0xFF101010});
            shape.setStroke(dp(activity, 1), 0xFF8A8A8A);
        } else if (mode == Themes.MODE_LIGHT) {
            shape.setColor(0xFFFFFFFF);
            shape.setStroke(dp(activity, 1), 0xFFD8DADA);
        } else if (mode == Themes.MODE_AMOLED) {
            shape.setColor(0xFF000000);
            shape.setStroke(dp(activity, 1), 0xFF3A3B3D);
        } else {
            shape.setColor(0xFF101010);
            shape.setStroke(dp(activity, 1), 0xFF3A3B3D);
        }
        return shape;
    }

    private static void styleOptionRows(Activity activity, LinearLayout list, int selected) {
        int accent = Themes.accentColor(activity);
        int tint = Design.withAlpha(accent, Themes.isNight(activity) ? 0x2E : 0x1F);
        for (int i = 0; i < list.getChildCount(); i++) {
            View row = list.getChildAt(i);
            boolean active = row.getTag() instanceof Integer
                    && (Integer) row.getTag() == selected;
            TextView check = row.findViewById(R.id.picker_option_check);
            TextView title = row.findViewById(R.id.picker_option_title);
            check.setVisibility(active ? View.VISIBLE : View.GONE);
            check.setText("✓");
            check.setTextColor(accent);
            title.setTextColor(active ? accent : Themes.textPrimary(activity));
            applySelectedBackground(activity, row, active, tint);
        }
    }

    // ---------------------------------------------------------- font

    static void showFont(final Activity activity) {
        final View content = LayoutInflater.from(activity)
                .inflate(R.layout.dialog_picker, null, false);
        final Dialog dialog = createDialog(activity, content);
        ((TextView) content.findViewById(R.id.picker_dialog_title))
                .setText(R.string.settings_font_title);
        final LinearLayout list = content.findViewById(R.id.picker_options);
        styleButtons(activity, content.findViewById(R.id.picker_cancel),
                content.findViewById(R.id.picker_done));

        final int original = AppWiring.fontMode();
        final int[] pending = {original};
        final int[] titles = {
                R.string.font_system, R.string.font_play, R.string.font_pt_sans_narrow};
        final int[] subs = {
                R.string.font_system_sub, R.string.font_play_sub,
                R.string.font_pt_sans_narrow_sub};
        final Typeface[] faces = {
                Typeface.DEFAULT_BOLD,
                activity.getResources().getFont(R.font.play_bold),
                activity.getResources().getFont(R.font.pt_sans_narrow_bold)};
        final LayoutInflater inflater = LayoutInflater.from(activity);
        for (int i = 0; i < titles.length; i++) {
            final int mode = i;
            View row = inflater.inflate(R.layout.item_picker_option, list, false);
            row.setTag(mode);
            TextView sample = row.findViewById(R.id.picker_option_sample);
            sample.setVisibility(View.VISIBLE);
            sample.setText("Аа");
            sample.setTypeface(faces[mode]);
            ((TextView) row.findViewById(R.id.picker_option_title)).setText(titles[mode]);
            ((TextView) row.findViewById(R.id.picker_option_sub)).setText(subs[mode]);
            row.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    pending[0] = mode;
                    styleOptionRows(activity, list, pending[0]);
                }
            });
            list.addView(row);
        }
        styleOptionRows(activity, list, pending[0]);

        content.findViewById(R.id.picker_cancel).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dialog.dismiss();
            }
        });
        content.findViewById(R.id.picker_done).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dialog.dismiss();
                if (pending[0] != original) {
                    AppWiring.setFontMode(pending[0]);
                    activity.recreate();
                }
            }
        });
        presentShell(activity, dialog);
    }

    // ---------------------------------------------------------- accent

    private static final class AccentState {
        boolean custom;
        int preset;
        int base;

        AccentState copy() {
            AccentState copy = new AccentState();
            copy.custom = custom;
            copy.preset = preset;
            copy.base = base;
            return copy;
        }
    }

    static void showAccent(final Activity activity) {
        final View content = LayoutInflater.from(activity)
                .inflate(R.layout.dialog_accent_picker, null, false);
        final Dialog dialog = createDialog(activity, content);

        final AccentState initial = new AccentState();
        String stored = AppWiring.customAccentHex();
        int storedBase = Design.parseHex(stored, 0);
        if (storedBase != 0) {
            initial.custom = true;
            initial.base = storedBase;
        } else {
            initial.custom = false;
            initial.preset = AppWiring.accentIndex();
            initial.base = Themes.presetBaseColor(initial.preset);
        }
        final AccentState pending = initial.copy();
        final float[] hsv = Design.rgbToHsv(pending.base);
        final boolean[] syncing = {false};

        final View preview = content.findViewById(R.id.accent_preview);
        final TextView nameView = content.findViewById(R.id.accent_name);
        final TextView hexView = content.findViewById(R.id.accent_hex);
        final LinearLayout presetRow = content.findViewById(R.id.accent_presets);
        final SeekBar hueBar = content.findViewById(R.id.accent_hue);
        final SeekBar satBar = content.findViewById(R.id.accent_sat);
        final SeekBar valBar = content.findViewById(R.id.accent_val);
        final TextView hueValue = content.findViewById(R.id.accent_hue_value);
        final TextView satValue = content.findViewById(R.id.accent_sat_value);
        final TextView valValue = content.findViewById(R.id.accent_val_value);
        final EditText hexInput = content.findViewById(R.id.accent_hex_input);
        final View hexDot = content.findViewById(R.id.accent_hex_dot);
        final TextView surfaceLine = content.findViewById(R.id.accent_contrast_surface);
        final TextView onAccentLine = content.findViewById(R.id.accent_contrast_on_accent);
        final TextView lightLine = content.findViewById(R.id.accent_contrast_light);
        final TextView darkLine = content.findViewById(R.id.accent_contrast_dark);
        final View reset = content.findViewById(R.id.accent_reset);
        styleButtons(activity, content.findViewById(R.id.accent_cancel),
                content.findViewById(R.id.accent_done), reset);

        final int[] presetNames = {
                R.string.accent_teal, R.string.accent_gold,
                R.string.accent_red, R.string.accent_copper};

        final Runnable render = new Runnable() {
            @Override
            public void run() {
                syncing[0] = true;
                boolean night = Themes.isNight(activity);
                boolean amoled = Themes.isAmoled(activity);
                int accent = pending.custom
                        ? Themes.resolveAccent(pending.base, night, amoled)
                        : Themes.presetColor(pending.preset, night);
                preview.setBackground(circle(accent, dp(activity, 1),
                        Themes.dividerSolid(activity)));
                nameView.setText(pending.custom
                        ? R.string.accent_custom : presetNames[pending.preset]);
                hexView.setText("#" + Design.hexString(pending.base));

                hueBar.setProgress(Math.round(hsv[0]));
                satBar.setProgress(Math.round(hsv[1] * 100f));
                valBar.setProgress(Math.round(hsv[2] * 100f));
                hueValue.setText(String.format(Locale.US, "%d°", Math.round(hsv[0])));
                satValue.setText(String.format(Locale.US, "%d%%", Math.round(hsv[1] * 100f)));
                valValue.setText(String.format(Locale.US, "%d%%", Math.round(hsv[2] * 100f)));
                String expectedHex = Design.hexString(pending.base);
                String inputText = hexInput.getText().toString();
                if (!inputText.equalsIgnoreCase(expectedHex)) {
                    hexInput.setText(expectedHex);
                    hexInput.setSelection(hexInput.getText().length());
                }
                hexDot.setBackground(circle(accent, 0, 0));
                stylePresetRings(activity, presetRow, pending, accent);

                int background = Themes.windowBg(activity);
                double surfaceRatio = Design.contrastRatio(accent, background);
                int onAccent = Design.onColor(accent);
                double onAccentRatio = Design.contrastRatio(onAccent, accent);
                surfaceLine.setText(activity.getString(R.string.accent_contrast_surface,
                        ratio(surfaceRatio)) + "  " + (surfaceRatio >= Design.CONTRAST_AA
                        ? activity.getString(R.string.accent_contrast_pass)
                        : activity.getString(R.string.accent_contrast_fail)));
                onAccentLine.setText(activity.getString(R.string.accent_contrast_on_accent,
                        ratio(onAccentRatio)) + "  " + (onAccentRatio >= Design.CONTRAST_AA
                        ? activity.getString(R.string.accent_contrast_pass)
                        : activity.getString(R.string.accent_contrast_fail)));
                int lightAccent = pending.custom
                        ? Design.darkenToLuminance(pending.base, Design.ACCENT_MAX_LUMINANCE)
                        : Themes.presetColor(pending.preset, false);
                double lightRatio = Design.contrastRatio(lightAccent, Design.WHITE);
                lightLine.setText(activity.getString(R.string.accent_contrast_light,
                        "#" + Design.hexString(lightAccent), ratio(lightRatio)));
                int darkBg = 0xFF101010;
                int darkAccent = pending.custom
                        ? Design.lightenForContrast(pending.base, darkBg, Design.CONTRAST_AA)
                        : Themes.presetColor(pending.preset, true);
                double darkRatio = Design.contrastRatio(darkAccent, darkBg);
                darkLine.setText(activity.getString(R.string.accent_contrast_dark,
                        "#" + Design.hexString(darkAccent), ratio(darkRatio)));
                syncing[0] = false;
            }
        };

        buildPresetRow(activity, presetRow, presetNames, new PresetClick() {
            @Override
            public void onPreset(int index) {
                pending.custom = false;
                pending.preset = index;
                pending.base = Themes.presetBaseColor(index);
                float[] next = Design.rgbToHsv(pending.base);
                hsv[0] = next[0];
                hsv[1] = next[1];
                hsv[2] = next[2];
                render.run();
            }
        });

        SeekBar.OnSeekBarChangeListener listener = new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                if (syncing[0] || !fromUser) {
                    return;
                }
                hsv[0] = hueBar.getProgress();
                hsv[1] = satBar.getProgress() / 100f;
                hsv[2] = valBar.getProgress() / 100f;
                pending.custom = true;
                pending.base = Design.hsvToColor(hsv[0], hsv[1], hsv[2]);
                render.run();
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {
            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {
            }
        };
        hueBar.setOnSeekBarChangeListener(listener);
        satBar.setOnSeekBarChangeListener(listener);
        valBar.setOnSeekBarChangeListener(listener);

        hexInput.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
            }

            @Override
            public void afterTextChanged(Editable editable) {
                if (syncing[0] || !hexInput.hasFocus()) {
                    return;
                }
                String raw = editable.toString().toUpperCase(Locale.US);
                StringBuilder clean = new StringBuilder();
                for (int i = 0; i < raw.length() && clean.length() < 6; i++) {
                    char ch = raw.charAt(i);
                    if ((ch >= '0' && ch <= '9') || (ch >= 'A' && ch <= 'F')) {
                        clean.append(ch);
                    }
                }
                if (!clean.toString().equals(raw)) {
                    hexInput.setText(clean.toString());
                    hexInput.setSelection(hexInput.getText().length());
                    return;
                }
                if (clean.length() == 6) {
                    int base = Design.parseHex(clean.toString(), 0);
                    if (base != 0) {
                        pending.custom = true;
                        pending.base = base;
                        float[] next = Design.rgbToHsv(base);
                        hsv[0] = next[0];
                        hsv[1] = next[1];
                        hsv[2] = next[2];
                        render.run();
                    }
                }
            }
        });

        reset.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                pending.custom = false;
                pending.preset = Themes.ACCENT_TEAL;
                pending.base = Themes.presetBaseColor(Themes.ACCENT_TEAL);
                float[] next = Design.rgbToHsv(pending.base);
                hsv[0] = next[0];
                hsv[1] = next[1];
                hsv[2] = next[2];
                render.run();
            }
        });
        content.findViewById(R.id.accent_cancel).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dialog.dismiss();
            }
        });
        content.findViewById(R.id.accent_done).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dialog.dismiss();
                boolean changed = pending.custom
                        ? !(initial.custom && initial.base == pending.base)
                        : !(!initial.custom && initial.preset == pending.preset);
                if (changed) {
                    if (pending.custom) {
                        AppWiring.setCustomAccentHex(Design.hexString(pending.base));
                    } else {
                        AppWiring.setAccentIndex(pending.preset);
                    }
                    activity.recreate();
                }
            }
        });

        UiStyle.tintControls(content, activity);
        render.run();
        presentShell(activity, dialog);
    }

    private static void buildPresetRow(final Activity activity, final LinearLayout row,
                                       final int[] names, final PresetClick click) {
        row.removeAllViews();
        for (int i = 0; i < names.length; i++) {
            final int index = i;
            LinearLayout item = new LinearLayout(activity);
            item.setOrientation(LinearLayout.VERTICAL);
            item.setGravity(Gravity.CENTER);
            item.setClickable(true);
            item.setFocusable(true);
            item.setPadding(dp(activity, 2), dp(activity, 4), dp(activity, 2), dp(activity, 4));
            item.setLayoutParams(new LinearLayout.LayoutParams(0,
                    ViewGroup.LayoutParams.WRAP_CONTENT, 1f));
            item.setTag(index);

            FrameLayout ring = new FrameLayout(activity);
            ring.setTag("ring");
            int ringSize = dp(activity, 36);
            ring.setLayoutParams(new LinearLayout.LayoutParams(ringSize, ringSize));

            View dot = new View(activity);
            dot.setTag("dot");
            GradientDrawable dotBg = new GradientDrawable();
            dotBg.setShape(GradientDrawable.OVAL);
            dotBg.setColor(Themes.presetBaseColor(i));
            dot.setBackground(dotBg);
            int dotSize = dp(activity, 28);
            ring.addView(dot, new FrameLayout.LayoutParams(dotSize, dotSize, Gravity.CENTER));
            item.addView(ring);

            TextView label = new TextView(activity);
            label.setTag("label");
            label.setText(names[i]);
            label.setTextSize(TypedValue.COMPLEX_UNIT_SP, 10.5f);
            label.setGravity(Gravity.CENTER);
            label.setTextColor(Themes.textSecondary(activity));
            item.addView(label);
            item.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    click.onPreset(index);
                }
            });
            row.addView(item);
        }
    }

    private static void stylePresetRings(Context context, LinearLayout row,
                                         AccentState pending, int accent) {
        for (int i = 0; i < row.getChildCount(); i++) {
            View item = row.getChildAt(i);
            int index = i;
            boolean selected = !pending.custom && pending.preset == index;
            FrameLayout ring = item.findViewWithTag("ring");
            if (ring != null) {
                GradientDrawable ringBg = new GradientDrawable();
                ringBg.setShape(GradientDrawable.OVAL);
                ringBg.setColor(Color.TRANSPARENT);
                if (selected) {
                    ringBg.setStroke(dp(context, 2), accent);
                }
                ring.setBackground(ringBg);
            }
            TextView label = item.findViewWithTag("label");
            if (label != null) {
                label.setTextColor(selected
                        ? Themes.textPrimary(context) : Themes.textSecondary(context));
            }
        }
    }

    // ---------------------------------------------------------- helpers

    private static Dialog createDialog(Activity activity, View content) {
        Dialog dialog = new Dialog(activity);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialog.setContentView(content);
        dialog.setCanceledOnTouchOutside(true);
        return dialog;
    }

    private static void presentShell(Activity activity, Dialog dialog) {
        dialog.show();
        Window window = dialog.getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
            WindowManager.LayoutParams lp = window.getAttributes();
            lp.dimAmount = 0.45f;
            window.addFlags(WindowManager.LayoutParams.FLAG_DIM_BEHIND);
            window.setAttributes(lp);
            int width = Math.min(
                    Math.round(activity.getResources().getDisplayMetrics().widthPixels * 0.92f),
                    dp(activity, 420));
            window.setLayout(width, ViewGroup.LayoutParams.WRAP_CONTENT);
        }
    }

    private static void styleButtons(Activity activity, View cancel, View done) {
        styleButtons(activity, cancel, done, null);
    }

    private static void styleButtons(Activity activity, View cancel, View done, View left) {
        int accent = Themes.accentColor(activity);
        if (cancel != null) {
            ((TextView) cancel).setTextColor(Themes.textSecondary(activity));
        }
        if (done != null) {
            ((TextView) done).setTextColor(accent);
        }
        if (left != null) {
            ((TextView) left).setTextColor(accent);
        }
    }

    private static void applySelectedBackground(Context context, View row,
                                                boolean selected, int tint) {
        if (selected) {
            GradientDrawable bg = new GradientDrawable();
            bg.setCornerRadius(dp(context, 11));
            bg.setColor(tint);
            row.setBackground(bg);
        } else {
            TypedValue tv = new TypedValue();
            if (context.getTheme().resolveAttribute(
                    android.R.attr.selectableItemBackground, tv, true)
                    && tv.resourceId != 0) {
                row.setBackgroundResource(tv.resourceId);
            } else {
                row.setBackground(null);
            }
        }
    }

    private static GradientDrawable circle(int color, int strokeWidth, int strokeColor) {
        GradientDrawable shape = new GradientDrawable();
        shape.setShape(GradientDrawable.OVAL);
        shape.setColor(color);
        if (strokeWidth > 0) {
            shape.setStroke(strokeWidth, strokeColor);
        }
        return shape;
    }

    private static String ratio(double value) {
        return String.format(Locale.US, "%.1f", value);
    }

    private static int dp(Context context, float value) {
        if (context == null) {
            return (int) value;
        }
        return Math.round(value * context.getResources().getDisplayMetrics().density);
    }
}
