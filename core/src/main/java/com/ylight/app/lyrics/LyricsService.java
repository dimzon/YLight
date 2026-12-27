package com.ylight.app.lyrics;

import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicInteger;

import com.ylight.app.innertube.YtMusic;

/**
 * Best-effort lyrics lookup with cache-first semantics and bounded total
 * time. Provider unavailability (timeouts, blocked services, HTTP errors) is
 * a normal outcome: providers run concurrently, each HTTP call is bounded by
 * the short-timeout lyrics client, the whole lookup has an overall deadline,
 * and a failed provider is skipped for a cooldown.
 */
public final class LyricsService {

    public enum Status {
        FOUND,
        NOT_FOUND,
        UNAVAILABLE
    }

    /** Result of one lookup. Text is either word-synced or a document. */
    public static final class Result {
        public final Status status;
        public final LyricsClient.Document document;
        public final WordLyrics wordLyrics;

        private Result(Status status, LyricsClient.Document document, WordLyrics wordLyrics) {
            this.status = status;
            this.document = document;
            this.wordLyrics = wordLyrics;
        }

        static Result found(LyricsClient.Document document) {
            return new Result(Status.FOUND, document, null);
        }

        static Result foundWords(WordLyrics words) {
            return new Result(Status.FOUND, null, words);
        }

        static Result notFound() {
            return new Result(Status.NOT_FOUND, null, null);
        }

        static Result unavailable() {
            return new Result(Status.UNAVAILABLE, null, null);
        }
    }

    interface Clock {
        long nowMs();
    }

    interface Backend {
        WordLyrics unisonById(String videoId) throws IOException;

        WordLyrics unisonBySongArtist(String song, String artist) throws IOException;

        String ytmLyrics(String videoId) throws IOException;

        LyricsClient.Document lrclib(String track, String artist) throws IOException;

        LyricsClient.Document netease(String track, String artist) throws IOException;

        LyricsClient.Document lyricsOvh(String track, String artist) throws IOException;
    }

    private static final class TaskResult<T> {
        final boolean failed;
        final T value;

        private TaskResult(boolean failed, T value) {
            this.failed = failed;
            this.value = value;
        }

        static <T> TaskResult<T> ok(T value) {
            return new TaskResult<T>(false, value);
        }

        static <T> TaskResult<T> failed() {
            return new TaskResult<T>(true, null);
        }
    }

    private static final String P_UNISON = "unison";
    private static final String P_YTM = "ytm";
    private static final String P_LRCLIB = "lrclib";
    private static final String P_NETEASE = "netease";
    private static final String P_LYRICSOVH = "lyricsovh";

    private static final long DEFAULT_BUDGET_MS = 5000L;

    private static final ExecutorService EXECUTOR = Executors.newCachedThreadPool(
            new ThreadFactory() {
                private final AtomicInteger count = new AtomicInteger();

                @Override
                public Thread newThread(Runnable runnable) {
                    Thread thread = new Thread(runnable,
                            "ylight-lyrics-" + count.incrementAndGet());
                    thread.setDaemon(true);
                    return thread;
                }
            });

    private static final LyricsService SHARED = new LyricsService(
            new LyricsHealth(), new DefaultBackend(), new Clock() {
                @Override
                public long nowMs() {
                    return System.currentTimeMillis();
                }
            }, DEFAULT_BUDGET_MS);

    private final LyricsHealth health;
    private final Backend backend;
    private final Clock clock;
    private final long budgetMs;

    LyricsService(LyricsHealth health, Backend backend, Clock clock, long budgetMs) {
        this.health = health;
        this.backend = backend;
        this.clock = clock;
        this.budgetMs = budgetMs;
    }

    public static LyricsService shared() {
        return SHARED;
    }

