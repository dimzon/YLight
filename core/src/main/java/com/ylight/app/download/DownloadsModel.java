package com.ylight.app.download;

import com.ylight.app.cache.CacheJob;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/**
 * Presentation model of the Downloads manager: merges pinned download jobs,
 * automatic-cache queue jobs and completed downloads into one filtered list
 * with per-filter counters. Pure Java so filters/order are JVM-testable.
 */
public final class DownloadsModel {

    public static final int FILTER_ALL = 0;
    public static final int FILTER_ACTIVE = 1;
    public static final int FILTER_DONE = 2;
    public static final int FILTER_FAILED = 3;

    public static final int SECTION_ACTIVE = 0;
    public static final int SECTION_FAILED = 1;
    public static final int SECTION_DONE = 2;

    public static final int STATE_DONE = 4;

    public enum Kind { HEADER, DOWNLOAD_JOB, CACHE_JOB, DOWNLOADED }

    public static final class Entry {
        public final Kind kind;
        public final int headerSection;
        public final int headerCount;
        public final DownloadJob downloadJob;
        public final CacheJob cacheJob;
        public final DownloadedFile downloaded;
        public final long sizeBytes;

        private Entry(Kind kind, int headerSection, int headerCount,
                      DownloadJob downloadJob, CacheJob cacheJob,
                      DownloadedFile downloaded) {
            this.kind = kind;
            this.headerSection = headerSection;
            this.headerCount = headerCount;
            this.downloadJob = downloadJob;
            this.cacheJob = cacheJob;
            this.downloaded = downloaded;
            this.sizeBytes = downloaded != null ? downloaded.sizeBytes : 0L;
        }

        static Entry header(int section, int count) {
            return new Entry(Kind.HEADER, section, count, null, null, null);
        }

        static Entry downloadJob(DownloadJob job) {
            return new Entry(Kind.DOWNLOAD_JOB, -1, 0, job, null, null);
        }

        static Entry cacheJob(CacheJob job) {
            return new Entry(Kind.CACHE_JOB, -1, 0, null, job, null);
        }

        static Entry downloaded(DownloadedFile item) {
            return new Entry(Kind.DOWNLOADED, -1, 0, null, null, item);
        }

        public boolean isHeader() {
            return kind == Kind.HEADER;
        }

        /** Stable identity for selection across refresh ticks. */
        public String selectionKey() {
            switch (kind) {
                case DOWNLOAD_JOB:
                    return "download:" + downloadJob.id;
                case CACHE_JOB:
                    return "cache:" + cacheJob.id;
                case DOWNLOADED:
                    // Two files can carry the same video id (re-download in
                    // another format, external copies): the path is unique.
                    return "done:" + downloaded.filePath;
                default:
                    return null;
            }
        }

        public String videoId() {
            if (downloadJob != null) {
                return downloadJob.videoId;
            }
            if (cacheJob != null) {
                return cacheJob.videoId;
            }
            return downloaded != null ? downloaded.videoId : null;
        }

        public String title() {
            if (downloadJob != null) {
                return downloadJob.title;
            }
            if (cacheJob != null) {
                return cacheJob.title;
            }
            return downloaded != null ? downloaded.title : null;
        }

        public String author() {
            if (downloadJob != null) {
                return downloadJob.author;
            }
            if (cacheJob != null) {
                return cacheJob.author;
            }
            return downloaded != null ? downloaded.author : null;
        }

        public String durationText() {
            if (downloadJob != null) {
                return downloadJob.durationText;
            }
            return downloaded != null ? downloaded.durationText() : null;
        }

        public String thumbnailUrl() {
            if (downloadJob != null) {
                return downloadJob.thumbnailUrl;
            }
            if (cacheJob != null) {
                return cacheJob.thumbnailUrl;
            }
            return null;
        }

        public int state() {
            if (downloadJob != null) {
                return downloadJob.state;
            }
            if (cacheJob != null) {
                return cacheJob.state;
            }
            return STATE_DONE;
        }

        public String error() {
            if (downloadJob != null) {
                return downloadJob.error;
            }
            return cacheJob != null ? cacheJob.error : null;
        }

        public long writtenBytes() {
            if (downloadJob != null) {
                return downloadJob.writtenBytes;
            }
            if (cacheJob != null) {
                return cacheJob.writtenBytes;
            }
            return sizeBytes;
        }

        public long totalBytes() {
            if (downloadJob != null) {
                return downloadJob.totalBytes;
            }
            if (cacheJob != null) {
                return cacheJob.totalBytes;
            }
            return -1L;
        }

