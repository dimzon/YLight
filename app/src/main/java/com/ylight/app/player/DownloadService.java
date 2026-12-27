package com.ylight.app.player;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.IBinder;
import android.os.SystemClock;
import android.util.Log;

import com.ylight.app.AppWiring;
import com.ylight.app.download.DownloadJob;
import com.ylight.app.download.DownloadQueue;
import com.ylight.app.innertube.StreamInfo;
import com.ylight.app.innertube.Track;
import com.ylight.app.innertube.YtMusic;
import com.ylight.app.remux.RemuxMetadata;
import com.ylight.app.remux.TaggedCopy;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * Foreground queue for pinned downloads. Active jobs live in memory only;
 * completed files are written only to public Music/Gramophone (tags are the
 * source of truth) and are rescanned by DownloadedLibrary after completion.
 * Direct URLs resume their .part file with Range; SABR re-fetches the track.
 */
public final class DownloadService extends Service {

    private static final String TAG = "DownloadService";
    private static final String CHANNEL_ID = "ylight_downloads";
    private static final int NOTIFICATION_ID = 7;

    public static final String ACTION_ENQUEUE = "com.ylight.app.DOWNLOAD_ENQUEUE";
    public static final String ACTION_PROCESS = "com.ylight.app.DOWNLOAD_PROCESS";
    public static final String ACTION_PAUSE = "com.ylight.app.DOWNLOAD_PAUSE";
    public static final String ACTION_RESUME = "com.ylight.app.DOWNLOAD_RESUME";
    public static final String ACTION_CANCEL = "com.ylight.app.DOWNLOAD_CANCEL";
    public static final String ACTION_PAUSE_ALL = "com.ylight.app.DOWNLOAD_PAUSE_ALL";
    public static final String ACTION_RESUME_ALL = "com.ylight.app.DOWNLOAD_RESUME_ALL";
    public static final String ACTION_CANCEL_ALL = "com.ylight.app.DOWNLOAD_CANCEL_ALL";

    private static final String EXTRA_VIDEO_ID = "videoId";
    private static final String EXTRA_TITLE = "title";
    private static final String EXTRA_AUTHOR = "author";
    private static final String EXTRA_ALBUM = "album";
    private static final String EXTRA_DURATION = "duration";
    private static final String EXTRA_THUMB = "thumb";

    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    private final Object lock = new Object();
    private static final DownloadQueue QUEUE = new DownloadQueue();
    private DownloadQueue store;
    private volatile boolean running;
    private volatile DownloadJob current;
    private volatile String pauseVideoId;
    private volatile String cancelVideoId;
    private volatile long writtenBytes;
    private volatile long totalBytes;
    private volatile int latestStartId;
    private volatile boolean destroyed;
    private long lastNotifyMs;
    private long lastStoreProgressMs;

    // ------------------------------------------------------------ public API

    public static void start(Context context, Track track) {
        enqueue(context, track);
    }

    public static void enqueue(Context context, Track track) {
        if (context == null || track == null || track.videoId == null
                || track.videoId.isEmpty()) {
            return;
        }
        Intent intent = new Intent(context, DownloadService.class)
                .setAction(ACTION_ENQUEUE)
                .putExtra(EXTRA_VIDEO_ID, track.videoId)
                .putExtra(EXTRA_TITLE, track.title)
                .putExtra(EXTRA_AUTHOR, track.author)
                .putExtra(EXTRA_ALBUM, track.album)
                .putExtra(EXTRA_DURATION, track.durationText)
                .putExtra(EXTRA_THUMB, track.thumbnailUrl);
        send(context, intent);
    }

    public static void pause(Context context, String videoId) {
        if (context == null || videoId == null) {
            return;
        }
        send(context, new Intent(context, DownloadService.class)
                .setAction(ACTION_PAUSE).putExtra(EXTRA_VIDEO_ID, videoId));
    }

    public static void resume(Context context, String videoId) {
        if (context == null || videoId == null) {
            return;
        }
        send(context, new Intent(context, DownloadService.class)
                .setAction(ACTION_RESUME).putExtra(EXTRA_VIDEO_ID, videoId));
    }

    public static void cancel(Context context, String videoId) {
        if (context == null || videoId == null) {
            return;
        }
        send(context, new Intent(context, DownloadService.class)
                .setAction(ACTION_CANCEL).putExtra(EXTRA_VIDEO_ID, videoId));
    }

