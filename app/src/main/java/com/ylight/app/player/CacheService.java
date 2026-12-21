package com.ylight.app.player;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.os.IBinder;
import android.util.Log;

import com.ylight.app.AppWiring;
import com.ylight.app.MainActivity;
import com.ylight.app.R;
import com.ylight.app.cache.CacheEntry;
import com.ylight.app.cache.CacheJob;
import com.ylight.app.cache.CacheManager;
import com.ylight.app.cache.CacheProgress;
import com.ylight.app.cache.CacheProvider;
import com.ylight.app.cache.CacheStore;
import com.ylight.app.core.UserSettingsStore;
import com.ylight.app.innertube.StreamInfo;
import com.ylight.app.innertube.YtMusic;

import java.io.File;
import java.io.IOException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * Sequential automatic-cache downloader. Jobs live in SQLite, so a killed
 * process resumes the queue; direct URLs also resume their .part file.
 * Pinned downloads are handled by DownloadService and never evicted here.
 */
public final class CacheService extends Service {

    private static final String TAG = "CacheService";
    private static final String CHANNEL_ID = "ylight_cache_v2";
    private static final String LEGACY_CHANNEL_ID = "ylight_cache";
    private static final int NOTIFICATION_ID = 8;

    public static final String ACTION_PROCESS = "com.ylight.app.CACHE_PROCESS";
    public static final String ACTION_PAUSE = "com.ylight.app.CACHE_PAUSE";
    public static final String ACTION_RESUME = "com.ylight.app.CACHE_RESUME";
    public static final String ACTION_CANCEL = "com.ylight.app.CACHE_CANCEL";
    public static final String ACTION_PAUSE_JOB = "com.ylight.app.CACHE_PAUSE_JOB";
    public static final String ACTION_CANCEL_JOB = "com.ylight.app.CACHE_CANCEL_JOB";
    private static final String EXTRA_VIDEO_ID = "videoId";

    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    private CacheStore store;
    private volatile boolean running;
    private volatile boolean paused;
    private volatile boolean cancelled;
    private volatile CacheJob current;
    private volatile String pauseVideoId;
    private volatile String cancelVideoId;
    private volatile long written;
    private volatile long total;
    private volatile int batchDone;
    private volatile int batchCurrent;
    private volatile int batchTotal;
    private long lastNotifyMs;

