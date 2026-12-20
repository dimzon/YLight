package com.ylight.app.player;

import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioTrack;
import android.util.Log;

import com.ylight.app.pcm.PlaybackEngine;

import java.util.ArrayDeque;

/**
 * Feeds the PCM engine output to a single 48 kHz stereo float AudioTrack.
 *
 * <p>The writer thread is the only caller of {@link PlaybackEngine#render}.
 * Control operations that touch the track or seek the engine (start/seek)
 * are posted to the same thread, so AudioTrack flush/pause and engine state
 * changes never race with a blocking write.
 */
final class PcmOutputWriter {

    private static final String TAG = "PcmOutput";

    private static final int CHUNK_FRAMES = 1024;

    private final PlaybackEngine engine;
    private final Object lock = new Object();
    private final ArrayDeque<Runnable> commands = new ArrayDeque<Runnable>();
    private final float[] renderBuffer = new float[CHUNK_FRAMES * PlaybackEngine.CHANNELS];

    private Thread thread;
    private AudioTrack track;
    private volatile boolean running;
    private volatile boolean paused = true;
    private float volume = 1f;
    private boolean released;

    PcmOutputWriter(PlaybackEngine engine) {
        this.engine = engine;
    }

    void start() {
        synchronized (lock) {
            if (thread != null) {
                return;
            }
            running = true;
            thread = new Thread(new Runnable() {
                @Override
                public void run() {
                    writerLoop();
                }
            }, "pcm-output");
            thread.start();
        }
    }

    boolean isPaused() {
        return paused;
    }

    int audioSessionId() {
        AudioTrack t;
        synchronized (lock) {
            t = track;
        }
        return t != null ? t.getAudioSessionId() : 0;
    }

    void play() {
        synchronized (lock) {
            paused = false;
            if (track != null) {
                try {
                    track.play();
                } catch (IllegalStateException e) {
                    Log.w(TAG, "AudioTrack.play failed: " + e);
                }
            }
            lock.notifyAll();
        }
    }

    void pause() {
        synchronized (lock) {
            paused = true;
            if (track != null) {
                try {
                    track.pause();
                } catch (IllegalStateException e) {
                    Log.w(TAG, "AudioTrack.pause failed: " + e);
                }
            }
            lock.notifyAll();
        }
    }

    void setVolume(float value) {
        synchronized (lock) {
            volume = value;
            if (track != null) {
                try {
                    track.setVolume(value);
                } catch (RuntimeException ignored) {
                }
            }
        }
    }

    void setSpeed(final float speed, final float pitch) {
        runSync(new Runnable() {
            @Override
            public void run() {
                if (track == null) {
                    return;
                }
                try {
                    android.media.PlaybackParams params =
                            new android.media.PlaybackParams();
                    params.setSpeed(Math.max(0.1f, Math.min(5f, speed)));
                    params.setPitch(Math.max(0.1f, Math.min(5f, pitch)));
                    track.setPlaybackParams(params);
                    // setPlaybackParams can start a paused track on some
                    // devices; re-assert the intended pause/play state.
                    if (paused) {
                        track.pause();
                    } else if (track.getPlayState() != AudioTrack.PLAYSTATE_PLAYING) {
                        track.play();
                    }
                } catch (RuntimeException e) {
                    Log.w(TAG, "AudioTrack.setPlaybackParams failed: " + e);
                }
            }
        });
    }

    /** Runs a command on the writer thread and waits for its completion. */
    void runSync(final Runnable command) {
        if (Thread.currentThread() == thread) {
            command.run();
            return;
        }
        final Object done = new Object();
        final boolean[] finished = new boolean[1];
        final RuntimeException[] failure = new RuntimeException[1];
        Runnable wrapped = new Runnable() {
            @Override
            public void run() {
                try {
                    command.run();
                } catch (RuntimeException e) {
                    failure[0] = e;
                } finally {
                    synchronized (done) {
                        finished[0] = true;
                        done.notifyAll();
                    }
                }
            }
        };
        synchronized (lock) {
            if (thread == null || released) {
                // Writer not running: execute directly so state still applies.
                command.run();
                return;
            }
            commands.add(wrapped);
            lock.notifyAll();
        }
        synchronized (done) {
            while (!finished[0]) {
                try {
                    done.wait();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return;
                }
            }
        }
        if (failure[0] != null) {
            throw failure[0];
        }
    }

