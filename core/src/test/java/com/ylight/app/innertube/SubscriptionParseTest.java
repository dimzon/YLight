package com.ylight.app.innertube;

import org.json.JSONObject;
import org.junit.Test;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

/**
 * JVM smoke test over a captured TV FEsubscriptions response (44 videos and
 * 557 channel tabs on the live account). Parsing must match MediaServiceCore
 * DTO semantics.
 */
public class SubscriptionParseTest {

    private static String readResource(String name) throws Exception {
        InputStream stream = SubscriptionParseTest.class.getClassLoader()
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
    public void parsesCapturedSubscriptions() throws Exception {
        JSONObject root = new JSONObject(readResource("feedsubs.json"));
        YtMusic.SubscriptionFeed feed = YtMusic.parseSubscriptions(root);

        // 44 tiles captured; 15 shorts and 1 upcoming premiere are filtered
        // out for the audio client (neither is a playable track).
        assertEquals("videos", 28, feed.videos.size());
        // 558 tabs minus the "All" tab (no params) and one more param-less
        // tab; 7 channels are sent twice with identical (browseId, params)
        // and are deduped.
        assertEquals("channels", 549, feed.channels.size());
        java.util.Set<String> seen = new java.util.HashSet<String>();
        for (YtMusic.ChannelItem channel : feed.channels) {
            assertTrue("duplicate channel tab: " + channel.title,
                    seen.add(channel.channelId + "|" + channel.params));
        }

        for (Track track : feed.videos) {
            assertNotNull("videoId", track.videoId);
            assertFalse("videoId empty", track.videoId.isEmpty());
            assertNotNull("title", track.title);
        }
        Track first = feed.videos.get(0);
        assertNotNull("first author", first.author);
        assertNotNull("first duration", first.durationText);

        for (YtMusic.ChannelItem channel : feed.channels) {
            assertNotNull("channel params", channel.params);
            assertNotNull("channel title", channel.title);
        }
        YtMusic.ChannelItem firstChannel = feed.channels.get(0);
        assertTrue("channel title non-empty", firstChannel.title.length() > 0);
    }
}
