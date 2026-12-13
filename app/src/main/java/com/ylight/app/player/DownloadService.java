package com.ylight.app.player;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.IBinder;
import android.util.Log;

import com.ylight.app.AppWiring;
import com.ylight.app.innertube.InnerTube;
import com.ylight.app.innertube.StreamInfo;
import com.ylight.app.innertube.Track;
import com.ylight.app.innertube.YtMusic;
import com.ylight.app.library.LibraryProvider;
import com.ylight.app.library.LibraryRepository;
import com.ylight.app.remux.M4aRemuxer;
import com.ylight.app.remux.RemuxMetadata;
import com.ylight.app.remux.WebmRemuxer;

import java.io.File;
import java.io.IOException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import okhttp3.Request;
import okhttp3.Response;

/**
 * Minimal foreground download service: fetches the original audio bytes
 * (prefers M4A/itag 140, no transcoding) and indexes the file in the library.
 */
public final class DownloadService extends Service {

    private static final String TAG = "DownloadService";
    private static final String CHANNEL_ID = "ylight_downloads";
    private static final int NOTIFICATION_ID = 7;
    private static final String EXTRA_VIDEO_ID = "videoId";
    private static final String EXTRA_TITLE = "title";
    private static final String EXTRA_AUTHOR = "author";
    private static final String EXTRA_THUMB = "thumb";

    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    private volatile int latestStartId;

    public static void start(Context context, Track track) {
        Intent intent = new Intent(context, DownloadService.class);
        intent.putExtra(EXTRA_VIDEO_ID, track.videoId);
        intent.putExtra(EXTRA_TITLE, track.title);
        intent.putExtra(EXTRA_AUTHOR, track.author);
        intent.putExtra(EXTRA_THUMB, track.thumbnailUrl);
        context.startForegroundService(intent);
    }

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        final String videoId = intent != null ? intent.getStringExtra(EXTRA_VIDEO_ID) : null;
        final String title = intent != null ? intent.getStringExtra(EXTRA_TITLE) : null;
        final String author = intent != null ? intent.getStringExtra(EXTRA_AUTHOR) : null;
        final String thumb = intent != null ? intent.getStringExtra(EXTRA_THUMB) : null;
        if (videoId == null || videoId.isEmpty()) {
            stopSelf();
            return START_NOT_STICKY;
        }

        latestStartId = startId;
        createChannel();
        startForeground(NOTIFICATION_ID, notification(
                getString(com.ylight.app.R.string.download_notification_title), title));

