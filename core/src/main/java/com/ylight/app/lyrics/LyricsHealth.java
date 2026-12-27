package com.ylight.app.lyrics;

import java.util.HashMap;
import java.util.Map;

/**
 * In-memory availability memory for optional lyrics providers. A failed or
 * timed-out provider is skipped for a cooldown instead of being retried on
 * every lookup; a successful answer clears its cooldown.
 */
public final class LyricsHealth {

    interface Clock {
        long nowMs();
    }

    static final long DEFAULT_COOLDOWN_MS = 5 * 60_000L;

    private final Clock clock;
    private final long cooldownMs;
    private final Map<String, Long> unavailableUntil = new HashMap<String, Long>();

    public LyricsHealth() {
        this(new Clock() {
            @Override
            public long nowMs() {
                return System.currentTimeMillis();
            }
        }, DEFAULT_COOLDOWN_MS);
    }

    LyricsHealth(Clock clock, long cooldownMs) {
        this.clock = clock;
        this.cooldownMs = cooldownMs;
    }

    public synchronized boolean isAvailable(String provider) {
        Long until = unavailableUntil.get(provider);
        return until == null || clock.nowMs() >= until;
    }

    public synchronized void markSuccess(String provider) {
        unavailableUntil.remove(provider);
    }

    public synchronized void markFailure(String provider) {
        unavailableUntil.put(provider, clock.nowMs() + cooldownMs);
    }
}
