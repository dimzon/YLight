package com.ylight.app.search;

import com.ylight.app.core.Storage;

import org.json.JSONArray;
import org.json.JSONException;

import java.util.ArrayList;
import java.util.List;

/**
 * Recent search queries, newest first, deduplicated and capped. Persisted as a
 * JSON array through the Storage abstraction; swappable like the library index.
 */
public final class SearchHistoryStore implements SearchHistoryRepository {

    private static final String STORAGE_KEY = "search_history_v1";
    private static final int LIMIT = 20;

    private final Storage storage;
    private final List<String> queries = new ArrayList<String>();

    public SearchHistoryStore(Storage storage) {
        this.storage = storage;
        load();
    }

    public synchronized List<String> queries() {
        return new ArrayList<String>(queries);
    }

    public synchronized void add(String query) {
        if (query == null) {
            return;
        }
        String trimmed = query.trim();
        if (trimmed.isEmpty()) {
            return;
        }
        queries.remove(trimmed);
        queries.add(0, trimmed);
        while (queries.size() > LIMIT) {
            queries.remove(queries.size() - 1);
        }
        persist();
    }

    public synchronized void remove(String query) {
        if (queries.remove(query)) {
            persist();
        }
    }

    public synchronized void clear() {
        if (!queries.isEmpty()) {
            queries.clear();
            persist();
        }
    }

    private void load() {
        String raw = storage.get(STORAGE_KEY);
        if (raw == null || raw.isEmpty()) {
            return;
        }
        try {
            JSONArray array = new JSONArray(raw);
            for (int i = 0; i < array.length() && queries.size() < LIMIT; i++) {
                String value = array.optString(i, "").trim();
                if (!value.isEmpty()) {
                    queries.add(value);
                }
            }
        } catch (JSONException ignored) {
            // Corrupted history: start clean.
        }
    }

    private void persist() {
        JSONArray array = new JSONArray();
        for (String query : queries) {
            array.put(query);
        }
        storage.put(STORAGE_KEY, array.toString());
    }
}
