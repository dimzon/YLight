package com.ylight.app.pot;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Process-wide holder for the optional PoToken provider. The app installs a
 * provider at the composition root; when nothing is installed (JVM tests,
 * builds with the provider removed) the store is disabled and SABR behaves
 * exactly as before. Tokens are cached per identifier until the provider
 * stops handing them out.
 */
public final class PoTokenStore {

    private static final class Entry {
        final byte[] token;
        final long expiresAtMs;

        Entry(byte[] token, long expiresAtMs) {
            this.token = token;
            this.expiresAtMs = expiresAtMs;
        }
    }

    private static volatile PoTokenProvider provider;
    private static final Map<String, Entry> cache =
            new ConcurrentHashMap<String, Entry>();

    private PoTokenStore() {
    }

    public static void set(PoTokenProvider value) {
        provider = value;
        cache.clear();
    }

    public static void clear() {
        provider = null;
        cache.clear();
    }

    /** Drops cached tokens, keeps the provider installed (debug comparisons). */
    public static void invalidateCache() {
        cache.clear();
    }

    public static boolean isEnabled() {
        return provider != null;
    }

    /** Token bytes for the identifier, or null when disabled/unavailable. */
    public static byte[] tokenFor(String identifier) {
        PoTokenProvider current = provider;
        if (current == null || identifier == null || identifier.isEmpty()) {
            return null;
        }
        Entry entry = cache.get(identifier);
        if (entry != null && entry.expiresAtMs > System.currentTimeMillis()) {
            return entry.token;
        }
        byte[] token;
        try {
            token = current.tokenFor(identifier);
        } catch (RuntimeException e) {
            return null; // attestation is best-effort; direct streams still work
        }
        if (token != null) {
            // A TV session token lives ~2 h; cached copies must not outlive
            // it by much (the provider re-mints transparently).
            cache.put(identifier, new Entry(token,
                    System.currentTimeMillis() + 30 * 60 * 1000L));
        }
        return token;
    }

    /**
     * Token of the attested TV playback session (mints lazily), or null.
     * The TV provider serves one session token for every identifier, so any
     * selector reaches the same mint.
     */
    public static byte[] tvSessionToken() {
        return tokenFor("tv-session");
    }

    /**
     * Visitor identity of the attested TV session, or null when no provider
     * is installed or nothing was minted yet. Cheap; never mints.
     */
    public static String tvVisitorData() {
        PoTokenProvider current = provider;
        return current != null ? current.tvVisitorData() : null;
    }

    /**
     * tvAppInfo.livingRoomPoTokenId of the attested TV session, or null.
     * Cheap; never mints.
     */
    public static String livingRoomPoTokenId() {
        PoTokenProvider current = provider;
        return current != null ? current.livingRoomPoTokenId() : null;
    }
}
