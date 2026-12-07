/* YLight DPI-bypass module ("KVN"), licensed GPL-3.0 (see LICENSE).
 * Static known-good map for DoH endpoints, so the resolver can bootstrap
 * even when the system DNS is poisoned.
 */
package com.ylight.app.kvn;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.List;

/** Known-good addresses for DoH resolver hostnames. */
final class BootstrapIps {

    private BootstrapIps() {
    }

    /** @return static addresses for the given host, or an empty list. */
    static List<InetAddress> lookup(String hostname) {
        List<InetAddress> result = new ArrayList<InetAddress>();
        try {
            if ("cloudflare-dns.com".equalsIgnoreCase(hostname)) {
                result.add(InetAddress.getByName("1.1.1.1"));
                result.add(InetAddress.getByName("1.0.0.1"));
            } else if ("dns.google".equalsIgnoreCase(hostname)) {
                result.add(InetAddress.getByName("8.8.8.8"));
                result.add(InetAddress.getByName("8.8.4.4"));
            }
        } catch (UnknownHostException ignored) {
            // Literal addresses cannot fail; kept for safety.
        }
        return result;
    }
}
