package com.ylight.app.cache;

import android.content.Context;
import android.content.Intent;
import android.util.Log;

import com.ylight.app.core.UserSettingsStore;
import com.ylight.app.innertube.Track;
import com.ylight.app.library.LibraryProvider;
import com.ylight.app.library.LibraryRepository;
import com.ylight.app.player.CacheService;

import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/**
 * Automatic audio cache: a volume-limited LRU store filled as tracks are
 * played, plus the persistent download queue that feeds it. Pinned downloads
 * are kept outside it (in Music/Gramophone) and are never evicted from here.
 */
public final class CacheManager {

    private static final String TAG = "CacheManager";
    private static final long MIN_LIMIT = 1024 * 1024;

    private static Context context;
    private static File dir;
    private static final List<WeakReference<Runnable>> listeners =
            new CopyOnWriteArrayList<WeakReference<Runnable>>();
    private static final android.os.Handler MAIN =
            new android.os.Handler(android.os.Looper.getMainLooper());
    private static volatile CacheProgress progress = CacheProgress.idle();

    private CacheManager() {
    }

    /** Registers a UI callback run on the main thread after cache changes. */
    public static void addListener(Runnable listener) {
        if (listener != null) {
            listeners.add(new WeakReference<Runnable>(listener));
        }
    }

    /** Tells visible lists to re-read cached/downloaded badges. */
    public static void notifyChanged() {
        MAIN.post(new Runnable() {
            @Override
            public void run() {
                for (WeakReference<Runnable> ref : listeners) {
                    Runnable listener = ref.get();
                    if (listener == null) {
                        listeners.remove(ref);
                        continue;
                    }
                    try {
                        listener.run();
                    } catch (RuntimeException ignored) {
                    }
                }
            }
        });
    }

    public static void init(Context appContext) {
        context = appContext.getApplicationContext();
        dir = new File(context.getFilesDir(), "cache");
        if (!dir.exists() && !dir.mkdirs()) {
            Log.w(TAG, "cannot create cache dir " + dir);
        }
        // A killed process may leave a write-through recording temp behind.
        File[] temps = dir.listFiles();
        if (temps != null) {
            for (File file : temps) {
                String name = file.getName();
                if (name.contains(".record.") && name.endsWith(".tmp")) {
                    deleteQuiet(file);
                }
            }
        }
        CacheStore store = CacheProvider.get();
        if (store == null) {
            return;
        }
        // Drop index rows whose files disappeared (manual cleanup, failed
        // migration, upgraded app storage).
        for (CacheEntry entry : store.lruEntries()) {
            File file = entry.filePath != null ? new File(entry.filePath) : null;
            if (file == null || !file.exists() || file.length() <= 0) {
                store.removeEntry(entry.videoId);
            }
        }
        boolean pending = false;
        for (CacheJob job : store.jobs()) {
            if (job.state != CacheJob.STATE_FAILED) {
                pending = true;
                break;
            }
        }
        if (pending) {
            // A killed process may leave queued/running jobs behind.
            startService();
        }
    }

    public static File cacheDir() {
        return dir;
    }

    public static boolean isAvailable() {
        return context != null && dir != null && CacheProvider.get() != null
                && UserSettingsStore.get().cacheLimitBytes() >= MIN_LIMIT;
    }

    /** True when automatic caching is allowed and this track needs it. */
    public static boolean shouldAutoCache(Track track) {
        if (track == null || track.videoId == null || track.videoId.isEmpty()
                || !isAvailable()) {
            return false;
        }
        if (!NetworkQuality.isOnline(context)) {
            return false;
        }
        if (!UserSettingsStore.get().autoCacheEnabled()) {
            return false;
        }
        if (NetworkQuality.isCellular(context)
                && !UserSettingsStore.get().cacheOnMobile()) {
            return false;
        }
        if (isPinned(track.videoId)) {
            return false;
        }
        CacheStore store = CacheProvider.get();
        int requested = NetworkQuality.tier(context);
        CacheEntry existing = store.findEntry(track.videoId);
        if (upToDate(existing, requested)) {
            return false;
        }
        for (CacheJob job : store.jobs()) {
            if (track.videoId.equals(job.videoId)
                    && job.state != CacheJob.STATE_FAILED) {
                return false;
            }
        }
        return true;
    }

    /** Queues one track at the current network's quality. */
    public static void enqueueAuto(Track track) {
        if (track == null || track.videoId == null || track.videoId.isEmpty()) {
            return;
        }
        if (!shouldAutoCache(track)) {
            return;
        }
        enqueue(track, NetworkQuality.tier(context), true);
    }

