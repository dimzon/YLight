package com.ylight.app.innertube;

import org.junit.Test;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertThrows;

public class TvPlayerExtrasTest {
    private static final String TV = "https://www.youtube.com/tv";
    private static final String A = "aaaa1234";
    private static final String B = "bbbb5678";

    private static String page(String id) {
        return "<script>data={\"player_url\" : \"\\/s\\/player\\/" + id
                + "\\/tv-player-es6.vflset\\/tv-player-es6.js\"}</script>";
    }

    private static String config(String id) {
        return ")]}'\n{\"webPlayerContextConfig\":{\"other\":{\"jsUrl\":\"/wrong.js\"},"
                + "\"WEB_PLAYER_CONTEXT_CONFIG_ID_LIVING_ROOM_WATCH\":{\"jsUrl\":\"/s/player/"
                + id + "/tv-player-ias-tcl.vflset/tv-player-ias-tcl.js\"}}}";
    }

    private static String js(String id, boolean tcl) {
        String name = tcl ? "tv-player-es6-tcl" : "tv-player-es6";
        return "https://www.youtube.com/s/player/" + id + "/" + name + ".vflset/" + name + ".js";
    }

    private static final class RecordingSource implements TvPlayerExtras.Source {
        final List<String> urls = new ArrayList<>();
        String tv = TvPlayerExtrasTest.page(A);
        String config = TvPlayerExtrasTest.config(B);
        boolean failTvPage;
        boolean badScript;

        public String page(String url, String userAgent) throws IOException {
            urls.add(url);
            if (TV.equals(url) && failTvPage) {
                throw new IOException("TV page unavailable");
            }
            return TV.equals(url) ? tv : config;
        }

        public String script(String url) {
            urls.add(url);
            return badScript ? "" : "({signatureTimestamp:" + (url.contains(A) ? 1001 : 2002) + "})";
        }
    }

    @Test
    public void pageWinsInEitherArrivalOrderAndKeptBuildIsStable() throws Exception {
        for (boolean pageFirst : new boolean[]{true, false}) {
            RecordingSource source = new RecordingSource();
            TvPlayerExtras extras = new TvPlayerExtras(source);
            if (pageFirst) extras.observeTvPage(page(A));
            extras.observeConfig(config(B));
            if (!pageFirst) extras.observeTvPage(page(A));
            TvPlayerExtras.Build first = extras.load();
            assertSame(first, extras.load());
            assertEquals(1001, first.signatureTimestamp);

            extras.observeTvPage(page(B));
            assertEquals(2002, extras.load().signatureTimestamp);
            first.fetchTclJs();
            first.fetchWebJs();
            assertEquals(Arrays.asList(js(A, true), js(B, true), js(A, true), js(A, false)), source.urls);
        }
    }

    @Test
    public void keptSessionFetchesTvPageBeforeUsingConfig() throws Exception {
        RecordingSource source = new RecordingSource();
        TvPlayerExtras extras = new TvPlayerExtras(source);
        extras.observeConfig(config(B));
        assertEquals(A, extras.load().id);
        assertEquals(Arrays.asList(TV, js(A, true)), source.urls);
    }

    @Test
    public void retriesThePageAfterATemporaryFailure() throws Exception {
        RecordingSource source = new RecordingSource();
        source.failTvPage = true;
        TvPlayerExtras extras = new TvPlayerExtras(source);
        extras.observeConfig(config(B));
        assertEquals(B, extras.load().id);
        source.failTvPage = false;
        assertEquals(A, extras.load().id);
        assertEquals(Arrays.asList(TV, js(B, true), TV, js(A, true)), source.urls);
    }

    @Test
    public void pageWithoutAValidPlayerCanUseTheLivingRoomConfig() throws Exception {
        RecordingSource source = new RecordingSource();
        TvPlayerExtras extras = new TvPlayerExtras(source);
        extras.observeTvPage("{\"player_url\":\"https://other.example/s/player/aaaa1234/base.js\"}");
        extras.observeConfig(config(B));
        assertEquals(B, extras.load().id);
        assertEquals(Arrays.asList(js(B, true)), source.urls);
    }

    @Test
    public void newBuildWithNoTimestampDoesNotReturnThePreviousBuild() throws Exception {
        RecordingSource source = new RecordingSource();
        TvPlayerExtras extras = new TvPlayerExtras(source);
        extras.observeTvPage(page(A));
        assertEquals(1001, extras.load().signatureTimestamp);
        extras.observeTvPage(page(B));
        source.badScript = true;
        assertThrows(IOException.class, extras::load);
        source.badScript = false;
        assertEquals(2002, extras.load().signatureTimestamp);
    }
}
