package com.ylight.app.download;

import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * In-memory view of downloaded files. Files are the source of truth: refresh()
 * lists the roots, re-reads tags only for new/changed files (path + mtime +
 * size) and derives all metadata from the file. No persistence, no database
 * duplication.
 */
public final class LocalDownloads {

    private static final Pattern VIDEO_ID_IN_NAME =
            Pattern.compile("\\[([A-Za-z0-9_-]{11})\\]");

    private static final class Cached {
        final long modifiedMs;
        final long sizeBytes;
        final DownloadedFile file;

        Cached(DownloadedFile file) {
            this.modifiedMs = file.modifiedMs;
            this.sizeBytes = file.sizeBytes;
            this.file = file;
        }
    }

    private final List<File> roots = new ArrayList<File>();
    private final Map<String, Cached> cache = new HashMap<String, Cached>();
    private List<DownloadedFile> snapshot = Collections.emptyList();
    private Map<String, DownloadedFile> byVideoId = Collections.emptyMap();

    public LocalDownloads(File... dirs) {
        if (dirs != null) {
            for (File dir : dirs) {
                if (dir != null) {
                    roots.add(dir);
                }
            }
        }
    }

    /** Rescans the roots; unchanged files keep their parsed metadata. */
    public synchronized void refresh() {
        Map<String, Cached> next = new HashMap<String, Cached>();
        for (File root : roots) {
            if (root == null || !root.isDirectory()) {
                continue;
            }
            File[] files = root.listFiles();
            if (files == null) {
                continue;
            }
            for (File file : files) {
                if (file == null || !file.isFile() || !isMediaFile(file.getName())) {
                    continue;
                }
                String path = file.getAbsolutePath();
                long modified = file.lastModified();
                long size = file.length();
                Cached old = cache.get(path);
                if (old != null && old.modifiedMs == modified && old.sizeBytes == size) {
                    next.put(path, old);
                    continue;
                }
                try {
                    LocalMediaTags.Info info = LocalMediaTags.read(file, false);
                    String videoId = info.videoId;
                    if (videoId == null) {
                        videoId = videoIdFromName(file.getName());
                    }
                    if (videoId == null) {
                        continue;
                    }
                    String title = info.title;
                    if (title == null || title.isEmpty()) {
                        title = stripExtension(file.getName());
                    }
                    DownloadedFile entry = new DownloadedFile(
                            path, videoId, title, info.artist, info.album,
                            info.durationMs, size, modified, info.mimeType);
                    next.put(path, new Cached(entry));
                } catch (Exception ignored) {
                    // Not a readable/tagged media file: not a download we can use.
                }
            }
        }
        cache.clear();
        cache.putAll(next);
        List<DownloadedFile> list = new ArrayList<DownloadedFile>(next.size());
        Map<String, DownloadedFile> map = new HashMap<String, DownloadedFile>();
        for (Cached cached : next.values()) {
            list.add(cached.file);
            map.put(cached.file.videoId, cached.file);
        }
        Collections.sort(list, new Comparator<DownloadedFile>() {
            @Override
            public int compare(DownloadedFile a, DownloadedFile b) {
                if (a.modifiedMs != b.modifiedMs) {
                    return a.modifiedMs > b.modifiedMs ? -1 : 1;
                }
                return a.filePath.compareTo(b.filePath);
            }
        });
        snapshot = Collections.unmodifiableList(list);
        byVideoId = map;
    }

    public synchronized List<DownloadedFile> list() {
        return snapshot;
    }

    public synchronized DownloadedFile findByVideoId(String videoId) {
        return videoId != null ? byVideoId.get(videoId) : null;
    }

    public synchronized DownloadedFile findByPath(String path) {
        if (path == null) {
            return null;
        }
        for (DownloadedFile file : snapshot) {
            if (path.equals(file.filePath)) {
                return file;
            }
        }
        return null;
    }

    public synchronized Set<String> videoIds(Collection<String> videoIds) {
        Set<String> out = new HashSet<String>();
        if (videoIds != null) {
            for (String id : videoIds) {
                if (id != null && byVideoId.containsKey(id)) {
                    out.add(id);
                }
            }
        }
        return out;
    }

    private static boolean isMediaFile(String name) {
        String lower = name.toLowerCase(java.util.Locale.ROOT);
        return lower.endsWith(".m4a") || lower.endsWith(".mka")
                || lower.endsWith(".webm") || lower.endsWith(".mp4")
                || lower.endsWith(".opus");
    }

    private static String videoIdFromName(String name) {
        Matcher m = VIDEO_ID_IN_NAME.matcher(name);
        return m.find() ? m.group(1) : null;
    }

    private static String stripExtension(String name) {
        int dot = name.lastIndexOf('.');
        return dot > 0 ? name.substring(0, dot) : name;
    }
}
