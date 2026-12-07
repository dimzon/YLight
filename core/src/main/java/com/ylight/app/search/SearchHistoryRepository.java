package com.ylight.app.search;

import java.util.List;

/** Recent search queries; swappable like the library index. */
public interface SearchHistoryRepository {

    List<String> queries();

    void add(String query);

    void remove(String query);

    void clear();
}
