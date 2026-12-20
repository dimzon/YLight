package com.ylight.app.player;

import android.Manifest;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.MediaStore;
import android.util.Log;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/**
 * Publishes pinned downloads to the public Music/Gramophone folder so the
 * files are visible to file managers and other players. Single-copy model:
 * this public file IS the download and is discovered by the downloaded-files
 * scan, so removing the file externally simply makes the track not-downloaded
 * again. On Android 10+ publishing goes through MediaStore; on API 26-28 it
 * writes directly to the public folder with storage permission.
 * The automatic cache is never published: it is a volume-limited LRU store.
 */
public final class PublicDownloads {

    private static final String TAG = "PublicDownloads";
    public static final String RELATIVE_PATH =
            Environment.DIRECTORY_MUSIC + "/Gramophone";

    private PublicDownloads() {
    }

    /** "Artist - Title [videoId].ext", filesystem-safe and length-capped. */
    public static String displayName(String artist, String title,
                                     String videoId, String extension) {
        String a = clean(artist);
        String t = clean(title);
        String base;
        if (!a.isEmpty() && !t.isEmpty()) {
            base = a + " - " + t;
        } else if (!t.isEmpty()) {
            base = t;
        } else if (!a.isEmpty()) {
            base = a;
        } else {
            base = videoId != null ? videoId : "track";
        }
        String suffix = " [" + videoId + "]";
        int maxBase = 160 - suffix.length() - extension.length() - 1;
        if (maxBase < 20) {
            maxBase = 20;
        }
        if (base.length() > maxBase) {
            base = base.substring(0, maxBase).trim();
        }
        return base + suffix + "." + extension;
    }

