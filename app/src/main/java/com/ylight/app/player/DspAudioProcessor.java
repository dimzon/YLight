package com.ylight.app.player;

import android.content.Context;

import androidx.media3.common.C;
import androidx.media3.common.audio.AudioProcessor;

import com.ylight.app.dsp.DspChain;
import com.ylight.app.dsp.DspSettings;
import com.ylight.app.dsp.Resampler;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import java.nio.ShortBuffer;

/**
 * Media3 adapter for the pure-Java DSP chain.
 *
 * <p>Supported input is PCM 16/32-bit or float, mono/stereo. Anything else is
 * passed through untouched. In direct mode the input buffer is forwarded
 * as-is (zero copy, no conversion): the processor stays in the sink chain so
 * that toggling DSP at runtime works without restarting playback, but it does
 * no work at all.
 */
public final class DspAudioProcessor implements AudioProcessor {

    /** Fixed output rate of the optional high-quality resampler. */
    private static final int RESAMPLE_TARGET_HZ = 48000;

    private final Context context;
    private final boolean debuggable;
    private final DspController dsp;
    private final DspChain chain = new DspChain();
    private final Resampler resampler = new Resampler();
    /** Live BS.1770 meter; runs only while a UI surface shows the readout. */
    private final com.ylight.app.dsp.LoudnessMeter loudnessMeter =
            new com.ylight.app.dsp.LoudnessMeter();

    private AudioFormat format;
    private boolean supported;
    private boolean ended;
    private ByteBuffer pending = EMPTY_BUFFER;
    private ByteBuffer output = EMPTY_BUFFER;
    private ShortBuffer outputShort;
    private IntBuffer outputInt;
    private FloatBuffer outputFloat;
    private float[] scratch = new float[0];
    private float[] resampled = new float[0];
    private short[] shortScratch = new short[0];
    private int[] intScratch = new int[0];
    private DspSettings applied;
    private com.ylight.app.dsp.PartitionedConvolver[] appliedBank;
    private com.ylight.app.dsp.PartitionedConvolver[] appliedHrirBank;
    private float appliedYaw;
    private boolean resample;

    // Debug-only energy meter: proves head yaw changes the binaural output.
    private double debugEnergyL;
    private double debugEnergyR;
    private long debugMeterMs;

    public DspAudioProcessor(Context context) {
        this.context = context.getApplicationContext();
        this.debuggable = (context.getApplicationInfo().flags
                & android.content.pm.ApplicationInfo.FLAG_DEBUGGABLE) != 0;
        this.dsp = com.ylight.app.AppWiring.dsp();
    }

    @Override
    public AudioFormat configure(AudioFormat inputFormat) {
        format = inputFormat;
        supported = bytesPerSample(inputFormat.encoding) > 0
                && inputFormat.channelCount >= 1
                && inputFormat.channelCount <= 2;
        resample = false;
        if (supported) {
            chain.configure(inputFormat.sampleRate, inputFormat.channelCount);
            chain.setDitherLsb(ditherLsb(inputFormat.encoding));
            loudnessMeter.configure(inputFormat.sampleRate,
                    inputFormat.channelCount);
            // Configure is not the audio callback: building the FFT banks for
            // the new channel layout here is fine.
            dsp.setAudioChannels(inputFormat.channelCount);
            applied = dsp.settings();
            chain.setSettings(applied);
            appliedBank = dsp.preparedConvolvers();
            appliedHrirBank = dsp.preparedHrir();
            chain.commitImpulseResponse(appliedBank);
            chain.commitHrirProfile(appliedHrirBank);
            if (applied.resamplerEnabled
                    && inputFormat.sampleRate != RESAMPLE_TARGET_HZ) {
                resampler.configure(inputFormat.sampleRate, RESAMPLE_TARGET_HZ,
                        inputFormat.channelCount);
                resample = true;
            }
        }
        return resample
                ? new AudioFormat(RESAMPLE_TARGET_HZ, inputFormat.channelCount,
                        inputFormat.encoding)
                : inputFormat;
    }

