package com.ylight.app.ui;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;

import com.ylight.app.AppWiring;
import com.ylight.app.R;
import com.ylight.app.innertube.AccountActions;
import com.ylight.app.innertube.LoginManager;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/** Settings tab: account sign-in via device code (no WebView) and play history. */
public final class SettingsTab {

    private final Activity activity;
    private final View view;
    private final TextView status;
    private final TextView codeView;
    private final Button signIn;
    private final Button signOut;
    private final Switch historySwitch;
    private final Button clearLocalHistory;
    private final Button clearYoutubeHistory;
    private final ExecutorService io = Executors.newSingleThreadExecutor();
    private final Handler main = new Handler(Looper.getMainLooper());
    private volatile boolean polling;
    private boolean bindingSwitch;

    public SettingsTab(Activity activity) {
        this.activity = activity;
        view = LayoutInflater.from(activity).inflate(R.layout.settings_tab, null);
        status = view.findViewById(R.id.auth_status);
        codeView = view.findViewById(R.id.auth_code);
        signIn = view.findViewById(R.id.auth_sign_in);
        signOut = view.findViewById(R.id.auth_sign_out);
        historySwitch = view.findViewById(R.id.settings_history);
        clearLocalHistory = view.findViewById(R.id.settings_clear_history);
        clearYoutubeHistory = view.findViewById(R.id.settings_clear_youtube_history);

        signIn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startSignIn();
            }
        });
        signOut.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                LoginManager.logout();
                refreshStatus(null);
                Toast.makeText(activity, R.string.auth_signed_out, Toast.LENGTH_SHORT).show();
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
                AppWiring.library().clearHistory();
                Toast.makeText(activity, R.string.settings_history_cleared,
                        Toast.LENGTH_SHORT).show();
            }
        });
        clearYoutubeHistory.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                confirmClearYoutubeHistory();
            }
        });
        refreshStatus(null);
    }

    public View getView() {
        return view;
    }

    private void onHistoryToggled(final boolean enabled) {
        if (enabled && !LoginManager.isLoggedIn()) {
            setSwitchSilently(false);
            Toast.makeText(activity, R.string.settings_sign_in_required,
                    Toast.LENGTH_LONG).show();
            return;
        }
        AppWiring.setYoutubeHistoryEnabled(enabled);
        io.execute(new Runnable() {
            @Override
            public void run() {
                try {
                    AccountActions.setWatchHistoryEnabled(enabled);
                    main.post(new Runnable() {
                        @Override
                        public void run() {
                            Toast.makeText(activity,
                                    enabled ? R.string.settings_youtube_history_on
                                            : R.string.settings_youtube_history_off,
                                    Toast.LENGTH_SHORT).show();
                        }
                    });
                } catch (final Exception e) {
                    AppWiring.setYoutubeHistoryEnabled(!enabled);
                    main.post(new Runnable() {
                        @Override
                        public void run() {
                            setSwitchSilently(!enabled);
                            Toast.makeText(activity,
                                    activity.getString(R.string.settings_youtube_history_failed)
                                            + ": " + e.getMessage(),
                                    Toast.LENGTH_LONG).show();
                        }
                    });
                }
            }
        });
    }

    private void setSwitchSilently(boolean checked) {
        bindingSwitch = true;
        historySwitch.setChecked(checked);
        bindingSwitch = false;
    }

    private void confirmClearYoutubeHistory() {
        if (!LoginManager.isLoggedIn()) {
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
        io.execute(new Runnable() {
            @Override
            public void run() {
                try {
                    AccountActions.clearWatchHistory();
                    main.post(new Runnable() {
                        @Override
                        public void run() {
                            Toast.makeText(activity, R.string.settings_youtube_history_cleared,
                                    Toast.LENGTH_SHORT).show();
                        }
                    });
                } catch (final Exception e) {
                    main.post(new Runnable() {
                        @Override
                        public void run() {
                            Toast.makeText(activity,
                                    activity.getString(R.string.settings_youtube_history_failed)
                                            + ": " + e.getMessage(),
                                    Toast.LENGTH_LONG).show();
                        }
                    });
                }
            }
        });
    }

    private void refreshStatus(final String channelTitle) {
        final boolean logged = LoginManager.isLoggedIn();
        status.setText(logged
                ? (channelTitle != null
                ? activity.getString(R.string.auth_signed_in_as, channelTitle)
                : activity.getString(R.string.auth_signed_in))
                : activity.getString(R.string.auth_not_signed_in));
        signIn.setVisibility(logged ? View.GONE : View.VISIBLE);
        signOut.setVisibility(logged ? View.VISIBLE : View.GONE);
        if (logged) {
            codeView.setVisibility(View.GONE);
            if (channelTitle == null) {
                io.execute(new Runnable() {
                    @Override
                    public void run() {
                        String title;
                        try {
                            title = LoginManager.fetchChannelTitle();
                        } catch (Exception e) {
                            title = null;
                        }
                        if (title != null) {
                            final String finalTitle = title;
                            main.post(new Runnable() {
                                @Override
                                public void run() {
                                    status.setText(activity.getString(
                                            R.string.auth_signed_in_as, finalTitle));
                                }
                            });
                        }
                    }
                });
            }
        }
    }

    private void startSignIn() {
        if (polling) {
            return;
        }
        polling = true;
        signIn.setEnabled(false);
        status.setText(R.string.auth_requesting_code);
        io.execute(new Runnable() {
            @Override
            public void run() {
                try {
                    final LoginManager.DeviceCode code = LoginManager.startDeviceFlow();
                    main.post(new Runnable() {
                        @Override
                        public void run() {
                            codeView.setVisibility(View.VISIBLE);
                            codeView.setText(activity.getString(
                                    R.string.auth_enter_code,
                                    code.userCode, code.verificationUrl));
                            status.setText(R.string.auth_waiting_confirmation);
                        }
                    });
                    LoginManager.pollForToken(code);
                    final String title = LoginManager.fetchChannelTitle();
                    main.post(new Runnable() {
                        @Override
                        public void run() {
                            polling = false;
                            signIn.setEnabled(true);
                            refreshStatus(title);
                            Toast.makeText(activity, R.string.auth_success,
                                    Toast.LENGTH_SHORT).show();
                        }
                    });
                } catch (final Exception e) {
                    main.post(new Runnable() {
                        @Override
                        public void run() {
                            polling = false;
                            signIn.setEnabled(true);
                            refreshStatus(null);
                            Toast.makeText(activity,
                                    activity.getString(R.string.auth_failed)
                                            + ": " + e.getMessage(),
                                    Toast.LENGTH_LONG).show();
                        }
                    });
                }
            }
        });
    }
}
