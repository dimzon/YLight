package com.ylight.app;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Handler;
import android.os.Looper;
import android.util.LruCache;
import android.widget.ImageView;

import com.ylight.app.innertube.InnerTube;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import okhttp3.Request;
import okhttp3.Response;

/**
 * Tiny thumbnail loader: memory LruCache + three worker threads + the shared
 * InnerTube client (so the selected network mode applies). No image library
 * in the APK.
 */
public final class ImageLoader {

    // sizeOf() is in KB, so this is a 16 MB bitmap cache.
    private static final LruCache<String, Bitmap> CACHE =
            new LruCache<String, Bitmap>(16 * 1024) {
        @Override
        protected int sizeOf(String key, Bitmap value) {
            return value.getByteCount() / 1024;
        }
    };

    /** On-disk thumbnail store cap (original JPEG bytes, LRU by mtime). */
    private static final long DISK_LIMIT_BYTES = 32L * 1024 * 1024;
    /**
     * Versioned directory: derived cache, recreated from scratch on a schema
     * change so stale/corrupt entries from older builds are never reused.
     */
    private static final String DISK_DIR_NAME = "thumbs_v2";
    private static final String LEGACY_DISK_DIR_NAME = "thumbs";
    private static volatile File diskDir;
    private static final Set<String> LOADING =
            Collections.synchronizedSet(new HashSet<String>());
    private static final ExecutorService IO = Executors.newFixedThreadPool(3);
    private static final Handler MAIN = new Handler(Looper.getMainLooper());

    private ImageLoader() {
    }

    public static void load(final String url, final ImageView view) {
        if (url == null || url.isEmpty()) {
            view.setTag(null);
            view.setImageDrawable(null);
            return;
        }
        Bitmap cached = CACHE.get(url);
        if (cached != null) {
            view.setTag(url);
            view.setImageBitmap(cached);
            return;
        }
        view.setTag(url);
        view.setImageDrawable(null);
        if (!LOADING.add(url)) {
            return;
        }
        ensureDiskDir(view.getContext());
        IO.execute(new Runnable() {
            @Override
            public void run() {
                byte[] bytes = readDisk(url);
                Bitmap bitmap = decode(bytes);
                if (bitmap == null) {
                    bytes = fetchBytes(url);
                    if (bytes != null) {
                        writeDisk(url, bytes);
                        bitmap = decode(bytes);
                    }
                }
                if (bitmap != null) {
                    CACHE.put(url, bitmap);
                }
                LOADING.remove(url);
                if (bitmap == null) {
                    return;
                }
                final Bitmap ready = bitmap;
                MAIN.post(new Runnable() {
                    @Override
                    public void run() {
                        if (url.equals(view.getTag())) {
                            view.setImageBitmap(ready);
                        }
                    }
                });
            }
        });
    }

    /** Synchronous load for worker-thread callers (media artwork); disk cache included. */
    public static Bitmap loadBitmapSync(Context context, String url) {
        if (url == null || url.isEmpty()) {
            return null;
        }
        ensureDiskDir(context);
        Bitmap cached = CACHE.get(url);
        if (cached != null) {
            return cached;
        }
        byte[] bytes = readDisk(url);
        Bitmap bitmap = decode(bytes);
        if (bitmap == null) {
            bytes = fetchBytes(url);
            if (bytes != null) {
                writeDisk(url, bytes);
                bitmap = decode(bytes);
            }
        }
        if (bitmap != null) {
            CACHE.put(url, bitmap);
        }
        return bitmap;
    }

    private static File ensureDiskDir(Context context) {
        File dir = diskDir;
        if (dir != null) {
            return dir;
        }
        synchronized (ImageLoader.class) {
            if (diskDir == null) {
                File base = context != null
                        ? context.getApplicationContext().getCacheDir() : null;
                if (base != null) {
                    deleteRecursively(new File(base, LEGACY_DISK_DIR_NAME));
                    dir = new File(base, DISK_DIR_NAME);
                    if (!dir.exists()) {
                        dir.mkdirs();
                    }
                    diskDir = dir;
                }
            }
            return diskDir;
        }
    }

    private static void deleteRecursively(File file) {
        if (file == null || !file.exists()) {
            return;
        }
        File[] children = file.listFiles();
        if (children != null) {
            for (File child : children) {
                deleteRecursively(child);
            }
        }
        file.delete();
    }

