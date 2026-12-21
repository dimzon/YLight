package com.ylight.app.cache;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;

public class CacheProgressTest {
    @Test
    public void percentIsClampedAndUnknownWhenTotalMissing() {
        assertEquals(-1, CacheProgress.idle().percent());
        assertFalse(CacheProgress.idle().active);
        assertEquals(42, new CacheProgress(true, false, 2, 5,
                "v", "Title", 42L, 100L).percent());
        assertEquals(100, new CacheProgress(true, false, 2, 5,
                "v", "Title", 120L, 100L).percent());
        assertEquals(0, new CacheProgress(true, false, 2, 5,
                "v", "Title", -5L, 100L).percent());
    }
}
