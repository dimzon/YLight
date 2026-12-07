package com.ylight.app;

import android.os.Handler;
import android.os.Looper;

import com.ylight.app.innertube.AccountActions;
import com.ylight.app.innertube.LoginManager;
import com.ylight.app.library.LibraryActions;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * Settings-side history operations: server pause/resume/clear and local
 * history cleanup. Runs network calls off the main thread and reports back.
 */
public final class HistoryController {

    public interface Callback {
        void onDone(boolean success, String error);
    }

    private final ExecutorService io = Executors.newSingleThreadExecutor();
    private final Handler main = new Handler(Looper.getMainLooper());

    public boolean isSignedIn() {
        return LoginManager.isLoggedIn();
    }

    public void setYoutubeHistoryEnabled(final boolean enabled, final Callback callback) {
        io.execute(new Runnable() {
            @Override
            public void run() {
                Exception failure = null;
                try {
                    AccountActions.setWatchHistoryEnabled(enabled);
                } catch (Exception e) {
                    failure = e;
                }
                post(callback, failure);
            }
        });
    }

    public void clearYoutubeHistory(final Callback callback) {
        io.execute(new Runnable() {
            @Override
            public void run() {
                Exception failure = null;
                try {
                    AccountActions.clearWatchHistory();
                } catch (Exception e) {
                    failure = e;
                }
                post(callback, failure);
            }
        });
    }

    public void clearLocalHistory() {
        if (AppWiring.library() != null) {
            new LibraryActions(AppWiring.library()).clearLocalHistory();
        }
    }

    public void clearSearchHistory() {
        if (AppWiring.searchHistory() != null) {
            AppWiring.searchHistory().clear();
        }
    }

    private void post(final Callback callback, final Exception failure) {
        if (callback == null) {
            return;
        }
        main.post(new Runnable() {
            @Override
            public void run() {
                callback.onDone(failure == null,
                        failure != null ? failure.getMessage() : null);
            }
        });
    }
}
