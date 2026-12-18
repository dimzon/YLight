package com.ylight.app.player;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;

import com.ylight.app.R;
import com.ylight.app.Themes;
import com.ylight.app.ui.BackButton;
import com.ylight.app.dsp.AutoEq;
import com.ylight.app.dsp.AutoEqPresets;
import com.ylight.app.dsp.EqBand;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/**
 * Parametric EQ editor: a band list plus add/edit/delete and AutoEq import.
 * The bands are stored in {@link DspController} and applied through the same
 * {@link com.ylight.app.dsp.DspChain} cascade as the graphic EQ.
 */
public final class ParametricEqActivity extends Activity {

    private static final int REQUEST_AUTOEQ = 2001;
    private static final int MAX_PROFILE_BYTES = 1024 * 1024;
    private static final EqBand.Type[] TYPES = {
            EqBand.Type.PEAK, EqBand.Type.LOW_SHELF, EqBand.Type.HIGH_SHELF,
            EqBand.Type.HIGH_PASS, EqBand.Type.LOW_PASS,
            EqBand.Type.BAND_PASS, EqBand.Type.NOTCH
    };

    private final List<EqBand> bands = new ArrayList<>();
    private DspController dsp;
    private ArrayAdapter<String> adapter;
    private Switch enabledSwitch;
    private TextView summary;

    @Override
    protected void attachBaseContext(android.content.Context base) {
        super.attachBaseContext(Themes.wrap(base));
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setTheme(Themes.accentThemeRes(this));
        getWindow().setStatusBarColor(Themes.statusBarColor(this));
        com.ylight.app.AppWiring.applyOrientation(this);
        setContentView(R.layout.activity_parametric_eq);
        BackButton.bind(this);
        dsp = com.ylight.app.AppWiring.dsp();

        enabledSwitch = findViewById(R.id.param_enabled);
        summary = findViewById(R.id.param_summary);
        ListView list = findViewById(R.id.param_list);
        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1);
        list.setAdapter(adapter);

        for (EqBand band : dsp.parametricBands()) {
            bands.add(band);
        }
        enabledSwitch.setChecked(dsp.parametricEnabled());
        enabledSwitch.setOnCheckedChangeListener(
                new android.widget.CompoundButton.OnCheckedChangeListener() {
                    @Override
                    public void onCheckedChanged(android.widget.CompoundButton button,
                                                 boolean checked) {
                        apply();
                    }
                });

