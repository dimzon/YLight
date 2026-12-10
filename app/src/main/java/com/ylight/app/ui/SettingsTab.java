package com.ylight.app.ui;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;

import com.ylight.app.AppWiring;
import com.ylight.app.HistoryController;
import com.ylight.app.LoginController;
import com.ylight.app.R;

/** Settings view: renders account state and forwards intents to controllers. */
public final class SettingsTab implements LoginController.Listener {

    private final Activity activity;
    private final View view;
    private final TextView status;
    private final TextView codeView;
    private final Button signIn;
    private final Button signOut;
    private final Button openPage;
    private final Button copyCode;
    private String verificationUrl;
    private String signInUrl;
    private String userCode;
    private final Switch historySwitch;
    private final Switch confirmPlaySwitch;
    private final Button clearLocalHistory;
    private final Button clearSearchHistory;
    private final Button downloads;
    private final Button audioQuality;
    private final Button downloadFormat;
    private final Button theme;
    private final Button clearYoutubeHistory;
    private final LoginController login = new LoginController();
    private final HistoryController history = new HistoryController();
    private boolean bindingSwitch;
    private boolean signingOut;

    public SettingsTab(Activity activity) {
        this.activity = activity;
        view = LayoutInflater.from(activity).inflate(R.layout.settings_tab, null);
        status = view.findViewById(R.id.auth_status);
        codeView = view.findViewById(R.id.auth_code);
        signIn = view.findViewById(R.id.auth_sign_in);
        signOut = view.findViewById(R.id.auth_sign_out);
        openPage = view.findViewById(R.id.auth_open_page);
        copyCode = view.findViewById(R.id.auth_copy_code);
        historySwitch = view.findViewById(R.id.settings_history);
        confirmPlaySwitch = view.findViewById(R.id.settings_confirm_play);
        clearLocalHistory = view.findViewById(R.id.settings_clear_history);
        clearSearchHistory = view.findViewById(R.id.settings_clear_search);
        downloads = view.findViewById(R.id.settings_downloads);
        audioQuality = view.findViewById(R.id.settings_audio_quality);
        downloadFormat = view.findViewById(R.id.settings_download_format);
        theme = view.findViewById(R.id.settings_theme);
        clearYoutubeHistory = view.findViewById(R.id.settings_clear_youtube_history);

        signIn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                login.signIn(SettingsTab.this);
            }
        });
        signOut.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                signingOut = true;
                login.signOut(SettingsTab.this);
            }
        });
        copyCode.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                copyToClipboard(userCode);
            }
        });
        openPage.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String url = signInUrl != null && !signInUrl.isEmpty()
                        ? signInUrl : "https://www.google.com/device";
                try {
                    activity.startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(url)));
                } catch (RuntimeException e) {
                    Toast.makeText(activity,
                            activity.getString(R.string.auth_failed)
                                    + ": " + e.getMessage(),
                            Toast.LENGTH_LONG).show();
                }
            }
        });

        final SharedPreferences playPrefs = activity.getSharedPreferences(
                "ylight_settings", Context.MODE_PRIVATE);
        confirmPlaySwitch.setChecked(playPrefs.getBoolean("confirm_play", true));
        confirmPlaySwitch.setOnCheckedChangeListener(
                new android.widget.CompoundButton.OnCheckedChangeListener() {
                    @Override
                    public void onCheckedChanged(android.widget.CompoundButton button,
                                                 boolean checked) {
                        playPrefs.edit().putBoolean("confirm_play", checked).apply();
                    }
                });

        bindingSwitch = true;
        historySwitch.setChecked(AppWiring.isYoutubeHistoryEnabled());
        bindingSwitch = false;
        historySwitch.setOnCheckedChangeListener(
                new android.widget.CompoundButton.OnCheckedChangeListener() {
                    @Override
                    public void onCheckedChanged(android.widget.CompoundButton button, boolean checked) {
                        if (!bindingSwitch) {
                            onHistoryToggled(checked);
                        }
                    }
                });
        clearLocalHistory.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                history.clearLocalHistory();
                Toast.makeText(activity, R.string.settings_history_cleared,
                        Toast.LENGTH_SHORT).show();
            }
        });
        clearSearchHistory.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                history.clearSearchHistory();
                Toast.makeText(activity, R.string.settings_search_cleared,
                        Toast.LENGTH_SHORT).show();
            }
        });
        downloads.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                activity.startActivity(CollectionActivity.downloadsIntent(activity));
            }
        });
        updateAudioQualityLabel();
        audioQuality.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String[] labels = {
                        activity.getString(R.string.quality_high),
                        activity.getString(R.string.quality_medium),
                        activity.getString(R.string.quality_low)
                };
                new AlertDialog.Builder(activity)
                        .setTitle(R.string.settings_audio_quality)
                        .setItems(labels, new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                AppWiring.setAudioQuality(which);
                                updateAudioQualityLabel();
                            }
                        })
                        .show();
            }
        });
        updateDownloadFormatLabel();
        downloadFormat.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String[] labels = {
                        activity.getString(R.string.format_m4a),
                        activity.getString(R.string.format_mka)
                };
                new AlertDialog.Builder(activity)
                        .setTitle(R.string.settings_download_format)
                        .setItems(labels, new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                AppWiring.setDownloadFormat(which);
                                updateDownloadFormatLabel();
                            }
                        })
                        .show();
            }
        });
        updateThemeLabel();
        theme.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String[] labels = {
                        activity.getString(R.string.theme_system),
                        activity.getString(R.string.theme_light),
                        activity.getString(R.string.theme_dark)
                };
                new AlertDialog.Builder(activity)
                        .setTitle(R.string.settings_theme)
                        .setItems(labels, new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                if (AppWiring.themeMode() != which) {
                                    AppWiring.setThemeMode(which);
                                    updateThemeLabel();
                                    activity.recreate();
                                }
                            }
                        })
                        .show();
            }
        });
        clearYoutubeHistory.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                confirmClearYoutubeHistory();
            }
        });
        login.refresh(this);
    }

    public View getView() {
        return view;
    }

    // ------------------------------------------------------ login callbacks

    @Override
    public void onRequestingCode() {
        signIn.setEnabled(false);
        openPage.setVisibility(View.GONE);
        copyCode.setVisibility(View.GONE);
        status.setText(R.string.auth_requesting_code);
    }

    @Override
    public void onCodeReady(String userCode, String verificationUrl) {
        this.userCode = userCode;
        this.verificationUrl = verificationUrl;
        this.signInUrl = withUserCode(verificationUrl, userCode);
        codeView.setVisibility(View.VISIBLE);
        codeView.setText(activity.getString(R.string.auth_enter_code,
                userCode, verificationUrl));
        openPage.setVisibility(View.VISIBLE);
        copyCode.setVisibility(View.VISIBLE);
        status.setText(R.string.auth_waiting_confirmation);
        copyToClipboard(userCode);
    }

    /** Google's device page pre-fills the code from ?user_code= (verified on the box). */
    private static String withUserCode(String url, String code) {
        if (url == null || url.isEmpty()) {
            url = "https://www.google.com/device";
        }
        if (url.contains("user_code=") || code == null || code.isEmpty()) {
            return url;
        }
        return url + (url.indexOf('?') < 0 ? "?" : "&")
                + "user_code=" + Uri.encode(code);
    }

    private void copyToClipboard(String code) {
        if (code == null || code.isEmpty()) {
            return;
        }
        try {
            ClipboardManager clipboard = (ClipboardManager)
                    activity.getSystemService(Context.CLIPBOARD_SERVICE);
            clipboard.setPrimaryClip(ClipData.newPlainText("device code", code));
            Toast.makeText(activity, R.string.auth_code_copied, Toast.LENGTH_SHORT).show();
        } catch (RuntimeException ignored) {
            // The code is still on screen; copying is a convenience.
        }
    }

    @Override
    public void onSignInSucceeded(String channelTitle) {
        signIn.setEnabled(true);
        applySignedIn(channelTitle);
        Toast.makeText(activity, R.string.auth_success, Toast.LENGTH_SHORT).show();
    }

    @Override
    public void onSignedIn(String channelTitle) {
        applySignedIn(channelTitle);
    }

    @Override
    public void onSignedOut() {
        signIn.setEnabled(true);
        signIn.setVisibility(View.VISIBLE);
        signOut.setVisibility(View.GONE);
        codeView.setVisibility(View.GONE);
        openPage.setVisibility(View.GONE);
        copyCode.setVisibility(View.GONE);
        status.setText(R.string.auth_not_signed_in);
        if (signingOut) {
            signingOut = false;
            Toast.makeText(activity, R.string.auth_signed_out, Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    public void onError(String message) {
        signIn.setEnabled(true);
        openPage.setVisibility(View.GONE);
        copyCode.setVisibility(View.GONE);
        status.setText(R.string.auth_not_signed_in);
        Toast.makeText(activity,
                activity.getString(R.string.auth_failed)
                        + (message != null ? ": " + message : ""),
                Toast.LENGTH_LONG).show();
    }

    private void applySignedIn(String channelTitle) {
        signIn.setVisibility(View.GONE);
        signOut.setVisibility(View.VISIBLE);
        codeView.setVisibility(View.GONE);
        openPage.setVisibility(View.GONE);
        copyCode.setVisibility(View.GONE);
        status.setText(channelTitle != null
                ? activity.getString(R.string.auth_signed_in_as, channelTitle)
                : activity.getString(R.string.auth_signed_in));
    }

    // ----------------------------------------------------- history actions

    private void onHistoryToggled(final boolean enabled) {
        if (enabled && !login.isSignedIn()) {
            setSwitchSilently(false);
            Toast.makeText(activity, R.string.settings_sign_in_required,
                    Toast.LENGTH_LONG).show();
            return;
        }
        AppWiring.setYoutubeHistoryEnabled(enabled);
        history.setYoutubeHistoryEnabled(enabled, new HistoryController.Callback() {
            @Override
            public void onDone(boolean success, String error) {
                if (success) {
                    Toast.makeText(activity,
                            enabled ? R.string.settings_youtube_history_on
                                    : R.string.settings_youtube_history_off,
                            Toast.LENGTH_SHORT).show();
                } else {
                    AppWiring.setYoutubeHistoryEnabled(!enabled);
                    setSwitchSilently(!enabled);
                    Toast.makeText(activity,
                            activity.getString(R.string.settings_youtube_history_failed)
                                    + (error != null ? ": " + error : ""),
                            Toast.LENGTH_LONG).show();
                }
            }
        });
    }

    private void confirmClearYoutubeHistory() {
        if (!login.isSignedIn()) {
            Toast.makeText(activity, R.string.settings_sign_in_required,
                    Toast.LENGTH_LONG).show();
            return;
        }
        new AlertDialog.Builder(activity)
                .setTitle(R.string.settings_clear_youtube_history)
                .setMessage(R.string.settings_clear_youtube_confirm)
                .setPositiveButton(android.R.string.ok, new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        clearYoutubeHistory();
                    }
                })
                .setNegativeButton(android.R.string.cancel, null)
                .show();
    }

    private void clearYoutubeHistory() {
        history.clearYoutubeHistory(new HistoryController.Callback() {
            @Override
            public void onDone(boolean success, String error) {
                Toast.makeText(activity,
                        success ? activity.getString(R.string.settings_youtube_history_cleared)
                                : activity.getString(R.string.settings_youtube_history_failed)
                                + (error != null ? ": " + error : ""),
                        Toast.LENGTH_LONG).show();
            }
        });
    }

    private void setSwitchSilently(boolean checked) {
        bindingSwitch = true;
        historySwitch.setChecked(checked);
        bindingSwitch = false;
    }

    private void updateAudioQualityLabel() {
        int quality = AppWiring.audioQuality();
        int label = quality == 1 ? R.string.quality_medium
                : quality == 2 ? R.string.quality_low : R.string.quality_high;
        audioQuality.setText(activity.getString(R.string.settings_audio_quality)
                + ": " + activity.getString(label));
    }

    private void updateDownloadFormatLabel() {
        int format = AppWiring.downloadFormat();
        int label = format == 1 ? R.string.format_mka : R.string.format_m4a;
        downloadFormat.setText(activity.getString(R.string.settings_download_format)
                + ": " + activity.getString(label));
    }

    private void updateThemeLabel() {
        int mode = AppWiring.themeMode();
        int label = mode == 1 ? R.string.theme_light
                : mode == 2 ? R.string.theme_dark : R.string.theme_system;
        theme.setText(activity.getString(R.string.settings_theme)
                + ": " + activity.getString(label));
    }
}
