package com.ylight.app.scrobble;

import android.content.Context;
import android.content.SharedPreferences;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;

import com.ylight.app.innertube.Track;

/**
 * ListenBrainz scrobbling for the app: "playing now" when a track starts, a
 * listen once it has played half its length or 4 minutes (the ListenBrainz
 * rule; tracks under 30 s don't count). Listens that can't be sent (offline,
 * the server down) wait in an offline queue and go out with the next one.
 *
 * <p>All network/queue work runs on a single background executor; the caller
 * (PlaybackService) only records track transitions and progress. The token is
 * never logged.
 */
public final class Scrobbler {

    private static final String PREFS = "ylight_settings";
    private static final String KEY_TOKEN = "listenbrainz_token";
    private static final String KEY_SERVER = "listenbrainz_server";
    private static final String KEY_USER = "listenbrainz_user";

    private static volatile Scrobbler instance;

    public static Scrobbler get() {
        if (instance == null) {
            synchronized (Scrobbler.class) {
                if (instance == null) {
                    instance = new Scrobbler();
                }
            }
        }
        return instance;
    }

    public static void init(Context context) {
        get().context = context.getApplicationContext();
    }

    private Context context;
    private final ExecutorService io = Executors.newSingleThreadExecutor(r -> {
        Thread t = new Thread(r, "scrobbler");
        t.setDaemon(true);
        return t;
    });

    private final Object lock = new Object();
    private final List<Listen> queue = new ArrayList<Listen>();
    private final AtomicBoolean sending = new AtomicBoolean(false);
    private boolean queueLoaded;

    // The track currently playing, for the heard-time rule.
    private Track activeTrack;
    private long activeLengthMs = -1;
    private long activeStartedAtMs;      // wall clock when it started
    private long activeHeardMs;          // accumulated playing time
    private long activeLastTickMs;       // wall clock of the last tick
    private boolean activePlaying;
    private boolean scrobbled;           // this track already sent

    private Scrobbler() {
    }

    // ------------------------------------------------------------ settings

    private SharedPreferences prefs() {
        return context != null
                ? context.getSharedPreferences(PREFS, Context.MODE_PRIVATE) : null;
    }

    public boolean isEnabled() {
        return token() != null && !token().isEmpty();
    }

    public String token() {
        SharedPreferences p = prefs();
        return p != null ? p.getString(KEY_TOKEN, null) : null;
    }

    public String server() {
        SharedPreferences p = prefs();
        return p != null ? p.getString(KEY_SERVER, null) : null;
    }

    public String user() {
        SharedPreferences p = prefs();
        return p != null ? p.getString(KEY_USER, null) : null;
    }

    public void signOut() {
        SharedPreferences p = prefs();
        if (p != null) {
            p.edit().remove(KEY_TOKEN).remove(KEY_SERVER).remove(KEY_USER).apply();
        }
        synchronized (lock) {
            queue.clear();
            if (context != null) {
                new ScrobbleQueue(new File(context.getFilesDir(), "scrobble")).delete();
            }
        }
    }

    /**
     * Checks the token with the server and keeps it on success. Returns the
     * account name via callback (background thread).
     */
    public void connect(String token, String server, Callback callback) {
        final String t = token != null ? token.trim() : "";
        if (t.isEmpty()) {
            post(callback, null, new IllegalArgumentException("empty token"));
            return;
        }
        final String root = ListenBrainzClient.apiRoot(server);
        io.execute(() -> {
            try {
                ListenBrainzClient client = new ListenBrainzClient(
                        root != null ? root : ListenBrainzClient.DEFAULT_ROOT, t);
                String name = client.validateToken();
                SharedPreferences p = prefs();
                if (p != null) {
                    p.edit().putString(KEY_TOKEN, t)
                            .putString(KEY_SERVER, server != null ? server.trim() : "")
                            .putString(KEY_USER, name).apply();
                }
                synchronized (lock) {
                    queueLoaded = false; // reload the queue for this account
                }
                post(callback, name, null);
            } catch (Exception e) {
                post(callback, null, e);
            }
        });
    }

    public interface Callback {
        void onResult(String user, Exception error);
    }

    private void post(Callback callback, String user, Exception error) {
        if (callback != null) {
            callback.onResult(user, error);
        }
    }

    // ------------------------------------------------------------ playback

    /**
     * A track started playing (or became the active one). Records the
     * previous track's heard time and starts the new one; sends "playing now"
     * for the new track.
     */
    public void onTrackStarted(Track track, Long lengthMs) {
        if (track == null) {
            return;
        }
        long now = System.currentTimeMillis();
        synchronized (lock) {
            finishActiveLocked(now);
            activeTrack = track;
            activeLengthMs = lengthMs != null && lengthMs > 0 ? lengthMs : -1;
            activeStartedAtMs = now;
            activeHeardMs = 0;
            activeLastTickMs = now;
            activePlaying = true;
            scrobbled = false;
        }
        sendNowPlaying(track, lengthMs);
    }