    private static String clean(String s) {
        if (s == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder(s.length());
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c < 0x20 || "/\\:*?\"<>|".indexOf(c) >= 0) {
                sb.append(' ');
            } else {
                sb.append(c);
            }
        }
        String out = sb.toString().replaceAll("\\s+", " ").trim();
        while (out.endsWith(".")) {
            out = out.substring(0, out.length() - 1).trim();
        }
        return out;
    }

    public static String mimeForExtension(String extension) {
        if ("mka".equals(extension)) {
            return "audio/x-matroska";
        }
        if ("webm".equals(extension)) {
            return "audio/webm";
        }
        return "audio/mp4";
    }

    /**
     * Direct access to the public Music/Gramophone folder needs all-files
     * access on Android 11+ and storage permission on Android 8-9. Without it
     * downloads are refused with a prompt, never kept in a hidden internal
     * copy.
     */
    public static boolean canUsePublicFolder(Context context) {
        if (Build.VERSION.SDK_INT >= 30) {
            return Environment.isExternalStorageManager();
        }
        if (Build.VERSION.SDK_INT == 29) {
            return true;
        }
        return context != null && context.checkSelfPermission(
                Manifest.permission.WRITE_EXTERNAL_STORAGE)
                == PackageManager.PERMISSION_GRANTED;
    }

    private static File publicDir() {
        return new File(Environment.getExternalStorageDirectory(), RELATIVE_PATH);
    }

    /** Absolute public path for a published display name. */
    public static String publicPath(String displayName) {
        return new File(Environment.getExternalStorageDirectory(),
                RELATIVE_PATH + "/" + displayName).getPath();
    }

    /** Copies {@code source} into Music/Gramophone. Returns the media Uri. */
    public static Uri publish(Context context, File source,
                              String displayName, String mime) {
        if (context == null || source == null || displayName == null
                || !canUsePublicFolder(context)) {
            return null;
        }
        if (Build.VERSION.SDK_INT < 29) {
            return publishLegacy(context, source, displayName, mime);
        }
        ContentResolver resolver = context.getContentResolver();
        // Replace semantics: a re-download must not spawn "(1)" duplicates.
        deleteByName(context, displayName);
        ContentValues values = new ContentValues();
        values.put(MediaStore.Audio.Media.DISPLAY_NAME, displayName);
        values.put(MediaStore.Audio.Media.MIME_TYPE, mime);
        values.put(MediaStore.Audio.Media.RELATIVE_PATH, RELATIVE_PATH);
        values.put(MediaStore.Audio.Media.IS_PENDING, 1);
        Uri uri = null;
        try {
            uri = resolver.insert(
                    MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, values);
            if (uri == null) {
                Log.w(TAG, "publish insert returned null for " + displayName);
                return null;
            }
            try (OutputStream out = resolver.openOutputStream(uri);
                 InputStream in = new FileInputStream(source)) {
                if (out == null) {
                    throw new IOException("no output stream for " + uri);
                }
                byte[] buffer = new byte[64 * 1024];
                int read;
                while ((read = in.read(buffer)) != -1) {
                    out.write(buffer, 0, read);
                }
            }
            values.clear();
            values.put(MediaStore.Audio.Media.IS_PENDING, 0);
            resolver.update(uri, values, null, null);
            Log.i(TAG, "published " + displayName + " -> " + uri);
            return uri;
        } catch (Exception e) {
            Log.w(TAG, "publish failed for " + displayName + ": " + e);
            if (uri != null) {
                try {
                    resolver.delete(uri, null, null);
                } catch (Exception ignored) {
                }
            }
            return null;
        }
    }

    /** Android 8-9: direct copy to the public folder with storage permission. */
    private static Uri publishLegacy(Context context, File source,
                                     String displayName, String mime) {
        File dir = publicDir();
        if (!dir.exists() && !dir.mkdirs()) {
            Log.w(TAG, "cannot create " + dir);
            return null;
        }
        File dest = new File(dir, displayName);
        File tmp = new File(dir, displayName + ".tmp");
        if (tmp.exists()) {
            //noinspection ResultOfMethodCallIgnored
            tmp.delete();
        }
        try (InputStream in = new FileInputStream(source);
             OutputStream out = new FileOutputStream(tmp)) {
            byte[] buffer = new byte[64 * 1024];
            int read;
            while ((read = in.read(buffer)) != -1) {
                out.write(buffer, 0, read);
            }
        } catch (Exception e) {
            Log.w(TAG, "publish failed for " + displayName + ": " + e);
            //noinspection ResultOfMethodCallIgnored
            tmp.delete();
            return null;
        }
        if (dest.exists() && !dest.delete()) {
            Log.w(TAG, "cannot replace " + dest);
            //noinspection ResultOfMethodCallIgnored
            tmp.delete();
            return null;
        }
        if (!tmp.renameTo(dest)) {
            Log.w(TAG, "cannot finalize " + dest);
            //noinspection ResultOfMethodCallIgnored
            tmp.delete();
            return null;
        }
        try {
            MediaScannerConnection.scanFile(context,
                    new String[]{dest.getAbsolutePath()},
                    new String[]{mime != null ? mime : "audio/mp4"}, null);
        } catch (Exception ignored) {
        }
        Log.i(TAG, "published " + displayName + " -> " + dest);
        return Uri.fromFile(dest);
    }

    /** MediaStore uri for a published file by its absolute public path. */
    public static Uri uriForPath(Context context, String absolutePath) {
        if (Build.VERSION.SDK_INT < 29 || context == null || absolutePath == null) {
            return null;
        }
        String name = new File(absolutePath).getName();
        try {
            ContentResolver resolver = context.getContentResolver();
            Uri collection = MediaStore.Audio.Media.EXTERNAL_CONTENT_URI;
            try (Cursor cursor = resolver.query(collection,
                    new String[]{MediaStore.Audio.Media._ID,
                            MediaStore.Audio.Media.RELATIVE_PATH},
                    MediaStore.Audio.Media.DISPLAY_NAME + "=?",
                    new String[]{name}, null)) {
                if (cursor == null) {
                    return null;
                }
                while (cursor.moveToNext()) {
                    String rel = cursor.getString(1);
                    if (rel == null || rel.contains("Gramophone")) {
                        return collection.buildUpon()
                                .appendPath(Long.toString(cursor.getLong(0)))
                                .build();
                    }
                }
            }
        } catch (Exception e) {
            Log.w(TAG, "uriForPath failed for " + absolutePath + ": " + e);
        }
        return null;
    }

    /** Deletes public copies with this exact display name (own items only). */
    public static void deleteByName(Context context, String displayName) {
        if (context == null || displayName == null) {
            return;
        }
        if (Build.VERSION.SDK_INT < 29) {
            File file = new File(publicDir(), displayName);
            if (file.exists() && !file.delete()) {
                Log.w(TAG, "public delete failed for " + displayName);
            }
            return;
        }
        try {
            ContentResolver resolver = context.getContentResolver();
            Uri collection = MediaStore.Audio.Media.EXTERNAL_CONTENT_URI;
            try (Cursor cursor = resolver.query(collection,
                    new String[]{MediaStore.Audio.Media._ID},
                    MediaStore.Audio.Media.DISPLAY_NAME + "=?",
                    new String[]{displayName}, null)) {
                if (cursor == null) {
                    return;
                }
                while (cursor.moveToNext()) {
                    long id = cursor.getLong(0);
                    Uri item = collection.buildUpon()
                            .appendPath(Long.toString(id)).build();
                    resolver.delete(item, null, null);
                }
            }
        } catch (Exception e) {
            Log.w(TAG, "public delete failed for " + displayName + ": " + e);
        }
    }
}
