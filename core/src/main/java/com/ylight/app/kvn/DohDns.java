/* YLight DPI-bypass module ("KVN"), licensed GPL-3.0 (see LICENSE).
 * Compared to the original: Context dropped, and host matching supports
 * "*.suffix" entries so Google video hosts (rrN---sn-*.googlevideo.com)
 * are covered by a single list entry.
 */
package com.ylight.app.kvn;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.List;
import java.util.Set;
import okhttp3.Dns;

/** OkHttp Dns adapter that resolves through DoH and remembers target IPs. */
public class DohDns implements Dns {

    private final DohResolver resolver;
    private final TargetIps targets;
    private final Set<String> hosts;
    private final Dns fallback;

    public DohDns(TargetIps targets, Set<String> hosts) {
        this(targets, hosts, null);
    }

    public DohDns(TargetIps targets, Set<String> hosts, Dns fallback) {
        this.targets = targets;
        this.hosts = hosts;
        this.fallback = fallback;
        this.resolver = new DohResolver();
    }

    @Override
    public List<InetAddress> lookup(String hostname) throws UnknownHostException {
        boolean target = targets != null && hosts != null && contains(hosts, hostname);
        if (!target && fallback != null) {
            return fallback.lookup(hostname);
        }
        List<InetAddress> addresses = resolver.resolve(hostname);
        if (addresses.isEmpty() && fallback != null) {
            addresses = fallback.lookup(hostname);
        }
        if (addresses.isEmpty()) {
            throw new UnknownHostException(hostname);
        }
        if (target) {
            for (int i = 0; i < addresses.size(); i++) {
                targets.add(addresses.get(i));
            }
        }
        return addresses;
    }

    /** Exact match, or wildcard: an entry "*.googlevideo.com" matches any subdomain. */
    private static boolean contains(Set<String> hosts, String hostname) {
        String name = hostname.toLowerCase();
        for (String host : hosts) {
            String entry = host.toLowerCase();
            if (entry.startsWith("*.")) {
                if (name.endsWith(entry.substring(1)) || name.equals(entry.substring(2))) {
                    return true;
                }
            } else if (entry.equals(name)) {
                return true;
            }
        }
        return false;
    }
}