    /** The decoder reported the active track's length after it started. */
    public void onDurationKnown(long lengthMs) {
        synchronized (lock) {
            if (lengthMs > 0) {
                activeLengthMs = lengthMs;
            }
        }
    }

    /** Playing state changed (pause/resume); heard time only accrues while playing. */
    public void onPlayingChanged(boolean playing) {
        long now = System.currentTimeMillis();
        synchronized (lock) {
            if (activePlaying && !playing) {
                activeHeardMs += now - activeLastTickMs;
            }
            activePlaying = playing;
            activeLastTickMs = now;
        }
    }

    /** The active track ended or was replaced; flush heard time (scrobble if counted). */
    public void onTrackEnded() {
        long now = System.currentTimeMillis();
        synchronized (lock) {
            finishActiveLocked(now);
        }
    }

    /** Periodic tick (e.g. every 30 s) so a long track scrobbles mid-way. */
    public void tick() {
        long now = System.currentTimeMillis();
        Listen scrobble = null;
        synchronized (lock) {
            if (activePlaying) {
                activeHeardMs += now - activeLastTickMs;
                activeLastTickMs = now;
            }
            if (!scrobbled && activeTrack != null
                    && ScrobbleRule.counts(activeHeardMs,
                    activeLengthMs > 0 ? activeLengthMs : null)) {
                scrobble = toListen(activeTrack, activeLengthMs, activeStartedAtMs);
                scrobbled = true;
            }
        }
        if (scrobble != null) {
            enqueue(scrobble);
        }
    }

    private void finishActiveLocked(long now) {
        if (activeTrack == null) {
            return;
        }
        if (activePlaying) {
            activeHeardMs += now - activeLastTickMs;
            activePlaying = false;
        }
        Listen scrobble = null;
        if (!scrobbled && ScrobbleRule.counts(activeHeardMs,
                activeLengthMs > 0 ? activeLengthMs : null)) {
            scrobble = toListen(activeTrack, activeLengthMs, activeStartedAtMs);
            scrobbled = true;
        }
        activeTrack = null;
        if (scrobble != null) {
            enqueue(scrobble);
        }
    }

    private static Listen toListen(Track track, long lengthMs, long startedAtMs) {
        return new Listen(track.videoId, track.title, track.author, track.album,
                lengthMs > 0 ? lengthMs : null, startedAtMs / 1000);
    }

    // ------------------------------------------------------------ queue/send

    private void sendNowPlaying(Track track, Long lengthMs) {
        if (!isEnabled()) {
            android.util.Log.i("Scrobbler", "now-playing skipped: not enabled");
            return;
        }
        final Listen listen = toListen(track, lengthMs != null ? lengthMs : -1,
                System.currentTimeMillis());
        final String token = token();
        final String root = ListenBrainzClient.apiRoot(server());
        io.execute(() -> {
            try {
                client(token, root).nowPlaying(listen);
                android.util.Log.i("Scrobbler", "now-playing sent: "
                        + listen.artist + " - " + listen.track);
            } catch (Exception e) {
                android.util.Log.w("Scrobbler", "now-playing failed: " + e);
            }
        });
    }

    private void enqueue(Listen listen) {
        if (!isEnabled()) {
            return;
        }
        synchronized (lock) {
            queue.add(listen);
            persistLocked();
        }
        flush();
    }

    private void flush() {
        if (!sending.compareAndSet(false, true)) {
            return;
        }
        final String token = token();
        final String root = ListenBrainzClient.apiRoot(server());
        io.execute(() -> {
            try {
                while (true) {
                    List<Listen> batch;
                    synchronized (lock) {
                        if (queue.isEmpty()) {
                            return;
                        }
                        int count = Math.min(50, queue.size());
                        batch = new ArrayList<Listen>(queue.subList(0, count));
                    }
                    client(token, root).scrobbleBatch(batch);
                    synchronized (lock) {
                        queue.subList(0, batch.size()).clear();
                        persistLocked();
                    }
                }
            } catch (Exception e) {
                // Offline / server down / token issue: the queue stays and
                // retries with the next scrobble or tick.
                android.util.Log.w("Scrobbler", "flush failed: " + e);
            } finally {
                sending.set(false);
            }
        });
    }

    private ListenBrainzClient client(String token, String root) {
        return new ListenBrainzClient(
                root != null ? root : ListenBrainzClient.DEFAULT_ROOT, token);
    }

    private void persistLocked() {
        if (context == null) {
            return;
        }
        if (!queueLoaded) {
            queueLoaded = true;
            List<Listen> restored = new ScrobbleQueue(
                    new File(context.getFilesDir(), "scrobble")).load();
            if (!restored.isEmpty()) {
                List<Listen> merged = new ArrayList<Listen>(restored);
                merged.addAll(queue);
                queue.clear();
                queue.addAll(merged);
            }
        }
        new ScrobbleQueue(new File(context.getFilesDir(), "scrobble"))
                .save(new ArrayList<Listen>(queue));
    }

    /** Flushes any queued listens (e.g. on connectivity restore). */
    public void flushQueue() {
        if (isEnabled()) {
            flush();
        }
    }
}
