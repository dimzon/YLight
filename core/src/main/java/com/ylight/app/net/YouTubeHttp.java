package com.ylight.app.net;

import java.io.IOException;
import java.util.concurrent.TimeUnit;

import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;

import com.ylight.app.innertube.CookieStore;

/**
 * The one place YouTube traffic is configured and issued.
 *
 * Every HTTP call to YouTube (InnerTube JSON, the /tv page, tv_config,
 * att/get, GenerateIT, the player JS, SABR media) goes through this class:
 * network mode, proxy, cookie jar, timeouts and HTTP/1.1 are decided here and
 * nowhere else. Call sites never build a client of their own - that is how a
 * client once ended up without the proxy and another without the cookies.
 */
public final class YouTubeHttp {

    /** Media sessions stream for minutes: no read timeout. */
    public static final MediaType JSON = MediaType.parse("application/json");
    public static final MediaType JSON_PROTOBUF =
            MediaType.parse("application/json+protobuf");
    public static final MediaType PROTOBUF =
            MediaType.parse("application/x-protobuf");

    private static final FakeSniDns TRICKS_DNS = new FakeSniDns();
    private static final FakeSniSocketFactory TRICKS_SOCKETS = new FakeSniSocketFactory();
    private static final FakeSniHostnameVerifier TRICKS_VERIFIER =
            new FakeSniHostnameVerifier();
    private static final javax.net.ssl.X509TrustManager TRICKS_TRUST =
            platformTrustManager();

    private static volatile YouTubeHttp instance;
    private static volatile OkHttpClient dohHttp;

    private final OkHttpClient api;
    private final OkHttpClient stealth;
    private final OkHttpClient stream;
    private final OkHttpClient lyrics;
    private final int networkMode;
    private final boolean proxyConfigured;
    private final LocalClientHelloProxy localProxy;

    public static YouTubeHttp get() {
        if (instance == null) {
            synchronized (YouTubeHttp.class) {
                if (instance == null) {
                    instance = new YouTubeHttp();
                }
            }
        }
        return instance;
    }

    /** Drops the clients; the next call rebuilds them (e.g. a proxy change). */
    public static void reset() {
        synchronized (YouTubeHttp.class) {
            if (instance != null && instance.localProxy != null) {
                instance.localProxy.close();
            }
            instance = null;
            dohHttp = null;
        }
    }

    private YouTubeHttp() {
        networkMode = com.ylight.app.core.UserSettingsStore.get().networkMode();
        java.net.Proxy proxy = proxy(networkMode);
        proxyConfigured = proxy != null;
        boolean tricks = networkMode == com.ylight.app.core.UserSettings.NETWORK_TRICKS
                && !proxyConfigured;

        LocalClientHelloProxy local = null;
        if (tricks) {
            local = new LocalClientHelloProxy(TRICKS_DNS);
            local.start();
        }
        localProxy = local;

        api = tricks(baseBuilder(proxy), tricks, local).build();
        stream = tricks(baseBuilder(proxy)
                .readTimeout(0, TimeUnit.MILLISECONDS)
                .writeTimeout(0, TimeUnit.MILLISECONDS), tricks, local)
                .build();
        // The decoy-SNI client is the primary (and only) client in tricks
        // mode; there is no separate "stealth" variant any more.
        stealth = api;
        // Optional lyrics providers are best-effort: fail fast even when a
        // connection/body stalls, so a lookup never lingers on one request.
        lyrics = api.newBuilder()
                .connectTimeout(2500, TimeUnit.MILLISECONDS)
                .readTimeout(3000, TimeUnit.MILLISECONDS)
                .writeTimeout(3000, TimeUnit.MILLISECONDS)
                .callTimeout(3500, TimeUnit.MILLISECONDS)
                .build();
    }

