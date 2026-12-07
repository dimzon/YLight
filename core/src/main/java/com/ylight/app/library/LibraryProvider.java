package com.ylight.app.library;

/**
 * Holds the active LibraryRepository so the data layer can be swapped
 * (JSON store now, SQLite later) without changing call sites.
 */
public final class LibraryProvider {

    private static volatile LibraryRepository repository;

    private LibraryProvider() {
    }

    public static void set(LibraryRepository newRepository) {
        repository = newRepository;
    }

    public static LibraryRepository get() {
        return repository;
    }
}
