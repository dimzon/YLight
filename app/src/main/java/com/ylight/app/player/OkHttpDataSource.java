package com.ylight.app.player;

import android.net.Uri;

import androidx.annotation.Nullable;
import androidx.media3.common.C;
import androidx.media3.common.DataReader;
import androidx.media3.common.PlaybackException;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.datasource.DataSource;
import androidx.media3.datasource.DataSpec;
import androidx.media3.datasource.HttpDataSource;
import androidx.media3.datasource.TransferListener;

import com.ylight.app.innertube.InnerTube;

import java.io.IOException;
import java.io.InputStream;
import java.util.Collections;
import java.util.List;
import java.util.Map;

import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;

/**
 * Minimal Media3 HttpDataSource over the shared YouTubeHttp client, so audio
 * streams to googlevideo use the same network mode and transport (DoH plus a
 * decoy SNI in tricks mode). Range requests are supported.
 */
@UnstableApi
public final class OkHttpDataSource implements HttpDataSource {

    private final OkHttpClient client;
    private final HttpDataSource.RequestProperties defaultRequestProperties =
            new HttpDataSource.RequestProperties();
    private final HttpDataSource.RequestProperties requestProperties =
            new HttpDataSource.RequestProperties();

    private final boolean allowCrossProtocolRedirects;

    @Nullable
    private DataSpec dataSpec;
    @Nullable
    private Response response;
    @Nullable
    private InputStream stream;
    @Nullable
    private Uri uri;
    private long bytesRemaining;
    private int responseCode;
    private boolean opened;

    private OkHttpDataSource(OkHttpClient client, boolean allowCrossProtocolRedirects) {
        this.client = client;
        this.allowCrossProtocolRedirects = allowCrossProtocolRedirects;
    }

    @Override
    public void addTransferListener(TransferListener transferListener) {
        // Transfer metrics (bandwidth estimation) are not wired for now.
    }

    @Override
    public void setRequestProperty(String name, String value) {
        requestProperties.set(name, value);
    }

    @Override
    public void clearRequestProperty(String name) {
        requestProperties.remove(name);
    }

    @Override
    public void clearAllRequestProperties() {
        requestProperties.clear();
    }

    @Override
    public long open(DataSpec dataSpec) throws HttpDataSourceException {
        this.dataSpec = dataSpec;
        uri = dataSpec.uri;

        Request.Builder builder = new Request.Builder().url(dataSpec.uri.toString());
        for (Map.Entry<String, String> entry : defaultRequestProperties.getSnapshot().entrySet()) {
            builder.header(entry.getKey(), entry.getValue());
        }
        for (Map.Entry<String, String> entry : requestProperties.getSnapshot().entrySet()) {
            builder.header(entry.getKey(), entry.getValue());
        }
        boolean hasRange = dataSpec.position != 0 || dataSpec.length != C.LENGTH_UNSET;
        if (hasRange) {
            String range = "bytes=" + dataSpec.position + "-";
            if (dataSpec.length != C.LENGTH_UNSET) {
                range += (dataSpec.position + dataSpec.length - 1);
            }
            builder.header("Range", range);
        }

        try {
            Response response = client != null
                    ? client.newCall(builder.build()).execute()
                    : InnerTube.get().execute(builder.build());
            this.response = response;
            responseCode = response.code();
            ResponseBody body = response.body();

            if (responseCode < 200 || responseCode >= 300) {
                Map<String, List<String>> headers = response.headers().toMultimap();
                byte[] empty = new byte[0];
                response.close();
                throw new InvalidResponseCodeException(
                        responseCode, response.message(), null, headers, dataSpec, empty);
            }

            stream = body != null ? body.byteStream() : null;
            long contentLength = body != null ? body.contentLength() : -1;
            if (dataSpec.length != C.LENGTH_UNSET) {
                bytesRemaining = dataSpec.length;
            } else {
                bytesRemaining = contentLength >= 0 ? contentLength : C.LENGTH_UNSET;
            }
            opened = true;
            return bytesRemaining;
        } catch (IOException e) {
            throw new HttpDataSourceException(
                    e, dataSpec, PlaybackException.ERROR_CODE_IO_NETWORK_CONNECTION_FAILED);
        }
    }

    @Override
    public int read(byte[] buffer, int offset, int length) throws HttpDataSourceException {
        if (bytesRemaining == 0) {
            return C.RESULT_END_OF_INPUT;
        }
        int bytesRead;
        try {
            bytesRead = stream != null
                    ? stream.read(buffer, offset, bytesRemaining == C.LENGTH_UNSET
                            ? length : (int) Math.min(length, bytesRemaining))
                    : C.RESULT_END_OF_INPUT;
        } catch (IOException e) {
            throw new HttpDataSourceException(
                    e, dataSpec, PlaybackException.ERROR_CODE_IO_NETWORK_CONNECTION_FAILED);
        }
        if (bytesRead == C.RESULT_END_OF_INPUT) {
            return C.RESULT_END_OF_INPUT;
        }
        if (bytesRemaining != C.LENGTH_UNSET) {
            bytesRemaining -= bytesRead;
        }
        return bytesRead;
    }

    @Override
    public void close() throws HttpDataSourceException {
        if (stream != null) {
            try {
                stream.close();
            } catch (IOException ignored) {
                // Response body closing below handles cleanup.
            }
            stream = null;
        }
        if (response != null) {
            response.close();
            response = null;
        }
        dataSpec = null;
        uri = null;
        opened = false;
    }

    @Nullable
    @Override
    public Uri getUri() {
        return uri;
    }

    @Override
    public int getResponseCode() {
        return response != null ? response.code() : -1;
    }

    @Override
    public Map<String, List<String>> getResponseHeaders() {
        return response != null ? response.headers().toMultimap() : Collections.emptyMap();
    }

    // ------------------------------------------------------------- factory

    /** Factory producing OkHttpDataSource instances on the shared client. */
    public static final class Factory implements HttpDataSource.Factory {

        @Nullable
        private final OkHttpClient client;
        private final HttpDataSource.RequestProperties defaultRequestProperties =
                new HttpDataSource.RequestProperties();

        public Factory() {
            this.client = null; // resolved lazily so a network-mode change applies
        }

        public Factory(OkHttpClient client) {
            this.client = client;
        }

        @Override
        public Factory setDefaultRequestProperties(Map<String, String> defaultRequestProperties) {
            this.defaultRequestProperties.clearAndSet(defaultRequestProperties);
            return this;
        }

        @Override
        public HttpDataSource createDataSource() {
            OkHttpDataSource source = new OkHttpDataSource(client, true);
            source.defaultRequestProperties.set(defaultRequestProperties.getSnapshot());
            return source;
        }
    }
}
