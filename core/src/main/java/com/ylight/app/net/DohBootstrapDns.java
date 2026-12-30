package com.ylight.app.net;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import okhttp3.Dns;

/**
 * OkHttp DNS for the HTTP/2 DoH client. Resolver hostnames map to the
 * hardcoded bootstrap addresses only; no system resolver is consulted.
 */
final class DohBootstrapDns implements Dns {

    static final String CLOUDFLARE_HOST = "cloudflare-dns.com";
    static final String GOOGLE_HOST = "dns.google";
    static final String YANDEX_HOST = "common.dot.dns.yandex.net";

    /** Provider order: Cloudflare, then Google, then Yandex. */
    static final String[] PROVIDER_HOSTS = {
            CLOUDFLARE_HOST, GOOGLE_HOST, YANDEX_HOST
    };

    private static final Map<String, String[]> ADDRESSES;

    static {
        Map<String, String[]> map = new LinkedHashMap<String, String[]>();
        map.put(CLOUDFLARE_HOST, new String[]{
                "1.1.1.1", "1.0.0.1", "104.16.248.249",
                "104.16.249.249", "162.159.36.1", "162.159.46.1"
        });
        map.put(GOOGLE_HOST, new String[]{"8.8.8.8", "8.8.4.4"});
        map.put(YANDEX_HOST, new String[]{"77.88.8.8", "77.88.8.1"});
        ADDRESSES = Collections.unmodifiableMap(map);
    }

    static String[] addressesFor(String hostname) {
        return ADDRESSES.get(hostname);
    }

    @Override
    public List<InetAddress> lookup(String hostname) throws UnknownHostException {
        if ("127.0.0.1".equals(hostname)) {
            // The loopback ClientHello proxy listens on IPv4 loopback.
            return java.util.Collections.singletonList(
                    InetAddress.getByAddress(hostname, new byte[]{127, 0, 0, 1}));
        }
        String[] addresses = ADDRESSES.get(hostname);
        if (addresses == null) {
            throw new UnknownHostException("no DoH bootstrap address for " + hostname);
        }
        List<InetAddress> result = new ArrayList<InetAddress>(addresses.length);
        for (String address : addresses) {
            result.add(InetAddress.getByAddress(hostname, ipv4(address)));
        }
        return result;
    }

    private static byte[] ipv4(String address) {
        String[] parts = address.split("\\.");
        byte[] raw = new byte[4];
        for (int i = 0; i < 4; i++) {
            raw[i] = (byte) Integer.parseInt(parts[i]);
        }
        return raw;
    }
}
