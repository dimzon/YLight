package com.ylight.app.core;

/**
 * Key-value storage abstraction: SharedPreferences on Android, an in-memory
 * map in JVM tests. Keeps the data layer free of Android APIs.
 */
public interface Storage {
    String get(String key);

    void put(String key, String value);

    void remove(String key);
}