    /** Explicit "cache for offline": ignores the automatic-cache policy. */
    public static boolean enqueueManual(Track track) {
        if (track == null || track.videoId == null || track.videoId.isEmpty()
                || !isAvailable() || !NetworkQuality.isOnline(context)
                || isPinned(track.videoId)) {
            return false;
        }
        int quality = NetworkQuality.tier(context);
        CacheEntry existing = CacheProvider.get().findEntry(track.videoId);
        if (upToDate(existing, quality)) {
            return false;
        }
        enqueue(track, quality, true);
        return true;
    }

    /** Queues a whole playlist/album; returns how many tracks were added. */
    public static int enqueueAll(List<Track> tracks) {
        if (tracks == null || !isAvailable() || !NetworkQuality.isOnline(context)) {
            return 0;
        }
        int quality = NetworkQuality.tier(context);
        int added = 0;
        for (Track track : tracks) {
            if (track == null || track.videoId == null || track.videoId.isEmpty()
                    || isPinned(track.videoId)) {
                continue;
            }
            CacheEntry existing = CacheProvider.get().findEntry(track.videoId);
            if (upToDate(existing, quality)) {
                continue;
            }
            enqueue(track, quality, false);
            added++;
        }
        if (added > 0) {
            startService();
        }
        return added;
    }

    private static void enqueue(Track track, int quality, boolean start) {
        CacheJob job = new CacheJob(0, track.videoId, track.title, track.author,
                track.thumbnailUrl, quality);
        CacheProvider.get().enqueueJob(job);
        if (start) {
            startService();
        }
    }

    private static void startService() {
        if (context == null) {
            return;
        }
        try {
            Intent intent = new Intent(context, CacheService.class)
                    .setAction(CacheService.ACTION_PROCESS);
            context.startForegroundService(intent);
        } catch (RuntimeException e) {
            Log.w(TAG, "cannot start cache service: " + e);
        }
    }

    /** Live progress of the cache worker (also drives in-app indicators). */
    public static CacheProgress progress() {
        return progress;
    }

    /** Called by CacheService when the current job/queue state changes. */
    public static void updateProgress(CacheProgress next) {
        progress = next != null ? next : CacheProgress.idle();
    }

    public static void clearProgress() {
        progress = CacheProgress.idle();
    }

    /** Current automatic-cache queue jobs (queued/running/paused/failed). */
    public static List<CacheJob> jobs() {
        CacheStore store = CacheProvider.get();
        if (store == null) {
            return new ArrayList<CacheJob>();
        }
        List<CacheJob> jobs = new ArrayList<CacheJob>(store.jobs());
        CacheProgress p = progress;
        if (p != null && p.active && !p.paused && p.videoId != null) {
            for (int i = 0; i < jobs.size(); i++) {
                CacheJob job = jobs.get(i);
                if (job.state == CacheJob.STATE_RUNNING
                        && p.videoId.equals(job.videoId)) {
                    jobs.set(i, job.withProgress(p.writtenBytes, p.totalBytes));
                    break;
                }
            }
        }
        return jobs;
    }

    public static void pauseJob(CacheJob job) {
        sendJobAction(CacheService.ACTION_PAUSE_JOB, job);
    }

    public static void resumeJob(CacheJob job) {
        CacheStore store = CacheProvider.get();
        if (store == null || job == null) {
            return;
        }
        store.setJobState(job.id, CacheJob.STATE_QUEUED, null);
        startService();
    }

    public static void cancelJob(CacheJob job) {
        sendJobAction(CacheService.ACTION_CANCEL_JOB, job);
    }

    private static void sendJobAction(String action, CacheJob job) {
        if (context == null || job == null) {
            return;
        }
        try {
            Intent intent = new Intent(context, CacheService.class)
                    .setAction(action)
                    .putExtra("videoId", job.videoId);
            context.startForegroundService(intent);
        } catch (RuntimeException e) {
            Log.w(TAG, "cannot start cache service: " + e);
        }
    }

    /** Removes both container .part files for a cache job. */
    public static void deletePartial(String videoId, int quality) {
        if (videoId == null || dir == null) {
            return;
        }
        deleteQuiet(new File(targetFile(videoId, quality, "audio/mp4").getPath() + ".part"));
        deleteQuiet(new File(targetFile(videoId, quality, "audio/webm").getPath() + ".part"));
    }

    public static boolean isPinned(String videoId) {
        com.ylight.app.download.LocalDownloads downloads =
                com.ylight.app.download.DownloadedProvider.get();
        return downloads != null && downloads.findByVideoId(videoId) != null;
    }

    /** Entry whose cache file is present and non-empty, or null. */
    public static CacheEntry cachedEntry(String videoId) {
        CacheStore store = CacheProvider.get();
        if (store == null || videoId == null) {
            return null;
        }
        CacheEntry entry = store.findEntry(videoId);
        if (entry == null || entry.filePath == null) {
            return null;
        }
        File file = new File(entry.filePath);
        return file.exists() && file.length() > 0 ? entry : null;
    }

