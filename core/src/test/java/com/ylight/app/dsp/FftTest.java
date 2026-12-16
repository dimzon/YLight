package com.ylight.app.dsp;

import org.junit.Test;

import java.util.Random;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public final class FftTest {

    @Test
    public void roundTripRestoresTheSignal() {
        int n = 1024;
        Fft fft = new Fft(n);
        Random random = new Random(1);
        double[] re = new double[n];
        double[] im = new double[n];
        for (int i = 0; i < n; i++) {
            re[i] = random.nextDouble() - 0.5;
            im[i] = random.nextDouble() - 0.5;
        }
        double[] re0 = re.clone();
        double[] im0 = im.clone();
        fft.forward(re, im);
        fft.inverse(re, im);
        for (int i = 0; i < n; i++) {
            assertEquals(re0[i], re[i], 1e-9);
            assertEquals(im0[i], im[i], 1e-9);
        }
    }

    @Test
    public void impulseIsFlat() {
        int n = 256;
        Fft fft = new Fft(n);
        double[] re = new double[n];
        double[] im = new double[n];
        re[0] = 1;
        fft.forward(re, im);
        for (int i = 0; i < n; i++) {
            assertEquals(1.0, re[i], 1e-12);
            assertEquals(0.0, im[i], 1e-12);
        }
    }

    @Test
    public void sinePeaksAtItsBin() {
        int n = 512;
        int bin = 37;
        Fft fft = new Fft(n);
        double[] re = new double[n];
        double[] im = new double[n];
        for (int i = 0; i < n; i++) {
            re[i] = Math.cos(2.0 * Math.PI * bin * i / n);
        }
        fft.forward(re, im);
        for (int k = 0; k < n; k++) {
            double magnitude = Math.hypot(re[k], im[k]);
            if (k == bin || k == n - bin) {
                assertEquals(n / 2.0, magnitude, 1e-9);
            } else {
                assertTrue("bin " + k + " = " + magnitude, magnitude < 1e-9);
            }
        }
    }

    @Test
    public void parsevalHolds() {
        int n = 256;
        Fft fft = new Fft(n);
        Random random = new Random(2);
        double[] re = new double[n];
        double[] im = new double[n];
        double timeEnergy = 0;
        for (int i = 0; i < n; i++) {
            re[i] = random.nextDouble() - 0.5;
            timeEnergy += re[i] * re[i];
        }
        fft.forward(re, im);
        double freqEnergy = 0;
        for (int i = 0; i < n; i++) {
            freqEnergy += re[i] * re[i] + im[i] * im[i];
        }
        assertEquals(timeEnergy, freqEnergy / n, 1e-9);
    }
}