    private static File diskFile(String url) {
        File dir = diskDir;
        if (dir == null) {
            return null;
        }
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hash = digest.digest(url.getBytes(java.nio.charset.StandardCharsets.UTF_8));
            StringBuilder name = new StringBuilder(hash.length * 2);
            for (byte b : hash) {
                name.append(Character.forDigit((b >> 4) & 0xf, 16));
                name.append(Character.forDigit(b & 0xf, 16));
            }
            return new File(dir, name.toString() + ".img");
        } catch (Exception e) {
            return null;
        }
    }

    private static byte[] readDisk(String url) {
        File file = diskFile(url);
        if (file == null || !file.isFile()) {
            return null;
        }
        try (InputStream in = new FileInputStream(file)) {
            ByteArrayOutputStream out = new ByteArrayOutputStream();
            byte[] buffer = new byte[8192];
            int read;
            while ((read = in.read(buffer)) != -1) {
                out.write(buffer, 0, read);
            }
            file.setLastModified(System.currentTimeMillis());
            return out.toByteArray();
        } catch (Exception e) {
            return null;
        }
    }

    private static void writeDisk(String url, byte[] bytes) {
        File file = diskFile(url);
        if (file == null || bytes == null) {
            return;
        }
        // Unique temp per write: loadBitmapSync (main/notification) can race
        // with an IO worker loading the same URL; a shared .tmp path lets one
        // writer rename/delete the other's file.
        File tmp;
        try {
            tmp = File.createTempFile(file.getName() + ".", ".tmp",
                    file.getParentFile());
            try (FileOutputStream out = new FileOutputStream(tmp)) {
                out.write(bytes);
            }
        } catch (Exception e) {
            return;
        }
        if (!tmp.renameTo(file)) {
            tmp.delete();
            return;
        }
        trimDisk();
    }

    private static void trimDisk() {
        File dir = diskDir;
        if (dir == null) {
            return;
        }
        File[] files = dir.listFiles();
        if (files == null || files.length == 0) {
            return;
        }
        long total = 0;
        for (File f : files) {
            total += f.length();
        }
        if (total <= DISK_LIMIT_BYTES) {
            return;
        }
        // Snapshot mtimes before sorting: worker threads touch cached files
        // (readDisk calls setLastModified) while this runs, and a comparator
        // that reads live lastModified() can violate TimSort's contract and
        // crash the process with "Comparison method violates its general contract".
        final long[] mtimes = new long[files.length];
        for (int i = 0; i < files.length; i++) {
            mtimes[i] = files[i].lastModified();
        }
        Integer[] order = new Integer[files.length];
        for (int i = 0; i < order.length; i++) {
            order[i] = i;
        }
        Arrays.sort(order, new Comparator<Integer>() {
            @Override
            public int compare(Integer a, Integer b) {
                return Long.compare(mtimes[a], mtimes[b]);
            }
        });
        for (int idx : order) {
            if (total <= DISK_LIMIT_BYTES) {
                break;
            }
            File f = files[idx];
            long len = f.length();
            if (f.delete()) {
                total -= len;
            }
        }
    }

    private static byte[] fetchBytes(String url) {
        if (url.startsWith(com.ylight.app.player.DownloadedLibrary.COVER_PREFIX)) {
            String path = com.ylight.app.player.DownloadedLibrary.pathFromCoverUrl(url);
            if (path == null) {
                return null;
            }
            try {
                return com.ylight.app.download.LocalMediaTags.read(
                        new File(path), true).cover;
            } catch (Exception e) {
                return null;
            }
        }
        Request request = new Request.Builder()
                .url(url)
                .build();
        try (Response response = InnerTube.get().execute(request)) {
            if (!response.isSuccessful() || response.body() == null) {
                return null;
            }
            return response.body().bytes();
        } catch (Exception e) {
            return null;
        }
    }

    private static Bitmap decode(byte[] bytes) {
        if (bytes == null || bytes.length == 0) {
            return null;
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inSampleSize = 2; // thumbnails are ~120-320 px
        return BitmapFactory.decodeByteArray(bytes, 0, bytes.length, options);
    }
}
