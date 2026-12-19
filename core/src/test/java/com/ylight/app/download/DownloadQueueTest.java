package com.ylight.app.download;

import org.junit.Test;

import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

public class DownloadQueueTest {

    private static DownloadJob job(String videoId, String title) {
        return new DownloadJob(videoId, title, "Artist", "Album",
                "2:03", null, 100L);
    }

    @Test
    public void enqueueReplacesSameVideoAndAssignsIds() {
        DownloadQueue queue = new DownloadQueue();
        queue.enqueueDownloadJob(job("v1", "One"));
        queue.enqueueDownloadJob(job("v2", "Two"));
        queue.enqueueDownloadJob(job("v1", "One again"));

        List<DownloadJob> jobs = queue.downloadJobs();
        assertEquals(2, jobs.size());
        DownloadJob v1 = queue.findDownloadJob("v1");
        assertNotNull(v1);
        assertEquals("One again", v1.title);
        assertTrue(v1.id > 0);
        assertTrue(queue.findDownloadJob("v2").id != v1.id);
        assertNotNull(queue.nextQueuedDownloadJob());
    }

    @Test
    public void stateProgressPauseRequeueAndRemove() {
        DownloadQueue queue = new DownloadQueue();
        queue.enqueueDownloadJob(job("v1", "One"));
        DownloadJob first = queue.findDownloadJob("v1");

        queue.setDownloadJobState(first.id, DownloadJob.STATE_RUNNING, null);
        assertEquals(DownloadJob.STATE_RUNNING,
                queue.findDownloadJob("v1").state);
        assertNull(queue.nextQueuedDownloadJob());

        queue.updateDownloadJobProgress(first.id, 42L, 100L);
        assertEquals(42L, queue.findDownloadJob("v1").writtenBytes);
        assertEquals(100L, queue.findDownloadJob("v1").totalBytes);

        queue.pauseQueuedDownloadJobs();
        queue.enqueueDownloadJob(job("v2", "Two"));
        queue.pauseQueuedDownloadJobs();
        assertEquals(DownloadJob.STATE_PAUSED, queue.findDownloadJob("v2").state);
        assertNull(queue.nextQueuedDownloadJob());

        DownloadJob v2 = queue.findDownloadJob("v2");
        queue.requeueDownloadJob(v2.id);
        assertEquals(DownloadJob.STATE_QUEUED, queue.findDownloadJob("v2").state);
        assertEquals(v2.id, queue.nextQueuedDownloadJob().id);

        queue.removeDownloadJob(v2.id);
        assertNull(queue.findDownloadJob("v2"));
        queue.clearDownloadJobs();
        assertTrue(queue.downloadJobs().isEmpty());
    }
}
