package com.ylight.app.pot;

import org.junit.Test;

import java.util.HashMap;
import java.util.Map;

import static org.junit.Assert.assertArrayEquals;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

public class PoTokenStoreTest {

    @Test
    public void disabledByDefault() {
        PoTokenStore.clear();
        assertNull(PoTokenStore.tokenFor("visitor"));
    }

    @Test
    public void tokensAreCachedPerIdentifier() {
        final Map<String, byte[]> served = new HashMap<String, byte[]>();
        final int[] calls = new int[1];
        PoTokenStore.set(new PoTokenProvider() {
            @Override
            public byte[] tokenFor(String identifier) {
                calls[0]++;
                return served.get(identifier);
            }
        });
        served.put("visitor-x", new byte[]{1, 2, 3});
        served.put("video-1", new byte[]{9, 9});
        served.put("video-2", new byte[]{8, 8});

        byte[] streaming = PoTokenStore.tokenFor("visitor-x");
        assertArrayEquals(new byte[]{1, 2, 3}, streaming);
        assertEquals(1, calls[0]);
        // second ask for the same identifier is served from the cache
        assertArrayEquals(new byte[]{1, 2, 3}, PoTokenStore.tokenFor("visitor-x"));
        assertEquals(1, calls[0]);

        assertArrayEquals(new byte[]{9, 9}, PoTokenStore.tokenFor("video-1"));
        assertArrayEquals(new byte[]{8, 8}, PoTokenStore.tokenFor("video-2"));
        assertEquals(3, calls[0]);

        // unknown identifier: provider asked, returns null, not cached
        assertNull(PoTokenStore.tokenFor("unknown"));
        assertEquals(4, calls[0]);
    }

    @Test
    public void providerFailureIsSoft() {
        PoTokenStore.set(new PoTokenProvider() {
            @Override
            public byte[] tokenFor(String identifier) {
                throw new IllegalStateException("no WebView");
            }
        });
        assertNull("failures must not break playback/downloads",
                PoTokenStore.tokenFor("visitor"));
        PoTokenStore.clear();
        assertTrue(PoTokenStore.tokenFor("visitor") == null);
    }
}
