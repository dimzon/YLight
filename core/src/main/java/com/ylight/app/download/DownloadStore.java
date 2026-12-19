package com.ylight.app.download;

import java.util.List;

/** Persistent queue of pinned downloads. Implemented by the app SQLite store. */
public interface DownloadStore {

    /** Insert or replace a queued job for its videoId. */
    void enqueueDownloadJob(DownloadJob job);

    List<DownloadJob> downloadJobs();

    DownloadJob findDownloadJob(String videoId);

    DownloadJob findDownloadJobById(long id);

    /** Oldest queued job, or null. */
    DownloadJob nextQueuedDownloadJob();

    void setDownloadJobState(long id, int state, String error);

    void updateDownloadJobProgress(long id, long writtenBytes, long totalBytes);

    /** Running rows left by a killed process go back to the queue. */
    void resetRunningDownloadJobs();

    /** Queued jobs are paused; the running job is handled by the service. */
    void pauseQueuedDownloadJobs();

    /** Paused or failed jobs return to the queue. */
    void requeueDownloadJob(long id);

    void removeDownloadJob(long id);

    void clearDownloadJobs();
}
