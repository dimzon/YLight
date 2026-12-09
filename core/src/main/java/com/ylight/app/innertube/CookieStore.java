package com.ylight.app.innertube;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import okhttp3.Cookie;
import okhttp3.CookieJar;
import okhttp3.HttpUrl;

/**
 * Persistent cookie jar for the YouTube session, like SmartTube's cookie
 * store: the /tv page is answered with VISITOR_INFO1_LIVE and friends, and
 * the very same visitor must carry the player and SABR requests that follow.
 * Without it every run starts as a brand-new anonymous visitor.
 *
 * Storage is pluggable so the core stays Android-free; the app installs a
 * SharedPreferences-backed store at startup.
 */
public final class CookieStore implements CookieJar {

    /** Persists the jar between runs; null keeps it in memory only. */
    public interface Persistence {
        byte[] load();

        void save(byte[] data);
    }

    private static final CookieStore INSTANCE = new CookieStore();

    private final Map<String, List<Cookie>> cookies = new HashMap<String, List<Cookie>>();
    private Persistence persistence;
    private boolean loaded;

    private CookieStore() {
    }

    public static CookieStore get() {
        return INSTANCE;
    }

    public synchronized void install(Persistence store) {
        persistence = store;
        loaded = false;
        load();
    }

    @Override
    public synchronized void saveFromResponse(HttpUrl url, List<Cookie> received) {
        if (received == null || received.isEmpty()) {
            return;
        }
        List<Cookie> host = cookies.get(url.host());
        if (host == null) {
            host = new ArrayList<Cookie>();
            cookies.put(url.host(), host);
        }
        for (Cookie cookie : received) {
            host.removeIf(existing -> existing.name().equals(cookie.name()));
            host.add(cookie);
        }
        persist();
    }

    @Override
    public synchronized List<Cookie> loadForRequest(HttpUrl url) {
        load();
        List<Cookie> host = cookies.get(url.host());
        if (host == null) {
            return Collections.emptyList();
        }
        long now = System.currentTimeMillis();
        List<Cookie> valid = new ArrayList<Cookie>(host.size());
        for (Cookie cookie : host) {
            if (cookie.expiresAt() > now) {
                valid.add(cookie);
            }
        }
        return valid;
    }

    /**
     * Seeds VISITOR_INFO1_LIVE for youtube.com from a visitorData string, the
     * way SmartTube's persistent store already holds it: the cookie value is
     * the visitor id, the first protobuf field of visitorData.
     */
    public void seedVisitor(String visitorData) {
        String id = visitorIdOf(visitorData);
        if (id == null || id.isEmpty()) {
            return;
        }
        HttpUrl url = HttpUrl.parse("https://www.youtube.com");
        if (url == null) {
            return;
        }
        Cookie cookie = new Cookie.Builder()
                .name("VISITOR_INFO1_LIVE")
                .value(id)
                .domain("youtube.com")
                .path("/")
                .expiresAt(System.currentTimeMillis() + 365L * 24 * 3600 * 1000)
                .build();
        saveFromResponse(url, Collections.singletonList(cookie));
    }

    /** The visitor id out of visitorData (its first protobuf field). */
    public static String visitorIdOf(String visitorData) {
        if (visitorData == null) {
            return null;
        }
        String base64 = visitorData.replace("%3D", "=").replace("%2B", "+")
                .replace("%2F", "/").replace('-', '+').replace('_', '/');
        byte[] bytes;
        try {
            bytes = java.util.Base64.getDecoder().decode(base64);
        } catch (IllegalArgumentException e) {
            return null;
        }
        if (bytes.length < 2 || bytes[0] != 0x0a) {
            return null;
        }
        int length = bytes[1] & 0xff;
        if (length < 1 || length > bytes.length - 2) {
            return null;
        }
        return new String(bytes, 2, length, java.nio.charset.StandardCharsets.US_ASCII);
    }

    /** Debug: the cookie header a request would carry, for logging. */
    public synchronized String headerFor(String host) {
        List<Cookie> host2 = cookies.get(host);
        if (host2 == null || host2.isEmpty()) {
            return "";
        }
        StringBuilder out = new StringBuilder();
        for (Cookie cookie : host2) {
            if (out.length() > 0) {
                out.append("; ");
            }
            out.append(cookie.name()).append('=').append(cookie.value());
        }
        return out.toString();
    }

    private void persist() {
        Persistence store = persistence;
        if (store == null) {
            return;
        }
        try {
            ByteArrayOutputStream bytes = new ByteArrayOutputStream();
            ObjectOutputStream out = new ObjectOutputStream(bytes);
            out.writeObject(new HashMap<String, List<Cookie>>(cookies));
            out.close();
            store.save(bytes.toByteArray());
        } catch (IOException ignored) {
            // Persistence is best effort: the in-memory jar still works.
        }
    }

    @SuppressWarnings("unchecked")
    private void load() {
        if (loaded) {
            return;
        }
        loaded = true;
        Persistence store = persistence;
        if (store == null) {
            return;
        }
        byte[] data = store.load();
        if (data == null || data.length == 0) {
            return;
        }
        try {
            ObjectInputStream in = new ObjectInputStream(new ByteArrayInputStream(data));
            Object value = in.readObject();
            in.close();
            if (value instanceof Map) {
                cookies.clear();
                cookies.putAll((Map<String, List<Cookie>>) value);
            }
        } catch (Exception ignored) {
            cookies.clear();
        }
    }
}