        public boolean isActiveJob() {
            int s = state();
            return (kind == Kind.DOWNLOAD_JOB || kind == Kind.CACHE_JOB)
                    && (s == DownloadJob.STATE_QUEUED
                    || s == DownloadJob.STATE_RUNNING
                    || s == DownloadJob.STATE_PAUSED);
        }

        public boolean isFailedJob() {
            return (kind == Kind.DOWNLOAD_JOB || kind == Kind.CACHE_JOB)
                    && state() == DownloadJob.STATE_FAILED;
        }

        public boolean isRunning() {
            return isJob() && state() == DownloadJob.STATE_RUNNING;
        }

        public boolean isQueued() {
            return isJob() && state() == DownloadJob.STATE_QUEUED;
        }

        public boolean isPaused() {
            return isJob() && state() == DownloadJob.STATE_PAUSED;
        }

        public boolean isJob() {
            return kind == Kind.DOWNLOAD_JOB || kind == Kind.CACHE_JOB;
        }

        public boolean isCompleted() {
            return kind == Kind.DOWNLOADED;
        }
    }

    public static final class Snapshot {
        public final int filter;
        public final List<Entry> entries;
        public final int countAll;
        public final int countActive;
        public final int countDone;
        public final int countFailed;

        public Snapshot(int filter, List<Entry> entries, int countAll, int countActive,
                        int countDone, int countFailed) {
            this.filter = filter;
            this.entries = entries;
            this.countAll = countAll;
            this.countActive = countActive;
            this.countDone = countDone;
            this.countFailed = countFailed;
        }
    }

    private DownloadsModel() {
    }

    public static Snapshot build(List<DownloadJob> downloadJobs,
                                 List<CacheJob> cacheJobs,
                                 List<DownloadedFile> downloaded,
                                 int filter) {
        List<DownloadJob> jobs = downloadJobs != null
                ? new ArrayList<DownloadJob>(downloadJobs)
                : Collections.<DownloadJob>emptyList();
        List<CacheJob> cached = cacheJobs != null
                ? new ArrayList<CacheJob>(cacheJobs)
                : Collections.<CacheJob>emptyList();
        List<DownloadedFile> done = downloaded != null
                ? new ArrayList<DownloadedFile>(downloaded)
                : Collections.<DownloadedFile>emptyList();
        Collections.sort(jobs, new Comparator<DownloadJob>() {
            @Override
            public int compare(DownloadJob a, DownloadJob b) {
                return a.id < b.id ? -1 : (a.id == b.id ? 0 : 1);
            }
        });
        Collections.sort(cached, new Comparator<CacheJob>() {
            @Override
            public int compare(CacheJob a, CacheJob b) {
                return a.id < b.id ? -1 : (a.id == b.id ? 0 : 1);
            }
        });

        List<Entry> active = new ArrayList<Entry>();
        List<Entry> failed = new ArrayList<Entry>();
        List<Entry> completed = new ArrayList<Entry>();
        for (DownloadJob job : jobs) {
            if (job.isActive()) {
                active.add(Entry.downloadJob(job));
            } else if (job.isFailed()) {
                failed.add(Entry.downloadJob(job));
            }
        }
        for (CacheJob job : cached) {
            if (job.state == DownloadJob.STATE_QUEUED
                    || job.state == DownloadJob.STATE_RUNNING
                    || job.state == DownloadJob.STATE_PAUSED) {
                active.add(Entry.cacheJob(job));
            } else if (job.state == DownloadJob.STATE_FAILED) {
                failed.add(Entry.cacheJob(job));
            }
        }
        for (DownloadedFile item : done) {
            completed.add(Entry.downloaded(item));
        }

        int countActive = active.size();
        int countFailed = failed.size();
        int countDone = completed.size();
        int countAll = countActive + countFailed + countDone;

        List<Entry> entries = new ArrayList<Entry>();
        if (filter == FILTER_ACTIVE) {
            entries.addAll(active);
        } else if (filter == FILTER_FAILED) {
            entries.addAll(failed);
        } else if (filter == FILTER_DONE) {
            entries.addAll(completed);
        } else {
            if (!active.isEmpty()) {
                entries.add(Entry.header(SECTION_ACTIVE, active.size()));
                entries.addAll(active);
            }
            if (!failed.isEmpty()) {
                entries.add(Entry.header(SECTION_FAILED, failed.size()));
                entries.addAll(failed);
            }
            if (!completed.isEmpty()) {
                entries.add(Entry.header(SECTION_DONE, completed.size()));
                entries.addAll(completed);
            }
        }
        return new Snapshot(filter, entries, countAll, countActive,
                countDone, countFailed);
    }
}
