package com.ylight.app.innertube;

import org.json.JSONObject;
import org.junit.Test;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

/** JVM tests for the comments parser on live WEB_REMIX fixtures. */
public class CommentsParseTest {

    private static String readResource(String name) throws Exception {
        InputStream stream = CommentsParseTest.class.getClassLoader()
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
    public void findsCommentsTabToken() throws Exception {
        JSONObject watch = new JSONObject(readResource("comments-watch.json"));
        String token = Comments.commentsTabToken(watch);
        assertNotNull(token);
        assertTrue(token.startsWith("Eg0SC2RRdzR3OVdnWGNR"));
    }

    @Test
    public void parsesFirstPageWithHeaderAndSortTokens() throws Exception {
        JSONObject pageJson = new JSONObject(readResource("comments-page.json"));
        Comments.Page page = Comments.parsePage(pageJson);

        assertFalse(page.commentsOff);
        assertEquals("2,464,277 Comments", page.count);
        assertNotNull(page.topToken);
        assertNotNull(page.newestToken);
        assertFalse("Top and Newest tokens differ", page.topToken.equals(page.newestToken));

        assertEquals("20 comments + 1 Show more", 21, page.nodes.size());
        int comments = 0;
        int mores = 0;
        for (Comments.Node node : page.nodes) {
            if (node.isComment()) {
                comments++;
                assertEquals(0, node.depth);
            } else {
                mores++;
                assertNotNull(node.more.token);
                assertFalse(node.more.token.isEmpty());
            }
        }
        assertEquals(20, comments);
        assertEquals(1, mores);

        Comments.Comment first = page.nodes.get(0).comment;
        assertNotNull(first);
        assertEquals("@ochkalov", first.author);
        assertTrue(first.text.startsWith("1987 : normal song"));
        assertEquals("140K", first.likes);
        assertEquals("933", first.replies);
        assertNotNull(first.repliesToken);
        assertFalse(first.creator);
        assertFalse(first.hearted);
        assertTrue(first.avatar.startsWith("https://"));
        assertFalse(first.published.isEmpty());
        assertFalse(first.id.isEmpty());
    }

    @Test
    public void parsesRepliesWithNestedThreads() throws Exception {
        JSONObject repliesJson = new JSONObject(readResource("comments-replies.json"));
        List<Comments.Node> rows = Comments.parseMore(repliesJson, 1);

        int comments = 0;
        int mores = 0;
        boolean sawDepth2 = false;
        for (Comments.Node node : rows) {
            if (node.isComment()) {
                comments++;
                assertTrue(node.depth >= 1);
                if (node.depth == 2) {
                    sawDepth2 = true;
                }
                assertNotNull(node.comment.author);
                assertFalse(node.comment.text.isEmpty());
            } else {
                mores++;
                assertNotNull(node.more.token);
                assertTrue(node.depth >= 1);
            }
        }
        assertEquals("replies: 3 direct + 7 nested", 10, comments);
        assertEquals(2, mores);
        assertTrue("nested replies come inline", sawDepth2);
    }

    @Test
    public void missingCommentsTabMeansCommentsOff() throws Exception {
        String token = Comments.commentsTabToken(new JSONObject("{\"contents\":{}}"));
        assertNull(token);
        JSONObject watch = new JSONObject("{\"contents\":{\"singleColumnMusicWatchNextResultsRenderer\":"
                + "{\"tabbedRenderer\":{\"watchNextTabbedResultsRenderer\":{\"tabs\":["
                + "{\"tabRenderer\":{\"title\":\"Up next\",\"content\":{\"musicQueueRenderer\":{}}}}]}}}}}");
        assertNull(Comments.commentsTabToken(watch));
    }
}