        executor.execute(new Runnable() {
            @Override
            public void run() {
                try {
                    download(videoId, title, author, thumb);
                    notifyDone(title);
                } catch (Exception e) {
                    android.util.Log.w(TAG, "download failed " + videoId + ": " + e);
                    notifyFailed(title, e);
                } finally {
                    // A newer start may already be queued on the executor:
                    // stopping now would let onDestroy's shutdownNow kill it.
                    if (startId == latestStartId) {
                        stopForeground(true);
                        stopSelf();
                    }
                }
            }
        });
        return START_NOT_STICKY;
    }

    private void download(String videoId, String title, String author, String thumb)
            throws IOException {
        AppWiring.init(this);
        StreamInfo info = YtMusic.resolveDownload(videoId);
        boolean hasDirect = info != null && info.url != null && !info.url.isEmpty();
        boolean hasSabr = info != null && info.sabr != null;
        if (!hasDirect && !hasSabr) {
            throw new IOException("no downloadable stream");
        }
        com.ylight.app.remux.DownloadFormat format =
                com.ylight.app.remux.DownloadFormat.of(info.mimeType);
        String extension = format.extension;
        String storageMime = format.storageMime;
        File dir = new File(getFilesDir(), "downloads");
        if (!dir.exists() && !dir.mkdirs()) {
            throw new IOException("cannot create downloads dir");
        }
        File target = new File(dir, videoId + "." + extension);
        File part = new File(dir, videoId + "." + extension + ".part");

        MediaDownloader.download(info, part, new MediaDownloader.Listener() {
            @Override
            public void onProgress(long written, long total) {
                updateProgress(title, written, total);
            }

            @Override
            public boolean isCancelled() {
                return false;
            }
        });
        if (target.exists() && !target.delete()) {
            android.util.Log.w(TAG, "cannot replace " + target);
        }

        // Remux only the container: embed tags + cover, keep audio bytes as-is.
        File source = part;
        if (format.remux) {
            RemuxMetadata metadata = new RemuxMetadata(
                    title, author, null, fetchCover(videoId), false, videoId);
            if (!metadata.isEmpty()) {
                File tagged = new File(dir, videoId + "." + extension + ".tagged");
                try {
                    if (format.webm) {
                        WebmRemuxer.remux(part, tagged, metadata);
                    } else {
                        M4aRemuxer.remux(part, tagged, metadata);
                    }
                    source = tagged;
                } catch (Exception e) {
                    android.util.Log.w(TAG, "remux failed, keeping original: " + e);
                    tagged.delete();
                }
            }
        }
        if (!ContainerValidator.isPlayable(source, format.storageMime)) {
            android.util.Log.w(TAG, "download validation failed for " + videoId);
            if (source != part) {
                source.delete();
                if (ContainerValidator.isPlayable(part, format.storageMime)) {
                    source = part;
                } else {
                    part.delete();
                    throw new IOException("downloaded file failed validation");
                }
            } else {
                part.delete();
                throw new IOException("downloaded file failed validation");
            }
        }
        if (!source.renameTo(target)) {
            throw new IOException("cannot finalize " + target);
        }
        if (source != part) {
            part.delete();
        }
        // A re-download in the other format leaves the old file behind.
        for (File stale : dir.listFiles()) {
            String name = stale.getName();
            if (stale.equals(target) || !name.startsWith(videoId + ".")) {
                continue;
            }
            if (!name.equals(videoId + "." + extension + ".part")) {
                stale.delete();
            }
        }

        // Single-copy model: the public Music/Gramophone file IS the
        // download. The library index stores its path, and playback checks
        // file presence - a deleted public file simply stops counting as
        // downloaded. The internal file above is only download/remux staging.
        try {
            PublicDownloads.deleteByName(this, PublicDownloads.displayName(
                    author, title, videoId, otherExtension(extension)));
        } catch (Exception ignored) {
        }
        String finalPath = target.getPath();
        boolean published = false;
        try {
            published = PublicDownloads.publish(this, target,
                    PublicDownloads.displayName(author, title, videoId, extension),
                    PublicDownloads.mimeForExtension(extension)) != null;
        } catch (Exception e) {
            android.util.Log.w(TAG, "public publish failed for " + videoId + ": " + e);
        }
        if (published) {
            finalPath = PublicDownloads.publicPath(
                    PublicDownloads.displayName(author, title, videoId, extension));
            if (!target.delete()) {
                android.util.Log.w(TAG, "internal copy kept after publish: " + target);
            }
        }
        LibraryRepository repository = LibraryProvider.get();
        if (repository != null) {
            repository.markDownloaded(new LibraryRepository.Item(
                    videoId, title, author, null, thumb,
                    finalPath, storageMime, System.currentTimeMillis()));
        }
        // The pinned file supersedes any automatic-cache copy of this track:
        // drop the cache entry so the same bytes do not sit in three places.
        try {
            com.ylight.app.cache.CacheStore cacheStore =
                    com.ylight.app.cache.CacheProvider.get();
            if (cacheStore != null) {
                com.ylight.app.cache.CacheEntry cached =
                        cacheStore.findEntry(videoId);
                if (cached != null && cached.filePath != null) {
                    com.ylight.app.cache.CacheManager.deleteQuiet(
                            new File(cached.filePath));
                }
                cacheStore.removeEntry(videoId);
            }
        } catch (Exception ignored) {
        }
    }

    private static String otherExtension(String extension) {
        return "mka".equals(extension) ? "m4a" : "mka";
    }

    /** JPEG cover for tag embedding; null when unavailable or not a JPEG. */
    private byte[] fetchCover(String videoId) {
        Request request = new Request.Builder()
                .url("https://i.ytimg.com/vi/" + videoId + "/hqdefault.jpg")
                .build();
        try {
            Response response = InnerTube.plainClient().newCall(request).execute();
            try {
                if (!response.isSuccessful() || response.body() == null) {
                    return null;
                }
                if (response.body().contentLength() > 512 * 1024) {
                    return null;
                }
                byte[] data = response.body().bytes();
                if (data.length < 2 || (data[0] & 0xFF) != 0xFF
                        || (data[1] & 0xFF) != 0xD8) {
                    return null;
                }
                return data;
            } finally {
                response.close();
            }
        } catch (Exception e) {
            android.util.Log.w(TAG, "cover fetch failed: " + e);
            return null;
        }
    }

    private void updateProgress(String title, long written, long total) {
        if (total <= 0) {
            return;
        }
        int percent = (int) (written * 100 / total);
        NotificationManager manager =
                (NotificationManager) getSystemService(NOTIFICATION_SERVICE);
        manager.notify(NOTIFICATION_ID, notification(
                getString(com.ylight.app.R.string.download_notification_progress, percent),
                title));
    }

    private void notifyDone(String title) {
        NotificationManager manager =
                (NotificationManager) getSystemService(NOTIFICATION_SERVICE);
        manager.notify(NOTIFICATION_ID, new Notification.Builder(this, CHANNEL_ID)
                .setSmallIcon(android.R.drawable.stat_sys_download_done)
                .setContentTitle(getString(com.ylight.app.R.string.download_done))
                .setContentText(title)
                .setAutoCancel(true)
                .build());
    }

    private void notifyFailed(String title, Exception error) {
        NotificationManager manager =
                (NotificationManager) getSystemService(NOTIFICATION_SERVICE);
        manager.notify(NOTIFICATION_ID, new Notification.Builder(this, CHANNEL_ID)
                .setSmallIcon(android.R.drawable.stat_notify_error)
                .setContentTitle(getString(com.ylight.app.R.string.download_failed))
                .setContentText(title + ": " + error.getMessage())
                .setAutoCancel(true)
                .build());
    }

    private Notification notification(String text, String title) {
        Notification.Builder builder = new Notification.Builder(this, CHANNEL_ID)
                .setSmallIcon(android.R.drawable.stat_sys_download)
                .setContentTitle(text)
                .setOngoing(true);
        if (title != null) {
            builder.setContentText(title);
        }
        return builder.build();
    }

    private void createChannel() {
        NotificationManager manager =
                (NotificationManager) getSystemService(NOTIFICATION_SERVICE);
        if (Build.VERSION.SDK_INT >= 26 && manager.getNotificationChannel(CHANNEL_ID) == null) {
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