    @Override
    public boolean isActive() {
        return supported;
    }

    @Override
    public void queueInput(ByteBuffer inputBuffer) {
        if (!supported) {
            pending = inputBuffer;
            return;
        }
        DspSettings settings = dsp.settings();
        if (settings != applied) {
            applied = settings;
            chain.setSettings(settings);
        }
        // The banks are prepared on control threads; here it is only a
        // reference swap, so it is safe on the audio thread.
        com.ylight.app.dsp.PartitionedConvolver[] bank = dsp.preparedConvolvers();
        if (bank != appliedBank) {
            appliedBank = bank;
            chain.commitImpulseResponse(bank);
        }
        com.ylight.app.dsp.PartitionedConvolver[] hrirBank = dsp.preparedHrir();
        if (hrirBank != appliedHrirBank) {
            appliedHrirBank = hrirBank;
            chain.commitHrirProfile(hrirBank);
        }
        float yaw = dsp.headYawDeg();
        if (yaw != appliedYaw) {
            appliedYaw = yaw;
            chain.setHeadYawDeg(yaw);
        }
        if (!chain.isActive() && !resample && !dsp.isLoudnessMetering()) {
            // Direct mode: forward the caller's buffer without touching it.
            pending = inputBuffer;
            return;
        }
        int bytesPerFrame = bytesPerSample(format.encoding) * format.channelCount;
        int frames = inputBuffer.remaining() / bytesPerFrame;
        if (frames <= 0) {
            pending = inputBuffer;
            return;
        }
        int samples = frames * format.channelCount;
        ensureScratch(samples);
        read(inputBuffer, samples);
        chain.process(scratch, 0, frames);
        if (dsp.isLoudnessMetering()) {
            // Track boundary arrives via the controller; the reset itself
            // must happen here, on the audio thread, at a block boundary.
            if (dsp.takeLoudnessReset()) {
                loudnessMeter.reset();
            }
            loudnessMeter.process(scratch, 0, frames);
            dsp.setMomentaryLufs((float) loudnessMeter.momentaryLufs());
        }
        if (debuggable && format.channelCount == 2) {
            for (int n = 0; n < samples; n += 2) {
                debugEnergyL += scratch[n] * scratch[n];
                debugEnergyR += scratch[n + 1] * scratch[n + 1];
            }
            long now = android.os.SystemClock.uptimeMillis();
            if (now - debugMeterMs >= 1000) {
                android.util.Log.d("DspHead", "yaw=" + appliedYaw
                        + " lat=" + chain.latencyFrames()
                        + " eL=" + (long) debugEnergyL + " eR=" + (long) debugEnergyR);
                debugEnergyL = 0;
                debugEnergyR = 0;
                debugMeterMs = now;
            }
        }
        if (resample) {
            int needed = resampler.maxOutputFrames(frames) * format.channelCount;
            if (resampled.length < needed) {
                resampled = new float[needed];
            }
            int outFrames = resampler.process(scratch, 0, frames, resampled, 0);
            write(resampled, outFrames * format.channelCount);
        } else {
            write(scratch, samples);
        }
        pending = output;
    }

    @Override
    public void queueEndOfStream() {
        ended = true;
    }

    @Override
    public ByteBuffer getOutput() {
        ByteBuffer out = pending;
        pending = EMPTY_BUFFER;
        return out;
    }

    @Override
    public boolean isEnded() {
        return ended && pending == EMPTY_BUFFER;
    }

    @Override
    public void flush() {
        chain.reset();
        resampler.reset();
        loudnessMeter.reset();
        pending = EMPTY_BUFFER;
        ended = false;
        applied = null;
    }

