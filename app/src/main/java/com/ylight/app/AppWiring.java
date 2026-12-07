package com.ylight.app;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;

import com.ylight.app.core.Storage;
import com.ylight.app.core.YLog;
import com.ylight.app.innertube.LoginManager;

/** Wires the pure-Java core to Android facilities (logging, storage). */
public final class AppWiring {

    private static volatile boolean initialized;

    private AppWiring() {
    }

    public static void init(Context context) {
        if (initialized) {
            return;
        }
        initialized = true;

        YLog.setSink(new YLog.Sink() {
            @Override
            public void i(String tag, String message) {
                Log.i(tag, message);
            }

            @Override
            public void w(String tag, String message) {
                Log.w(tag, message);
            }

            @Override
            public void w(String tag, String message, Throwable throwable) {
                Log.w(tag, message, throwable);
            }

            @Override
            public void d(String tag, String message) {
                Log.d(tag, message);
            }

            @Override
            public void e(String tag, String message) {
                Log.e(tag, message);
            }
        });

        LoginManager.init(new PrefsStorage(
                context.getApplicationContext()
                        .getSharedPreferences("ylight_auth", Context.MODE_PRIVATE)));
    }

    private static final class PrefsStorage implements Storage {
        private final SharedPreferences prefs;

        PrefsStorage(SharedPreferences prefs) {
            this.prefs = prefs;
        }

        @Override
        public String get(String key) {
            return prefs.getString(key, null);
        }

        @Override
        public void put(String key, String value) {
            prefs.edit().putString(key, value).apply();
        }

        @Override
        public void remove(String key) {
            prefs.edit().remove(key).apply();
        }
    }
}