    /**
     * HTTP/2 DoH transport: hardcoded bootstrap DNS, decoy SNI and real
     * resolver-hostname certificate verification. Built here so no other
     * class constructs an OkHttp client.
     */
    static OkHttpClient dohClient() {
        OkHttpClient client = dohHttp;
        if (client == null) {
            synchronized (YouTubeHttp.class) {
                client = dohHttp;
                if (client == null) {
                    OkHttpClient.Builder builder = new OkHttpClient.Builder()
                            .connectTimeout(4, TimeUnit.SECONDS)
                            .readTimeout(5, TimeUnit.SECONDS)
                            .writeTimeout(5, TimeUnit.SECONDS)
                            // OkHttp requires HTTP/1.1 to be listed alongside
                            // h2 for ALPN; HTTP/2 is first and DohClient rejects
                            // any non-HTTP/2 response, so DoH stays H2-only.
                            .protocols(java.util.Arrays.asList(
                                    okhttp3.Protocol.HTTP_2, okhttp3.Protocol.HTTP_1_1))
                            .dns(new DohBootstrapDns())
                            .sslSocketFactory(new DohSocketFactory(), TRICKS_TRUST)
                            .hostnameVerifier(okhttp3.internal.tls.OkHostnameVerifier.INSTANCE)
                            .retryOnConnectionFailure(true);
                    LocalClientHelloProxy local = instance != null ? instance.localProxy : null;
                    if (local != null) {
                        builder.proxy(local.asProxy());
                    }
                    client = builder.build();
                    dohHttp = client;
                }
            }
        }
        return client;
    }

    /**
     * Applies the decoy-SNI transport: DoH resolution, a socket factory that
     * rewrites the ClientHello SNI, and the hostname verifier that tolerates
     * the related Google certificates for media/avatar frontends.
     */
    private static OkHttpClient.Builder tricks(OkHttpClient.Builder builder,
                                               boolean tricks,
                                               LocalClientHelloProxy localProxy) {
        if (!tricks) {
            return builder;
        }
        return builder
                .dns(TRICKS_DNS)
                // Every request carries the decoy SNI and is tunnelled through
                // the loopback ClientHello rewriter (OOB + TLS record split).
                .proxy(localProxy.asProxy())
                // OkHttp 3 refuses an SSLSocketFactory through socketFactory();
                // the pair variant keeps the platform trust manager for the
                // chain check while our factory only rewrites the SNI.
                .sslSocketFactory(TRICKS_SOCKETS, TRICKS_TRUST)
                .hostnameVerifier(TRICKS_VERIFIER);
    }

    /** The platform X509 trust manager (same roots the system uses). */
    private static javax.net.ssl.X509TrustManager platformTrustManager() {
        try {
            javax.net.ssl.TrustManagerFactory factory =
                    javax.net.ssl.TrustManagerFactory.getInstance(
                            javax.net.ssl.TrustManagerFactory.getDefaultAlgorithm());
            factory.init((java.security.KeyStore) null);
            for (javax.net.ssl.TrustManager manager : factory.getTrustManagers()) {
                if (manager instanceof javax.net.ssl.X509TrustManager) {
                    return (javax.net.ssl.X509TrustManager) manager;
                }
            }
        } catch (Exception e) {
            throw new IllegalStateException("platform trust manager unavailable", e);
        }
        throw new IllegalStateException("platform trust manager unavailable");
    }

