package com.ylight.app.net;

import java.io.IOException;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.List;

import okhttp3.Dns;

/**
 * OkHttp DNS for the bypass mode: bypass hosts (Google and GitHub families)
 * are resolved through DoH (decoy SNI on the wire), everything else keeps
 * the system resolver. When every DoH resolver fails the system resolver is
 * the fallback, so a broken DoH path degrades instead of killing traffic.
 */
public final class FakeSniDns implements Dns {

    private final DohClient doh = new DohClient();

    @Override
    public List<InetAddress> lookup(String hostname) throws UnknownHostException {
        if (FakeSni.isBypassHost(hostname)) {
            try {
                List<InetAddress> found = doh.resolve(hostname);
                if (!found.isEmpty()) {
                    return found;
                }
            } catch (IOException ignored) {
                // fall through to the system resolver
            }
        }
        return Dns.SYSTEM.lookup(hostname);
    }
}
