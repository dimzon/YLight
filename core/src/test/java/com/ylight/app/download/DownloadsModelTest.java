package com.ylight.app.download;

import com.ylight.app.cache.CacheJob;

import org.junit.Test;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

public class DownloadsModelTest {

    private static DownloadJob job(long id, String videoId, int state) {
        return new DownloadJob(id, videoId, "Title " + videoId, "Author",
                "Album", "2:34", null, state, state == DownloadJob.STATE_FAILED
                ? "boom" : null, state == DownloadJob.STATE_RUNNING ? 50 : 0,
                state == DownloadJob.STATE_RUNNING ? 100 : -1, id);
    }

    private static CacheJob cache(long id, String videoId, int state) {
        return new CacheJob(id, videoId, "Cache " + videoId, "Artist",
                null, 0, state, state == CacheJob.STATE_FAILED ? "cache boom" : null,
                id);
    }

    private static DownloadedFile downloaded(String id) {
        return new DownloadedFile("/downloads/" + id + ".mka", id, "Done " + id,
                "Artist", "Album", 123000L, 2048L, 10L, "audio/x-matroska");
    }

    @Test
    public void countsCombinePinnedCacheAndCompletedFiles() {
        List<DownloadJob> jobs = Arrays.asList(
                job(1, "aaaaaaaaaaa", DownloadJob.STATE_QUEUED),
                job(2, "bbbbbbbbbbb", DownloadJob.STATE_RUNNING),
                job(3, "ccccccccccc", DownloadJob.STATE_FAILED));
        List<CacheJob> cache = Arrays.asList(
                cache(4, "ddddddddddd", CacheJob.STATE_PAUSED),
                cache(5, "eeeeeeeeeee", CacheJob.STATE_FAILED));
        List<DownloadedFile> done = Arrays.asList(
                downloaded("fffffffffff"), downloaded("ggggggggggg"));

        DownloadsModel.Snapshot all = DownloadsModel.build(jobs, cache, done,
                DownloadsModel.FILTER_ALL);
        assertEquals(3, all.countActive);
        assertEquals(2, all.countFailed);
        assertEquals(2, all.countDone);
        assertEquals(7, all.countAll);

        // ALL has 3 section headers: active, failed, done.
        int headers = 0;
        int rows = 0;
        for (DownloadsModel.Entry entry : all.entries) {
            if (entry.isHeader()) {
                headers++;
                assertNull(entry.selectionKey());
            } else {
                rows++;
            }
        }
        assertEquals(3, headers);
        assertEquals(7, rows);
        assertEquals(DownloadsModel.SECTION_ACTIVE, all.entries.get(0).headerSection);
        assertTrue(all.entries.get(1).isActiveJob());
    }

    @Test
    public void filtersReturnOnlyMatchingRowsAndExposeFileMetadata() {
        List<DownloadJob> jobs = Arrays.asList(
                job(1, "aaaaaaaaaaa", DownloadJob.STATE_PAUSED),
                job(2, "bbbbbbbbbbb", DownloadJob.STATE_FAILED));
        List<CacheJob> cache = Collections.singletonList(
                cache(3, "ccccccccccc", CacheJob.STATE_RUNNING));
        List<DownloadedFile> done = Collections.singletonList(
                downloaded("ddddddddddd"));

        DownloadsModel.Snapshot active = DownloadsModel.build(jobs, cache, done,
                DownloadsModel.FILTER_ACTIVE);
        assertEquals(2, active.entries.size());
        assertTrue(active.entries.get(0).isPaused());
        assertTrue(active.entries.get(1).isRunning());
        assertEquals("2:34", active.entries.get(0).durationText());
        assertEquals(2, active.countActive);

        DownloadsModel.Snapshot failed = DownloadsModel.build(jobs, cache, done,
                DownloadsModel.FILTER_FAILED);
        assertEquals(1, failed.entries.size());
        assertTrue(failed.entries.get(0).isFailedJob());
        assertEquals("boom", failed.entries.get(0).error());

        DownloadsModel.Snapshot doneOnly = DownloadsModel.build(jobs, cache, done,
                DownloadsModel.FILTER_DONE);
        assertEquals(1, doneOnly.entries.size());
        assertTrue(doneOnly.entries.get(0).isCompleted());
        assertEquals("ddddddddddd", doneOnly.entries.get(0).videoId());
        assertEquals("done:/downloads/ddddddddddd.mka",
                doneOnly.entries.get(0).selectionKey());
        assertEquals("2:03", doneOnly.entries.get(0).durationText());
        assertEquals(2048L, doneOnly.entries.get(0).sizeBytes);
    }

    @Test
    public void exposesCacheJobLiveProgress() {
        CacheJob running = cache(9, "hhhhhhhhhhh", CacheJob.STATE_RUNNING)
                .withProgress(25L, 100L);
        DownloadsModel.Snapshot active = DownloadsModel.build(
                Collections.<DownloadJob>emptyList(),
                Collections.singletonList(running),
                Collections.<DownloadedFile>emptyList(),
                DownloadsModel.FILTER_ACTIVE);
        assertEquals(1, active.entries.size());
        DownloadsModel.Entry entry = active.entries.get(0);
        assertEquals(25L, entry.writtenBytes());
        assertEquals(100L, entry.totalBytes());
        assertTrue(entry.isRunning());

        CacheJob queued = cache(10, "iiiiiiiiiii", CacheJob.STATE_QUEUED);
        DownloadsModel.Snapshot queuedSnap = DownloadsModel.build(
                Collections.<DownloadJob>emptyList(),
                Collections.singletonList(queued),
                Collections.<DownloadedFile>emptyList(),
                DownloadsModel.FILTER_ACTIVE);
        assertEquals(0L, queuedSnap.entries.get(0).writtenBytes());
        assertEquals(-1L, queuedSnap.entries.get(0).totalBytes());
    }

    @Test
    public void stableSelectionKeysDistinguishJobKinds() {
        DownloadsModel.Snapshot s = DownloadsModel.build(
                Collections.singletonList(job(7, "aaaaaaaaaaa", DownloadJob.STATE_QUEUED)),
                Collections.singletonList(cache(7, "bbbbbbbbbbb", CacheJob.STATE_QUEUED)),
                Collections.singletonList(downloaded("ccccccccccc")),
                DownloadsModel.FILTER_ALL);
        int keys = 0;
        for (DownloadsModel.Entry e : s.entries) {
            if (!e.isHeader()) {
                assertTrue(e.selectionKey().startsWith(
                        e.kind == DownloadsModel.Kind.DOWNLOAD_JOB ? "download:"
                                : e.kind == DownloadsModel.Kind.CACHE_JOB
                                ? "cache:" : "done:"));
                keys++;
            }
        }
        assertEquals(3, keys);
        assertTrue(s.entries.get(0).isHeader());
        assertEquals(DownloadsModel.SECTION_ACTIVE, s.entries.get(0).headerSection);
        assertFalse(s.entries.get(1).isHeader());
        assertTrue(s.entries.get(3).isHeader());
        assertEquals(DownloadsModel.SECTION_DONE, s.entries.get(3).headerSection);
    }
}
