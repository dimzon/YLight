package com.ylight.app.innertube;

import org.json.JSONObject;
import org.junit.Test;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

/** JVM tests for parsing the TV channel page's subscribe button. */
public class AccountActionsParseTest {

    private static String readResource(String name) throws Exception {
        InputStream stream = AccountActionsParseTest.class.getClassLoader()
                .getResourceAsStream(name);
        assertNotNull("fixture not found: " + name, stream);
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        byte[] buffer = new byte[16 * 1024];
        int read;
        while ((read = stream.read(buffer)) != -1) {
            out.write(buffer, 0, read);
        }
        return new String(out.toByteArray(), StandardCharsets.UTF_8);
    }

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

    @Test
    public void parsesNotificationBellOptionsFromChannelPage() throws Exception {
        JSONObject page = new JSONObject(readResource("tv-channel-bell.json"));
        AccountActions.ChannelSubscription state =
                AccountActions.parseChannelSubscription(page, "UCfallback");
        assertNotNull(state);
        assertTrue(state.subscribed);
        assertEquals(3, state.notifications.size());
        AccountActions.NotificationOption all = state.notifications.get(0);
        assertEquals("SUBSCRIPTION_NOTIFICATION_STATE_ALL", all.state);
        assertEquals("All", all.label);
        assertFalse(all.selected);
        assertTrue(all.params.contains("%3D"));
        assertTrue(state.notifications.get(1).selected);
        assertEquals("Personalized", state.notifications.get(1).label);
        assertEquals("SUBSCRIPTION_NOTIFICATION_STATE_OFF",
                state.notifications.get(2).state);
        assertEquals("None", state.notifications.get(2).label);
    }

    @Test
    public void buildsNotificationAndFeedbackBodies() throws Exception {
        JSONObject notification = AccountActions.notificationBody("abc%3D%3D+");
        assertEquals("abc==+", notification.getString("params"));
        assertEquals("a+b", AccountActions.percentDecode("a+b"));

        JSONObject feedback = AccountActions.feedbackBody("TOK");
        assertEquals("TOK", feedback.getJSONArray("feedbackTokens").getString(0));
        assertFalse(feedback.getBoolean("isFeedbackTokenUnencrypted"));
        assertFalse(feedback.getBoolean("shouldMerge"));
    }

    @Test
    public void parsesFeedbackPanelTokens() throws Exception {
        JSONObject panel = new JSONObject(readResource("tv-panel.json"));
        AccountActions.FeedbackTokens tokens = AccountActions.parseFeedbackPanel(panel);
        assertNotNull(tokens);
        assertNotNull(tokens.notInterested);
        assertFalse(tokens.notInterested.isEmpty());
        assertNotNull(tokens.dontRecommendChannel);
        assertFalse(tokens.dontRecommendChannel.isEmpty());
        assertNull(AccountActions.parseFeedbackPanel(new JSONObject("{}")));
    }
}