    public static void pauseAll(Context context) {
        if (context != null) {
            send(context, new Intent(context, DownloadService.class)
                    .setAction(ACTION_PAUSE_ALL));
        }
    }

    public static void resumeAll(Context context) {
        if (context != null) {
            send(context, new Intent(context, DownloadService.class)
                    .setAction(ACTION_RESUME_ALL));
        }
    }

    public static void cancelAll(Context context) {
        if (context != null) {
            send(context, new Intent(context, DownloadService.class)
                    .setAction(ACTION_CANCEL_ALL));
        }
    }

    public static List<DownloadJob> jobs() {
        return QUEUE.downloadJobs();
    }

    private static void send(Context context, Intent intent) {
        try {
            context.startForegroundService(intent);
        } catch (RuntimeException e) {
            Log.w(TAG, "cannot start download service: " + e);
        }
    }

    // --------------------------------------------------------------- lifecycle

    @Override
    public void onCreate() {
        super.onCreate();
        AppWiring.init(this);
        store = QUEUE;
        createChannel();
        deleteUnresumableStaging();
    }

    /**
     * The queue is in-memory, so after a process death nothing references the
     * staging files. SABR and remux staging can never be resumed and only
     * waste space; the direct-download .part is kept because Range resume
     * reuses it when the same track is downloaded again.
     */
    private void deleteUnresumableStaging() {
        File[] files = new File(getFilesDir(), "downloads").listFiles();
        if (files == null) {
            return;
        }
        for (File file : files) {
            String name = file.getName();
            if (name.endsWith(".part.part") || name.endsWith(".tagged")) {
                //noinspection ResultOfMethodCallIgnored
                file.delete();
            }
        }
    }

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        if (store == null) {
            store = QUEUE;
        }
        if (destroyed) {
            // A late start after onDestroy must create a fresh service instance;
            // Android will call onCreate again if needed.
            stopSelf();
            return START_NOT_STICKY;
        }
        latestStartId = startId;
        String action = intent != null && intent.getAction() != null
                ? intent.getAction() : ACTION_PROCESS;
        String videoId = intent != null ? intent.getStringExtra(EXTRA_VIDEO_ID) : null;
        // Every startForegroundService call must enter foreground promptly.
        ensureForeground(notification(getString(com.ylight.app.R.string.download_notification_title),
                null));

        if (ACTION_ENQUEUE.equals(action)) {
            if (videoId == null || videoId.isEmpty()) {
                stopIfIdle();
                return START_NOT_STICKY;
            }
            String title = intent.getStringExtra(EXTRA_TITLE);
            String author = intent.getStringExtra(EXTRA_AUTHOR);
            String album = intent.getStringExtra(EXTRA_ALBUM);
            String duration = intent.getStringExtra(EXTRA_DURATION);
            String thumb = intent.getStringExtra(EXTRA_THUMB);
            if (!PublicDownloads.canUsePublicFolder(this)) {
                stopForeground(true);
                notifyFailed(title != null ? title
                                : getString(com.ylight.app.R.string.download_no_access_title),
                        new IOException(getString(
                                com.ylight.app.R.string.download_no_access_error)));
                stopSelf();
                return START_NOT_STICKY;
            }
            synchronized (lock) {
                DownloadJob existing = store.findDownloadJob(videoId);
                if (existing != null && (existing.state == DownloadJob.STATE_RUNNING
                        || existing.state == DownloadJob.STATE_QUEUED)) {
                    title = existing.title;
                } else if (existing != null && existing.state == DownloadJob.STATE_PAUSED) {
                    store.requeueDownloadJob(existing.id);
                    title = existing.title;
                } else {
                    store.enqueueDownloadJob(new DownloadJob(videoId, title, author,
                            album, duration, thumb, System.currentTimeMillis()));
                }
                ensureWorkerLocked();
            }
            if (title != null) {
                NotificationManager manager =
                        (NotificationManager) getSystemService(NOTIFICATION_SERVICE);
                manager.notify(NOTIFICATION_ID, notification(
                        getString(com.ylight.app.R.string.download_notification_title),
                        title));
            }
            return START_NOT_STICKY;
        }

