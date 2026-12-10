package com.ylight.app.cache;

/** Process-wide cache store, wired by the app's composition root. */
public final class CacheProvider {

    private static volatile CacheStore store;

    private CacheProvider() {
    }

    public static void set(CacheStore value) {
        store = value;
    }

    public static CacheStore get() {
        return store;
    }
}
