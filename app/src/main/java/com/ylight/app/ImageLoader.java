package com.ylight.app;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Handler;
import android.os.Looper;
import android.util.LruCache;
import android.widget.ImageView;

import com.ylight.app.innertube.InnerTube;

import java.io.InputStream;
import java.util.Collections;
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
        IO.execute(new Runnable() {
            @Override
            public void run() {
                Bitmap bitmap = fetch(url);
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

    private static Bitmap fetch(String url) {
        Request request = new Request.Builder()
                .url(url)
                .header("User-Agent", "YLight/0.1")
                .build();
        try (Response response = InnerTube.get().execute(request)) {
            if (!response.isSuccessful() || response.body() == null) {
                return null;
            }
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inSampleSize = 2; // thumbnails are ~120-320 px
            InputStream stream = response.body().byteStream();
            return BitmapFactory.decodeStream(stream, null, options);
        } catch (Exception e) {
            return null;
        }
    }
}