    /** Flushes AudioTrack and runs the engine action on the writer thread. */
    void flushAndRun(final Runnable engineAction, final boolean resumeIfNotPaused) {
        runSync(new Runnable() {
            @Override
            public void run() {
                if (track != null) {
                    try {
                        track.pause();
                        track.flush();
                    } catch (IllegalStateException e) {
                        Log.w(TAG, "AudioTrack flush failed: " + e);
                    }
                }
                engineAction.run();
                if (track != null && resumeIfNotPaused) {
                    try {
                        track.play();
                    } catch (IllegalStateException e) {
                        Log.w(TAG, "AudioTrack play failed: " + e);
                    }
                }
            }
        });
    }

    void release() {
        Thread t;
        synchronized (lock) {
            released = true;
            running = false;
            paused = true;
            if (track != null) {
                try {
                    track.pause();
                } catch (RuntimeException ignored) {
                }
            }
            lock.notifyAll();
            t = thread;
        }
        if (t != null) {
            try {
                t.join(2000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        synchronized (lock) {
            if (track != null) {
                try {
                    track.pause();
                    track.flush();
                    track.stop();
                } catch (RuntimeException ignored) {
                }
                try {
                    track.release();
                } catch (RuntimeException ignored) {
                }
                track = null;
            }
            thread = null;
        }
    }

    private void writerLoop() {
        try {
            AudioTrack created = createTrack();
            Log.i(TAG, "AudioTrack created session=" + created.getAudioSessionId()
                    + " rate=" + created.getSampleRate() + " buffer=" + created.getBufferSizeInFrames());
            synchronized (lock) {
                track = created;
                created.setVolume(volume);
                if (!paused && running) {
                    created.play();
                }
            }
            while (true) {
                Runnable command = null;
                synchronized (lock) {
                    if (!running) {
                        break;
                    }
                    if (!commands.isEmpty()) {
                        command = commands.pollFirst();
                    } else if (paused) {
                        try {
                            lock.wait();
                        } catch (InterruptedException e) {
                            Thread.currentThread().interrupt();
                            break;
                        }
                        continue;
                    }
                }
                if (command != null) {
                    try {
                        command.run();
                    } catch (RuntimeException e) {
                        Log.w(TAG, "writer command failed: " + e, e);
                    }
                    continue;
                }
                boolean stillPaused = paused;
                if (stillPaused) {
                    continue;
                }
                int frames;
                try {
                    frames = engine.render(renderBuffer, CHUNK_FRAMES);
                } catch (RuntimeException e) {
                    Log.w(TAG, "engine render failed: " + e, e);
                    frames = 0;
                }
                if (frames > 0) {
                    int written;
                    try {
                        written = track.write(renderBuffer, 0,
                                frames * PlaybackEngine.CHANNELS, AudioTrack.WRITE_BLOCKING);
                    } catch (RuntimeException e) {
                        Log.w(TAG, "AudioTrack.write failed: " + e, e);
                        written = 0;
                    }
                    if (written < 0) {
                        Log.w(TAG, "AudioTrack.write error " + written);
                        try {
                            Thread.sleep(10L);
                        } catch (InterruptedException e) {
                            Thread.currentThread().interrupt();
                            break;
                        }
                    }
                } else {
                    try {
                        Thread.sleep(2L);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        break;
                    }
                }
            }
        } catch (RuntimeException e) {
            Log.e(TAG, "writer loop fatal: " + e, e);
        } finally {
            synchronized (lock) {
                if (track != null) {
                    try {
                        track.release();
                    } catch (RuntimeException ignored) {
                    }
                    track = null;
                }
            }
        }
    }

    private static AudioTrack createTrack() {
        AudioAttributes attributes = new AudioAttributes.Builder()
                .setUsage(AudioAttributes.USAGE_MEDIA)
                .setContentType(AudioAttributes.CONTENT_TYPE_MUSIC)
                .build();
        AudioFormat format = new AudioFormat.Builder()
                .setEncoding(AudioFormat.ENCODING_PCM_FLOAT)
                .setSampleRate(PlaybackEngine.SAMPLE_RATE)
                .setChannelMask(AudioFormat.CHANNEL_OUT_STEREO)
                .build();
        int minBuffer = AudioTrack.getMinBufferSize(
                PlaybackEngine.SAMPLE_RATE, AudioFormat.CHANNEL_OUT_STEREO,
                AudioFormat.ENCODING_PCM_FLOAT);
        if (minBuffer <= 0) {
            minBuffer = PlaybackEngine.SAMPLE_RATE * 2 * 4 / 4;
        }
        int bufferBytes = Math.max(minBuffer * 2, CHUNK_FRAMES * 2 * 4 * 4);
        AudioTrack.Builder builder = new AudioTrack.Builder()
                .setAudioAttributes(attributes)
                .setAudioFormat(format)
                .setBufferSizeInBytes(bufferBytes)
                .setTransferMode(AudioTrack.MODE_STREAM);
        return builder.build();
    }
}
