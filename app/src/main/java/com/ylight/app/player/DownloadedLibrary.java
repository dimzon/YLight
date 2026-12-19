package com.ylight.app.player;

import android.content.Context;
import android.net.Uri;
import android.os.Environment;

import com.ylight.app.download.DownloadedFile;
import com.ylight.app.download.DownloadedProvider;
import com.ylight.app.download.LocalDownloads;
import com.ylight.app.innertube.Track;
import com.ylight.app.library.LibraryRepository;

import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;

/**
 * App-side view of downloaded files. The files in Music/Gramophone (and the
 * internal files/downloads fallback used on API &lt; 29) are the source of
 * truth; {@link LocalDownloads} scans them and caches parsed tags in memory
 * (invalidated by path + mtime + size). There is no persistent metadata table.
 */
public final class DownloadedLibrary {

    public static final String COVER_PREFIX = "ylight-cover://";

    private final Context context;
    private final File publicDir;
    private final LocalDownloads scanner;

    public DownloadedLibrary(Context appContext) {
        context = appContext.getApplicationContext();
        publicDir = new File(Environment.getExternalStorageDirectory(),
                PublicDownloads.RELATIVE_PATH);
        File internalDir = new File(context.getFilesDir(), "downloads");
        scanner = new LocalDownloads(publicDir, internalDir);
    }

    public void init() {
        DownloadedProvider.set(scanner);
        refresh();
    }

    /** Rescans the directories; unchanged files are not re-read. */
    public void refresh() {
        scanner.refresh();
    }

    public List<DownloadedFile> list() {
        return scanner.list();
    }

    public DownloadedFile findByVideoId(String videoId) {
        return scanner.findByVideoId(videoId);
    }

    public DownloadedFile findByPath(String path) {
        return scanner.findByPath(path);
    }

    public Set<String> videoIds(Collection<String> videoIds) {
        return scanner.videoIds(videoIds);
    }

    public List<LibraryRepository.Item> items() {
        List<DownloadedFile> files = scanner.list();
        List<LibraryRepository.Item> out = new ArrayList<LibraryRepository.Item>(files.size());
        for (DownloadedFile file : files) {
            out.add(new LibraryRepository.Item(
                    file.videoId, file.title, file.author, file.durationText(),
                    coverUrl(file), file.modifiedMs));
        }
        return out;
    }

    public Track track(DownloadedFile file) {
        return new Track(file.videoId, file.title, file.author,
                file.durationText(), coverUrl(file), file.album);
    }

    public boolean delete(String videoId) {
        DownloadedFile file = scanner.findByVideoId(videoId);
        if (file == null) {
            refresh();
            return false;
        }
        return deleteFile(file);
    }

    public boolean deleteByPath(String path) {
        DownloadedFile file = scanner.findByPath(path);
        if (file == null) {
            refresh();
            return false;
        }
        return deleteFile(file);
    }

    private boolean deleteFile(DownloadedFile entry) {
        File file = new File(entry.filePath);
        if (file.getAbsolutePath().startsWith(publicDir.getAbsolutePath())) {
            try {
                PublicDownloads.deleteByName(context, file.getName());
            } catch (Exception ignored) {
            }
        }
        boolean deleted = !file.exists() || file.delete();
        refresh();
        return deleted && !new File(entry.filePath).exists();
    }

    public static String coverUrl(DownloadedFile file) {
        return COVER_PREFIX + Uri.encode(file.filePath)
                + "?v=" + file.modifiedMs + "-" + file.sizeBytes;
    }

    /** Decodes a local cover pseudo-URL back to the media file path. */
    public static String pathFromCoverUrl(String url) {
        if (url == null || !url.startsWith(COVER_PREFIX)) {
            return null;
        }
        String encoded = url.substring(COVER_PREFIX.length());
        int query = encoded.indexOf('?');
        if (query >= 0) {
            encoded = encoded.substring(0, query);
        }
        return Uri.decode(encoded);
    }
}