    public Result lookup(String videoId, String title, String author, LyricsCache cache,
                         boolean ytmFirst) {
        if (cache != null && videoId != null) {
            WordLyrics cachedWords = cache.loadWords(videoId);
            if (cachedWords != null && !cachedWords.isEmpty()) {
                return Result.foundWords(cachedWords);
            }
            LyricsClient.Document cached = cache.load(videoId);
            if (cached != null) {
                return cached.isEmpty() ? Result.notFound() : Result.found(cached);
            }
        }
        TitleSplit split = TitleSplit.from(title, author);
        final long deadline = clock.nowMs() + budgetMs;
        boolean anyUnavailable = false;

        Future<TaskResult<WordLyrics>> unisonFuture = null;
        if (health.isAvailable(P_UNISON)) {
            final String id = videoId;
            final String song = split.track;
            final String artist = split.artist;
            unisonFuture = submit(new Callable<WordLyrics>() {
                @Override
                public WordLyrics call() throws Exception {
                    WordLyrics words = backend.unisonById(id);
                    if (words != null && !words.isEmpty()) {
                        return words;
                    }
                    if (song == null || song.isEmpty() || artist == null || artist.isEmpty()) {
                        return null;
                    }
                    return backend.unisonBySongArtist(song, artist);
                }
            });
        } else {
            anyUnavailable = true;
        }

        List<String> textOrder = new ArrayList<String>();
        if (ytmFirst) {
            textOrder.add(P_YTM);
            textOrder.add(P_NETEASE);
            textOrder.add(P_LRCLIB);
            textOrder.add(P_LYRICSOVH);
        } else {
            textOrder.add(P_LRCLIB);
            textOrder.add(P_NETEASE);
            textOrder.add(P_YTM);
            textOrder.add(P_LYRICSOVH);
        }
        final Map<String, Future<TaskResult<LyricsClient.Document>>> textFutures =
                new LinkedHashMap<String, Future<TaskResult<LyricsClient.Document>>>();
        for (String name : textOrder) {
            if (!health.isAvailable(name)) {
                anyUnavailable = true;
                continue;
            }
            textFutures.put(name, submitText(name, videoId, split.track, split.artist));
        }

        if (unisonFuture != null) {
            TaskResult<WordLyrics> words = await(unisonFuture, deadline);
            if (words == null) {
                anyUnavailable = true;
                health.markFailure(P_UNISON);
                unisonFuture.cancel(true);
            } else if (words.failed) {
                anyUnavailable = true;
                health.markFailure(P_UNISON);
            } else {
                health.markSuccess(P_UNISON);
                if (words.value != null && !words.value.isEmpty()) {
                    cancelAll(textFutures, null);
                    if (cache != null && videoId != null) {
                        cache.saveWords(videoId, words.value);
                    }
                    return Result.foundWords(words.value);
                }
            }
        }

        LyricsClient.Document plainFallback = null;
        for (String name : textOrder) {
            Future<TaskResult<LyricsClient.Document>> future = textFutures.get(name);
            if (future == null) {
                continue;
            }
            TaskResult<LyricsClient.Document> result = await(future, deadline);
            if (result == null) {
                anyUnavailable = true;
                health.markFailure(name);
                future.cancel(true);
                continue;
            }
            if (result.failed) {
                anyUnavailable = true;
                health.markFailure(name);
                continue;
            }
            health.markSuccess(name);
            LyricsClient.Document doc = result.value;
            if (doc == null || doc.isEmpty()) {
                continue;
            }
            if (ytmFirst || P_YTM.equals(name) || doc.isSynced()) {
                cancelAll(textFutures, name);
                saveFound(cache, videoId, doc);
                return Result.found(doc);
            }
            if (plainFallback == null) {
                plainFallback = doc;
            }
        }
        if (plainFallback != null) {
            saveFound(cache, videoId, plainFallback);
            return Result.found(plainFallback);
        }
        if (anyUnavailable) {
            return Result.unavailable();
        }
        if (cache != null && videoId != null) {
            cache.save(videoId, new LyricsClient.Document(null, null, null));
        }
        return Result.notFound();
    }

    private Future<TaskResult<LyricsClient.Document>> submitText(
            final String name, final String videoId, final String track, final String artist) {
        return submit(new Callable<LyricsClient.Document>() {
            @Override
            public LyricsClient.Document call() throws Exception {
                if (P_YTM.equals(name)) {
                    String text = backend.ytmLyrics(videoId);
                    if (text == null || text.trim().isEmpty()) {
                        return null;
                    }
                    List<String> lines = new ArrayList<String>();
                    for (String line : text.split("\\r?\\n")) {
                        lines.add(line);
                    }
                    return LyricsClient.Document.plain("YouTube Music", lines);
                }
                if (P_NETEASE.equals(name)) {
                    return backend.netease(track, artist);
                }
                if (P_LYRICSOVH.equals(name)) {
                    return backend.lyricsOvh(track, artist);
                }
                return backend.lrclib(track, artist);
            }
        });
    }

    private <T> Future<TaskResult<T>> submit(final Callable<T> callable) {
        return EXECUTOR.submit(new Callable<TaskResult<T>>() {
            @Override
            public TaskResult<T> call() {
                try {
                    return TaskResult.ok(callable.call());
                } catch (Exception e) {
                    return TaskResult.failed();
                }
            }
        });
    }

    private <T> TaskResult<T> await(Future<TaskResult<T>> future, long deadline) {
        long remaining = deadline - clock.nowMs();
        try {
            if (future.isDone()) {
                return future.get();
            }
            if (remaining <= 0) {
                return null;
            }
            return future.get(remaining, TimeUnit.MILLISECONDS);
        } catch (TimeoutException e) {
            return null;
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return null;
        } catch (ExecutionException e) {
            return TaskResult.failed();
        }
    }

    private static void cancelAll(
            Map<String, Future<TaskResult<LyricsClient.Document>>> futures, String keep) {
        for (Map.Entry<String, Future<TaskResult<LyricsClient.Document>>> entry
                : futures.entrySet()) {
            if (keep != null && keep.equals(entry.getKey())) {
                continue;
            }
            entry.getValue().cancel(true);
        }
    }

    private static void saveFound(LyricsCache cache, String videoId, LyricsClient.Document doc) {
        if (cache != null && videoId != null) {
            cache.save(videoId, doc);
        }
    }

    private static final class DefaultBackend implements Backend {
        @Override
        public WordLyrics unisonById(String videoId) throws IOException {
            return new UnisonClient().byVideoId(videoId);
        }

        @Override
        public WordLyrics unisonBySongArtist(String song, String artist) throws IOException {
            return new UnisonClient().bySongArtist(song, artist);
        }

        @Override
        public String ytmLyrics(String videoId) throws IOException {
            return YtMusic.ytMusicLyrics(videoId);
        }

        @Override
        public LyricsClient.Document lrclib(String track, String artist) throws IOException {
            return new LyricsClient().fetch(track, artist);
        }

        @Override
        public LyricsClient.Document netease(String track, String artist) throws IOException {
            return new NetEaseClient().fetch(track, artist);
        }

        @Override
        public LyricsClient.Document lyricsOvh(String track, String artist) throws IOException {
            return new LyricsOvhClient().fetch(track, artist);
        }
    }
}
