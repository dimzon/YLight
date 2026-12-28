package com.ylight.app;

import android.os.Handler;
import android.os.Looper;

import com.ylight.app.innertube.LoginManager;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * Device-code sign-in flow as a controller: the view only reacts to events
 * (code ready, signed in, failed). Polling and token handling stay in core.
 */
public final class LoginController {

    public interface Listener {
        void onRequestingCode();

        void onCodeReady(String userCode, String verificationUrl);

        void onSignInSucceeded(String channelTitle, String avatarUrl);

        /** Result of a silent status refresh (title/avatar may be null). */
        void onSignedIn(String channelTitle, String avatarUrl);

        void onSignedOut();

        void onError(String message);
    }

    private final ExecutorService io = Executors.newSingleThreadExecutor();
    private final Handler main = new Handler(Looper.getMainLooper());
    private volatile boolean busy;

    public boolean isSignedIn() {
        return LoginManager.isLoggedIn();
    }

    public boolean isBusy() {
        return busy;
    }

    /** Refreshes the account state without starting a new flow. */
    public void refresh(final Listener listener) {
        if (!LoginManager.isLoggedIn()) {
            listener.onSignedOut();
            return;
        }
        listener.onSignedIn(null, null);
        io.execute(new Runnable() {
            @Override
            public void run() {
                LoginManager.AccountInfo info = null;
                try {
                    info = LoginManager.fetchAccountInfo();
                } catch (Exception ignored) {
                    // Status line keeps the generic "Signed in".
                }
                if (info == null) {
                    return;
                }
                final String title = info.name;
                final String avatarUrl = info.avatarUrl;
                main.post(new Runnable() {
                    @Override
                    public void run() {
                        listener.onSignedIn(title, avatarUrl);
                    }
                });
            }
        });
    }

    public void signIn(final Listener listener) {
        if (busy) {
            return;
        }
        busy = true;
        listener.onRequestingCode();
        io.execute(new Runnable() {
            @Override
            public void run() {
                try {
                    final LoginManager.DeviceCode code = LoginManager.startDeviceFlow();
                    main.post(new Runnable() {
                        @Override
                        public void run() {
                            listener.onCodeReady(code.userCode, code.verificationUrl);
                        }
                    });
                    LoginManager.pollForToken(code);
                    LoginManager.AccountInfo info = LoginManager.fetchAccountInfo();
                    final String title = info != null ? info.name : null;
                    final String avatarUrl = info != null ? info.avatarUrl : null;
                    main.post(new Runnable() {
                        @Override
                        public void run() {
                            busy = false;
                            listener.onSignInSucceeded(title, avatarUrl);
                        }
                    });
                } catch (final Exception e) {
                    main.post(new Runnable() {
                        @Override
                        public void run() {
                            busy = false;
                            listener.onError(e.getMessage());
                        }
                    });
                }
            }
        });
    }

    public void signOut(final Listener listener) {
        LoginManager.logout();
        listener.onSignedOut();
    }
}
