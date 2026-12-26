package com.ylight.app.scrobble;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/**
 * Offline scrobble queue: listens that couldn't be sent (offline, server down)
 * wait in one JSON file in the app's data dir and go out with the next send.
 * The file is derived state: it can be deleted and rebuilt from the in-memory
 * queue; no migrations.
 */
public final class ScrobbleQueue {

    private static final int MAX_QUEUED = 2000;

    private final File file;

    public ScrobbleQueue(File dataDir) {
        this.file = new File(dataDir, "listenbrainz_queue.json");
    }

    public synchronized List<Listen> load() {
        List<Listen> out = new ArrayList<Listen>();
        if (!file.isFile()) {
            return out;
        }
        try {
            String text = new String(Files.readAllBytes(file.toPath()),
                    StandardCharsets.UTF_8);
            JSONArray arr = new JSONArray(text);
            for (int i = 0; i < arr.length(); i++) {
                JSONObject o = arr.optJSONObject(i);
                if (o == null) {
                    continue;
                }
                String videoId = o.optString("v", null);
                String track = o.optString("t", null);
                String artist = o.optString("a", null);
                if (track == null || artist == null) {
                    continue;
                }
                String album = o.has("al") ? o.optString("al", null) : null;
                Long duration = o.has("d") ? o.optLong("d") : null;
                long ts = o.optLong("ts", 0);
                out.add(new Listen(videoId, track, artist, album, duration, ts));
            }
        } catch (IOException | JSONException e) {
            // A damaged queue is dropped, not stuck forever.
            return new ArrayList<Listen>();
        }
        return out;
    }

    public synchronized void save(List<Listen> queue) {
        try {
            File parent = file.getParentFile();
            if (parent != null && !parent.exists()) {
                parent.mkdirs();
            }
            JSONArray arr = new JSONArray();
            int from = Math.max(0, queue.size() - MAX_QUEUED);
            for (int i = from; i < queue.size(); i++) {
                Listen l = queue.get(i);
                JSONObject o = new JSONObject();
                if (l.videoId != null) {
                    o.put("v", l.videoId);
                }
                o.put("t", l.track);
                o.put("a", l.artist);
                if (l.album != null) {
                    o.put("al", l.album);
                }
                if (l.durationMs != null) {
                    o.put("d", l.durationMs.longValue());
                }
                o.put("ts", l.timestampSec);
                arr.put(o);
            }
            Files.write(file.toPath(), arr.toString().getBytes(StandardCharsets.UTF_8));
        } catch (IOException | JSONException e) {
            // Best-effort: a failed write retries on the next change.
        }
    }

    public synchronized void delete() {
        if (file.isFile()) {
            //noinspection ResultOfMethodCallIgnored
            file.delete();
        }
    }
}