    /** Called by the service after a successful download. */
    public static void onEntryAdded(CacheEntry entry) {
        CacheStore store = CacheProvider.get();
        if (store == null) {
            return;
        }
        long limit = UserSettingsStore.get().cacheLimitBytes();
        if (entry.sizeBytes > limit) {
            // A single track above the cap would be evicted immediately.
            deleteQuiet(new File(entry.filePath));
            return;
        }
        // Keep exactly one quality per track.
        CacheEntry old = store.findEntry(entry.videoId);
        if (old != null && old.filePath != null
                && !old.filePath.equals(entry.filePath)) {
            deleteQuiet(new File(old.filePath));
        }
        // The service writes q<quality> names; drop stale copies of the same
        // video left by older attempts.
        File[] files = dir != null ? dir.listFiles() : null;
        if (files != null) {
            for (File file : files) {
                if (file.getName().startsWith(entry.videoId + ".q")
                        && !file.getAbsolutePath().equals(entry.filePath)) {
                    deleteQuiet(file);
                }
            }
        }
        store.putEntry(entry);
        evictIfNeeded();
        notifyChanged();
    }

    /** Enforces the hard volume limit, oldest/least used first. */
    public static void evictIfNeeded() {
        CacheStore store = CacheProvider.get();
        if (store == null) {
            return;
        }
        long limit = UserSettingsStore.get().cacheLimitBytes();
        if (limit < MIN_LIMIT) {
            // Cache disabled: keep what is already there for offline playback;
            // "Clear cache" is the explicit deletion path.
            return;
        }
        long total = store.entryBytes();
        if (total <= limit) {
            return;
        }
        List<CacheEntry> evicted = CachePolicy.selectForEviction(
                store.lruEntries(), limit, 0);
        for (CacheEntry entry : evicted) {
            deleteQuiet(entry.filePath != null ? new File(entry.filePath) : null);
            store.removeEntry(entry.videoId);
        }
        Log.i(TAG, "cache evicted " + evicted.size() + " tracks, now "
                + store.entryBytes() + " bytes");
        if (!evicted.isEmpty()) {
            notifyChanged();
        }
    }

    public static long usageBytes() {
        CacheStore store = CacheProvider.get();
        return store != null ? store.entryBytes() : 0;
    }

    public static void clear() {
        if (context != null) {
            context.stopService(new Intent(context, CacheService.class));
        }
        CacheStore store = CacheProvider.get();
        if (store != null) {
            store.clearJobs();
            clearEntries(store);
        }
        if (dir != null) {
            File[] files = dir.listFiles();
            if (files != null) {
                for (File file : files) {
                    // Partial cache downloads are not indexed; remove them too.
                    deleteQuiet(file);
                }
            }
        }
        notifyChanged();
    }

    private static void clearEntries(CacheStore store) {
        for (CacheEntry entry : new ArrayList<CacheEntry>(store.lruEntries())) {
            deleteQuiet(entry.filePath != null ? new File(entry.filePath) : null);
            store.removeEntry(entry.videoId);
        }
    }

    public static void remove(String videoId) {
        CacheStore store = CacheProvider.get();
        if (store == null) {
            return;
        }
        CacheEntry entry = store.findEntry(videoId);
        if (entry != null) {
            deleteQuiet(entry.filePath != null ? new File(entry.filePath) : null);
            store.removeEntry(videoId);
            notifyChanged();
        }
    }

    public static File targetFile(String videoId, int quality, String mimeType) {
        String extension = "m4a";
        if (mimeType != null && mimeType.contains("webm")) {
            extension = "webm";
        } else if (mimeType != null && mimeType.contains("mp4")) {
            extension = "m4a";
        }
        return new File(dir, videoId + ".q" + quality + "." + extension);
    }

    public static void deleteQuiet(File file) {
        if (file != null && file.exists() && !file.delete()) {
            Log.w(TAG, "cannot delete " + file);
        }
    }

    private static boolean exists(String path) {
        if (path == null) {
            return false;
        }
        File file = new File(path);
        return file.exists() && file.length() > 0;
    }

    /**
     * Existing cache file is usable for this quality and the current format
     * setting. A container change (M4A <-> Opus) makes the old copy stale, so
     * the explicit/manual cache action fetches the format the user asked for.
     */
    private static boolean upToDate(CacheEntry existing, int requestedQuality) {
        return existing != null && exists(existing.filePath)
                && CachePolicy.sufficient(existing.quality, requestedQuality)
                && CachePolicy.matchesFormat(existing,
                        UserSettingsStore.get().downloadFormat());
    }
}
