package com.ylight.app.player;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.IBinder;

import com.ylight.app.AppWiring;
import com.ylight.app.innertube.InnerTube;
import com.ylight.app.innertube.StreamInfo;
import com.ylight.app.innertube.Track;
import com.ylight.app.innertube.YtMusic;
import com.ylight.app.library.LibraryProvider;
import com.ylight.app.library.LibraryRepository;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;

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
                    stopForeground(true);
                    stopSelf();
                }
            }
        });
        return START_NOT_STICKY;
    }

    private void download(String videoId, String title, String author, String thumb)
            throws IOException {
        AppWiring.init(this);
        StreamInfo info = YtMusic.resolveDownload(videoId);
        if (info == null || info.url == null || info.url.isEmpty()) {
            throw new IOException("no direct download url");
        }
        String extension = info.mimeType != null && info.mimeType.contains("webm")
                ? "webm" : "m4a";
        File dir = new File(getFilesDir(), "downloads");
        if (!dir.exists() && !dir.mkdirs()) {
            throw new IOException("cannot create downloads dir");
        }
        File target = new File(dir, videoId + "." + extension);
        File part = new File(dir, videoId + "." + extension + ".part");

        OkHttpClient client = InnerTube.plainClient();
        Request request = new Request.Builder().url(info.url)
                .header("User-Agent", "YLight/0.1")
                .build();
        FileOutputStream out = new FileOutputStream(part);
        try {
            Response response = client.newCall(request).execute();
            try {
                if (!response.isSuccessful() || response.body() == null) {
                    throw new IOException("HTTP " + response.code());
                }
                ResponseBody body = response.body();
                InputStream in = body.byteStream();
                byte[] buffer = new byte[64 * 1024];
                long total = body.contentLength();
                long written = 0;
                int read;
                while ((read = in.read(buffer)) != -1) {
                    out.write(buffer, 0, read);
                    written += read;
                    updateProgress(title, written, total);
                }
            } finally {
                response.close();
            }
        } finally {
            out.close();
        }
        if (target.exists() && !target.delete()) {
            android.util.Log.w(TAG, "cannot replace " + target);
        }
        if (!part.renameTo(target)) {
            throw new IOException("cannot finalize " + target);
        }

        LibraryRepository repository = LibraryProvider.get();
        if (repository != null) {
            repository.markDownloaded(new LibraryRepository.Item(
                    videoId, title, author, null, thumb,
                    target.getPath(), info.mimeType, System.currentTimeMillis()));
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
