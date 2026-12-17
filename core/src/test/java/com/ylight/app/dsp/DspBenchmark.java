package com.ylight.app.dsp;

import java.util.Arrays;

/**
 * Standalone benchmark for the DSP chain. Runs both on the JVM and on Android
 * via {@code dalvikvm -cp classes.dex com.ylight.app.dsp.DspBenchmark}; it uses
 * only the core dsp package, no Android APIs and no JUnit.
 */
public final class DspBenchmark {

    private static final int SR = 48000;
    private static final int CH = 2;

    private DspBenchmark() {
    }

    public static void main(String[] args) {
        System.out.println("DSP benchmark, arch=" + System.getProperty("os.arch")
                + ", vm=" + System.getProperty("java.vm.name")
                + " " + System.getProperty("java.vm.version"));

        float[] source = source();

        run("direct", DspSettings.DIRECT, source, 20);

        float[] graphic = {6f, 4f, 2f, 0f, -1f, -2f, 0f, 1f, 2f, 3f};
        run("eq10", new DspSettings.Builder()
                .eqBands(GraphicEq.toBands(graphic))
                .build(), source, 20);

        // Quiet tail: 1e-20 is still a normal float, 1e-40 is denormal.
        float[] quiet = source(1e-20f);
        run("eq10_quiet", new DspSettings.Builder()
                .eqBands(GraphicEq.toBands(graphic))
                .build(), quiet, 20);
        float[] denormal = source(1e-40f);
        run("eq10_denormal", new DspSettings.Builder()
                .eqBands(GraphicEq.toBands(graphic))
                .build(), denormal, 20);

        run("eq10+limiter", new DspSettings.Builder()
                .eqBands(GraphicEq.toBands(graphic))
                .limiterEnabled(true)
                .limiterCeilingDb(-0.5f)
                .limiterLookaheadMs(2f)
                .build(), source, 20);

        run("limiter", new DspSettings.Builder()
                .limiterEnabled(true)
                .limiterCeilingDb(-0.5f)
                .limiterLookaheadMs(2f)
                .build(), source, 20);

        EqBand[] parametric = {
                new EqBand(EqBand.Type.LOW_SHELF, 120f, 4f, 0.7f),
                new EqBand(EqBand.Type.PEAK, 400f, -3f, 1.0f),
                new EqBand(EqBand.Type.PEAK, 1000f, 2f, 1.2f),
                new EqBand(EqBand.Type.PEAK, 3000f, -2f, 1.4f),
                new EqBand(EqBand.Type.HIGH_SHELF, 8000f, 3f, 0.7f),
                new EqBand(EqBand.Type.HIGH_PASS, 30f, 0f, 0.707f)
        };
        run("parametric6", new DspSettings.Builder()
                .eqBands(parametric)
                .build(), source, 20);

        runConvolver(source);
    }

    /** Cost of the partitioned convolver with a 4096-tap kernel. */
    private static void runConvolver(float[] source) {
        float[] ir = new float[4096];
        for (int i = 0; i < ir.length; i++) {
            ir[i] = (float) (Math.exp(-i / 400.0) * Math.sin(i * 0.01));
        }
        PartitionedConvolver convolver = new PartitionedConvolver(128, ir);
        float[] work = new float[source.length];
        for (int i = 0; i < 3; i++) {
            System.arraycopy(source, 0, work, 0, work.length);
            convolver.process(work, 0, SR);
        }
        long[] times = new long[10];
        for (int r = 0; r < times.length; r++) {
            System.arraycopy(source, 0, work, 0, work.length);
            long t0 = System.nanoTime();
            convolver.process(work, 0, SR);
            times[r] = System.nanoTime() - t0;
        }
        Arrays.sort(times);
        report("convolver4k", times[times.length / 2]);
    }

    private static void run(String name, DspSettings settings, float[] source, int reps) {
        DspChain chain = new DspChain();
        chain.configure(SR, CH);
        chain.setSettings(settings);

        float[] work = new float[source.length];
        for (int i = 0; i < 5; i++) {
            System.arraycopy(source, 0, work, 0, work.length);
            chain.process(work, 0, SR);
        }

        long[] times = new long[reps];
        for (int r = 0; r < reps; r++) {
            System.arraycopy(source, 0, work, 0, work.length);
            long t0 = System.nanoTime();
            chain.process(work, 0, SR);
            times[r] = System.nanoTime() - t0;
        }
        Arrays.sort(times);
        report(name, times[reps / 2]);
    }

    private static void report(String name, long nanos) {
        double ms = nanos / 1e6;
        double xrt = 1000.0 / ms;
        System.out.printf("%-14s %9.3f ms/s  %8.1fxRT  ~%6.2f%% of one core%n",
                name, ms, xrt, 100.0 / xrt);
    }

    private static float[] source() {
        return source(0.25f);
    }

    private static float[] source(float amplitude) {
        float[] buf = new float[SR * CH];
        double phase = 0;
        for (int n = 0; n < SR; n++) {
            float x = (float) (amplitude * Math.sin(phase));
            phase += 2 * Math.PI * 997.0 / SR;
            buf[n * CH] = x;
            buf[n * CH + 1] = x;
        }
        return buf;
    }
}
