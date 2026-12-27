package com.ylight.app.net;

import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSession;

import okhttp3.internal.tls.OkHostnameVerifier;

/**
 * Hostname verifier for the decoy-SNI client. Everything is checked normally
 * against the URL host first. Google/YouTube hosts get one extra allowance:
 * under the accounts.google.com SNI their frontends present the
 * accounts.google.com certificate (SAN accounts.google.com,
 * *.partner.android.com, mtls.accounts.google.com), which does not cover the
 * URL host. Accepting that certificate is deliberate domain fronting: the
 * TLS endpoint is still authenticated as Google by the platform trust
 * manager, while HTTP routes by Host. The legacy wildcard Google names are
 * kept for compatibility with the old decoy certificates.
 *
 * <p>GitHub hostnames verify normally (the GitHub certificate covers
 * github.com, *.github.com and *.githubusercontent.com under the same decoy
 * SNI) and DoH hostnames verify against their own certificates.
 */
public final class FakeSniHostnameVerifier implements HostnameVerifier {

    @Override
    public boolean verify(String hostname, SSLSession session) {
        if (OkHostnameVerifier.INSTANCE.verify(hostname, session)) {
            return true;
        }
        if (FakeSni.isRelaxedHost(hostname)) {
            return OkHostnameVerifier.INSTANCE.verify(FakeSni.DECOY, session)
                    || OkHostnameVerifier.INSTANCE.verify("www.google.com", session)
                    || OkHostnameVerifier.INSTANCE.verify(
                    "lh3.googleusercontent.com", session);
        }
        return false;
    }
}