        findViewById(R.id.param_add).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                editBand(-1);
            }
        });
        findViewById(R.id.param_presets).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showPresets();
            }
        });
        findViewById(R.id.param_autoeq).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Intent.ACTION_OPEN_DOCUMENT);
                intent.addCategory(Intent.CATEGORY_OPENABLE);
                intent.setType("*/*");
                startActivityForResult(intent, REQUEST_AUTOEQ);
            }
        });
        findViewById(R.id.param_reset).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                bands.clear();
                enabledSwitch.setChecked(false);
                apply();
            }
        });
        list.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                editBand(position);
            }
        });
        list.setOnItemLongClickListener(new AdapterView.OnItemLongClickListener() {
            @Override
            public boolean onItemLongClick(AdapterView<?> parent, View view,
                                          final int position, long id) {
                new AlertDialog.Builder(ParametricEqActivity.this)
                        .setTitle(R.string.parametric_delete)
                        .setPositiveButton(android.R.string.ok,
                                new DialogInterface.OnClickListener() {
                                    @Override
                                    public void onClick(DialogInterface dialog, int which) {
                                        bands.remove(position);
                                        apply();
                                    }
                                })
                        .setNegativeButton(android.R.string.cancel, null)
                        .show();
                return true;
            }
        });
        refresh();
    }

    /** Built-in AutoEq profiles from the core resources. */
    private void showPresets() {
        final List<AutoEqPresets.Preset> presets = AutoEqPresets.list();
        if (presets.isEmpty()) {
            Toast.makeText(this, R.string.parametric_import_failed,
                    Toast.LENGTH_SHORT).show();
            return;
        }
        String[] names = new String[presets.size()];
        for (int i = 0; i < names.length; i++) {
            names[i] = presets.get(i).name;
        }
        new AlertDialog.Builder(this)
                .setTitle(R.string.parametric_presets)
                .setItems(names, new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        AutoEq.Profile profile = AutoEqPresets.load(presets.get(which));
                        if (profile == null) {
                            Toast.makeText(ParametricEqActivity.this,
                                    R.string.parametric_import_failed,
                                    Toast.LENGTH_SHORT).show();
                        } else {
                            applyProfile(profile);
                        }
                    }
                })
                .show();
    }

    /** Replaces the bands with a parsed profile and applies it live. */
    private void applyProfile(AutoEq.Profile profile) {
        bands.clear();
        int limit = Math.min(profile.bands.length, DspController.MAX_PARAM_BANDS);
        for (int i = 0; i < limit; i++) {
            bands.add(profile.bands[i]);
        }
        enabledSwitch.setChecked(!bands.isEmpty());
        apply();
        dsp.setPreamp(
                Math.max(-12f, Math.min(12f, profile.preampDb)));
        if (profile.bands.length > limit) {
            Toast.makeText(this, getString(R.string.parametric_truncated, limit),
                    Toast.LENGTH_LONG).show();
        }
    }

    private void apply() {
        dsp.setParametric( bands.toArray(new EqBand[0]),
                enabledSwitch.isChecked());
        refresh();
    }

    private void refresh() {
        adapter.clear();
        for (int i = 0; i < bands.size(); i++) {
            adapter.add(rowText(i, bands.get(i)));
        }
        adapter.notifyDataSetChanged();
        summary.setText(getString(R.string.parametric_summary,
                bands.size(), DspController.MAX_PARAM_BANDS));
    }

    private String rowText(int index, EqBand band) {
        String gain = band.type == EqBand.Type.PEAK
                || band.type == EqBand.Type.LOW_SHELF
                || band.type == EqBand.Type.HIGH_SHELF
                ? String.format(Locale.US, " %+.1f dB", band.gainDb) : "";
        return String.format(Locale.US, "%d. %s %d Hz%s Q %.2f",
                index + 1, typeLabel(band.type), Math.round(band.freqHz),
                gain, band.q);
    }

    private String typeLabel(EqBand.Type type) {
        switch (type) {
            case LOW_SHELF:
                return getString(R.string.param_type_low_shelf);
            case HIGH_SHELF:
                return getString(R.string.param_type_high_shelf);
            case HIGH_PASS:
                return getString(R.string.param_type_high_pass);
            case LOW_PASS:
                return getString(R.string.param_type_low_pass);
            case BAND_PASS:
                return getString(R.string.param_type_band_pass);
            case NOTCH:
                return getString(R.string.param_type_notch);
            default:
                return getString(R.string.param_type_peak);
        }
    }

    private void editBand(final int index) {
        final boolean editing = index >= 0;
        EqBand existing = editing
                ? bands.get(index) : new EqBand(EqBand.Type.PEAK, 1000f, 0f, 1f);

        LinearLayout form = new LinearLayout(this);
        form.setOrientation(LinearLayout.VERTICAL);
        form.setPadding(dp(24), dp(16), dp(24), 0);

        final Spinner type = new Spinner(this);
        ArrayAdapter<String> typeAdapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, typeLabels());
        typeAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        type.setAdapter(typeAdapter);
        for (int i = 0; i < TYPES.length; i++) {
            if (TYPES[i] == existing.type) {
                type.setSelection(i);
            }
        }
        form.addView(type);

        final EditText freq = numberField(form, R.string.parametric_freq,
                String.valueOf(Math.round(existing.freqHz)));
        final EditText gain = numberField(form, R.string.parametric_gain,
                String.format(Locale.US, "%.1f", existing.gainDb));
        final EditText q = numberField(form, R.string.parametric_q,
                String.format(Locale.US, "%.2f", existing.q));

        final AlertDialog dialog = new AlertDialog.Builder(this)
                .setTitle(editing ? R.string.parametric_edit : R.string.parametric_add)
                .setView(form)
                .setPositiveButton(android.R.string.ok, null)
                .setNegativeButton(android.R.string.cancel, null)
                .create();
        dialog.setOnShowListener(new DialogInterface.OnShowListener() {
            @Override
            public void onShow(DialogInterface d) {
                dialog.getButton(AlertDialog.BUTTON_POSITIVE)
                        .setOnClickListener(new View.OnClickListener() {
                            @Override
                            public void onClick(View v) {
                                EqBand band = parseBand(type.getSelectedItemPosition(),
                                        freq.getText().toString(),
                                        gain.getText().toString(),
                                        q.getText().toString());
                                if (band == null) {
                                    Toast.makeText(ParametricEqActivity.this,
                                            R.string.parametric_invalid,
                                            Toast.LENGTH_SHORT).show();
                                    return;
                                }
                                if (editing) {
                                    bands.set(index, band);
                                } else if (bands.size() < DspController.MAX_PARAM_BANDS) {
                                    bands.add(band);
                                } else {
                                    Toast.makeText(ParametricEqActivity.this,
                                            R.string.parametric_max,
                                            Toast.LENGTH_SHORT).show();
                                    dialog.dismiss();
                                    return;
                                }
                                dialog.dismiss();
                                apply();
                            }
                        });
            }
        });
        dialog.show();
    }

    private EditText numberField(LinearLayout form, int hint, String value) {
        EditText field = new EditText(this);
        field.setHint(hint);
        field.setSingleLine(true);
        field.setInputType(android.text.InputType.TYPE_CLASS_NUMBER
                | android.text.InputType.TYPE_NUMBER_FLAG_DECIMAL
                | android.text.InputType.TYPE_NUMBER_FLAG_SIGNED);
        field.setText(value);
        form.addView(field);
        return field;
    }

    private String[] typeLabels() {
        String[] labels = new String[TYPES.length];
        for (int i = 0; i < TYPES.length; i++) {
            labels[i] = typeLabel(TYPES[i]);
        }
        return labels;
    }

    private static EqBand parseBand(int typeIndex, String freqText,
                                    String gainText, String qText) {
        try {
            float freq = Float.parseFloat(freqText.trim());
            float gain = Float.parseFloat(gainText.trim());
            float q = Float.parseFloat(qText.trim());
            if (freq < 10f || freq > 20000f || gain < -24f || gain > 24f
                    || q < 0.1f || q > 10f) {
                return null;
            }
            return new EqBand(TYPES[typeIndex], freq, gain, q);
        } catch (NumberFormatException e) {
            return null;
        }
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode != REQUEST_AUTOEQ || resultCode != RESULT_OK
                || data == null || data.getData() == null) {
            return;
        }
        Uri uri = data.getData();
        try (InputStream in = getContentResolver().openInputStream(uri)) {
            if (in == null) {
                throw new java.io.IOException("cannot open " + uri);
            }
            byte[] text = readAll(in);
            applyProfile(AutoEq.parse(new String(text, "UTF-8")));
        } catch (Exception e) {
            Toast.makeText(this, R.string.parametric_import_failed,
                    Toast.LENGTH_LONG).show();
        }
    }

    private static byte[] readAll(InputStream in) throws java.io.IOException {
        java.io.ByteArrayOutputStream out = new java.io.ByteArrayOutputStream();
        byte[] chunk = new byte[8192];
        int read;
        while ((read = in.read(chunk)) > 0) {
            out.write(chunk, 0, read);
            if (out.size() > MAX_PROFILE_BYTES) {
                throw new java.io.IOException("profile too large");
            }
        }
        return out.toByteArray();
    }

    private int dp(int value) {
        return Math.round(value * getResources().getDisplayMetrics().density);
    }
}
