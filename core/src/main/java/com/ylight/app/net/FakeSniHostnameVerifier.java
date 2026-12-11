package com.ylight.app.net;

import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSession;

import okhttp3.internal.tls.OkHostnameVerifier;

/**
 * Hostname verifier for the decoy-SNI client. Everything is checked normally
 * against the URL host; two Google host families get an extra allowance
 * because their frontends return a related certificate under a decoy SNI:
 * googlevideo.com is served with the *.google.com certificate, and
 * yt3.ggpht.com is served with *.googleusercontent.com. Both are still
 * validated against a real Google name and the chain must be trusted by the
 * platform trust manager, so a random CA cannot impersonate them.
 */
public final class FakeSniHostnameVerifier implements HostnameVerifier {

    @Override
    public boolean verify(String hostname, SSLSession session) {
        if (OkHostnameVerifier.INSTANCE.verify(hostname, session)) {
            return true;
        }
        if (FakeSni.isRelaxedHost(hostname)) {
            return OkHostnameVerifier.INSTANCE.verify("www.google.com", session)
                    || OkHostnameVerifier.INSTANCE.verify(
                    "lh3.googleusercontent.com", session);
        }
        return false;
    }
}