    private static OkHttpClient.Builder baseBuilder(java.net.Proxy proxy) {
        OkHttpClient.Builder builder = new OkHttpClient.Builder()
                .connectTimeout(10, TimeUnit.SECONDS)
                .readTimeout(20, TimeUnit.SECONDS)
                .cookieJar(CookieStore.get())
                // The reference sends cookies only with the /tv page; every
                // JSON call goes without them. A Cookie whose visitor differs
                // from the body's visitorData makes the session inconsistent
                // and the attested SABR refuses it. A network interceptor is
                // required: the cookie jar fills the header after the
                // application interceptors have run.
                .addNetworkInterceptor(new okhttp3.Interceptor() {
                    @Override
                    public Response intercept(okhttp3.Interceptor.Chain chain)
                            throws IOException {
                        Request request = chain.request();
                        String path = request.url().encodedPath();
                        boolean tvPage = "GET".equals(request.method())
                                && "/tv".equals(path);
                        if (!tvPage && request.header("Cookie") != null) {
                            request = request.newBuilder().removeHeader("Cookie").build();
                        }
                        // Browser API clients (WEB_REMIX=67, WEB=1) carry the
                        // consent cookie a real browser has. Cookieless JSON
                        // next/browse calls are what Google's anti-bot answers
                        // 403 to: measured on the wire with the same body and
                        // headers, alternating with/without `Cookie:
                        // SOCS=CAISAiAD` gave 200 vs 403 (both music.youtube.com
                        // and www.youtube.com; any Cookie header flips it, SOCS
                        // is the genuine one). The player endpoints stay
                        // cookie-less like the reference.
                        String clientIndex = request.header("X-YouTube-Client-Name");
                        boolean webApi = "POST".equals(request.method())
                                && path.startsWith("/youtubei/v1/")
                                && !"/youtubei/v1/player".equals(path)
                                && ("67".equals(clientIndex) || "1".equals(clientIndex));
                        if (webApi) {
                            request = request.newBuilder()
                                    .header("Cookie", "SOCS=CAISAiAD").build();
                        }
                        // Cobalt by default: the reference sends its TV user
                        // agent on every request class (captured). Only a
                        // missing UA or our old placeholders are rewritten;
                        // explicit per-client UAs pass through untouched.
                        String userAgent = request.header("User-Agent");
                        if (userAgent == null || "YLight/0.1".equals(userAgent)
                                || "okhttp/3.12.13".equals(userAgent)
                                || userAgent.startsWith("ExoPlayerLib")) {
                            request = request.newBuilder()
                                    .header("User-Agent",
                                            com.ylight.app.innertube.InnerTubeClients.TVHTML5.userAgent)
                                    .build();
                        }
                        // Only the requests that asked for "gzip, deflate"
                        // are unpacked here; the rest keep OkHttp's own gzip
                        // handling, as the reference does.
                        boolean browserEncoding = "gzip, deflate"
                                .equals(request.header("Accept-Encoding"));
                        Response response = chain.proceed(request);
                        String encoding = response.header("Content-Encoding", "");
                        if (!browserEncoding || encoding.isEmpty()
                                || response.body() == null
                                || "identity".equalsIgnoreCase(encoding)) {
                            return response;
                        }
                        byte[] plain = unpack(response.body().bytes(), encoding);
                        okhttp3.ResponseBody body = okhttp3.ResponseBody.create(
                                response.body().contentType(), plain);
                        return response.newBuilder()
                                .header("Content-Encoding", "")
                                .body(body)
                                .build();
                    }
                })
                // SmartTube forces HTTP/1.1: YouTube's h2 path answers some
                // attested requests differently.
                .protocols(java.util.Collections.singletonList(
                        okhttp3.Protocol.HTTP_1_1));
        if (proxy != null) {
            builder.proxy(proxy);
            // Resolve the proxy host through the system resolver, not DoH.
            builder.dns(okhttp3.Dns.SYSTEM);
        }
        return builder;
    }

    /**
     * Proxy endpoint for the explicit proxy modes. The settings screen is the
     * source of truth; the Java system properties remain a fallback for the
     * debug download activity, which has no settings UI.
     */
    private static java.net.Proxy proxy(int networkMode) {
        boolean socks = networkMode == com.ylight.app.core.UserSettings.NETWORK_SOCKS;
        boolean http = networkMode == com.ylight.app.core.UserSettings.NETWORK_HTTP;
        if (!socks && !http) {
            return null;
        }
        String host = com.ylight.app.core.UserSettingsStore.get().proxyHost();
        String port = com.ylight.app.core.UserSettingsStore.get().proxyPort();
        if (host == null || host.isEmpty() || port == null || port.isEmpty()) {
            host = System.getProperty("https.proxyHost");
            port = System.getProperty("https.proxyPort");
        }
        if (host == null || host.isEmpty() || port == null || port.isEmpty()) {
            return null;
        }
        try {
            return new java.net.Proxy(
                    socks ? java.net.Proxy.Type.SOCKS : java.net.Proxy.Type.HTTP,
                    java.net.InetSocketAddress.createUnresolved(host,
                            Integer.parseInt(port)));
        } catch (NumberFormatException e) {
            return null;
        }
    }

    /** The mode this instance was built for (one of UserSettings.NETWORK_*). */
    public int networkMode() {
        return networkMode;
    }

    /** True when the explicit "tricks" (DPI bypass) mode is selected. */
    public boolean isStealthActive() {
        return networkMode == com.ylight.app.core.UserSettings.NETWORK_TRICKS;
    }

    public boolean isProxyConfigured() {
        return proxyConfigured;
    }

    /** API client: the tricks client only in tricks mode, plain otherwise. */
    public OkHttpClient api() {
        return isStealthActive() ? stealth : api;
    }

