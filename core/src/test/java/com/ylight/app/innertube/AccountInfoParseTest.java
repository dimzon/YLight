package com.ylight.app.innertube;

import org.json.JSONArray;
import org.json.JSONObject;
import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;

public class AccountInfoParseTest {

    @Test
    public void parsesNameAndLargestAccountPhoto() throws Exception {
        JSONObject root = new JSONObject();
        JSONArray contents = new JSONArray();
        JSONObject accountItem = new JSONObject()
                .put("accountName", new JSONObject().put("simpleText", "Test Channel"))
                .put("accountPhoto", new JSONObject().put("thumbnails", new JSONArray()
                        .put(new JSONObject().put("url", "//example.test/s48.jpg")
                                .put("width", 48).put("height", 48))
                        .put(new JSONObject().put("url", "https://example.test/s216.jpg")
                                .put("width", 216).put("height", 216))));
        contents.put(new JSONObject().put("accountItem", accountItem));
        root.put("contents", new JSONArray().put(new JSONObject()
                .put("accountSectionListRenderer", new JSONObject()
                        .put("contents", new JSONArray().put(new JSONObject()
                                .put("accountItemSectionRenderer", new JSONObject()
                                        .put("contents", contents)))))));

        LoginManager.AccountInfo info = LoginManager.parseAccountInfo(root);
        assertNotNull(info);
        assertEquals("Test Channel", info.name);
        assertEquals("https://example.test/s216.jpg", info.avatarUrl);
    }

    @Test
    public void parsesAccountProfileAvatarAndRelativeUrl() throws Exception {
        JSONObject root = new JSONObject().put("accounts", new JSONArray()
                .put(new JSONObject().put("accountProfile", new JSONObject()
                        .put("accountName", new JSONObject().put("simpleText", "Profile"))
                        .put("accountPhoto", new JSONObject().put("thumbnails", new JSONArray()
                                .put(new JSONObject().put("url", "//example.test/p.jpg")))))));

        LoginManager.AccountInfo info = LoginManager.parseAccountInfo(root);
        assertNotNull(info);
        assertEquals("Profile", info.name);
        assertEquals("https://example.test/p.jpg", info.avatarUrl);
    }

    @Test
    public void missingAccountReturnsNull() throws Exception {
        assertNull(LoginManager.parseAccountInfo(new JSONObject().put("contents", new JSONArray())));
    }
}
