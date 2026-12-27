package com.ylight.app.net;

import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Set;

/**
 * Chooses the decoy SNI for a host. DPI in some networks resets the TLS
 * handshake when the ClientHello carries a blocked name (youtube.com,
 * googlevideo.com, ...), while Google and Cloudflare route the request by
 * Host/:authority, not by SNI. Sending a known-allowed name therefore gets
 * the same site served without the blocked name in clear text.
 *
 * <p>All bypass hosts (Google/YouTube and GitHub) use {@code accounts.google.com}
 * as the decoy. It is allowed by the Russian mobile TSPU rules both for the
 * SNI and for the per-connection 16 KB freeze, and it works on IPv4 where the
 * previous random decoys do not. Google frontends answer with the
 * accounts.google.com certificate (covered by the relaxed hostname verifier),
 * while Cloudflare/Google DoH and GitHub certificates still verify normally.
 */
public final class FakeSni {

    /** Hosts that go through DoH and get the decoy SNI. */
    private static final Set<String> BYPASS_HOSTS;

    /** Google/YouTube hosts whose frontends return the accounts certificate. */
    private static final Set<String> GOOGLE_HOSTS;

    public static final String DECOY = "accounts.google.com";

    static {
        Set<String> google = new LinkedHashSet<String>();
        google.add("youtube.com");
        google.add("youtube-nocookie.com");
        google.add("googlevideo.com");
        google.add("ytimg.com");
        google.add("ggpht.com");
        google.add("googleapis.com");
        google.add("googleusercontent.com");
        google.add("gstatic.com");
        google.add("google.com");
        GOOGLE_HOSTS = Collections.unmodifiableSet(google);

        Set<String> hosts = new LinkedHashSet<String>(google);
        hosts.add("github.com");
        hosts.add("githubusercontent.com");
        BYPASS_HOSTS = Collections.unmodifiableSet(hosts);
    }

    private FakeSni() {
    }

    /** True for hosts resolved via DoH and routed around DPI. */
    public static boolean isBypassHost(String host) {
        return host != null && matches(BYPASS_HOSTS, host);
    }

    /** True for Google/YouTube hosts (the accounts-certificate family). */
    public static boolean isGoogleHost(String host) {
        return host != null && matches(GOOGLE_HOSTS, host);
    }

    /** True when the decoy SNI is required (all bypass hosts use it). */
    public static boolean needsSpoof(String host) {
        return isBypassHost(host);
    }

    /** The SNI to put on the wire for this host. */
    public static String forHost(String host) {
        if (!needsSpoof(host)) {
            return host;
        }
        return DECOY;
    }

    /**
     * True when the certificate may be accepted for a related Google name.
     * Google/YouTube frontends present the accounts.google.com certificate
     * under the decoy SNI; the chain is still checked by the platform trust
     * manager. GitHub hostnames verify normally and do not need this.
     */
    public static boolean isRelaxedHost(String host) {
        return isGoogleHost(host);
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