    /**
     * Downloads/ephemeral calls share the api client - including the
     * DPI-bypass transport in tricks mode (there is no separate plain
     * transport anymore; the name is kept for call-site compatibility).
     */
    public OkHttpClient plain() {
        return api;
    }

    /** Media sessions: no read timeout. */
    public OkHttpClient stream() {
        return stream;
    }

    /** Best-effort auxiliary calls (lyrics): short connect/read/call timeouts. */
    public OkHttpClient lyrics() {
        return lyrics;
    }

    /**
     * Kept for source compatibility: the network mode is explicit now, so
     * there is no automatic promotion between transports.
     */
    public void promoteStealth() {
        // The mode is chosen by the user; nothing to promote.
    }

    public Response execute(Request request) throws IOException {
        return api().newCall(request).execute();
    }

    // ------------------------------------------------------------- calls

    /** GET with JSON-ish headers (the page and the att/get challenge). */
    public Response get(String url, String userAgent) throws IOException {
        Request request = new Request.Builder()
                .url(url)
                .header("User-Agent", userAgent)
                .header("Accept", "application/json")
                .header("accept-language", "en-US,en;q=0.7")
                .build();
        return execute(request);
    }

    /** GET with only a user agent: tv_config, player JS, interpreter. */
    public Response getRaw(String url, String userAgent) throws IOException {
        Request request = new Request.Builder()
                .url(url)
                .header("User-Agent", userAgent)
                .build();
        return execute(request);
    }

    /**
     * GET a page as text with the browser's "gzip, deflate": the network
     * interceptor unpacks it, so this is a plain read.
     */
    public String getPageText(String url, String userAgent) throws IOException {
        Request request = new Request.Builder()
                .url(url)
                .header("User-Agent", userAgent)
                .header("Accept-Encoding", "gzip, deflate")
                .build();
        try (Response response = execute(request)) {
            if (!response.isSuccessful() || response.body() == null) {
                throw new IOException("HTTP " + response.code() + " for " + url);
            }
            return response.body().string();
        }
    }

    private static byte[] unpack(byte[] raw, String encoding) throws IOException {
        if (raw.length < 2 || encoding == null || encoding.isEmpty()) {
            return raw;
        }
        try {
            if (encoding.contains("gzip") || (raw[0] == (byte) 0x1f && raw[1] == (byte) 0x8b)) {
                return gunzip(raw);
            }
            if (encoding.contains("deflate")) {
                return inflate(raw);
            }
        } catch (IOException e) {
            return raw;
        }
        return raw;
    }

    private static byte[] gunzip(byte[] raw) throws IOException {
        java.util.zip.GZIPInputStream in =
                new java.util.zip.GZIPInputStream(new java.io.ByteArrayInputStream(raw));
        return readAll(in);
    }

    private static byte[] inflate(byte[] raw) throws IOException {
        // "deflate" is sent as zlib by most servers; a raw stream is the
        // fallback when the first attempt fails.
        try {
            return readAll(new java.util.zip.InflaterInputStream(
                    new java.io.ByteArrayInputStream(raw),
                    new java.util.zip.Inflater(false)));
        } catch (IOException e) {
            return readAll(new java.util.zip.InflaterInputStream(
                    new java.io.ByteArrayInputStream(raw),
                    new java.util.zip.Inflater(true)));
        }
    }

    private static byte[] readAll(java.io.InputStream in) throws IOException {
        try (java.io.InputStream stream = in) {
            java.io.ByteArrayOutputStream out = new java.io.ByteArrayOutputStream();
            byte[] buffer = new byte[8192];
            int read;
            while ((read = stream.read(buffer)) != -1) {
                out.write(buffer, 0, read);
            }
            return out.toByteArray();
        }
    }

    /** POST JSON with the BotGuard service headers. */
    public Response postJson(String url, String body, MediaType type,
                             String userAgent, String apiKey) throws IOException {
        Request request = new Request.Builder()
                .url(url)
                // Bytes, not a String: OkHttp appends "; charset=utf-8" to a
                // String body, and the reference sends the bare media type.
                .post(RequestBody.create(type, body.getBytes(java.nio.charset.StandardCharsets.UTF_8)))
                .header("User-Agent", userAgent)
                .header("Accept", "application/json")
                .header("x-goog-api-key", apiKey)
                .header("x-user-agent", "grpc-web-javascript/0.1")
                .build();
        return api().newCall(request).execute();
    }
}