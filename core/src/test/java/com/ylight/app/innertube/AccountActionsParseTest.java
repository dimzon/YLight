package com.ylight.app.innertube;

import org.json.JSONObject;
import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

/** JVM tests for parsing the TV channel page's subscribe button. */
public class AccountActionsParseTest {

    @Test
    public void parsesSubscribedStateAndEndpointParams() throws Exception {
        JSONObject response = new JSONObject("{\"contents\":{\"header\":{\"buttons\":["
                + "{\"subscribeButtonRenderer\":{"
                + "\"subscribed\":true,\"channelId\":\"UC1234567890123456789012\","
                + "\"serviceEndpoints\":["
                + "{\"authDeterminedCommand\":{\"authenticatedCommand\":{"
                + "\"subscribeEndpoint\":{\"channelIds\":[\"UC1234567890123456789012\"],"
                + "\"params\":\"EgIIAhgA\"}}}},"
                + "{\"unsubscribeEndpoint\":{\"channelIds\":[\"UC1234567890123456789012\"],"
                + "\"params\":\"CgIIAhgA\"}}]}}]}}}");
        AccountActions.ChannelSubscription state =
                AccountActions.parseChannelSubscription(response, "UCfallback");
        assertNotNull(state);
        assertTrue(state.subscribed);
        assertEquals("UC1234567890123456789012", state.channelId);
        assertEquals("EgIIAhgA", state.subscribeParams);
        assertEquals("CgIIAhgA", state.unsubscribeParams);
    }

    @Test
    public void parsesUnsubscribedAndDirectSubscribeEndpoint() throws Exception {
        JSONObject response = new JSONObject("{\"subscribeButtonRenderer\":{"
                + "\"subscribed\":false,\"channelId\":\"UCabcdefghijklmnopqrstuv\","
                + "\"serviceEndpoints\":[{\"subscribeEndpoint\":"
                + "{\"params\":\"GAA%3D\"}}]}}");
        AccountActions.ChannelSubscription state =
                AccountActions.parseChannelSubscription(response, "UCfallback");
        assertNotNull(state);
        assertFalse(state.subscribed);
        assertEquals("UCabcdefghijklmnopqrstuv", state.channelId);
        assertEquals("GAA%3D", state.subscribeParams);
        assertEquals("", state.unsubscribeParams);
    }

    @Test
    public void missingButtonReturnsNull() throws Exception {
        assertNull(AccountActions.parseChannelSubscription(
                new JSONObject("{\"contents\":{}}"), "UCfallback"));
    }

    @Test
    public void buildsCreatePlaylistBody() throws Exception {
        JSONObject body = AccountActions.createPlaylistBody(
                "My list", java.util.Arrays.asList("dQw4w9WgXcQ", ""));
        assertEquals("My list", body.getString("title"));
        assertEquals("PRIVATE", body.getString("privacyStatus"));
        org.json.JSONArray ids = body.getJSONArray("videoIds");
        assertEquals(1, ids.length());
        assertEquals("dQw4w9WgXcQ", ids.getString(0));

        JSONObject empty = AccountActions.createPlaylistBody("Empty", null);
        assertFalse(empty.has("videoIds"));
    }

    @Test
    public void buildsDeletePlaylistBodyAndParsesId() throws Exception {
        JSONObject body = AccountActions.deletePlaylistBody("PL123");
        assertEquals("PL123", body.getString("playlistId"));
        assertEquals("PLabc", AccountActions.parsePlaylistId(
                new JSONObject("{\"playlistId\":\"PLabc\"}")));
        assertNull(AccountActions.parsePlaylistId(new JSONObject("{}")));
    }
}