    @Override
    public void reset() {
        flush();
        format = null;
        supported = false;
        output = EMPTY_BUFFER;
        scratch = new float[0];
        resampled = new float[0];
        shortScratch = new short[0];
        intScratch = new int[0];
    }

    /** One LSB of the real output format; float output is not quantised. */
    private static float ditherLsb(int encoding) {
        switch (encoding) {
            case C.ENCODING_PCM_16BIT:
                return 1f / 32768f;
            case C.ENCODING_PCM_32BIT:
                return 1f / 2147483648f;
            default:
                return 0f;
        }
    }

    private static int bytesPerSample(int encoding) {
        switch (encoding) {
            case C.ENCODING_PCM_16BIT:
                return 2;
            case C.ENCODING_PCM_32BIT:
            case C.ENCODING_PCM_FLOAT:
                return 4;
            default:
                return 0;
        }
    }

    private void ensureScratch(int samples) {
        if (scratch.length < samples) {
            scratch = new float[samples];
        }
        // Grow only the integer scratch the active encoding actually uses.
        if (format.encoding == C.ENCODING_PCM_16BIT) {
            if (shortScratch.length < samples) {
                shortScratch = new short[samples];
            }
        } else if (format.encoding == C.ENCODING_PCM_32BIT) {
            if (intScratch.length < samples) {
                intScratch = new int[samples];
            }
        }
    }

    private void read(ByteBuffer input, int samples) {
        switch (format.encoding) {
            case C.ENCODING_PCM_16BIT: {
                // Bulk copy out of the direct buffer, then convert: a
                // per-sample ShortBuffer.get() is several times slower.
                input.asShortBuffer().get(shortScratch, 0, samples);
                for (int i = 0; i < samples; i++) {
                    scratch[i] = shortScratch[i] / 32768f;
                }
                break;
            }
            case C.ENCODING_PCM_32BIT: {
                input.asIntBuffer().get(intScratch, 0, samples);
                for (int i = 0; i < samples; i++) {
                    scratch[i] = intScratch[i] / 2147483648f;
                }
                break;
            }
            case C.ENCODING_PCM_FLOAT: {
                input.asFloatBuffer().get(scratch, 0, samples);
                break;
            }
            default:
                throw new IllegalStateException("encoding " + format.encoding);
        }
        input.position(input.limit());
    }

    private void write(float[] source, int samples) {
        int bytes = samples * bytesPerSample(format.encoding);
        if (output.capacity() < bytes) {
            output = ByteBuffer.allocateDirect(bytes).order(ByteOrder.nativeOrder());
            // The views are tied to this buffer; cache them (no per-buffer GC).
            outputShort = output.asShortBuffer();
            outputInt = output.asIntBuffer();
            outputFloat = output.asFloatBuffer();
        }
        output.clear();
        switch (format.encoding) {
            case C.ENCODING_PCM_16BIT: {
                for (int i = 0; i < samples; i++) {
                    int v = Math.round(source[i] * 32767f);
                    if (v > 32767) {
                        v = 32767;
                    } else if (v < -32768) {
                        v = -32768;
                    }
                    shortScratch[i] = (short) v;
                }
                outputShort.clear();
                outputShort.put(shortScratch, 0, samples);
                break;
            }
            case C.ENCODING_PCM_32BIT: {
                for (int i = 0; i < samples; i++) {
                    // Java saturates float -> int, NaN maps to 0.
                    intScratch[i] = (int) (source[i] * 2147483648f);
                }
                outputInt.clear();
                outputInt.put(intScratch, 0, samples);
                break;
            }
            case C.ENCODING_PCM_FLOAT: {
                outputFloat.clear();
                for (int i = 0; i < samples; i++) {
                    float v = source[i];
                    outputFloat.put(Float.isFinite(v) ? v : 0f);
                }
                break;
            }
            default:
                throw new IllegalStateException("encoding " + format.encoding);
        }
        output.position(0);
        output.limit(bytes);
    }
}
