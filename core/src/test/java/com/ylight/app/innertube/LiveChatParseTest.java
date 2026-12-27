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

/** JVM tests for live chat parsing. */
public class LiveChatParseTest {

    private static String readResource(String name) throws Exception {
        InputStream stream = LiveChatParseTest.class.getClassLoader()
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
    public void extractsFirstContinuationFromWatchPage() throws Exception {
        JSONObject watch = new JSONObject(readResource("live-chat-watch.json"));
        String token = LiveChat.firstContinuationFromWatch(watch);
        assertNotNull(token);
        assertFalse(token.isEmpty());
        assertTrue(token.length() > 30);
    }

    @Test
    public void watchPageWithoutActiveChatHasNone() throws Exception {
        JSONObject replay = new JSONObject("{\"contents\":{\"twoColumnWatchNextResults\":"
                + "{\"conversationBar\":{\"liveChatRenderer\":{\"isReplay\":true,"
                + "\"continuations\":[{\"reloadContinuationData\":{\"continuation\":\"x\"}}]}}}}}");
        assertNull(LiveChat.firstContinuationFromWatch(replay));
        assertNull(LiveChat.firstContinuationFromWatch(new JSONObject("{\"contents\":{}}")));
    }

    @Test
    public void parsesLiveChatResponse() throws Exception {
        JSONObject response = new JSONObject(readResource("live-chat-page.json"));
        LiveChat.Page page = LiveChat.parseResponse(response);
        assertEquals(58, page.messages.size());
        assertEquals("NEXT continuation", 2082, page.timeoutMs);
        assertNotNull(page.continuation);
        assertFalse(page.continuation.isEmpty());
        LiveChat.ChatMessage first = page.messages.get(0);
        assertEquals("ChwKGkNPTGZvNXFuOHBnREZYVTRMd2dkY3k4cXV3", first.id);
        assertEquals("@akaSpaceCop", first.author);
        assertEquals("never ever ever", first.text);
        assertEquals(LiveChat.Kind.TEXT, first.kind);
        assertEquals(LiveChat.Role.VIEWER, first.role);
        assertEquals(1798330510L, first.sentSecs);
        for (LiveChat.ChatMessage message : page.messages) {
            assertFalse(message.id.isEmpty());
            assertFalse(message.author.isEmpty());
            assertFalse(message.text.isEmpty());
        }
    }

    @Test
    public void parsesPaidMembershipRemovalAndRoles() throws Exception {
        String json = "{\"continuationContents\":{\"liveChatContinuation\":{"
                + "\"actions\":["
                + "{\"addChatItemAction\":{\"item\":{\"liveChatTextMessageRenderer\":{"
                + "\"id\":\"m1\",\"authorName\":{\"simpleText\":\"Viewer One\"},"
                + "\"message\":{\"runs\":[{\"text\":\"hello \"},"
                + "{\"emoji\":{\"shortcuts\":[\":waving_hand:\"]}},{\"text\":\" all\"}]},"
                + "\"authorBadges\":[{\"liveChatAuthorBadgeRenderer\":"
                + "{\"icon\":{\"iconType\":\"MODERATOR\"}}}],"
                + "\"timestampUsec\":\"1763650000123456\"}}}},"
                + "{\"addChatItemAction\":{\"item\":{\"liveChatPaidMessageRenderer\":{"
                + "\"id\":\"m2\",\"authorName\":{\"simpleText\":\"Member\"},"
                + "\"message\":{\"runs\":[{\"text\":\"great\"}]},"
                + "\"purchaseAmountText\":{\"simpleText\":\"€5.00\"},"
                + "\"headerBackgroundColor\":4280191205,"
                + "\"authorBadges\":[{\"liveChatAuthorBadgeRenderer\":"
                + "{\"customThumbnail\":{}}}],"
                + "\"timestampUsec\":\"1763650001000000\"}}}},"
                + "{\"addChatItemAction\":{\"item\":{\"liveChatMembershipItemRenderer\":{"
                + "\"id\":\"m3\",\"authorName\":{\"simpleText\":\"X\"},"
                + "\"headerPrimaryText\":{\"runs\":[{\"text\":\"Member for 6 months\"}]},"
                + "\"headerSubtext\":{\"runs\":[{\"text\":\"Welcome\"}]},"
                + "\"message\":{\"runs\":[{\"text\":\"still here\"}]}}}}},"
                + "{\"addChatItemAction\":{\"item\":{\"liveChatMembershipItemRenderer\":{"
                + "\"id\":\"m4\",\"authorName\":{\"simpleText\":\"Y\"},"
                + "\"headerSubtext\":{\"runs\":[{\"text\":\"Welcome to the channel!\"}]}}}}},"
                + "{\"addChatItemAction\":{\"item\":{"
                + "\"liveChatSponsorshipsGiftPurchaseAnnouncementRenderer\":{\"id\":\"m5\","
                + "\"header\":{\"liveChatSponsorshipsHeaderRenderer\":{"
                + "\"authorName\":{\"simpleText\":\"Gift Giver\"},"
                + "\"primaryText\":{\"runs\":[{\"text\":\"Gifted 5 memberships\"}]}}}}}}},"
                + "{\"removeChatItemAction\":{\"targetItemId\":\"m2\"}}"
                + "],"
                + "\"continuations\":[{\"timedContinuationData\":"
                + "{\"continuation\":\"NEXT\",\"timeoutMs\":5000}}]}}}";
        LiveChat.Page page = LiveChat.parseResponse(new JSONObject(json));
        assertEquals(5, page.messages.size());
        assertEquals(1, page.removed.size());
        assertEquals("m2", page.removed.get(0));
        assertEquals("NEXT", page.continuation);
        assertEquals(5000, page.timeoutMs);

        LiveChat.ChatMessage m1 = page.messages.get(0);
        assertEquals("hello :waving_hand: all", m1.text);
        assertEquals(LiveChat.Role.MODERATOR, m1.role);
        assertEquals(1763650000L, m1.sentSecs);

        LiveChat.ChatMessage m2 = page.messages.get(1);
        assertEquals(LiveChat.Kind.PAID, m2.kind);
        assertEquals("€5.00", m2.amount);
        assertEquals(0xFF1E88E5, m2.color);
        assertEquals(LiveChat.Role.MEMBER, m2.role);

        LiveChat.ChatMessage m3 = page.messages.get(2);
        assertEquals(LiveChat.Kind.MEMBERSHIP, m3.kind);
        assertEquals("Member for 6 months", m3.header);
        assertEquals("still here", m3.text);

        LiveChat.ChatMessage m4 = page.messages.get(3);
        assertEquals(LiveChat.Kind.MEMBERSHIP, m4.kind);
        assertEquals("Welcome to the channel!", m4.header);
        assertEquals("", m4.text);

        LiveChat.ChatMessage m5 = page.messages.get(4);
        assertEquals("m5", m5.id);
        assertEquals("Gift Giver", m5.author);
        assertEquals(LiveChat.Role.VIEWER, m5.role);
        assertEquals(LiveChat.Kind.MEMBERSHIP, m5.kind);
        assertEquals("Gifted 5 memberships", m5.header);
    }
}
