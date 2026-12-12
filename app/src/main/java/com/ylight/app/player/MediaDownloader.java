package com.ylight.app.player;

import com.ylight.app.innertube.InnerTube;
import com.ylight.app.innertube.InnerTubeClients;
import com.ylight.app.innertube.StreamInfo;
import com.ylight.app.sabr.SabrDownloader;
import com.ylight.app.sabr.SabrException;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.TimeUnit;

import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

/**
 * Raw audio download shared by pinned downloads and the automatic cache.
 * Direct URLs resume with Range; SABR buffers the whole track. No transcoding.
 */
public final class MediaDownloader {

    private static final int ATTEMPTS = 3;

    public interface Listener {
        void onProgress(long written, long total);

        /** Also used for a graceful pause: partial files are kept. */
        boolean isCancelled();
    }

    private MediaDownloader() {
    }

    public static void download(StreamInfo info, File part, Listener listener)
            throws IOException {
        if (info == null) {
            throw new IOException("no stream info");
        }
        if (info.sabr != null && (info.url == null || info.url.isEmpty())) {
            try {
                SabrDownloader.download(info.sabr, part,
                        new SabrDownloader.Progress() {
                            @Override
                            public void onProgress(long writtenBytes, long totalBytes) {
                                if (listener != null) {
                                    listener.onProgress(writtenBytes, totalBytes);
                                }
                            }

                            @Override
                            public boolean isCancelled() {
                                return listener != null && listener.isCancelled();
                            }
                        });
            } catch (SabrException e) {
                throw new IOException(e.getMessage(), e);
            }
            if (info.contentLength > 0 && part.length() != info.contentLength) {
                throw new IOException("truncated SABR download: " + part.length()
                        + " of " + info.contentLength);
            }
            return;
        }
        if (info.url == null || info.url.isEmpty()) {
            throw new IOException("no downloadable stream");
        }
        OkHttpClient client = InnerTube.plainClient().newBuilder()
                .readTimeout(60, TimeUnit.SECONDS)
                .build();
        direct(client, info, part, listener);
    }

    private static void direct(OkHttpClient client, StreamInfo info, File part,
                               Listener listener) throws IOException {
        InnerTubeClients.Client source = InnerTubeClients.byKey(info.viaClient);
        String userAgent = source != null && source.userAgent != null
                ? source.userAgent : InnerTubeClients.TVHTML5.userAgent;
        String visitor = InnerTube.get().currentVisitor();
        IOException last = null;
        for (int attempt = 0; attempt < ATTEMPTS; attempt++) {
            if (listener != null && listener.isCancelled()) {
                throw new IOException("cancelled");
            }
            if (attempt > 0) {
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    break;
                }
            }
            try {
                once(client, info.url, part, info.mimeType, userAgent, visitor, listener);
                return;
            } catch (IOException e) {
                last = e;
                if (listener != null && listener.isCancelled()) {
                    throw e;
                }
            }
        }
        throw last != null ? last : new IOException("download failed");
    }

    private static boolean looksLikeContainer(File part, String mimeType) {
        try (java.io.FileInputStream in = new java.io.FileInputStream(part)) {
            byte[] head = new byte[8];
            int n = in.read(head);
            if (n < 8) {
                return false;
            }
            if (mimeType != null && mimeType.contains("webm")) {
                return (head[0] & 0xFF) == 0x1A && (head[1] & 0xFF) == 0x45
                        && (head[2] & 0xFF) == 0xDF && (head[3] & 0xFF) == 0xA3;
            }
            return head[4] == 'f' && head[5] == 't' && head[6] == 'y' && head[7] == 'p';
        } catch (IOException e) {
            return false;
        }
    }

    private static void once(OkHttpClient client, String url, File part, String mimeType,
                             String userAgent, String visitor, Listener listener)
            throws IOException {
        long existing = part.exists() ? part.length() : 0;
        Request.Builder builder = new Request.Builder().url(url)
                .header("User-Agent", userAgent);
        if (visitor != null && !visitor.isEmpty()) {
            // googlevideo URLs are bound to the player session identity.
            builder.header("X-Goog-Visitor-Id", visitor);
        }
        if (existing > 0 && !looksLikeContainer(part, mimeType)) {
            // Stale partial from another stream/format: appending would
            // produce a franken-file no extractor can read. Start fresh.
            part.delete();
            existing = 0;
        }
        if (existing > 0) {
            builder.header("Range", "bytes=" + existing + "-");
        }
        Response response = client.newCall(builder.build()).execute();
        FileOutputStream out = null;
        try {
            if (response.code() == 416) {
                part.delete();
                throw new IOException("range rejected");
            }
            if (!response.isSuccessful() || response.body() == null) {
                String detail = "";
                try {
                    if (response.body() != null) {
                        detail = response.body().string();
                        if (detail.length() > 300) {
                            detail = detail.substring(0, 300);
                        }
                    }
                } catch (IOException ignored) {
                    // diagnostic only
                }
                throw new IOException("HTTP " + response.code() + " " + detail);
            }
            boolean append = existing > 0 && response.code() == 206;
            long base = append ? existing : 0;
            long contentLength = response.body().contentLength();
            long total = contentLength > 0 ? base + contentLength : -1;
            out = new FileOutputStream(part, append);
            InputStream in = response.body().byteStream();
            byte[] buffer = new byte[64 * 1024];
            long written = 0;
            int read;
            while ((read = in.read(buffer)) != -1) {
                if (listener != null && listener.isCancelled()) {
                    throw new IOException("cancelled");
                }
                out.write(buffer, 0, read);
                written += read;
                if (listener != null) {
                    listener.onProgress(base + written, total);
                }
            }
            if (total > 0 && base + written != total) {
                throw new IOException("truncated download: "
                        + (base + written) + " of " + total);
            }
            out.close();
            out = null;
        } finally {
            if (out != null) {
                try {
                    out.close();
                } catch (IOException ignored) {
                    // keep the partial file for the next attempt
                }
            }
            response.close();
        }
    }
}
