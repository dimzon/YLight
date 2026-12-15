package com.ylight.app.net;

import java.security.SecureRandom;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Set;

/**
 * Chooses the decoy SNI for a host. DPI in some networks resets the TLS
 * handshake when the ClientHello carries a blocked name (youtube.com,
 * googlevideo.com, ...), while Google and Cloudflare route the request by
 * Host/:authority, not by SNI. Sending a random-looking decoy name therefore
 * gets the same site served without the name ever appearing in clear text.
 *
 * <p>Names from google.com take a {@code <random>.google.com} decoy (plausible
 * Google traffic, and it selects the wildcard *.google.com certificate).
 * googleapis.com / googleusercontent.com take a {@code <random>.io} decoy: a
 * non-Google name makes the frontend fall back to the *.googleapis.com /
 * *.googleusercontent.com certificate, which is what those hosts need.
 *
 * <p>GitHub hosts (the self-update check/download) take the google.com decoy
 * too: captured on the wire, GitHub's frontends route by Host and present the
 * same certificate whatever SNI was sent (github.com / *.github.com /
 * *.githubusercontent.com), so the real hostname still verifies normally.
 */
public final class FakeSni {

    private static final SecureRandom RANDOM = new SecureRandom();
    private static final int LABEL_LENGTH = 20;

    /** Hosts that go through DoH and (mostly) get a decoy SNI. */
    private static final Set<String> BYPASS_HOSTS;

    /** Hosts whose real SNI is blocked, so the decoy is mandatory. */
    private static final Set<String> SPOOFED;

    static {
        Set<String> hosts = new LinkedHashSet<String>();
        hosts.add("youtube.com");
        hosts.add("youtube-nocookie.com");
        hosts.add("googlevideo.com");
        hosts.add("ytimg.com");
        hosts.add("ggpht.com");
        hosts.add("googleapis.com");
        hosts.add("googleusercontent.com");
        hosts.add("gstatic.com");
        hosts.add("google.com");
        // Self-update: api.github.com (suffix of github.com), github.com
        // itself (first download hop) and the release-asset redirect hosts
        // objects./release-assets.githubusercontent.com.
        hosts.add("github.com");
        hosts.add("githubusercontent.com");
        BYPASS_HOSTS = Collections.unmodifiableSet(hosts);

        Set<String> spoofed = new LinkedHashSet<String>(hosts);
        // gstatic.com / google.com themselves keep their real SNI.
        spoofed.remove("gstatic.com");
        spoofed.remove("google.com");
        SPOOFED = Collections.unmodifiableSet(spoofed);
    }

    private FakeSni() {
    }

    /** True for hosts resolved via DoH and routed around DPI. */
    public static boolean isBypassHost(String host) {
        return host != null && matches(BYPASS_HOSTS, host);
    }

    /** Kept for call-site compatibility; see {@link #isBypassHost}. */
    public static boolean isGoogleHost(String host) {
        return isBypassHost(host);
    }

    /** True when the decoy SNI is required (real one is filtered). */
    public static boolean needsSpoof(String host) {
        return host != null && matches(SPOOFED, host);
    }

    /** The SNI to put on the wire for this host. */
    public static String forHost(String host) {
        if (!needsSpoof(host)) {
            return host;
        }
        if (host.endsWith(".googleapis.com") || host.endsWith(".googleusercontent.com")) {
            return randomLabel() + ".io";
        }
        return randomLabel() + ".google.com";
    }

    /** True when the certificate may be accepted for a related Google name. */
    public static boolean isRelaxedHost(String host) {
        return host != null && (host.endsWith(".googlevideo.com")
                || host.equals("ggpht.com") || host.endsWith(".ggpht.com"));
    }

    /** 20 lowercase letters: a plausible random subdomain label. */
    static String randomLabel() {
        StringBuilder out = new StringBuilder(LABEL_LENGTH);
        for (int i = 0; i < LABEL_LENGTH; i++) {
            out.append((char) ('a' + RANDOM.nextInt(26)));
        }
        return out.toString();
    }

    private static boolean matches(Set<String> suffixes, String host) {
        for (String suffix : suffixes) {
            if (host.equals(suffix) || host.endsWith("." + suffix)) {
                return true;
            }
        }
        return false;
    }
}
