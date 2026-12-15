package com.ylight.app.ui;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Handler;
import android.os.Looper;

import com.ylight.app.update.UpdateChecker;
import com.ylight.app.update.UpdateDownloader;

import java.io.File;
import java.io.IOException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * Self-update flow as a controller (LoginController pattern): the view only
 * reacts to events; fetching, comparing and downloading stay in core.
 */
public final class UpdateController {

    public interface Listener {
        void onChecking();

        void onUpToDate(String installedVersion);

        void onUpdateAvailable(UpdateChecker.Release release,
                               String installedVersion);

        void onDownloadStarted();

        /** @param total content length, -1 when unknown */
        void onDownloadProgress(long done, long total);

        void onDownloaded(File apk, UpdateChecker.Release release);

        void onDownloadCancelled();

        void onCheckFailed(String message);

        void onDownloadFailed(String message, String pageUrl);
    }

    private final Context appContext;
    private final ExecutorService io = Executors.newSingleThreadExecutor();
    private final Handler main = new Handler(Looper.getMainLooper());
    private final UpdateDownloader downloader = new UpdateDownloader();
    private volatile boolean busy;
    private volatile boolean cancelled;

    public UpdateController(Context context) {
        appContext = context.getApplicationContext();
    }

    public static String installedVersion(Context context) {
        try {
            return context.getPackageManager()
                    .getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (PackageManager.NameNotFoundException e) {
            return "";
        }
    }

    public boolean isBusy() {
        return busy;
    }

    public void check(final Listener listener) {
        if (busy) {
            return;
        }
        busy = true;
        listener.onChecking();
        io.execute(new Runnable() {
            @Override
            public void run() {
                final String installed = installedVersion(appContext);
                try {
                    final UpdateChecker.Release release =
                            UpdateChecker.fetchLatest();
                    busy = false;
                    main.post(new Runnable() {
                        @Override
                        public void run() {
                            if (UpdateChecker.isNewer(installed,
                                    release.versionName)) {
                                listener.onUpdateAvailable(release, installed);
                            } else {
                                listener.onUpToDate(installed);
                            }
                        }
                    });
                } catch (final Exception e) {
                    busy = false;
                    main.post(new Runnable() {
                        @Override
                        public void run() {
                            listener.onCheckFailed(message(e));
                        }
                    });
                }
            }
        });
    }

    public void download(final UpdateChecker.Release release,
                         final Listener listener) {
        if (busy) {
            return;
        }
        busy = true;
        cancelled = false;
        listener.onDownloadStarted();
        final File dest = new File(updateDir(),
                "YLight-" + release.versionName + ".apk");
        io.execute(new Runnable() {
            @Override
            public void run() {
                try {
                    downloader.download(release.apkUrl, dest,
                            release.apkSha256, new UpdateDownloader.Progress() {
                                private long lastReport;
                                private int lastPercent = -1;

                                @Override
                                public void onProgress(final long done,
                                                         final long total) {
                                    if (total > 0) {
                                        int percent = (int) (done * 100 / total);
                                        if (percent == lastPercent
                                                && done - lastReport < 256 * 1024) {
                                            return;
                                        }
                                        lastPercent = percent;
                                    } else if (done - lastReport < 256 * 1024) {
                                        return;
                                    }
                                    lastReport = done;
                                    main.post(new Runnable() {
                                        @Override
                                        public void run() {
                                            listener.onDownloadProgress(done, total);
                                        }
                                    });
                                }
                            });
                    busy = false;
                    main.post(new Runnable() {
                        @Override
                        public void run() {
                            listener.onDownloaded(dest, release);
                        }
                    });
                } catch (final IOException e) {
                    busy = false;
                    main.post(new Runnable() {
                        @Override
                        public void run() {
                            if (cancelled) {
                                listener.onDownloadCancelled();
                            } else {
                                listener.onDownloadFailed(message(e),
                                        release.htmlUrl);
                            }
                        }
                    });
                }
            }
        });
    }

    public void cancelDownload() {
        cancelled = true;
        downloader.cancel();
    }

    private File updateDir() {
        return new File(appContext.getCacheDir(), "update");
    }

    private static String message(Exception e) {
        return e.getMessage() != null ? e.getMessage() : e.toString();
    }
}
