package com.ylight.app.update;

import java.io.IOException;
import java.util.Locale;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import com.ylight.app.core.YLog;
import com.ylight.app.net.YouTubeHttp;

import okhttp3.Request;
import okhttp3.Response;

/**
 * Self-update check against the GitHub releases of this project.
 *
 * <p>All traffic goes through {@link YouTubeHttp} (the single configured
 * client factory), so the user's selected network mode applies exactly as
 * for YouTube: system direct, DPI bypass (DoH + decoy SNI, GitHub hosts
 * included), or the configured HTTP/SOCKS proxy. {@code /releases/latest}
 * never returns drafts or prereleases, so this is the stable channel only.
 *
 * <p>Versions are compared by versionName: the GitHub API exposes no
 * versionCode, and local builds carry versionCode 1 against CI's commit
 * counter - comparing codes would report a phantom update forever.
 */
public final class UpdateChecker {

    public static final String REPOSITORY = "dimzon/YLight";
    public static final String LATEST_URL =
            "https://api.github.com/repos/" + REPOSITORY + "/releases/latest";
    public static final String RELEASES_URL =
            "https://github.com/" + REPOSITORY + "/releases/latest";

    private UpdateChecker() {
    }

    /** One stable GitHub release with its APK asset. */
    public static final class Release {
        public final String tag;
        /** Tag without the leading {@code v}, as baked into the APK name. */
        public final String versionName;
        public final String notes;
        public final String htmlUrl;
        public final String apkName;
        public final String apkUrl;
        public final long apkSize;
        /** Lowercase hex SHA-256 from the asset digest, or null if absent. */
        public final String apkSha256;

        Release(String tag, String versionName, String notes, String htmlUrl,
                String apkName, String apkUrl, long apkSize, String apkSha256) {
            this.tag = tag;
            this.versionName = versionName;
            this.notes = notes;
            this.htmlUrl = htmlUrl;
            this.apkName = apkName;
            this.apkUrl = apkUrl;
            this.apkSize = apkSize;
            this.apkSha256 = apkSha256;
        }
    }

    /** Fetches and parses the latest stable release. */
    public static Release fetchLatest() throws IOException {
        YouTubeHttp http = YouTubeHttp.get();
        YLog.i("Update", "checking " + LATEST_URL
                + " networkMode=" + http.networkMode());
        Request request = new Request.Builder()
                .url(LATEST_URL)
                .header("Accept", "application/vnd.github+json")
                .header("X-GitHub-Api-Version", "2022-11-28")
                .header("User-Agent", "YLight-Android")
                .build();
        Response response = http.api().newCall(request).execute();
        if (!response.isSuccessful() || response.body() == null) {
            int code = response.code();
            String remaining = response.header("X-RateLimit-Remaining");
            throw new IOException("HTTP " + code + " for " + LATEST_URL
                    + ("0".equals(remaining)
                            ? " (GitHub rate limit exhausted)" : ""));
        }
        String body;
        try {
            body = response.body().string();
        } finally {
            response.close();
        }
        try {
            Release release = parseRelease(new JSONObject(body));
            YLog.i("Update", "latest=" + release.tag
                    + " apk=" + release.apkName + " size=" + release.apkSize);
            return release;
        } catch (JSONException e) {
            throw new IOException("bad release response: " + e.getMessage(), e);
        }
    }

    /** Parses one release object from the GitHub API. Package-private for tests. */
    static Release parseRelease(JSONObject json) throws JSONException {
        String tag = json.optString("tag_name", "");
        String notes = json.optString("body", "");
        String htmlUrl = json.optString("html_url", RELEASES_URL);
        String apkName = null;
        String apkUrl = null;
        String apkSha = null;
        long apkSize = -1;
        JSONArray assets = json.optJSONArray("assets");
        if (assets != null) {
            for (int i = 0; i < assets.length(); i++) {
                JSONObject asset = assets.optJSONObject(i);
                if (asset == null) {
                    continue;
                }
                String name = asset.optString("name", "");
                // release.yml publishes YLight-<version>.apk next to the
                // R8 mapping and SHA256SUMS.txt; only the APK updates us.
                if (name.startsWith("YLight-") && name.endsWith(".apk")) {
                    apkName = name;
                    apkUrl = asset.optString("browser_download_url", "");
                    apkSize = asset.optLong("size", -1);
                    String digest = asset.optString("digest", "");
                    if (digest.startsWith("sha256:")) {
                        apkSha = digest.substring("sha256:".length())
                                .toLowerCase(Locale.US);
                    }
                    break;
                }
            }
        }
        if (apkUrl == null || apkUrl.isEmpty()) {
            throw new JSONException("no APK asset in release " + tag);
        }
        return new Release(tag, stripV(tag), notes, htmlUrl,
                apkName, apkUrl, apkSize, apkSha);
    }

    static String stripV(String version) {
        if (version == null) {
            return "";
        }
        String v = version.trim();
        return (v.startsWith("v") || v.startsWith("V")) ? v.substring(1) : v;
    }

    /**
     * True when {@code latest} is newer than {@code installed}. Public for
     * the app-side glue and the JVM tests.
     */
    public static boolean isNewer(String installed, String latest) {
        return installed != null && latest != null
                && compareVersions(installed, latest) < 0;
    }

    /**
     * Compares dotted versions: numeric components left to right (missing
     * components are zero), then a {@code -suffix} (dev/beta/…) sorts below
     * the plain release of the same base. Negative when {@code a < b}.
     */
    public static int compareVersions(String a, String b) {
        String[] pa = splitVersion(a);
        String[] pb = splitVersion(b);
        int base = Math.max(pa.length, pb.length);
        for (int i = 0; i < base; i++) {
            long na = i < pa.length ? numeric(pa[i]) : 0;
            long nb = i < pb.length ? numeric(pb[i]) : 0;
            if (na != nb) {
                return na < nb ? -1 : 1;
            }
        }
        String sa = suffixOf(a);
        String sb = suffixOf(b);
        if (sa == null && sb == null) {
            return 0;
        }
        if (sa == null) {
            return 1;
        }
        if (sb == null) {
            return -1;
        }
        String[] ta = sa.split("\\.");
        String[] tb = sb.split("\\.");
        int n = Math.max(ta.length, tb.length);
        for (int i = 0; i < n; i++) {
            if (i >= ta.length) {
                return -1;
            }
            if (i >= tb.length) {
                return 1;
            }
            long na = numeric(ta[i]);
            long nb = numeric(tb[i]);
            int cmp;
            if (na >= 0 && nb >= 0) {
                cmp = na < nb ? -1 : na > nb ? 1 : 0;
            } else {
                cmp = ta[i].compareTo(tb[i]);
            }
            if (cmp != 0) {
                return cmp;
            }
        }
        return 0;
    }

    private static String[] splitVersion(String version) {
        String v = stripV(version);
        int dash = v.indexOf('-');
        if (dash >= 0) {
            v = v.substring(0, dash);
        }
        return v.isEmpty() ? new String[0] : v.split("\\.");
    }

    private static String suffixOf(String version) {
        String v = stripV(version);
        int dash = v.indexOf('-');
        return dash >= 0 && dash + 1 < v.length() ? v.substring(dash + 1) : null;
    }

    /** Leading decimal integer of a component, or -1 when it has none. */
    private static long numeric(String part) {
        long value = 0;
        boolean any = false;
        for (int i = 0; i < part.length(); i++) {
            char c = part.charAt(i);
            if (c < '0' || c > '9') {
                break;
            }
            value = value * 10 + (c - '0');
            any = true;
        }
        return any ? value : -1;
    }
}
