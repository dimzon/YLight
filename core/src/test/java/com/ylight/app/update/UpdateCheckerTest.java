package com.ylight.app.update;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

import java.nio.charset.StandardCharsets;

import org.json.JSONObject;
import org.junit.Test;

public class UpdateCheckerTest {

    @Test
    public void parseReleasePicksTheApkAsset() throws Exception {
        UpdateChecker.Release release = UpdateChecker.parseRelease(releaseJson());
        assertEquals("v0.1.1", release.tag);
        assertEquals("0.1.1", release.versionName);
        assertEquals("YLight-0.1.1.apk", release.apkName);
        assertEquals("https://github.com/dimzon/YLight/releases/download/v0.1.1/YLight-0.1.1.apk",
                release.apkUrl);
        assertEquals(2191764L, release.apkSize);
        assertEquals("c40591819638309b4903e7295f7154abde130c54ac9a73f372fcc3aaa20c5397",
                release.apkSha256);
        assertEquals("https://github.com/dimzon/YLight/releases/tag/v0.1.1",
                release.htmlUrl);
        assertTrue(release.notes.contains("hotfix"));
    }

    @Test
    public void parseReleaseAcceptsMissingDigest() throws Exception {
        String json = releaseJson().toString().replace(
                "\"digest\":\"sha256:c40591819638309b4903e7295f7154abde130c54ac9a73f372fcc3aaa20c5397\",",
                "");
        UpdateChecker.Release release =
                UpdateChecker.parseRelease(new JSONObject(json));
        assertNull(release.apkSha256);
    }

    @Test
    public void parseReleaseWithoutApkFails() throws Exception {
        JSONObject json = new JSONObject(
                "{\"tag_name\":\"v9.9.9\",\"assets\":[]}");
        try {
            UpdateChecker.parseRelease(json);
            throw new AssertionError("expected JSONException");
        } catch (org.json.JSONException expected) {
            assertTrue(expected.getMessage().contains("no APK asset"));
        }
    }

    @Test
    public void versionComparison() {
        assertEquals(0, UpdateChecker.compareVersions("0.1.0", "0.1.0"));
        assertEquals(0, UpdateChecker.compareVersions("v0.1.0", "0.1.0"));
        assertEquals(0, UpdateChecker.compareVersions("0.1", "0.1.0"));
        assertTrue(UpdateChecker.compareVersions("0.1.0", "0.2.0") < 0);
        assertTrue(UpdateChecker.compareVersions("0.2.0", "0.1.0") > 0);
        assertTrue(UpdateChecker.compareVersions("0.0.0-dev.190", "0.1.0") < 0);
        assertTrue(UpdateChecker.compareVersions("0.1.0-dev.5", "0.1.0") < 0);
        assertTrue(UpdateChecker.compareVersions("0.1.0", "0.1.0-dev.5") > 0);
        assertTrue(UpdateChecker.compareVersions("1.0.0-beta.2", "1.0.0-beta.10") < 0);
        assertTrue(UpdateChecker.compareVersions("0.1.0", "0.1.0.1") < 0);

        assertTrue(UpdateChecker.isNewer("0.1.0", "v0.1.1"));
        assertFalse(UpdateChecker.isNewer("0.1.1", "v0.1.1"));
        assertFalse(UpdateChecker.isNewer("0.2.0", "v0.1.1"));
        assertFalse(UpdateChecker.isNewer(null, "v0.1.1"));
        assertFalse(UpdateChecker.isNewer("0.1.0", null));
    }

    @Test
    public void sha256MatchesKnownVector() {
        assertEquals("ba7816bf8f01cfea414140de5dae2223b00361a396177a9cb410ff61f20015ad",
                UpdateDownloader.sha256Hex("abc".getBytes(StandardCharsets.UTF_8)));
    }

    /** Trimmed shape of the real api.github.com release payload. */
    private static JSONObject releaseJson() throws Exception {
        String json = "{"
                + "\"tag_name\":\"v0.1.1\","
                + "\"html_url\":\"https://github.com/dimzon/YLight/releases/tag/v0.1.1\","
                + "\"body\":\"hotfix release\","
                + "\"assets\":["
                + "{\"name\":\"mapping-0.1.1.txt\",\"size\":123,"
                + "\"browser_download_url\":\"https://github.com/dimzon/YLight/releases/download/v0.1.1/mapping-0.1.1.txt\"},"
                + "{\"name\":\"YLight-0.1.1.apk\",\"size\":2191764,"
                + "\"digest\":\"sha256:c40591819638309b4903e7295f7154abde130c54ac9a73f372fcc3aaa20c5397\","
                + "\"browser_download_url\":\"https://github.com/dimzon/YLight/releases/download/v0.1.1/YLight-0.1.1.apk\"},"
                + "{\"name\":\"SHA256SUMS.txt\",\"size\":167,"
                + "\"browser_download_url\":\"https://github.com/dimzon/YLight/releases/download/v0.1.1/SHA256SUMS.txt\"}"
                + "]}";
        return new JSONObject(json);
    }
}
