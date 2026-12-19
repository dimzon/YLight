package com.ylight.app.data;

import android.content.ContentValues;
import android.content.Context;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import com.ylight.app.cache.CacheEntry;
import com.ylight.app.cache.CacheJob;
import com.ylight.app.cache.CacheStore;
import com.ylight.app.download.DownloadJob;
import com.ylight.app.download.DownloadStore;
import com.ylight.app.library.LibraryRepository;
import com.ylight.app.player.PublicDownloads;
import com.ylight.app.search.SearchHistoryRepository;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;

/**
 * SQLite-backed library index and search history (one database, one process).
 * Replaces the JSON-in-SharedPreferences store; auth tokens and scalar
 * settings stay in SharedPreferences because they are single KV values.
 *
 * Legacy JSON documents are imported on first creation and then removed.
 */
public final class SqliteStore extends SQLiteOpenHelper
        implements LibraryRepository, SearchHistoryRepository, CacheStore,
        DownloadStore {

    private static final String DB_NAME = "ylight.db";
    private static final int DB_VERSION = 4;

    private static final String ITEM_COLUMNS =
            "video_id,title,author,duration_text,thumbnail,file_path,mime,added_at";
    private static final String[] TABLES = {"liked", "disliked", "history", "downloads"};
    private static final int HISTORY_LIMIT = 100;
    private static final int SEARCH_LIMIT = 20;

    private final Context context;

    public SqliteStore(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
        this.context = context.getApplicationContext();
        setWriteAheadLoggingEnabled(true);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE liked("
                + "seq INTEGER PRIMARY KEY AUTOINCREMENT,"
                + "video_id TEXT NOT NULL UNIQUE,title TEXT,author TEXT,"
                + "duration_text TEXT,thumbnail TEXT,file_path TEXT,mime TEXT,"
                + "added_at INTEGER NOT NULL)");
        db.execSQL("CREATE TABLE disliked("
                + "seq INTEGER PRIMARY KEY AUTOINCREMENT,"
                + "video_id TEXT NOT NULL UNIQUE,title TEXT,author TEXT,"
                + "duration_text TEXT,thumbnail TEXT,file_path TEXT,mime TEXT,"
                + "added_at INTEGER NOT NULL)");
        db.execSQL("CREATE TABLE history("
                + "seq INTEGER PRIMARY KEY AUTOINCREMENT,"
                + "video_id TEXT NOT NULL UNIQUE,title TEXT,author TEXT,"
                + "duration_text TEXT,thumbnail TEXT,file_path TEXT,mime TEXT,"
                + "added_at INTEGER NOT NULL)");
        db.execSQL("CREATE TABLE downloads("
                + "seq INTEGER PRIMARY KEY AUTOINCREMENT,"
                + "video_id TEXT NOT NULL UNIQUE,title TEXT,author TEXT,"
                + "duration_text TEXT,thumbnail TEXT,file_path TEXT,mime TEXT,"
                + "added_at INTEGER NOT NULL)");
        db.execSQL("CREATE TABLE playlists("
                + "id TEXT PRIMARY KEY,name TEXT NOT NULL)");
        db.execSQL("CREATE TABLE playlist_items("
                + "seq INTEGER PRIMARY KEY AUTOINCREMENT,"
                + "playlist_id TEXT NOT NULL,video_id TEXT NOT NULL,"
                + "title TEXT,author TEXT,duration_text TEXT,thumbnail TEXT,"
                + "file_path TEXT,mime TEXT,position INTEGER NOT NULL DEFAULT 0,"
                + "added_at INTEGER NOT NULL,"
                + "UNIQUE(playlist_id, video_id))");
        db.execSQL("CREATE INDEX playlist_items_playlist ON playlist_items(playlist_id)");
        db.execSQL("CREATE TABLE search_history("
                + "seq INTEGER PRIMARY KEY AUTOINCREMENT,"
                + "query TEXT NOT NULL UNIQUE,added_at INTEGER NOT NULL)");
        db.execSQL("CREATE TABLE queue_items("
                + "seq INTEGER PRIMARY KEY AUTOINCREMENT,"
                + "position INTEGER NOT NULL,video_id TEXT NOT NULL,"
                + "title TEXT,author TEXT,duration_text TEXT,thumbnail TEXT,"
                + "file_path TEXT,mime TEXT,added_at INTEGER NOT NULL)");
        db.execSQL("CREATE INDEX queue_items_position ON queue_items(position)");
        db.execSQL("CREATE TABLE queue_state("
                + "id INTEGER PRIMARY KEY CHECK(id=1),"
                + "current_index INTEGER NOT NULL,position_ms INTEGER NOT NULL,"
                + "was_playing INTEGER NOT NULL,updated_at INTEGER NOT NULL)");
        createCacheTables(db);
        createDownloadTables(db);
        migrateLegacy(db);
    }

    private static void createCacheTables(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE IF NOT EXISTS cache("
                + "video_id TEXT PRIMARY KEY,title TEXT,author TEXT,thumbnail TEXT,"
                + "file_path TEXT,mime TEXT,itag INTEGER NOT NULL DEFAULT 0,"
                + "quality INTEGER NOT NULL DEFAULT 0,"
                + "size_bytes INTEGER NOT NULL DEFAULT 0,"
                + "last_used INTEGER NOT NULL,added_at INTEGER NOT NULL)");
        db.execSQL("CREATE INDEX IF NOT EXISTS cache_last_used ON cache(last_used)");
        db.execSQL("CREATE TABLE IF NOT EXISTS cache_jobs("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT,"
                + "video_id TEXT NOT NULL UNIQUE,title TEXT,author TEXT,thumbnail TEXT,"
                + "quality INTEGER NOT NULL,state INTEGER NOT NULL DEFAULT 0,"
                + "error TEXT,created_at INTEGER NOT NULL)");
    }

    private static void createDownloadTables(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE IF NOT EXISTS download_jobs("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT,"
                + "video_id TEXT NOT NULL UNIQUE,title TEXT,author TEXT,album TEXT,"
                + "thumbnail TEXT,state INTEGER NOT NULL DEFAULT 0,error TEXT,"
                + "written_bytes INTEGER NOT NULL DEFAULT 0,"
                + "total_bytes INTEGER NOT NULL DEFAULT -1,"
                + "created_at INTEGER NOT NULL)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        if (oldVersion < 2) {
            // Pre-release schema: recreate instead of migrating.
            for (String table : new String[]{"liked", "disliked", "history", "downloads",
                    "playlists", "playlist_items", "search_history",
                    "queue_items", "queue_state", "cache", "cache_jobs",
                    "download_jobs"}) {
                db.execSQL("DROP TABLE IF EXISTS " + table);
            }
            onCreate(db);
            return;
        }
        if (oldVersion < 3) {
            // Keep the library and downloads; only add the cache tables.
            createCacheTables(db);
        }
        if (oldVersion < 4) {
            createDownloadTables(db);
        }
    }

    // ------------------------------------------------------------- liked

    @Override
    public synchronized List<Item> liked() {
        return list("liked", "seq ASC");
    }

    @Override
    public synchronized boolean isLiked(String videoId) {
        return exists(getWritableDatabase(), "liked", "video_id", videoId);
    }

    @Override
    public synchronized boolean toggleLiked(Item item) {
        SQLiteDatabase db = getWritableDatabase();
        db.beginTransaction();
        try {
            boolean liked = exists(db, "liked", "video_id", item.videoId);
            if (liked) {
                db.delete("liked", "video_id=?", args(item.videoId));
            } else {
                db.delete("disliked", "video_id=?", args(item.videoId));
                insertWithFile(db, "liked", item);
            }
            db.setTransactionSuccessful();
            return !liked;
        } finally {
            db.endTransaction();
        }
    }

    @Override
    public synchronized List<Item> disliked() {
        return list("disliked", "seq ASC");
    }

    @Override
    public synchronized boolean isDisliked(String videoId) {
        return exists(getWritableDatabase(), "disliked", "video_id", videoId);
    }

    @Override
    public synchronized boolean toggleDisliked(Item item) {
        SQLiteDatabase db = getWritableDatabase();
        db.beginTransaction();
        try {
            boolean disliked = exists(db, "disliked", "video_id", item.videoId);
            if (disliked) {
                db.delete("disliked", "video_id=?", args(item.videoId));
            } else {
                db.delete("liked", "video_id=?", args(item.videoId));
                insertWithFile(db, "disliked", item);
            }
            db.setTransactionSuccessful();
            return !disliked;
        } finally {
            db.endTransaction();
        }
    }

    // ------------------------------------------------------------ history

    @Override
    public synchronized List<Item> history() {
        return list("history", "seq DESC");
    }

    @Override
    public synchronized void addHistory(Item item) {
        SQLiteDatabase db = getWritableDatabase();
        db.beginTransaction();
        try {
            db.delete("history", "video_id=?", args(item.videoId));
            insertWithFile(db, "history", item);
            db.execSQL("DELETE FROM history WHERE seq NOT IN ("
                    + "SELECT seq FROM history ORDER BY seq DESC LIMIT " + HISTORY_LIMIT + ")");
            db.setTransactionSuccessful();
        } finally {
            db.endTransaction();
        }
    }

    @Override
    public synchronized void clearHistory() {
        getWritableDatabase().delete("history", null, null);
    }

    // ---------------------------------------------------------- downloads

    @Override
    public synchronized List<Item> downloaded() {
        return list("downloads", "seq DESC");
    }

    @Override
    public synchronized void markDownloaded(Item item) {
        SQLiteDatabase db = getWritableDatabase();
        db.beginTransaction();
        try {
            insert(db, "downloads", item, item.filePath, item.mimeType);
            updateFileEverywhere(db, item.videoId, item.filePath, item.mimeType);
            db.setTransactionSuccessful();
        } finally {
            db.endTransaction();
        }
    }

    @Override
    public synchronized void removeDownloaded(String videoId) {
        SQLiteDatabase db = getWritableDatabase();
        Item existing = single(db, "downloads", videoId);
        db.beginTransaction();
        try {
            db.delete("downloads", "video_id=?", args(videoId));
            updateFileEverywhere(db, videoId, null, null);
            db.setTransactionSuccessful();
        } finally {
            db.endTransaction();
        }
        if (existing != null && existing.filePath != null) {
            String ext = extensionOf(existing.filePath);
            PublicDownloads.deleteByName(context,
                    PublicDownloads.displayName(
                            existing.author, existing.title, videoId, ext));
        }
    }

    private static String extensionOf(String path) {
        int dot = path.lastIndexOf('.');
        int slash = Math.max(path.lastIndexOf('/'), path.lastIndexOf('\\'));
        if (dot > slash && dot >= 0 && dot < path.length() - 1) {
            return path.substring(dot + 1);
        }
        return "m4a";
    }

    @Override
    public synchronized Item findById(String videoId) {
        SQLiteDatabase db = getWritableDatabase();
        // Downloads win: they carry the local file path, which history/likes do not.
        Item downloaded = single(db, "downloads", videoId);
        if (downloaded != null) {
            return downloaded;
        }
        for (String table : new String[]{"liked", "disliked", "history"}) {
            Item item = single(db, table, videoId);
            if (item != null) {
                return item;
            }
        }
        return single(db, "playlist_items", videoId);
    }

    @Override
    public synchronized Set<String> downloadedIds(Collection<String> videoIds) {
        return idsWithFiles("downloads", videoIds);
    }

    /** Ids from the set whose row exists and whose file is present and non-empty. */
    private Set<String> idsWithFiles(String table, Collection<String> videoIds) {
        Set<String> out = new HashSet<>();
        if (videoIds == null || videoIds.isEmpty()) {
            return out;
        }
        List<String> ids = new ArrayList<>();
        for (String id : new LinkedHashSet<>(videoIds)) {
            if (id != null) {
                ids.add(id);
            }
        }
        final int chunkSize = 400;
        for (int start = 0; start < ids.size(); start += chunkSize) {
            List<String> chunk = ids.subList(start,
                    Math.min(ids.size(), start + chunkSize));
            StringBuilder placeholders = new StringBuilder();
            for (int i = 0; i < chunk.size(); i++) {
                if (i > 0) {
                    placeholders.append(',');
                }
                placeholders.append('?');
            }
            try (Cursor cursor = getWritableDatabase().rawQuery(
                    "SELECT video_id,file_path FROM " + table
                            + " WHERE video_id IN (" + placeholders + ")",
                    chunk.toArray(new String[0]))) {
                while (cursor.moveToNext()) {
                    String path = cursor.getString(1);
                    if (path != null && new java.io.File(path).length() > 0) {
                        out.add(cursor.getString(0));
                    }
                }
            }
        }
        return out;
    }

    // ---------------------------------------------------------- playlists

    @Override
    public synchronized List<Playlist> playlists() {
        SQLiteDatabase db = getWritableDatabase();
        List<Playlist> result = new ArrayList<Playlist>();
        try (Cursor cursor = db.query("playlists", new String[]{"id", "name"},
                null, null, null, null, "rowid ASC")) {
            while (cursor.moveToNext()) {
                String id = cursor.getString(0);
                result.add(new Playlist(id, cursor.getString(1),
                        playlistItems(db, id)));
            }
        }
        return result;
    }

    @Override
    public synchronized Playlist createPlaylist(String name) {
        String id = UUID.randomUUID().toString();
        ContentValues values = new ContentValues();
        values.put("id", id);
        values.put("name", name);
        getWritableDatabase().insert("playlists", null, values);
        return new Playlist(id, name, new ArrayList<Item>());
    }

    @Override
    public synchronized void deletePlaylist(String playlistId) {
        SQLiteDatabase db = getWritableDatabase();
        db.beginTransaction();
        try {
            db.delete("playlist_items", "playlist_id=?", args(playlistId));
            db.delete("playlists", "id=?", args(playlistId));
            db.setTransactionSuccessful();
        } finally {
            db.endTransaction();
        }
    }

    @Override
    public synchronized boolean addToPlaylist(String playlistId, Item item) {
        SQLiteDatabase db = getWritableDatabase();
        if (!exists(db, "playlists", "id", playlistId)) {
            return false;
        }
        FileRef ref = findFile(db, item.videoId);
        ContentValues values = itemValues(item,
                ref != null ? ref.path : item.filePath,
                ref != null ? ref.mime : item.mimeType);
        values.put("playlist_id", playlistId);
        values.put("position", nextPlaylistPosition(db, playlistId));
        long row = db.insertWithOnConflict("playlist_items", null, values,
                SQLiteDatabase.CONFLICT_IGNORE);
        return row != -1;
    }

    @Override
    public synchronized void removeFromPlaylist(String playlistId, String videoId) {
        getWritableDatabase().delete("playlist_items",
                "playlist_id=? AND video_id=?", new String[]{playlistId, videoId});
    }

    @Override
    public synchronized void renamePlaylist(String playlistId, String name) {
        ContentValues values = new ContentValues();
        values.put("name", name);
        getWritableDatabase().update("playlists", values, "id=?",
                args(playlistId));
    }

    @Override
    public synchronized void movePlaylistItem(String playlistId, String videoId, int delta) {
        SQLiteDatabase db = getWritableDatabase();
        List<String> ids = new ArrayList<String>();
        try (Cursor cursor = db.rawQuery("SELECT video_id FROM playlist_items"
                + " WHERE playlist_id=? ORDER BY position ASC, seq ASC",
                args(playlistId))) {
            while (cursor.moveToNext()) {
                ids.add(cursor.getString(0));
            }
        }
        int from = ids.indexOf(videoId);
        int to = from + delta;
        if (from < 0 || to < 0 || to >= ids.size()) {
            return;
        }
        String moved = ids.remove(from);
        ids.add(to, moved);
        db.beginTransaction();
        try {
            for (int i = 0; i < ids.size(); i++) {
                ContentValues values = new ContentValues();
                values.put("position", i);
                db.update("playlist_items", values,
                        "playlist_id=? AND video_id=?",
                        new String[]{playlistId, ids.get(i)});
            }
            db.setTransactionSuccessful();
        } finally {
            db.endTransaction();
        }
    }

    // ------------------------------------------------------------ playback queue

    @Override
    public synchronized void saveQueue(List<LibraryRepository.Item> items,
                                       int currentIndex, long positionMs,
                                       boolean wasPlaying) {
        SQLiteDatabase db = getWritableDatabase();
        db.beginTransaction();
        try {
            db.delete("queue_items", null, null);
            long now = System.currentTimeMillis();
            for (int i = 0; i < items.size(); i++) {
                LibraryRepository.Item item = items.get(i);
                ContentValues values = itemValues(item, item.filePath, item.mimeType);
                values.put("position", i);
                values.put("added_at", now);
                db.insert("queue_items", null, values);
            }
            ContentValues state = new ContentValues();
            state.put("id", 1);
            state.put("current_index", currentIndex);
            state.put("position_ms", positionMs);
            state.put("was_playing", wasPlaying ? 1 : 0);
            state.put("updated_at", now);
            db.insertWithOnConflict("queue_state", null, state,
                    SQLiteDatabase.CONFLICT_REPLACE);
            db.setTransactionSuccessful();
        } finally {
            db.endTransaction();
        }
    }

    @Override
    public synchronized LibraryRepository.QueueSnapshot queue() {
        SQLiteDatabase db = getWritableDatabase();
        int currentIndex;
        long positionMs;
        boolean wasPlaying;
        long updatedAt;
        try (Cursor state = db.rawQuery("SELECT current_index,position_ms,"
                + "was_playing,updated_at FROM queue_state WHERE id=1", null)) {
            if (!state.moveToFirst()) {
                return null;
            }
            currentIndex = state.getInt(0);
            positionMs = state.getLong(1);
            wasPlaying = state.getInt(2) != 0;
            updatedAt = state.getLong(3);
        }
        List<LibraryRepository.Item> items = new ArrayList<LibraryRepository.Item>();
        try (Cursor cursor = db.rawQuery("SELECT " + ITEM_COLUMNS
                        + " FROM queue_items ORDER BY position ASC, seq ASC", null)) {
            while (cursor.moveToNext()) {
                items.add(readItem(cursor));
            }
        }
        return items.isEmpty() ? null
                : new LibraryRepository.QueueSnapshot(items, currentIndex,
                positionMs, wasPlaying, updatedAt);
    }

    @Override
    public synchronized void clearQueue() {
        SQLiteDatabase db = getWritableDatabase();
        db.beginTransaction();
        try {
            db.delete("queue_items", null, null);
            db.delete("queue_state", null, null);
            db.setTransactionSuccessful();
        } finally {
            db.endTransaction();
        }
    }

    private static int nextPlaylistPosition(SQLiteDatabase db, String playlistId) {
        try (Cursor cursor = db.rawQuery(
                "SELECT COALESCE(MAX(position), -1) FROM playlist_items"
                        + " WHERE playlist_id=?", args(playlistId))) {
            return cursor.moveToFirst() ? cursor.getInt(0) + 1 : 0;
        }
    }

    // ------------------------------------------------------ search history

    @Override
    public synchronized List<String> queries() {
        List<String> result = new ArrayList<String>();
        try (Cursor cursor = getWritableDatabase().rawQuery(
                "SELECT query FROM search_history ORDER BY seq DESC", null)) {
            while (cursor.moveToNext()) {
                result.add(cursor.getString(0));
            }
        }
        return result;
    }

    @Override
    public synchronized void add(String query) {
        if (query == null) {
            return;
        }
        String trimmed = query.trim();
        if (trimmed.isEmpty()) {
            return;
        }
        SQLiteDatabase db = getWritableDatabase();
        db.beginTransaction();
        try {
            db.delete("search_history", "query=?", args(trimmed));
            ContentValues values = new ContentValues();
            values.put("query", trimmed);
            values.put("added_at", System.currentTimeMillis());
            db.insert("search_history", null, values);
            db.execSQL("DELETE FROM search_history WHERE seq NOT IN ("
                    + "SELECT seq FROM search_history ORDER BY seq DESC LIMIT "
                    + SEARCH_LIMIT + ")");
            db.setTransactionSuccessful();
        } finally {
            db.endTransaction();
        }
    }

    @Override
    public synchronized void remove(String query) {
        getWritableDatabase().delete("search_history", "query=?", args(query));
    }

    @Override
    public synchronized void clear() {
        getWritableDatabase().delete("search_history", null, null);
    }

    // ---------------------------------------------------------------- cache

    @Override
    public synchronized CacheEntry findEntry(String videoId) {
        try (Cursor cursor = getWritableDatabase().rawQuery(
                "SELECT video_id,title,author,thumbnail,file_path,mime,itag,"
                        + "quality,size_bytes,last_used,added_at FROM cache"
                        + " WHERE video_id=? LIMIT 1", args(videoId))) {
            return cursor.moveToFirst() ? readCacheEntry(cursor) : null;
        }
    }

    @Override
    public synchronized Set<String> cachedIds(Collection<String> videoIds) {
        return idsWithFiles("cache", videoIds);
    }

    @Override
    public synchronized void putEntry(CacheEntry entry) {
        ContentValues values = new ContentValues();
        values.put("video_id", entry.videoId);
        values.put("title", entry.title);
        values.put("author", entry.author);
        values.put("thumbnail", entry.thumbnailUrl);
        values.put("file_path", entry.filePath);
        values.put("mime", entry.mimeType);
        values.put("itag", entry.itag);
        values.put("quality", entry.quality);
        values.put("size_bytes", entry.sizeBytes);
        values.put("last_used", entry.lastUsedMs);
        values.put("added_at", entry.addedAtMs);
        getWritableDatabase().insertWithOnConflict("cache", null, values,
                SQLiteDatabase.CONFLICT_REPLACE);
    }

    @Override
    public synchronized void touchEntry(String videoId, long atMs) {
        ContentValues values = new ContentValues();
        values.put("last_used", atMs);
        getWritableDatabase().update("cache", values, "video_id=?",
                args(videoId));
    }

    @Override
    public synchronized List<CacheEntry> lruEntries() {
        List<CacheEntry> result = new ArrayList<CacheEntry>();
        try (Cursor cursor = getWritableDatabase().rawQuery(
                "SELECT video_id,title,author,thumbnail,file_path,mime,itag,"
                        + "quality,size_bytes,last_used,added_at FROM cache"
                        + " ORDER BY last_used ASC, added_at ASC", null)) {
            while (cursor.moveToNext()) {
                result.add(readCacheEntry(cursor));
            }
        }
        return result;
    }

    @Override
    public synchronized void removeEntry(String videoId) {
        getWritableDatabase().delete("cache", "video_id=?", args(videoId));
    }

    @Override
    public synchronized void clearEntries() {
        getWritableDatabase().delete("cache", null, null);
    }

    @Override
    public synchronized long entryBytes() {
        try (Cursor cursor = getWritableDatabase().rawQuery(
                "SELECT COALESCE(SUM(size_bytes),0) FROM cache", null)) {
            return cursor.moveToFirst() ? cursor.getLong(0) : 0;
        }
    }

    @Override
    public synchronized void enqueueJob(CacheJob job) {
        ContentValues values = new ContentValues();
        values.put("video_id", job.videoId);
        values.put("title", job.title);
        values.put("author", job.author);
        values.put("thumbnail", job.thumbnailUrl);
        values.put("quality", job.quality);
        values.put("state", CacheJob.STATE_QUEUED);
        values.put("error", (String) null);
        values.put("created_at", job.createdAtMs > 0
                ? job.createdAtMs : System.currentTimeMillis());
        getWritableDatabase().insertWithOnConflict("cache_jobs", null, values,
                SQLiteDatabase.CONFLICT_REPLACE);
    }

    @Override
    public synchronized CacheJob nextJob() {
        try (Cursor cursor = getWritableDatabase().rawQuery(
                "SELECT id,video_id,title,author,thumbnail,quality,state,error,"
                        + "created_at FROM cache_jobs WHERE state=?"
                        + " ORDER BY id ASC LIMIT 1",
                args(String.valueOf(CacheJob.STATE_QUEUED)))) {
            return cursor.moveToFirst() ? readCacheJob(cursor) : null;
        }
    }

    @Override
    public synchronized void setJobState(long id, int state, String error) {
        ContentValues values = new ContentValues();
        values.put("state", state);
        values.put("error", error);
        getWritableDatabase().update("cache_jobs", values, "id=?",
                args(String.valueOf(id)));
    }

    @Override
    public synchronized void resetRunningJobs() {
        ContentValues values = new ContentValues();
        values.put("state", CacheJob.STATE_QUEUED);
        getWritableDatabase().update("cache_jobs", values, "state=?",
                args(String.valueOf(CacheJob.STATE_RUNNING)));
    }

    @Override
    public synchronized void pauseQueuedJobs() {
        ContentValues values = new ContentValues();
        values.put("state", CacheJob.STATE_PAUSED);
        getWritableDatabase().update("cache_jobs", values, "state=?",
                args(String.valueOf(CacheJob.STATE_QUEUED)));
    }

    @Override
    public synchronized void resumePausedJobs() {
        ContentValues values = new ContentValues();
        values.put("state", CacheJob.STATE_QUEUED);
        getWritableDatabase().update("cache_jobs", values, "state=?",
                args(String.valueOf(CacheJob.STATE_PAUSED)));
    }

    @Override
    public synchronized void removeJob(long id) {
        getWritableDatabase().delete("cache_jobs", "id=?",
                args(String.valueOf(id)));
    }

    @Override
    public synchronized void clearJobs() {
        getWritableDatabase().delete("cache_jobs", null, null);
    }

    @Override
    public synchronized List<CacheJob> jobs() {
        List<CacheJob> result = new ArrayList<CacheJob>();
        try (Cursor cursor = getWritableDatabase().rawQuery(
                "SELECT id,video_id,title,author,thumbnail,quality,state,error,"
                        + "created_at FROM cache_jobs ORDER BY id ASC", null)) {
            while (cursor.moveToNext()) {
                result.add(readCacheJob(cursor));
            }
        }
        return result;
    }

    private static CacheEntry readCacheEntry(Cursor cursor) {
        return new CacheEntry(
                cursor.getString(0),
                cursor.isNull(1) ? null : cursor.getString(1),
                cursor.isNull(2) ? null : cursor.getString(2),
                cursor.isNull(3) ? null : cursor.getString(3),
                cursor.isNull(4) ? null : cursor.getString(4),
                cursor.isNull(5) ? null : cursor.getString(5),
                cursor.getInt(6), cursor.getInt(7), cursor.getLong(8),
                cursor.getLong(9), cursor.getLong(10));
    }

    private static CacheJob readCacheJob(Cursor cursor) {
        return new CacheJob(
                cursor.getLong(0),
                cursor.getString(1),
                cursor.isNull(2) ? null : cursor.getString(2),
                cursor.isNull(3) ? null : cursor.getString(3),
                cursor.isNull(4) ? null : cursor.getString(4),
                cursor.getInt(5), cursor.getInt(6),
                cursor.isNull(7) ? null : cursor.getString(7),
                cursor.getLong(8));
    }

    // ------------------------------------------------------ download jobs

    @Override
    public synchronized void enqueueDownloadJob(DownloadJob job) {
        ContentValues values = new ContentValues();
        values.put("video_id", job.videoId);
        values.put("title", job.title);
        values.put("author", job.author);
        values.put("album", job.album);
        values.put("thumbnail", job.thumbnailUrl);
        values.put("state", DownloadJob.STATE_QUEUED);
        values.put("error", (String) null);
        values.put("written_bytes", Math.max(0L, job.writtenBytes));
        values.put("total_bytes", job.totalBytes);
        values.put("created_at", job.createdAtMs > 0
                ? job.createdAtMs : System.currentTimeMillis());
        getWritableDatabase().insertWithOnConflict("download_jobs", null,
                values, SQLiteDatabase.CONFLICT_REPLACE);
    }

    @Override
    public synchronized List<DownloadJob> downloadJobs() {
        List<DownloadJob> result = new ArrayList<DownloadJob>();
        try (Cursor cursor = getWritableDatabase().rawQuery(
                "SELECT id,video_id,title,author,album,thumbnail,state,error,"
                        + "written_bytes,total_bytes,created_at FROM download_jobs"
                        + " ORDER BY id ASC", null)) {
            while (cursor.moveToNext()) {
                result.add(readDownloadJob(cursor));
            }
        }
        return result;
    }

    @Override
    public synchronized DownloadJob findDownloadJob(String videoId) {
        if (videoId == null) {
            return null;
        }
        try (Cursor cursor = getWritableDatabase().rawQuery(
                "SELECT id,video_id,title,author,album,thumbnail,state,error,"
                        + "written_bytes,total_bytes,created_at FROM download_jobs"
                        + " WHERE video_id=? LIMIT 1", args(videoId))) {
            return cursor.moveToFirst() ? readDownloadJob(cursor) : null;
        }
    }

    @Override
    public synchronized DownloadJob findDownloadJobById(long id) {
        try (Cursor cursor = getWritableDatabase().rawQuery(
                "SELECT id,video_id,title,author,album,thumbnail,state,error,"
                        + "written_bytes,total_bytes,created_at FROM download_jobs"
                        + " WHERE id=? LIMIT 1", args(String.valueOf(id)))) {
            return cursor.moveToFirst() ? readDownloadJob(cursor) : null;
        }
    }

    @Override
    public synchronized DownloadJob nextQueuedDownloadJob() {
        try (Cursor cursor = getWritableDatabase().rawQuery(
                "SELECT id,video_id,title,author,album,thumbnail,state,error,"
                        + "written_bytes,total_bytes,created_at FROM download_jobs"
                        + " WHERE state=? ORDER BY id ASC LIMIT 1",
                args(String.valueOf(DownloadJob.STATE_QUEUED)))) {
            return cursor.moveToFirst() ? readDownloadJob(cursor) : null;
        }
    }

    @Override
    public synchronized void setDownloadJobState(long id, int state, String error) {
        ContentValues values = new ContentValues();
        values.put("state", state);
        values.put("error", error);
        getWritableDatabase().update("download_jobs", values, "id=?",
                args(String.valueOf(id)));
    }

    @Override
    public synchronized void updateDownloadJobProgress(long id, long writtenBytes,
                                                       long totalBytes) {
        ContentValues values = new ContentValues();
        values.put("written_bytes", Math.max(0L, writtenBytes));
        values.put("total_bytes", totalBytes);
        getWritableDatabase().update("download_jobs", values, "id=?",
                args(String.valueOf(id)));
    }

    @Override
    public synchronized void resetRunningDownloadJobs() {
        ContentValues values = new ContentValues();
        values.put("state", DownloadJob.STATE_QUEUED);
        getWritableDatabase().update("download_jobs", values, "state=?",
                args(String.valueOf(DownloadJob.STATE_RUNNING)));
    }

    @Override
    public synchronized void pauseQueuedDownloadJobs() {
        ContentValues values = new ContentValues();
        values.put("state", DownloadJob.STATE_PAUSED);
        getWritableDatabase().update("download_jobs", values, "state=?",
                args(String.valueOf(DownloadJob.STATE_QUEUED)));
    }

    @Override
    public synchronized void requeueDownloadJob(long id) {
        ContentValues values = new ContentValues();
        values.put("state", DownloadJob.STATE_QUEUED);
        values.put("error", (String) null);
        getWritableDatabase().update("download_jobs", values, "id=?",
                args(String.valueOf(id)));
    }

    @Override
    public synchronized void removeDownloadJob(long id) {
        getWritableDatabase().delete("download_jobs", "id=?",
                args(String.valueOf(id)));
    }

    @Override
    public synchronized void clearDownloadJobs() {
        getWritableDatabase().delete("download_jobs", null, null);
    }

    private static DownloadJob readDownloadJob(Cursor cursor) {
        return new DownloadJob(
                cursor.getLong(0),
                cursor.getString(1),
                cursor.isNull(2) ? null : cursor.getString(2),
                cursor.isNull(3) ? null : cursor.getString(3),
                cursor.isNull(4) ? null : cursor.getString(4),
                cursor.isNull(5) ? null : cursor.getString(5),
                cursor.getInt(6),
                cursor.isNull(7) ? null : cursor.getString(7),
                cursor.getLong(8), cursor.getLong(9), cursor.getLong(10));
    }

    // ----------------------------------------------------------- helpers

    private List<Item> list(String table, String order) {
        List<Item> result = new ArrayList<Item>();
        try (Cursor cursor = getWritableDatabase().rawQuery(
                "SELECT " + ITEM_COLUMNS + " FROM " + table + " ORDER BY " + order,
                null)) {
            while (cursor.moveToNext()) {
                result.add(readItem(cursor));
            }
        }
        return result;
    }

    private List<Item> playlistItems(SQLiteDatabase db, String playlistId) {
        List<Item> result = new ArrayList<Item>();
        try (Cursor cursor = db.rawQuery("SELECT " + ITEM_COLUMNS
                        + " FROM playlist_items WHERE playlist_id=?"
                        + " ORDER BY position ASC, seq ASC",
                args(playlistId))) {
            while (cursor.moveToNext()) {
                result.add(readItem(cursor));
            }
        }
        return result;
    }

    private static Item readItem(Cursor cursor) {
        return new Item(
                cursor.getString(0),
                cursor.isNull(1) ? null : cursor.getString(1),
                cursor.isNull(2) ? null : cursor.getString(2),
                cursor.isNull(3) ? null : cursor.getString(3),
                cursor.isNull(4) ? null : cursor.getString(4),
                cursor.isNull(5) ? null : cursor.getString(5),
                cursor.isNull(6) ? null : cursor.getString(6),
                cursor.getLong(7));
    }

    private static ContentValues itemValues(Item item, String filePath, String mime) {
        ContentValues values = new ContentValues();
        values.put("video_id", item.videoId);
        values.put("title", item.title);
        values.put("author", item.author);
        values.put("duration_text", item.durationText);
        values.put("thumbnail", item.thumbnailUrl);
        values.put("file_path", filePath);
        values.put("mime", mime);
        values.put("added_at", item.addedAtMs > 0
                ? item.addedAtMs : System.currentTimeMillis());
        return values;
    }

    private static void insert(SQLiteDatabase db, String table, Item item,
                               String filePath, String mime) {
        db.insertWithOnConflict(table, null, itemValues(item, filePath, mime),
                SQLiteDatabase.CONFLICT_REPLACE);
    }

    /** Inserts using the file reference of an existing copy, when present. */
    private void insertWithFile(SQLiteDatabase db, String table, Item item) {
        FileRef ref = findFile(db, item.videoId);
        insert(db, table, item, ref != null ? ref.path : item.filePath,
                ref != null ? ref.mime : item.mimeType);
    }

    private static void updateFileEverywhere(SQLiteDatabase db, String videoId,
                                             String filePath, String mime) {
        ContentValues values = new ContentValues();
        values.put("file_path", filePath);
        values.put("mime", mime);
        for (String table : new String[]{"liked", "disliked", "history",
                "playlist_items"}) {
            db.update(table, values, "video_id=?", args(videoId));
        }
    }

    private static final class FileRef {
        final String path;
        final String mime;

        FileRef(String path, String mime) {
            this.path = path;
            this.mime = mime;
        }
    }

    private static FileRef findFile(SQLiteDatabase db, String videoId) {
        for (String table : new String[]{"downloads", "liked", "disliked",
                "history", "playlist_items"}) {
            try (Cursor cursor = db.rawQuery("SELECT file_path,mime FROM " + table
                    + " WHERE video_id=? AND file_path IS NOT NULL LIMIT 1",
                    args(videoId))) {
                if (cursor.moveToFirst()) {
                    return new FileRef(cursor.getString(0), cursor.getString(1));
                }
            }
        }
        return null;
    }

    private static Item single(SQLiteDatabase db, String table, String videoId) {
        try (Cursor cursor = db.rawQuery("SELECT " + ITEM_COLUMNS + " FROM "
                + table + " WHERE video_id=? LIMIT 1", args(videoId))) {
            return cursor.moveToFirst() ? readItem(cursor) : null;
        }
    }

    private static boolean exists(SQLiteDatabase db, String table,
                                  String column, String value) {
        try (Cursor cursor = db.rawQuery("SELECT 1 FROM " + table + " WHERE "
                + column + "=? LIMIT 1", args(value))) {
            return cursor.moveToFirst();
        }
    }

    private static String[] args(String value) {
        return new String[]{value};
    }

    // ------------------------------------------------------- migration

    /** Imports the legacy JSON documents once, then removes them. */
    private void migrateLegacy(SQLiteDatabase db) {
        SharedPreferences libraryPrefs = context.getSharedPreferences(
                "ylight_library", Context.MODE_PRIVATE);
        String libraryRaw = libraryPrefs.getString("library_v1", null);
        boolean migrated = false;
        if (libraryRaw != null && !libraryRaw.isEmpty()) {
            try {
                JSONObject root = new JSONObject(libraryRaw);
                importItems(db, "liked", root.optJSONArray("liked"), false);
                importItems(db, "disliked", root.optJSONArray("disliked"), false);
                importItems(db, "history", root.optJSONArray("history"), true);
                importItems(db, "downloads", root.optJSONArray("downloaded"), true);
                JSONArray playlists = root.optJSONArray("playlists");
                if (playlists != null) {
                    for (int i = 0; i < playlists.length(); i++) {
                        JSONObject playlist = playlists.optJSONObject(i);
                        if (playlist == null) {
                            continue;
                        }
                        String id = playlist.optString("id", UUID.randomUUID().toString());
                        ContentValues values = new ContentValues();
                        values.put("id", id);
                        values.put("name", playlist.optString("name", "Playlist"));
                        db.insertWithOnConflict("playlists", null, values,
                                SQLiteDatabase.CONFLICT_REPLACE);
                        JSONArray items = playlist.optJSONArray("items");
                        if (items != null) {
                            for (int j = 0; j < items.length(); j++) {
                                JSONObject object = items.optJSONObject(j);
                                if (object == null) {
                                    continue;
                                }
                                Item item = itemFromJson(object);
                                ContentValues itemValues = itemValues(item,
                                        stringOrNull(object, "filePath"),
                                        stringOrNull(object, "mimeType"));
                                itemValues.put("playlist_id", id);
                                db.insertWithOnConflict("playlist_items", null,
                                        itemValues, SQLiteDatabase.CONFLICT_REPLACE);
                            }
                        }
                    }
                }
                migrated = true;
            } catch (Exception e) {
                android.util.Log.w("SqliteStore", "library migration failed: " + e);
            }
        }
        if (migrated) {
            libraryPrefs.edit().remove("library_v1").apply();
        }

        SharedPreferences searchPrefs = context.getSharedPreferences(
                "ylight_search", Context.MODE_PRIVATE);
        String searchRaw = searchPrefs.getString("search_history_v1", null);
        if (searchRaw != null && !searchRaw.isEmpty()) {
            try {
                JSONArray array = new JSONArray(searchRaw);
                for (int i = array.length() - 1; i >= 0; i--) {
                    String query = array.optString(i, "").trim();
                    if (query.isEmpty()) {
                        continue;
                    }
                    ContentValues values = new ContentValues();
                    values.put("query", query);
                    values.put("added_at", System.currentTimeMillis());
                    db.insertWithOnConflict("search_history", null, values,
                            SQLiteDatabase.CONFLICT_REPLACE);
                }
                searchPrefs.edit().remove("search_history_v1").apply();
            } catch (Exception e) {
                android.util.Log.w("SqliteStore", "search migration failed: " + e);
            }
        }
    }

    private void importItems(SQLiteDatabase db, String table,
                             JSONArray array, boolean reverse) {
        if (array == null) {
            return;
        }
        for (int n = 0; n < array.length(); n++) {
            int index = reverse ? array.length() - 1 - n : n;
            JSONObject object = array.optJSONObject(index);
            if (object == null) {
                continue;
            }
            Item item = itemFromJson(object);
            insert(db, table, item,
                    stringOrNull(object, "filePath"),
                    stringOrNull(object, "mimeType"));
        }
    }

    private static Item itemFromJson(JSONObject object) {
        return new Item(
                object.optString("videoId", ""),
                stringOrNull(object, "title"),
                stringOrNull(object, "author"),
                stringOrNull(object, "durationText"),
                stringOrNull(object, "thumbnailUrl"),
                stringOrNull(object, "filePath"),
                stringOrNull(object, "mimeType"),
                object.optLong("addedAtMs", 0));
    }

    private static String stringOrNull(JSONObject object, String key) {
        if (!object.has(key) || object.isNull(key)) {
            return null;
        }
        return object.optString(key, null);
    }
}