        if (ACTION_PAUSE.equals(action)) {
            pauseOne(videoId);
        } else if (ACTION_RESUME.equals(action)) {
            resumeOne(videoId);
        } else if (ACTION_CANCEL.equals(action)) {
            cancelOne(videoId);
        } else if (ACTION_PAUSE_ALL.equals(action)) {
            pauseAllJobs();
        } else if (ACTION_RESUME_ALL.equals(action)) {
            resumeAllJobs();
        } else if (ACTION_CANCEL_ALL.equals(action)) {
            cancelAllJobs();
        } else {
            synchronized (lock) {
                ensureWorkerLocked();
            }
        }
        stopIfIdle();
        return START_NOT_STICKY;
    }

    @Override
    public void onDestroy() {
        destroyed = true;
        executor.shutdownNow();
        // Keep unfinished jobs in the static queue if the process stays alive:
        // their partial files are still valid for a later resume.
        for (DownloadJob job : store.downloadJobs()) {
            if (job.state == DownloadJob.STATE_RUNNING) {
                store.setDownloadJobState(job.id, DownloadJob.STATE_PAUSED, null);
            }
        }
        super.onDestroy();
    }

    // ------------------------------------------------------------- operations

    private void pauseOne(String videoId) {
        if (videoId == null || videoId.isEmpty()) {
            return;
        }
        synchronized (lock) {
            DownloadJob job = store.findDownloadJob(videoId);
            if (job == null) {
                return;
            }
            if (job.state == DownloadJob.STATE_RUNNING
                    || (current != null && videoId.equals(current.videoId))) {
                pauseVideoId = videoId;
            } else if (job.state == DownloadJob.STATE_QUEUED) {
                store.setDownloadJobState(job.id, DownloadJob.STATE_PAUSED, null);
            }
        }
    }

    private void resumeOne(String videoId) {
        if (videoId == null || videoId.isEmpty()) {
            return;
        }
        String title = null;
        synchronized (lock) {
            DownloadJob job = store.findDownloadJob(videoId);
            if (job != null && (job.state == DownloadJob.STATE_PAUSED
                    || job.state == DownloadJob.STATE_FAILED)) {
                store.requeueDownloadJob(job.id);
                title = job.title;
            }
            ensureWorkerLocked();
        }
        if (title != null) {
            ((NotificationManager) getSystemService(NOTIFICATION_SERVICE))
                    .notify(NOTIFICATION_ID, notification(
                            getString(com.ylight.app.R.string.download_notification_title),
                            title));
        }
    }

    private void cancelOne(String videoId) {
        if (videoId == null || videoId.isEmpty()) {
            return;
        }
        boolean deleteNow = false;
        synchronized (lock) {
            DownloadJob job = store.findDownloadJob(videoId);
            if (job == null) {
                return;
            }
            if (job.state == DownloadJob.STATE_RUNNING
                    || (current != null && videoId.equals(current.videoId))) {
                cancelVideoId = videoId;
            } else {
                store.removeDownloadJob(job.id);
                deleteNow = true;
            }
        }
        if (deleteNow) {
            deletePartials(videoId);
        }
    }

    private void pauseAllJobs() {
        synchronized (lock) {
            store.pauseQueuedDownloadJobs();
            DownloadJob cur = current;
            if (cur != null) {
                pauseVideoId = cur.videoId;
            }
        }
        stopIfIdle();
    }

    private void resumeAllJobs() {
        synchronized (lock) {
            for (DownloadJob job : store.downloadJobs()) {
                if (job.state == DownloadJob.STATE_PAUSED
                        || job.state == DownloadJob.STATE_FAILED) {
                    store.requeueDownloadJob(job.id);
                }
            }
            ensureWorkerLocked();
        }
    }

    private void cancelAllJobs() {
        List<String> stale = new ArrayList<String>();
        synchronized (lock) {
            DownloadJob cur = current;
            if (cur != null) {
                cancelVideoId = cur.videoId;
            }
            for (DownloadJob job : store.downloadJobs()) {
                if (cur == null || !job.videoId.equals(cur.videoId)) {
                    stale.add(job.videoId);
                }
            }
            store.clearDownloadJobs();
        }
        for (String id : stale) {
            deletePartials(id);
        }
        stopIfIdle();
    }

    private void stopIfIdle() {
        boolean idle;
        synchronized (lock) {
            idle = !running && current == null && store.nextQueuedDownloadJob() == null;
        }
        if (idle) {
            stopForeground(true);
            stopSelf();
        }
    }

    // ----------------------------------------------------------------- worker

    private void ensureWorkerLocked() {
        if (running) {
            return;
        }
        if (store.nextQueuedDownloadJob() == null) {
            return;
        }
        running = true;
        executor.execute(new Runnable() {
            @Override
            public void run() {
                workerLoop();
            }
        });
    }

    private void workerLoop() {
        String lastCompletedTitle = null;
        try {
            while (true) {
                DownloadJob job;
                synchronized (lock) {
                    job = store.nextQueuedDownloadJob();
                    if (job == null) {
                        break;
                    }
                    current = job;
                    pauseVideoId = null;
                    cancelVideoId = null;
                    writtenBytes = job.writtenBytes;
                    totalBytes = job.totalBytes;
                    store.setDownloadJobState(job.id, DownloadJob.STATE_RUNNING, null);
                }
                ensureForeground(progressNotification());
                lastCompletedTitle = null;
                try {
                    download(job);
                    store.removeDownloadJob(job.id);
                    lastCompletedTitle = job.title;
                } catch (IOException e) {
                    boolean wasCancelled = job.videoId.equals(cancelVideoId);
                    boolean wasPaused = job.videoId.equals(pauseVideoId);
                    if (wasCancelled) {
                        deletePartials(job.videoId);
                        store.removeDownloadJob(job.id);
                    } else if (wasPaused) {
                        store.setDownloadJobState(job.id,
                                DownloadJob.STATE_PAUSED, null);
                    } else {
                        Log.w(TAG, "download failed " + job.videoId + ": " + e);
                        store.setDownloadJobState(job.id,
                                DownloadJob.STATE_FAILED, e.getMessage());
                        notifyFailed(job.title, e);
                    }
                } finally {
                    synchronized (lock) {
                        current = null;
                        if (job.videoId.equals(cancelVideoId)) {
                            cancelVideoId = null;
                        }
                        if (job.videoId.equals(pauseVideoId)) {
                            pauseVideoId = null;
                        }
                    }
                }
            }
        } finally {
            boolean restart;
            boolean idle;
            synchronized (lock) {
                running = false;
                idle = store.nextQueuedDownloadJob() == null;
                restart = !idle;
                if (restart) {
                    running = true;
                }
            }
            if (restart) {
                executor.execute(new Runnable() {
                    @Override
                    public void run() {
                        workerLoop();
                    }
                });
            } else if (idle) {
                stopForeground(true);
                if (lastCompletedTitle != null) {
                    notifyDone(lastCompletedTitle);
                }
                stopSelfResult(latestStartId);
            }
        }
    }

    // --------------------------------------------------------------- download

    private void download(DownloadJob job) throws IOException {
        AppWiring.init(this);
        if (!PublicDownloads.canUsePublicFolder(this)) {
            throw new IOException(getString(
                    com.ylight.app.R.string.download_no_access_error));
        }
        StreamInfo info = YtMusic.resolveDownload(job.videoId);
        boolean hasDirect = info != null && info.url != null && !info.url.isEmpty();
        boolean hasSabr = info != null && info.sabr != null;
        if (!hasDirect && !hasSabr) {
            throw new IOException("no downloadable stream");
        }
        com.ylight.app.remux.DownloadFormat format =
                com.ylight.app.remux.DownloadFormat.of(info.mimeType);
        LyricsPrefetch lyricsPrefetch = format.remux ? startLyricsPrefetch(job) : null;
        String extension = format.extension;
        String storageMime = format.storageMime;
        File dir = new File(getFilesDir(), "downloads");
        if (!dir.exists() && !dir.mkdirs()) {
            throw new IOException("cannot create downloads dir");
        }
        File target = new File(dir, job.videoId + "." + extension);
        File part = new File(dir, job.videoId + "." + extension + ".part");
        // Other-format partials cannot be resumed for this container.
        File[] existingParts = dir.listFiles();
        if (existingParts != null) {
            for (File file : existingParts) {
                String name = file.getName();
                if (!file.equals(part) && name.startsWith(job.videoId + ".")
                        && (name.endsWith(".part") || name.endsWith(".tagged"))) {
                    //noinspection ResultOfMethodCallIgnored
                    file.delete();
                }
            }
        }
        lastStoreProgressMs = 0L;
        if (isPauseOrCancelRequested(job.videoId)) {
            throw new IOException("cancelled");
        }
        MediaDownloader.download(info, part, new MediaDownloader.Listener() {
            @Override
            public void onProgress(long written, long total) {
                writtenBytes = written;
                totalBytes = total;
                long now = SystemClock.elapsedRealtime();
                if (now - lastStoreProgressMs >= 500 || (total > 0 && written >= total)) {
                    lastStoreProgressMs = now;
                    store.updateDownloadJobProgress(job.id, written, total);
                }
                notifyProgress(false);
            }

            @Override
            public boolean isCancelled() {
                return isPauseOrCancelRequested(job.videoId);
            }
        });
        if (isPauseOrCancelRequested(job.videoId)) {
            throw new IOException("cancelled");
        }
        if (part.length() <= 0) {
            throw new IOException("empty download");
        }
        if (target.exists() && !target.delete()) {
            Log.w(TAG, "cannot replace " + target);
        }

        // Remux only the container: embed tags + cover, keep audio bytes as-is.
        File source = part;
        RemuxMetadata metadata = null;
        if (format.remux) {
            String lyrics = lyricsPrefetch != null && lyricsPrefetch.done
                    ? lyricsPrefetch.text : null;
            metadata = new RemuxMetadata(
                    job.title, job.author, job.album, CoverArt.fetch(job.videoId),
                    false, job.videoId, lyrics);
        }
        File tagged = TaggedCopy.remux(part,
                new File(dir, job.videoId + "." + extension + ".tagged"),
                info.mimeType, metadata);
        if (tagged != null) {
            source = tagged;
        }
        if (!ContainerValidator.isPlayable(source, format.storageMime)) {
            Log.w(TAG, "download validation failed for " + job.videoId);
            if (source != part) {
                //noinspection ResultOfMethodCallIgnored
                source.delete();
                if (ContainerValidator.isPlayable(part, format.storageMime)) {
                    source = part;
                } else {
                    //noinspection ResultOfMethodCallIgnored
                    part.delete();
                    throw new IOException("downloaded file failed validation");
                }
            } else {
                //noinspection ResultOfMethodCallIgnored
                part.delete();
                throw new IOException("downloaded file failed validation");
            }
        }
        if (isPauseOrCancelRequested(job.videoId)) {
            throw new IOException("cancelled");
        }
        if (!source.renameTo(target)) {
            throw new IOException("cannot finalize " + target);
        }
        if (source != part) {
            //noinspection ResultOfMethodCallIgnored
            part.delete();
        }
        // A re-download in the other format leaves the old file behind.
        File[] staleFiles = dir.listFiles();
        if (staleFiles != null) {
            for (File stale : staleFiles) {
                String name = stale.getName();
                if (stale.equals(target) || !name.startsWith(job.videoId + ".")) {
                    continue;
                }
                if (!name.equals(job.videoId + "." + extension + ".part")) {
                    //noinspection ResultOfMethodCallIgnored
                    stale.delete();
                }
            }
        }

        // Pinned downloads belong only in the public Music/Gramophone folder.
        // Never leave a hidden internal copy as the final download.
        String finalPath;
        if (!PublicDownloads.canUsePublicFolder(this)) {
            if (!target.delete()) {
                Log.w(TAG, "internal copy kept without public access: " + target);
            }
            throw new IOException(getString(
                    com.ylight.app.R.string.download_no_access_error));
        }
        try {
            PublicDownloads.deleteByName(this, PublicDownloads.displayName(
                    job.author, job.title, job.videoId,
                    otherExtension(extension)));
        } catch (Exception ignored) {
        }
        boolean published = false;
        try {
            published = PublicDownloads.publish(this, target,
                    PublicDownloads.displayName(job.author, job.title,
                            job.videoId, extension),
                    PublicDownloads.mimeForExtension(extension)) != null;
        } catch (Exception e) {
            Log.w(TAG, "public publish failed for " + job.videoId + ": " + e);
        }
        if (!published) {
            if (!target.delete()) {
                Log.w(TAG, "internal copy kept after failed publish: " + target);
            }
            throw new IOException(getString(
                    com.ylight.app.R.string.download_publish_error));
        }
        finalPath = PublicDownloads.publicPath(PublicDownloads.displayName(
                job.author, job.title, job.videoId, extension));
        if (!target.delete()) {
            Log.w(TAG, "internal copy kept after publish: " + target);
        }
        // The pinned file supersedes any automatic-cache copy of this track.
        try {
            com.ylight.app.cache.CacheStore cacheStore =
                    com.ylight.app.cache.CacheProvider.get();
            if (cacheStore != null) {
                com.ylight.app.cache.CacheEntry cached =
                        cacheStore.findEntry(job.videoId);
                if (cached != null && cached.filePath != null) {
                    com.ylight.app.cache.CacheManager.deleteQuiet(
                            new File(cached.filePath));
                }
                cacheStore.removeEntry(job.videoId);
            }
        } catch (Exception ignored) {
        }
        if (AppWiring.downloaded() != null) {
            AppWiring.downloaded().refresh();
        }
        com.ylight.app.cache.CacheManager.notifyChanged();
        long finalSize = new File(finalPath).length();
        store.updateDownloadJobProgress(job.id, finalSize, finalSize);
    }

    private boolean isPauseOrCancelRequested(String videoId) {
        return videoId.equals(pauseVideoId) || videoId.equals(cancelVideoId);
    }

    private static String otherExtension(String extension) {
        return "mka".equals(extension) ? "m4a" : "mka";
    }

    private void deletePartials(String videoId) {
        if (videoId == null) {
            return;
        }
        File dir = new File(getFilesDir(), "downloads");
        File[] files = dir.listFiles();
        if (files == null) {
            return;
        }
        for (File file : files) {
            String name = file.getName();
            if (name.startsWith(videoId + ".")
                    && (name.endsWith(".part") || name.endsWith(".tagged"))) {
                //noinspection ResultOfMethodCallIgnored
                file.delete();
            }
        }
    }

    // ----------------------------------------------------------- notifications

    private void notifyProgress(boolean force) {
        long now = System.currentTimeMillis();
        if (!force && now - lastNotifyMs < 700) {
            return;
        }
        lastNotifyMs = now;
        try {
            ((NotificationManager) getSystemService(NOTIFICATION_SERVICE))
                    .notify(NOTIFICATION_ID, progressNotification());
        } catch (RuntimeException e) {
            Log.w(TAG, "notify failed: " + e);
        }
    }

    /**
     * Lyrics for the download tag (KB-16): prefetched in parallel with the
     * audio download through the shared best-effort resolver. The remux step
     * only uses the text if it is already ready; the download never waits on
     * lyrics (unavailable services are normal).
     */
    private static final class LyricsPrefetch implements Runnable {
        final DownloadJob job;
        final File cacheDir;
        volatile String text;
        volatile boolean done;

        LyricsPrefetch(DownloadJob job, File cacheDir) {
            this.job = job;
            this.cacheDir = cacheDir;
        }

        @Override
        public void run() {
            try {
                com.ylight.app.lyrics.LyricsCache cache =
                        new com.ylight.app.lyrics.LyricsCache(cacheDir);
                com.ylight.app.lyrics.LyricsService.Result result =
                        com.ylight.app.lyrics.LyricsService.shared().lookup(
                                job.videoId, job.title, job.author, cache,
                                AppWiring.lyricsYtmFirst());
                text = resultText(result);
            } catch (Exception e) {
                Log.w(TAG, "lyrics prefetch failed: " + e);
            } finally {
                done = true;
            }
        }
    }

    private LyricsPrefetch startLyricsPrefetch(DownloadJob job) {
        LyricsPrefetch prefetch = new LyricsPrefetch(
                job, new File(getFilesDir(), "lyrics"));
        Thread thread = new Thread(prefetch, "ylight-lyrics-download");
        thread.setDaemon(true);
        thread.start();
        return prefetch;
    }

    private static String resultText(com.ylight.app.lyrics.LyricsService.Result result) {
        if (result.status != com.ylight.app.lyrics.LyricsService.Status.FOUND) {
            return null;
        }
        if (result.document != null && !result.document.isEmpty()) {
            return documentText(result.document);
        }
        if (result.wordLyrics != null && !result.wordLyrics.isEmpty()) {
            StringBuilder out = new StringBuilder();
            for (com.ylight.app.lyrics.WordLyrics.Line line : result.wordLyrics.lines) {
                out.append(line.text()).append('\n');
            }
            String text = out.toString().trim();
            return text.isEmpty() ? null : text;
        }
        return null;
    }

    /** A document as tag text: synced lines as LRC, plain lines as plain text. */
    private static String documentText(com.ylight.app.lyrics.LyricsClient.Document doc) {
        if (doc == null || doc.isEmpty()) {
            return null;
        }
        StringBuilder out = new StringBuilder();
        if (doc.isSynced()) {
            for (com.ylight.app.lyrics.Lyrics line : doc.synced) {
                long ms = line.timeMs;
                long minutes = ms / 60_000L;
                long seconds = (ms % 60_000L) / 1000L;
                long centis = (ms % 1000L) / 10L;
                out.append(String.format(java.util.Locale.US, "[%02d:%02d.%02d]",
                        minutes, seconds, centis)).append(line.text).append('\n');
            }
        } else if (doc.plain != null) {
            for (String line : doc.plain) {
                out.append(line).append('\n');
            }
        }
        String text = out.toString();
        return text.trim().isEmpty() ? null : text;
    }

    private Notification progressNotification() {
        DownloadJob job = current;
        String title = job != null && job.title != null
                ? job.title : getString(com.ylight.app.R.string.download_notification_title);
        Notification.Builder builder = new Notification.Builder(this, CHANNEL_ID)
                .setSmallIcon(com.ylight.app.R.drawable.ic_notif_download)
                .setContentTitle(getString(
                        com.ylight.app.R.string.download_notification_title))
                .setContentText(title)
                .setOngoing(true);
        if (totalBytes > 0) {
            int percent = (int) Math.min(100L, writtenBytes * 100L / totalBytes);
            builder.setProgress(100, percent, false);
        } else {
            builder.setProgress(0, 0, true);
        }
        return builder.build();
    }

    private Notification notification(String text, String title) {
        Notification.Builder builder = new Notification.Builder(this, CHANNEL_ID)
                .setSmallIcon(com.ylight.app.R.drawable.ic_notif_download)
                .setContentTitle(text)
                .setOngoing(true);
        if (title != null) {
            builder.setContentText(title);
        }
        return builder.build();
    }

    private void notifyDone(String title) {
        try {
            NotificationManager manager =
                    (NotificationManager) getSystemService(NOTIFICATION_SERVICE);
            manager.notify(NOTIFICATION_ID, new Notification.Builder(this, CHANNEL_ID)
                    .setSmallIcon(com.ylight.app.R.drawable.ic_notif_download_done)
                    .setContentTitle(getString(com.ylight.app.R.string.download_done))
                    .setContentText(title)
                    .setAutoCancel(true)
                    .build());
        } catch (RuntimeException ignored) {
        }
    }

    private void notifyFailed(String title, Exception error) {
        try {
            NotificationManager manager =
                    (NotificationManager) getSystemService(NOTIFICATION_SERVICE);
            manager.notify(NOTIFICATION_ID, new Notification.Builder(this, CHANNEL_ID)
                    .setSmallIcon(com.ylight.app.R.drawable.ic_notif_error)
                    .setContentTitle(getString(com.ylight.app.R.string.download_failed))
                    .setContentText(title + (error != null && error.getMessage() != null
                            ? ": " + error.getMessage() : ""))
                    .setAutoCancel(true)
                    .build());
        } catch (RuntimeException ignored) {
        }
    }

    private void ensureForeground(Notification notification) {
        try {
            startForeground(NOTIFICATION_ID, notification);
        } catch (RuntimeException e) {
            Log.w(TAG, "startForeground failed: " + e);
        }
    }

    private void createChannel() {
        NotificationManager manager =
                (NotificationManager) getSystemService(NOTIFICATION_SERVICE);
        if (Build.VERSION.SDK_INT >= 26
                && manager.getNotificationChannel(CHANNEL_ID) == null) {
            manager.createNotificationChannel(new NotificationChannel(
                    CHANNEL_ID,
                    getString(com.ylight.app.R.string.download_channel),
                    NotificationManager.IMPORTANCE_LOW));
        }
    }

    @Override
    public IBinder onBind(Intent intent) {
        return null;
    }
}
