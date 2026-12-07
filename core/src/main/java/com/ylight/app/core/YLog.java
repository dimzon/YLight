package com.ylight.app.core;

/**
 * Minimal logger abstraction so the data layer stays Android-free:
 * the Android app installs a logcat-backed sink, the JVM tests print to stdout.
 */
public final class YLog {

    /** Receives log records. */
    public interface Sink {
        void i(String tag, String message);

        void w(String tag, String message);

        void w(String tag, String message, Throwable throwable);

        void d(String tag, String message);

        void e(String tag, String message);
    }

    private static volatile Sink sink = new StdoutSink();

    private YLog() {
    }

    public static void setSink(Sink newSink) {
        sink = newSink != null ? newSink : new StdoutSink();
    }

    public static void i(String tag, String message) {
        sink.i(tag, message);
    }

    public static void w(String tag, String message) {
        sink.w(tag, message);
    }

    public static void w(String tag, String message, Throwable throwable) {
        sink.w(tag, message, throwable);
    }

    public static void d(String tag, String message) {
        sink.d(tag, message);
    }

    public static void e(String tag, String message) {
        sink.e(tag, message);
    }

    private static final class StdoutSink implements Sink {
        @Override
        public void i(String tag, String message) {
            System.out.println("I/" + tag + ": " + message);
        }

        @Override
        public void w(String tag, String message) {
            System.out.println("W/" + tag + ": " + message);
        }

        @Override
        public void w(String tag, String message, Throwable throwable) {
            System.out.println("W/" + tag + ": " + message + " (" + throwable + ")");
        }

        @Override
        public void d(String tag, String message) {
            System.out.println("D/" + tag + ": " + message);
        }

        @Override
        public void e(String tag, String message) {
            System.out.println("E/" + tag + ": " + message);
        }
    }
}