    @Override
    public void onCreate() {
        super.onCreate();
        AppWiring.init(this);
        store = CacheProvider.get();
        createChannel();
    }

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        String action = intent != null ? intent.getAction() : ACTION_PROCESS;
        if (store == null) {
            stopSelf();
            return START_NOT_STICKY;
        }
        if (ACTION_PAUSE.equals(action)) {
            paused = true;
            store.pauseQueuedJobs();
            CacheJob cur = current;
            if (cur != null) {
                store.setJobState(cur.id, CacheJob.STATE_PAUSED, null);
            }
            publishPaused(cur);
            ensureForeground(pausedNotification());
            return START_NOT_STICKY;
        }
        if (ACTION_PAUSE_JOB.equals(action)) {
            String videoId = intent.getStringExtra(EXTRA_VIDEO_ID);
            ensureForeground(progressNotification());
            if (videoId != null && !videoId.isEmpty()) {
                CacheJob cur = current;
                if (cur != null && videoId.equals(cur.videoId)) {
                    pauseVideoId = videoId;
                } else {
                    for (CacheJob job : store.jobs()) {
                        if (videoId.equals(job.videoId)
                                && job.state == CacheJob.STATE_QUEUED) {
                            store.setJobState(job.id, CacheJob.STATE_PAUSED, null);
                        }
                    }
                }
            }
            continueOrStop();
            return START_NOT_STICKY;
        }
        if (ACTION_CANCEL_JOB.equals(action)) {
            String videoId = intent.getStringExtra(EXTRA_VIDEO_ID);
            ensureForeground(progressNotification());
            if (videoId != null && !videoId.isEmpty()) {
                CacheJob cur = current;
                if (cur != null && videoId.equals(cur.videoId)) {
                    cancelVideoId = videoId;
                } else {
                    for (CacheJob job : store.jobs()) {
                        if (videoId.equals(job.videoId)) {
                            store.removeJob(job.id);
                            CacheManager.deletePartial(job.videoId, job.quality);
                        }
                    }
                }
            }
            continueOrStop();
            return START_NOT_STICKY;
        }
        if (ACTION_CANCEL.equals(action)) {
            cancelled = true;
            paused = true;
            for (CacheJob job : store.jobs()) {
                CacheManager.deletePartial(job.videoId, job.quality);
            }
            store.clearJobs();
            if (current != null) {
                CacheManager.deleteQuiet(partFor(current));
            }
            batchDone = 0;
            batchCurrent = 0;
            batchTotal = 0;
            CacheManager.clearProgress();
            stopForeground(true);
            stopSelf();
            return START_NOT_STICKY;
        }
        if (ACTION_RESUME.equals(action)) {
            paused = false;
            cancelled = false;
            store.resumePausedJobs();
        } else {
            paused = false;
            cancelled = false;
            store.resetRunningJobs();
        }
        ensureForeground(progressNotification());
        ensureWorker();
        return START_NOT_STICKY;
    }

    private void ensureWorker() {
        if (running) {
            return;
        }
        running = true;
        executor.execute(new Runnable() {
            @Override
            public void run() {
                try {
                    while (!paused && !cancelled) {
                        CacheJob job = store.nextJob();
                        if (job == null) {
                            break;
                        }
                        current = job;
                        pauseVideoId = null;
                        cancelVideoId = null;
                        written = 0;
                        total = -1;
                        store.setJobState(job.id, CacheJob.STATE_RUNNING, null);
                        batchCurrent = batchDone + 1;
                        batchTotal = batchDone + countPendingJobs();
                        notifyProgress(true);
                        try {
                            download(job);
                            store.removeJob(job.id);
                            batchDone++;
                        } catch (IOException e) {
                            boolean cancelJob = job.videoId.equals(cancelVideoId);
                            boolean pauseJob = job.videoId.equals(pauseVideoId);
                            if (cancelled || cancelJob) {
                                CacheManager.deleteQuiet(partFor(job));
                                store.removeJob(job.id);
                                batchDone++;
                            } else if (paused || pauseJob) {
                                // Keep the partial file: direct downloads resume it.
                                store.setJobState(job.id, CacheJob.STATE_PAUSED, null);
                                if (paused) {
                                    publishPaused(job);
                                }
                            } else {
                                Log.w(TAG, "cache failed " + job.videoId + ": " + e);
                                store.setJobState(job.id, CacheJob.STATE_FAILED,
                                        e.getMessage());
                                batchDone++;
                            }
                        } finally {
                            current = null;
                            if (job.videoId.equals(pauseVideoId)) {
                                pauseVideoId = null;
                            }
                            if (job.videoId.equals(cancelVideoId)) {
                                cancelVideoId = null;
                            }
                        }
                    }
                } finally {
                    running = false;
                    if (!paused && store.nextJob() == null) {
                        batchDone = 0;
                        batchCurrent = 0;
                        batchTotal = 0;
                        CacheManager.clearProgress();
                        stopForeground(true);
                        stopSelf();
                    } else if (!paused) {
                        // A job landed between the loop's last poll and the
                        // stop decision. Stopping here strands it (and the
                        // startForeground race can kill the in-flight
                        // download); keep the worker alive instead.
                        Log.i(TAG, "pending jobs at stop decision, continuing");
                        ensureWorker();
                    }
                }
            }
        });
    }

    private void download(CacheJob job) throws IOException {
        StreamInfo info = YtMusic.resolveCacheDownload(job.videoId, job.quality);
        if (info == null) {
            throw new IOException("no stream");
        }
        MediaDownloader.Listener listener = new MediaDownloader.Listener() {
            @Override
            public void onProgress(long bytes, long totalBytes) {
                written = bytes;
                total = totalBytes;
                notifyProgress(false);
            }

            @Override
            public boolean isCancelled() {
                boolean perJob = job.videoId.equals(pauseVideoId)
                        || job.videoId.equals(cancelVideoId);
                return paused || cancelled || perJob;
            }
        };
        File target = null;
        File part = null;
        // A direct URL can still 403/truncate; retry once through the pinned
        // download resolve (container preference, SABR fallback) instead of
        // silently dropping the job to FAILED with no badge ever appearing.
        for (int attempt = 0; attempt < 2; attempt++) {
            target = CacheManager.targetFile(job.videoId, job.quality,
                    info.mimeType);
            part = new File(target.getPath() + ".part");
            if (target.exists() && !target.delete()) {
                throw new IOException("cannot replace " + target);
            }
            try {
                MediaDownloader.download(info, part, listener);
                if (part.length() <= 0) {
                    throw new IOException("empty cache file");
                }
                if (!ContainerValidator.isPlayable(part, info.mimeType)) {
                    part.delete();
                    throw new IOException("cache file failed validation");
                }
                break;
            } catch (IOException e) {
                boolean perJob = job.videoId.equals(pauseVideoId)
                        || job.videoId.equals(cancelVideoId);
                if (attempt == 1 || paused || cancelled || perJob) {
                    throw e;
                }
                Log.w(TAG, "cache download via " + info.viaClient
                        + " failed, retrying via pinned resolve: " + e);
                part.delete();
                info = YtMusic.resolveDownload(job.videoId);
                if (info == null) {
                    throw e;
                }
            }
        }
        if (!publishCacheFile(part, job.videoId, job.title, job.author,
                job.thumbnailUrl, info.mimeType, job.quality, info.itag)) {
            throw new IOException("cannot finalize " + target);
        }
    }

    /**
     * Moves a validated cache file into its indexed location. Shared by the
     * download worker and the recording data source (playback write-through).
     */
    static boolean publishCacheFile(File part, String videoId, String title,
                                    String author, String thumbnailUrl,
                                    String mimeType, int quality, int itag) {
        File target = CacheManager.targetFile(videoId, quality, mimeType);
        if (target.exists() && !target.delete()) {
            return false;
        }
        if (!part.renameTo(target)) {
            return false;
        }
        long now = System.currentTimeMillis();
        CacheEntry entry = new CacheEntry(videoId, title, author, thumbnailUrl,
                target.getPath(), mimeType, itag, quality, target.length(),
                now, now);
        CacheManager.onEntryAdded(entry);
        return true;
    }

    private void stopIfIdle() {
        if (!running && current == null && !paused && store.nextJob() == null) {
            stopForeground(true);
            stopSelf();
        }
    }

    private void continueOrStop() {
        if (!running && !paused && store.nextJob() != null) {
            ensureWorker();
        } else {
            stopIfIdle();
        }
    }

    private File partFor(CacheJob job) {
        // The exact name depends on the resolved mime; try both containers.
        File m4a = new File(CacheManager.targetFile(job.videoId, job.quality,
                "audio/mp4").getPath() + ".part");
        if (m4a.exists()) {
            return m4a;
        }
        return new File(CacheManager.targetFile(job.videoId, job.quality,
                "audio/webm").getPath() + ".part");
    }

    private void ensureForeground(Notification notification) {
        try {
            startForeground(NOTIFICATION_ID, notification);
        } catch (RuntimeException e) {
            Log.w(TAG, "startForeground failed: " + e);
        }
    }

    private int countPendingJobs() {
        int count = 0;
        for (CacheJob job : store.jobs()) {
            if (job.state == CacheJob.STATE_QUEUED
                    || job.state == CacheJob.STATE_RUNNING
                    || job.state == CacheJob.STATE_PAUSED) {
                count++;
            }
        }
        return count;
    }

    private void publishCurrent() {
        CacheJob job = current;
        if (job == null) {
            return;
        }
        CacheManager.updateProgress(new CacheProgress(true, false,
                batchCurrent, batchTotal, job.videoId, job.title, written, total));
    }

    private void publishPaused(CacheJob job) {
        CacheJob active = job != null ? job : current;
        int pending = countPendingJobs();
        int jobsTotal = Math.max(batchTotal, batchDone + pending);
        int currentIndex = jobsTotal > 0
                ? Math.min(jobsTotal, batchDone + 1) : 0;
        CacheManager.updateProgress(new CacheProgress(jobsTotal > 0, true,
                currentIndex, jobsTotal,
                active != null ? active.videoId : null,
                active != null ? active.title : null,
                active != null ? written : 0L,
                active != null ? total : -1L));
    }

    private void notifyProgress(boolean force) {
        long now = System.currentTimeMillis();
        if (!force && now - lastNotifyMs < 700) {
            return;
        }
        lastNotifyMs = now;
        publishCurrent();
        try {
            ((NotificationManager) getSystemService(NOTIFICATION_SERVICE))
                    .notify(NOTIFICATION_ID, progressNotification());
        } catch (RuntimeException e) {
            Log.w(TAG, "notify failed: " + e);
        }
    }

    private Notification progressNotification() {
        CacheJob job = current;
        String title = job != null && job.title != null
                ? job.title : getString(R.string.cache_notification_title);
        Notification.Builder builder = baseNotification()
                .setContentTitle(getString(R.string.cache_notification_title))
                .setContentText(title)
                .setCategory(Notification.CATEGORY_PROGRESS)
                .setOnlyAlertOnce(true)
                .setOngoing(true);
        if (total > 0) {
            int percent = (int) Math.min(100, written * 100 / total);
            builder.setProgress(100, percent, false);
            builder.setSubText(getString(R.string.cache_progress_percent, percent));
        } else {
            builder.setProgress(0, 0, true);
        }
        builder.addAction(new Notification.Action.Builder(
                actionIcon(R.drawable.ic_notif_pause),
                getString(R.string.cache_pause), serviceIntent(ACTION_PAUSE, 1))
                .build());
        builder.addAction(new Notification.Action.Builder(
                actionIcon(R.drawable.ic_notif_close),
                getString(R.string.cache_cancel), serviceIntent(ACTION_CANCEL, 2))
                .build());
        return builder.build();
    }

    private Notification pausedNotification() {
        return baseNotification()
                .setContentTitle(getString(R.string.cache_paused))
                .setOnlyAlertOnce(true)
                .setOngoing(true)
                .addAction(new Notification.Action.Builder(
                        actionIcon(R.drawable.ic_notif_play),
                        getString(R.string.cache_resume),
                        serviceIntent(ACTION_RESUME, 3)).build())
                .addAction(new Notification.Action.Builder(
                        actionIcon(R.drawable.ic_notif_close),
                        getString(R.string.cache_cancel),
                        serviceIntent(ACTION_CANCEL, 2)).build())
                .build();
    }

    private Notification.Builder baseNotification() {
        Intent open = new Intent(this, MainActivity.class)
                .addFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP);
        PendingIntent content = PendingIntent.getActivity(this, 0, open,
                PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);
        return new Notification.Builder(this, CHANNEL_ID)
                .setSmallIcon(R.drawable.ic_notif_download)
                .setContentIntent(content);
    }

    private Icon actionIcon(int resId) {
        return Icon.createWithResource(this, resId);
    }

    private PendingIntent serviceIntent(String action, int requestCode) {
        Intent intent = new Intent(this, CacheService.class).setAction(action);
        return PendingIntent.getService(this, requestCode, intent,
                PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);
    }

    private void createChannel() {
        NotificationManager manager =
                (NotificationManager) getSystemService(NOTIFICATION_SERVICE);
        if (Build.VERSION.SDK_INT >= 26) {
            manager.deleteNotificationChannel(LEGACY_CHANNEL_ID);
            if (manager.getNotificationChannel(CHANNEL_ID) == null) {
                manager.createNotificationChannel(new NotificationChannel(
                        CHANNEL_ID, getString(R.string.cache_channel),
                        NotificationManager.IMPORTANCE_DEFAULT));
            }
        }
    }

    @Override
    public void onDestroy() {
        cancelled = true;
        CacheManager.clearProgress();
        executor.shutdownNow();
        super.onDestroy();
    }

    @Override
    public IBinder onBind(Intent intent) {
        return null;
    }
}
