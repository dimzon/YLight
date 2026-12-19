package com.ylight.app.download;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * In-memory queue for active pinned downloads. Nothing here is persisted:
 * completed downloads are discovered from their files, and losing the queue
 * on process death simply loses unfinished jobs. Their staging files are
 * never treated as downloads: the service drops the unresumable SABR/remux
 * staging on next start, while a direct-download .part stays for Range resume.
 */
public final class DownloadQueue {

    private final Map<Long, DownloadJob> jobs = new LinkedHashMap<Long, DownloadJob>();
    private long nextId = 1L;

    public synchronized void enqueueDownloadJob(DownloadJob job) {
        long id = job.id > 0 ? job.id : nextId++;
        // One job per video id: replace an older failed/paused record.
        for (DownloadJob existing : new ArrayList<DownloadJob>(jobs.values())) {
            if (job.videoId != null && job.videoId.equals(existing.videoId)) {
                jobs.remove(existing.id);
            }
        }
        jobs.put(id, new DownloadJob(id, job.videoId, job.title, job.author,
                job.album, job.durationText, job.thumbnailUrl,
                job.state, job.error, job.writtenBytes, job.totalBytes,
                job.createdAtMs));
    }

    public synchronized List<DownloadJob> downloadJobs() {
        return new ArrayList<DownloadJob>(jobs.values());
    }

    public synchronized DownloadJob findDownloadJob(String videoId) {
        if (videoId == null) {
            return null;
        }
        for (DownloadJob job : jobs.values()) {
            if (videoId.equals(job.videoId)) {
                return job;
            }
        }
        return null;
    }

    public synchronized DownloadJob nextQueuedDownloadJob() {
        for (DownloadJob job : jobs.values()) {
            if (job.state == DownloadJob.STATE_QUEUED) {
                return job;
            }
        }
        return null;
    }

    public synchronized void setDownloadJobState(long id, int state, String error) {
        DownloadJob job = jobs.get(id);
        if (job == null) {
            return;
        }
        jobs.put(id, new DownloadJob(job.id, job.videoId, job.title, job.author,
                job.album, job.durationText, job.thumbnailUrl,
                state, error, job.writtenBytes, job.totalBytes, job.createdAtMs));
    }

    public synchronized void updateDownloadJobProgress(long id, long writtenBytes,
                                                       long totalBytes) {
        DownloadJob job = jobs.get(id);
        if (job == null) {
            return;
        }
        jobs.put(id, new DownloadJob(job.id, job.videoId, job.title, job.author,
                job.album, job.durationText, job.thumbnailUrl,
                job.state, job.error, Math.max(0L, writtenBytes), totalBytes,
                job.createdAtMs));
    }

    public synchronized void pauseQueuedDownloadJobs() {
        for (Long id : new ArrayList<Long>(jobs.keySet())) {
            DownloadJob job = jobs.get(id);
            if (job != null && job.state == DownloadJob.STATE_QUEUED) {
                setDownloadJobState(id, DownloadJob.STATE_PAUSED, null);
            }
        }
    }

    public synchronized void requeueDownloadJob(long id) {
        DownloadJob job = jobs.get(id);
        if (job == null) {
            return;
        }
        jobs.put(id, new DownloadJob(job.id, job.videoId, job.title, job.author,
                job.album, job.durationText, job.thumbnailUrl,
                DownloadJob.STATE_QUEUED, null, job.writtenBytes,
                job.totalBytes, job.createdAtMs));
    }

    public synchronized void removeDownloadJob(long id) {
        jobs.remove(id);
    }

    public synchronized void clearDownloadJobs() {
        jobs.clear();
    }
}
