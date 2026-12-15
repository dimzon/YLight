package com.ylight.app.update;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Locale;

import com.ylight.app.core.YLog;
import com.ylight.app.net.YouTubeHttp;

import okhttp3.Call;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;

/**
 * Downloads a release APK through the shared {@link YouTubeHttp} stream
 * client (no read timeout; the user's network mode applies, redirects from
 * github.com to the release-asset host are followed by OkHttp), verifies
 * its SHA-256 against the asset digest, and only then moves it into place.
 * A failed or mismatched download never leaves a partial file behind.
 */
public final class UpdateDownloader {

    public interface Progress {
        /** @param done bytes written so far; @param total content length, -1 if unknown */
        void onProgress(long done, long total);
    }

    private volatile Call call;

    /** Aborts an in-flight download; the blocking call surfaces it as IOException. */
    public void cancel() {
        Call active = call;
        if (active != null) {
            active.cancel();
        }
    }

    /**
     * Downloads {@code url} to {@code dest} via a {@code .part} sibling.
     * When {@code expectedSha256} is non-null the file is verified before
     * the rename; a mismatch throws and the partial file is deleted.
     */
    public void download(String url, File dest, String expectedSha256,
                         Progress progress) throws IOException {
        YouTubeHttp http = YouTubeHttp.get();
        YLog.i("Update", "downloading " + url + " networkMode="
                + http.networkMode());
        Request request = new Request.Builder()
                .url(url)
                .header("User-Agent", "YLight-Android")
                .build();
        Call active = http.stream().newCall(request);
        call = active;
        File parent = dest.getParentFile();
        if (parent != null && !parent.exists()) {
            parent.mkdirs();
        }
        File part = new File(dest.getPath() + ".part");
        try {
            Response response = active.execute();
            if (!response.isSuccessful() || response.body() == null) {
                throw new IOException("HTTP " + response.code() + " for " + url);
            }
            ResponseBody body = response.body();
            long total = body.contentLength();
            long done = 0;
            InputStream in = body.byteStream();
            FileOutputStream out = new FileOutputStream(part);
            try {
                byte[] buffer = new byte[8192];
                int read;
                while ((read = in.read(buffer)) != -1) {
                    out.write(buffer, 0, read);
                    done += read;
                    if (progress != null) {
                        progress.onProgress(done, total);
                    }
                }
            } finally {
                out.close();
                in.close();
            }
            response.close();
            if (expectedSha256 != null && !expectedSha256.isEmpty()) {
                String actual = sha256Hex(part);
                if (!actual.equalsIgnoreCase(expectedSha256.trim())) {
                    part.delete();
                    throw new IOException("SHA-256 mismatch for " + dest.getName()
                            + ": expected " + expectedSha256 + ", got " + actual);
                }
                YLog.i("Update", "sha256 verified (" + actual + ")");
            }
            if (dest.exists()) {
                dest.delete();
            }
            if (!part.renameTo(dest)) {
                throw new IOException("cannot move " + part + " to " + dest);
            }
            YLog.i("Update", "downloaded " + dest + " bytes=" + done);
        } catch (IOException e) {
            part.delete();
            throw e;
        } finally {
            call = null;
        }
    }

    public static String sha256Hex(File file) throws IOException {
        MessageDigest digest = newDigest();
        InputStream in = new java.io.FileInputStream(file);
        try {
            byte[] buffer = new byte[8192];
            int read;
            while ((read = in.read(buffer)) != -1) {
                digest.update(buffer, 0, read);
            }
        } finally {
            in.close();
        }
        return toHex(digest.digest());
    }

    public static String sha256Hex(byte[] data) {
        return toHex(newDigest().digest(data));
    }

    private static MessageDigest newDigest() {
        try {
            return MessageDigest.getInstance("SHA-256");
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("SHA-256 unavailable", e);
        }
    }

    private static String toHex(byte[] bytes) {
        StringBuilder out = new StringBuilder(bytes.length * 2);
        for (byte b : bytes) {
            out.append(String.format(Locale.US, "%02x", b & 0xff));
        }
        return out.toString();
    }
}
