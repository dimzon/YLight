package com.ylight.app.sabr;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/** Bootstraps resolved for playback, keyed by video id. */
public final class SabrRegistry {

    private static final Map<String, SabrBootstrap> BOOTSTRAPS =
            Collections.synchronizedMap(new HashMap<String, SabrBootstrap>());

    private SabrRegistry() {
    }

    public static void put(String videoId, SabrBootstrap bootstrap) {
        BOOTSTRAPS.put(videoId, bootstrap);
    }

    public static SabrBootstrap get(String videoId) {
        return BOOTSTRAPS.get(videoId);
    }

    public static void remove(String videoId) {
        BOOTSTRAPS.remove(videoId);
    }
}
