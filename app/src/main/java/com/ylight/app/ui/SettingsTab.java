package com.ylight.app.ui;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.ProgressDialog;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Build;
import android.provider.Settings;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;

import com.ylight.app.AppWiring;
import com.ylight.app.HistoryController;
import com.ylight.app.LoginController;
import com.ylight.app.R;
import com.ylight.app.cache.CacheManager;
import com.ylight.app.player.DspActivity;
import com.ylight.app.player.PlaybackService;
import com.ylight.app.update.UpdateChecker;

import androidx.core.content.FileProvider;

import java.io.File;

import java.util.Locale;

/** Settings view: renders account state and forwards intents to controllers. */
public final class SettingsTab implements LoginController.Listener,
        UpdateController.Listener {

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
    private final Button qualityWifi;
    private final Button qualityMobile;
    private final Button downloadFormat;
    private final Button trackFormat;
    private final Button trackTitleLines;
    private final Button filesAccess;
    private final Button orientationButton;
    private final Button audioFocusButton;
    private final Button fontButton;
    private final Switch cacheAuto;
    private final Switch cacheMobile;
    private final Button cacheLimit;
    private final TextView cacheUsage;
    private final Button cacheClear;
    private final Button theme;
    private final Button accent;
    private final Button clearYoutubeHistory;
    private final Button networkButton;
    private final Button dspButton;
    private final TextView currentVersionView;
    private final Button updateButton;
    private final UpdateController updater;
    private ProgressDialog progressDialog;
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
        qualityWifi = view.findViewById(R.id.settings_quality_wifi);
        qualityMobile = view.findViewById(R.id.settings_quality_mobile);
        downloadFormat = view.findViewById(R.id.settings_download_format);
        trackFormat = view.findViewById(R.id.settings_track_format);
        trackTitleLines = view.findViewById(R.id.settings_track_title_lines);
        filesAccess = view.findViewById(R.id.settings_files_access);
        orientationButton = view.findViewById(R.id.settings_orientation);
        audioFocusButton = view.findViewById(R.id.settings_audio_focus);
        fontButton = view.findViewById(R.id.settings_font);
        cacheAuto = view.findViewById(R.id.settings_cache_auto);
        cacheMobile = view.findViewById(R.id.settings_cache_mobile);
        cacheLimit = view.findViewById(R.id.settings_cache_limit);
        cacheUsage = view.findViewById(R.id.settings_cache_usage);
        cacheClear = view.findViewById(R.id.settings_cache_clear);
        theme = view.findViewById(R.id.settings_theme);
        accent = view.findViewById(R.id.settings_accent_color);
        clearYoutubeHistory = view.findViewById(R.id.settings_clear_youtube_history);
        networkButton = view.findViewById(R.id.settings_network);
        dspButton = view.findViewById(R.id.settings_dsp);
        currentVersionView = view.findViewById(R.id.settings_current_version);
        updateButton = view.findViewById(R.id.settings_update);
        updater = new UpdateController(activity);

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
                        ? signInUrl : withUserCode(null, userCode);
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
                activity.startActivity(CollectionActivity.downloadsIntent(activity,
                        TabBar.TAB_SETTINGS));
            }
        });
        updateQualityLabels();
        qualityWifi.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showQualityDialog(true);
            }
        });
        qualityMobile.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showQualityDialog(false);
            }
        });
        cacheAuto.setChecked(AppWiring.autoCacheEnabled());
        cacheAuto.setOnCheckedChangeListener(
                new android.widget.CompoundButton.OnCheckedChangeListener() {
                    @Override
                    public void onCheckedChanged(android.widget.CompoundButton button,
                                                 boolean checked) {
                        AppWiring.setAutoCacheEnabled(checked);
                        cacheMobile.setEnabled(checked);
                        updateCacheLabels();
                    }
                });
        cacheMobile.setChecked(AppWiring.cacheOnMobile());
        cacheMobile.setEnabled(AppWiring.autoCacheEnabled());
        cacheMobile.setOnCheckedChangeListener(
                new android.widget.CompoundButton.OnCheckedChangeListener() {
                    @Override
                    public void onCheckedChanged(android.widget.CompoundButton button,
                                                 boolean checked) {
                        AppWiring.setCacheOnMobile(checked);
                    }
                });
        updateCacheLabels();
        cacheLimit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showCacheLimitDialog();
            }
        });
        cacheClear.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                confirmClearCache();
            }
        });
        filesAccess.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    Intent intent = new Intent(
                            Settings.ACTION_MANAGE_APP_ALL_FILES_ACCESS_PERMISSION,
                            Uri.parse("package:" + activity.getPackageName()));
                    activity.startActivity(intent);
                } catch (Exception e) {
                    try {
                        activity.startActivity(new Intent(
                                Settings.ACTION_MANAGE_ALL_FILES_ACCESS_PERMISSION));
                    } catch (Exception ignored) {
                    }
                }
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
        updateTrackFormatLabel();
        trackFormat.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String[] labels = new String[TrackFormats.MODES.length];
                for (int i = 0; i < labels.length; i++) {
                    labels[i] = activity.getString(TrackFormats.modeLabel(i));
                }
                new AlertDialog.Builder(activity)
                        .setTitle(R.string.settings_track_format)
                        .setSingleChoiceItems(labels, TrackFormats.mode(activity),
                                new DialogInterface.OnClickListener() {
                                    @Override
                                    public void onClick(DialogInterface dialog, int which) {
                                        TrackFormats.setMode(activity, which);
                                        updateTrackFormatLabel();
                                        dialog.dismiss();
                                    }
                                })
                        .show();
            }
        });
        updateTrackTitleLinesLabel();
        trackTitleLines.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String[] labels = {
                        activity.getString(TrackFormats.linesLabel(TrackFormats.LINES_ONE)),
                        activity.getString(TrackFormats.linesLabel(TrackFormats.LINES_TWO)),
                        activity.getString(TrackFormats.linesLabel(TrackFormats.LINES_MARQUEE))
                };
                new AlertDialog.Builder(activity)
                        .setTitle(R.string.settings_track_title_lines)
                        .setSingleChoiceItems(labels, TrackFormats.titleLines(activity),
                                new DialogInterface.OnClickListener() {
                                    @Override
                                    public void onClick(DialogInterface dialog, int which) {
                                        TrackFormats.setTitleLines(activity, which);
                                        updateTrackTitleLinesLabel();
                                        dialog.dismiss();
                                    }
                                })
                        .show();
            }
        });
        updateOrientationLabel();
        orientationButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                new AlertDialog.Builder(activity)
                        .setTitle(R.string.settings_orientation_title)
                        .setSingleChoiceItems(orientationLabels(),
                                AppWiring.orientationMode(),
                                new DialogInterface.OnClickListener() {
                                    @Override
                                    public void onClick(DialogInterface dialog, int which) {
                                        AppWiring.setOrientationMode(which);
                                        AppWiring.applyOrientation(activity);
                                        updateOrientationLabel();
                                        dialog.dismiss();
                                    }
                                })
                        .show();
            }
        });
        updateAudioFocusLabel();
        audioFocusButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                new AlertDialog.Builder(activity)
                        .setTitle(R.string.settings_audio_focus_title)
                        .setSingleChoiceItems(audioFocusLabels(),
                                AppWiring.audioFocusMode(),
                                new DialogInterface.OnClickListener() {
                                    @Override
                                    public void onClick(DialogInterface dialog, int which) {
                                        AppWiring.setAudioFocusMode(which);
                                        PlaybackService.applyAudioFocusMode();
                                        updateAudioFocusLabel();
                                        dialog.dismiss();
                                    }
                                })
                        .show();
            }
        });
        updateFontLabel();
        fontButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                new AlertDialog.Builder(activity)
                        .setTitle(R.string.settings_font_title)
                        .setSingleChoiceItems(fontLabels(),
                                AppWiring.fontMode(),
                                new DialogInterface.OnClickListener() {
                                    @Override
                                    public void onClick(DialogInterface dialog, int which) {
                                        AppWiring.setFontMode(which);
                                        dialog.dismiss();
                                        activity.recreate();
                                    }
                                })
                        .show();
            }
        });
        updateThemeLabel();
        updateAccentLabel();
        accent.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String[] labels = {
                        activity.getString(R.string.accent_teal),
                        activity.getString(R.string.accent_gold),
                        activity.getString(R.string.accent_red),
                        activity.getString(R.string.accent_copper)
                };
                new AlertDialog.Builder(activity)
                        .setTitle(R.string.settings_accent_color)
                        .setItems(labels, new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                if (AppWiring.accentIndex() != which) {
                                    AppWiring.setAccentIndex(which);
                                    updateAccentLabel();
                                    activity.recreate();
                                }
                            }
                        })
                        .show();
            }
        });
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
        updateNetworkLabel();
        networkButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showNetworkDialog();
            }
        });
        dspButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                activity.startActivity(new Intent(activity, DspActivity.class));
            }
        });
        currentVersionView.setText(activity.getString(
                R.string.settings_current_version,
                UpdateController.installedVersion(activity)));
        setUpdateIdle();
        updateButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                updater.check(SettingsTab.this);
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

    /**
     * URL the "open page" button launches: the direct accounts.google.com
     * device page with the code pre-filled. Only the button uses this; the
     * verification URL shown in the text above is unchanged.
     */
    private static String withUserCode(String url, String code) {
        String base = "https://accounts.google.com/o/oauth2/device/usercode";
        if (code == null || code.isEmpty()) {
            return base;
        }
        return base + "?user_code=" + Uri.encode(code);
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

    private void updateQualityLabels() {
        qualityWifi.setText(activity.getString(R.string.settings_quality_wifi)
                + ": " + qualityLabel(AppWiring.qualityWifi()));
        qualityMobile.setText(activity.getString(R.string.settings_quality_mobile)
                + ": " + qualityLabel(AppWiring.qualityMobile()));
    }

    private String qualityLabel(int quality) {
        int label = quality == 1 ? R.string.quality_medium
                : quality == 2 ? R.string.quality_low : R.string.quality_high;
        return activity.getString(label);
    }

    private void showQualityDialog(final boolean wifi) {
        final String[] labels = {
                activity.getString(R.string.quality_high),
                activity.getString(R.string.quality_medium),
                activity.getString(R.string.quality_low)
        };
        new AlertDialog.Builder(activity)
                .setTitle(wifi ? R.string.settings_quality_wifi
                        : R.string.settings_quality_mobile)
                .setItems(labels, new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        if (wifi) {
                            AppWiring.setQualityWifi(which);
                        } else {
                            AppWiring.setQualityMobile(which);
                        }
                        updateQualityLabels();
                    }
                })
                .show();
    }

    private void updateCacheLabels() {
        long limit = AppWiring.cacheLimitBytes();
        boolean off = limit <= 0;
        if (off) {
            cacheUsage.setText(R.string.settings_cache_off);
        } else {
            cacheUsage.setText(activity.getString(R.string.settings_cache_usage,
                    formatBytes(CacheManager.usageBytes()), formatBytes(limit)));
        }
        cacheLimit.setText(activity.getString(R.string.settings_cache_limit)
                + ": " + (limit <= 0 ? activity.getString(R.string.settings_cache_limit_off)
                : activity.getString(R.string.settings_cache_limit_value,
                (int) (limit / (1024L * 1024 * 1024)))));
    }

    private static String formatBytes(long bytes) {
        if (bytes >= 1024L * 1024 * 1024) {
            return String.format(Locale.US, "%.1f GB",
                    bytes / (1024.0 * 1024 * 1024));
        }
        return String.format(Locale.US, "%d MB",
                Math.max(0, bytes / (1024 * 1024)));
    }

    private void showCacheLimitDialog() {
        final long gb = 1024L * 1024 * 1024;
        final long[] values = {0, 2 * gb, 4 * gb, 8 * gb};
        final String[] labels = {
                activity.getString(R.string.settings_cache_limit_off),
                activity.getString(R.string.settings_cache_limit_value, 2),
                activity.getString(R.string.settings_cache_limit_value, 4),
                activity.getString(R.string.settings_cache_limit_value, 8)
        };
        new AlertDialog.Builder(activity)
                .setTitle(R.string.settings_cache_limit)
                .setItems(labels, new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        AppWiring.setCacheLimitBytes(values[which]);
                        CacheManager.evictIfNeeded();
                        updateCacheLabels();
                    }
                })
                .show();
    }

    private void confirmClearCache() {
        new AlertDialog.Builder(activity)
                .setTitle(R.string.settings_cache_clear)
                .setMessage(R.string.settings_cache_clear_confirm)
                .setPositiveButton(android.R.string.ok,
                        new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                CacheManager.clear();
                                updateCacheLabels();
                                Toast.makeText(activity, R.string.settings_cache_cleared,
                                        Toast.LENGTH_SHORT).show();
                            }
                        })
                .setNegativeButton(R.string.action_cancel, null)
                .show();
    }

    private String[] orientationLabels() {
        return new String[]{
                activity.getString(R.string.orientation_auto),
                activity.getString(R.string.orientation_portrait),
                activity.getString(R.string.orientation_landscape),
                activity.getString(R.string.orientation_reverse_portrait),
                activity.getString(R.string.orientation_reverse_landscape),
                activity.getString(R.string.orientation_sensor),
                activity.getString(R.string.orientation_sensor_portrait),
                activity.getString(R.string.orientation_sensor_landscape),
                activity.getString(R.string.orientation_full_sensor),
                activity.getString(R.string.orientation_user),
                activity.getString(R.string.orientation_locked),
        };
    }

    private void updateOrientationLabel() {
        int mode = AppWiring.orientationMode();
        orientationButton.setText(activity.getString(R.string.settings_orientation,
                orientationLabels()[mode]));
    }

    private String[] audioFocusLabels() {
        return new String[]{
                activity.getString(R.string.audio_focus_pause),
                activity.getString(R.string.audio_focus_duck),
                activity.getString(R.string.audio_focus_ignore),
        };
    }

    private void updateAudioFocusLabel() {
        int mode = AppWiring.audioFocusMode();
        audioFocusButton.setText(activity.getString(R.string.settings_audio_focus,
                audioFocusLabels()[mode]));
    }

    private String[] fontLabels() {
        return new String[]{
                activity.getString(R.string.font_system),
                activity.getString(R.string.font_play),
                activity.getString(R.string.font_pt_sans_narrow),
        };
    }

    private void updateFontLabel() {
        int mode = AppWiring.fontMode();
        fontButton.setText(activity.getString(R.string.settings_font,
                fontLabels()[mode]));
    }

    private void updateDownloadFormatLabel() {
        int format = AppWiring.downloadFormat();
        int label = format == 1 ? R.string.format_mka : R.string.format_m4a;
        downloadFormat.setText(activity.getString(R.string.settings_download_format)
                + ": " + activity.getString(label));
    }

    private void updateTrackFormatLabel() {
        trackFormat.setText(activity.getString(R.string.settings_track_format)
                + ": " + activity.getString(
                TrackFormats.modeLabel(TrackFormats.mode(activity))));
    }

    private void updateTrackTitleLinesLabel() {
        trackTitleLines.setText(activity.getString(R.string.settings_track_title_lines)
                + ": " + activity.getString(
                TrackFormats.linesLabel(TrackFormats.titleLines(activity))));
    }

    private void updateNetworkLabel() {
        int mode = AppWiring.networkMode();
        int label = mode == com.ylight.app.core.UserSettings.NETWORK_TRICKS
                ? R.string.settings_network_tricks
                : mode == com.ylight.app.core.UserSettings.NETWORK_HTTP
                ? R.string.settings_network_http
                : mode == com.ylight.app.core.UserSettings.NETWORK_SOCKS
                ? R.string.settings_network_socks
                : R.string.settings_network_system;
        String suffix = "";
        if (AppWiring.isProxyMode() && !AppWiring.proxyHost().isEmpty()
                && !AppWiring.proxyPort().isEmpty()) {
            suffix = ": " + AppWiring.proxyHost() + ":" + AppWiring.proxyPort();
        }
        networkButton.setText(activity.getString(R.string.settings_network)
                + ": " + activity.getString(label) + suffix);
    }

    private void showNetworkDialog() {
        final String[] labels = {
                activity.getString(R.string.settings_network_system),
                activity.getString(R.string.settings_network_tricks),
                activity.getString(R.string.settings_network_http),
                activity.getString(R.string.settings_network_socks)
        };
        final int[] modes = {
                com.ylight.app.core.UserSettings.NETWORK_SYSTEM,
                com.ylight.app.core.UserSettings.NETWORK_TRICKS,
                com.ylight.app.core.UserSettings.NETWORK_HTTP,
                com.ylight.app.core.UserSettings.NETWORK_SOCKS
        };
        new AlertDialog.Builder(activity)
                .setTitle(R.string.settings_network)
                .setItems(labels, new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        int mode = modes[which];
                        if (mode == com.ylight.app.core.UserSettings.NETWORK_HTTP
                                || mode == com.ylight.app.core.UserSettings.NETWORK_SOCKS) {
                            showProxyEndpointDialog(mode);
                            return;
                        }
                        AppWiring.setNetworkMode(mode, null, null);
                        updateNetworkLabel();
                        Toast.makeText(activity, labels[which],
                                Toast.LENGTH_SHORT).show();
                    }
                })
                .setNegativeButton(R.string.action_cancel, null)
                .show();
    }

    /** Host/port form for the HTTP and SOCKS proxy modes. */
    private void showProxyEndpointDialog(final int mode) {
        LinearLayout form = new LinearLayout(activity);
        form.setOrientation(LinearLayout.VERTICAL);
        form.setPadding(48, 32, 48, 0);

        final EditText host = new EditText(activity);
        host.setHint(R.string.settings_proxy_host);
        host.setSingleLine(true);
        host.setText(AppWiring.proxyHost());
        form.addView(host);

        final EditText port = new EditText(activity);
        port.setHint(R.string.settings_proxy_port);
        port.setSingleLine(true);
        port.setText(AppWiring.proxyPort());
        form.addView(port);

        int title = mode == com.ylight.app.core.UserSettings.NETWORK_SOCKS
                ? R.string.settings_network_socks : R.string.settings_network_http;
        new AlertDialog.Builder(activity)
                .setTitle(title)
                .setView(form)
                .setPositiveButton(android.R.string.ok,
                        new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                String h = host.getText().toString().trim();
                                String p = port.getText().toString().trim();
                                if (h.isEmpty() || p.isEmpty()) {
                                    Toast.makeText(activity,
                                            R.string.settings_proxy_incomplete,
                                            Toast.LENGTH_SHORT).show();
                                    return;
                                }
                                AppWiring.setNetworkMode(mode, h, p);
                                updateNetworkLabel();
                                Toast.makeText(activity,
                                        activity.getString(
                                                R.string.settings_proxy_saved,
                                                h + ":" + p),
                                        Toast.LENGTH_SHORT).show();
                            }
                        })
                .setNegativeButton(R.string.action_cancel, null)
                .show();
    }

    // ----------------------------------------------------- self-update

    @Override
    public void onChecking() {
        updateButton.setEnabled(false);
        updateButton.setText(R.string.settings_update_checking);
    }

    @Override
    public void onUpToDate(String installedVersion) {
        setUpdateIdle();
        Toast.makeText(activity, activity.getString(
                R.string.settings_update_latest, installedVersion),
                Toast.LENGTH_SHORT).show();
    }

    @Override
    public void onUpdateAvailable(final UpdateChecker.Release release,
                                  String installedVersion) {
        setUpdateIdle();
        String head = release.apkSize > 0
                ? activity.getString(R.string.settings_update_available_size,
                        release.versionName, formatBytes(release.apkSize))
                : activity.getString(R.string.settings_update_available,
                        release.versionName);
        String notes = release.notes != null ? release.notes.trim() : "";
        if (notes.length() > 1200) {
            notes = notes.substring(0, 1200) + "…";
        }
        final AlertDialog dialog = new AlertDialog.Builder(activity)
                .setTitle(R.string.settings_update_available_title)
                .setMessage(notes.isEmpty() ? head : head + "\n\n" + notes)
                .setPositiveButton(R.string.settings_update_download_install, null)
                .setNegativeButton(android.R.string.cancel, null)
                .show();
        dialog.getButton(AlertDialog.BUTTON_POSITIVE)
                .setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        // Keep this dialog up when the install permission is
                        // missing: after granting it in system settings the
                        // user simply taps the button again.
                        if (!canInstallPackages()) {
                            showInstallPermissionDialog();
                            return;
                        }
                        dialog.dismiss();
                        updater.download(release, SettingsTab.this);
                    }
                });
    }

    @Override
    public void onDownloadStarted() {
        updateButton.setEnabled(false);
        updateButton.setText(R.string.settings_update_downloading);
        progressDialog = new ProgressDialog(activity);
        progressDialog.setTitle(R.string.settings_update_downloading);
        progressDialog.setProgressStyle(ProgressDialog.STYLE_HORIZONTAL);
        progressDialog.setIndeterminate(true);
        progressDialog.setCancelable(true);
        progressDialog.setOnCancelListener(new DialogInterface.OnCancelListener() {
            @Override
            public void onCancel(DialogInterface dialog) {
                updater.cancelDownload();
            }
        });
        progressDialog.show();
    }

    @Override
    public void onDownloadProgress(long done, long total) {
        if (progressDialog == null || !progressDialog.isShowing()) {
            return;
        }
        if (total > 0) {
            progressDialog.setIndeterminate(false);
            progressDialog.setMax(100);
            progressDialog.setProgress(
                    (int) Math.min(100, done * 100 / total));
        } else {
            progressDialog.setIndeterminate(true);
        }
    }

    @Override
    public void onDownloaded(File apk, UpdateChecker.Release release) {
        dismissProgress();
        setUpdateIdle();
        installApk(apk, release);
    }

    @Override
    public void onDownloadCancelled() {
        dismissProgress();
        setUpdateIdle();
    }

    @Override
    public void onCheckFailed(String message) {
        setUpdateIdle();
        showUpdateError(activity.getString(
                R.string.settings_update_failed_check, message),
                UpdateChecker.RELEASES_URL);
    }

    @Override
    public void onDownloadFailed(String message, String pageUrl) {
        dismissProgress();
        setUpdateIdle();
        showUpdateError(message, pageUrl);
    }

    private void setUpdateIdle() {
        updateButton.setEnabled(true);
        updateButton.setText(activity.getString(R.string.settings_update)
                + ": " + UpdateController.installedVersion(activity));
    }

    private void dismissProgress() {
        if (progressDialog != null) {
            progressDialog.dismiss();
            progressDialog = null;
        }
    }

    private boolean canInstallPackages() {
        return Build.VERSION.SDK_INT < Build.VERSION_CODES.O
                || activity.getPackageManager().canRequestPackageInstalls();
    }

    private void showInstallPermissionDialog() {
        new AlertDialog.Builder(activity)
                .setMessage(R.string.settings_update_install_permission)
                .setPositiveButton(R.string.settings_update_open_settings,
                        new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                openInstallSettings();
                            }
                        })
                .setNegativeButton(android.R.string.cancel, null)
                .show();
    }

    private void openInstallSettings() {
        try {
            activity.startActivity(new Intent(
                    Settings.ACTION_MANAGE_UNKNOWN_APP_SOURCES,
                    Uri.parse("package:" + activity.getPackageName())));
        } catch (RuntimeException e) {
            try {
                activity.startActivity(new Intent(
                        Settings.ACTION_MANAGE_UNKNOWN_APP_SOURCES));
            } catch (RuntimeException e2) {
                Toast.makeText(activity, activity.getString(
                        R.string.settings_update_install_failed,
                        e2.getMessage()), Toast.LENGTH_LONG).show();
            }
        }
    }

    private void installApk(File apk, UpdateChecker.Release release) {
        if (!canInstallPackages()) {
            showInstallPermissionDialog();
            return;
        }
        try {
            Uri uri = FileProvider.getUriForFile(activity,
                    activity.getPackageName() + ".files", apk);
            Intent intent = new Intent(Intent.ACTION_VIEW)
                    .setDataAndType(uri, "application/vnd.android.package-archive")
                    .addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
            activity.startActivity(intent);
        } catch (RuntimeException e) {
            showUpdateError(activity.getString(
                    R.string.settings_update_install_failed, e.getMessage()),
                    release != null ? release.htmlUrl : null);
        }
    }

    private void showUpdateError(String message, final String pageUrl) {
        AlertDialog.Builder builder = new AlertDialog.Builder(activity)
                .setTitle(R.string.settings_update_failed_title)
                .setMessage(message)
                .setPositiveButton(android.R.string.ok, null);
        if (pageUrl != null && !pageUrl.isEmpty()) {
            builder.setNeutralButton(R.string.settings_update_open_page,
                    new DialogInterface.OnClickListener() {
                        @Override
                        public void onClick(DialogInterface dialog, int which) {
                            try {
                                activity.startActivity(new Intent(
                                        Intent.ACTION_VIEW, Uri.parse(pageUrl)));
                            } catch (RuntimeException e) {
                                Toast.makeText(activity,
                                        String.valueOf(e.getMessage()),
                                        Toast.LENGTH_LONG).show();
                            }
                        }
                    });
        }
        builder.show();
    }

    private void updateThemeLabel() {
        int mode = AppWiring.themeMode();
        int label = mode == 1 ? R.string.theme_light
                : mode == 2 ? R.string.theme_dark : R.string.theme_system;
        theme.setText(activity.getString(R.string.settings_theme)
                + ": " + activity.getString(label));
    }

    private void updateAccentLabel() {
        int[] labels = {
                R.string.accent_teal, R.string.accent_gold,
                R.string.accent_red, R.string.accent_copper};
        int index = AppWiring.accentIndex();
        accent.setText(activity.getString(R.string.settings_accent_color)
                + ": " + activity.getString(labels[index]));
    }
}
