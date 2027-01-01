package com.ylight.app.ml;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.Locale;

/**
 * Pure-Java music/non-music title classifier.
 *
 * <p>The model is a symmetric int8 table over hashed character 3/4/5-grams
 * of {@code title + " " + author}. Feature extraction mirrors training
 * exactly: lower-case, pad with one space on both sides, then FNV-1a over
 * UTF-16 code units for windows of length 3, 4 and 5. A table byte of -128
 * marks a bucket unseen during training and is excluded from both the sum
 * and the normalization count.</p>
 */
public final class TitleMusicClassifier {
    /** Probability at or above which a title is kept as music. */
    public static final float MUSIC_THRESHOLD = 0.50f;

    private static final String MAGIC = "RTM1";
    private static final int HEADER_SIZE = 16;
    private static final byte UNUSED = (byte) -128;
    private static final int FNV_OFFSET = 0x811C9DC5;
    private static final int FNV_PRIME = 0x01000193;

    private final int mask;
    private final float bias;
    private final float scale;
    private final byte[] table;

    public TitleMusicClassifier(byte[] modelBytes) throws IOException {
        if (modelBytes == null || modelBytes.length < HEADER_SIZE) {
            throw new IOException("Music model is too short");
        }
        ByteBuffer buffer = ByteBuffer.wrap(modelBytes).order(ByteOrder.LITTLE_ENDIAN);
        byte[] magic = new byte[4];
        buffer.get(magic);
        if (!MAGIC.equals(new String(magic, "UTF-8"))) {
            throw new IOException("Music model has a bad header");
        }
        int buckets = buffer.getInt();
        if (buckets <= 0 || (buckets & (buckets - 1)) != 0
                || modelBytes.length != HEADER_SIZE + buckets) {
            throw new IOException("Music model size does not match its header");
        }
        mask = buckets - 1;
        bias = buffer.getFloat();
        scale = buffer.getFloat();
        table = new byte[buckets];
        buffer.get(table);
    }

    /** Loads the model bundled as a classpath resource in the core jar. */
    public static TitleMusicClassifier loadBundled() throws IOException {
        try (InputStream input = TitleMusicClassifier.class
                .getResourceAsStream("/music_title_model_int8.bin")) {
            if (input == null) {
                throw new IOException("Bundled music model resource is missing");
            }
            ByteArrayOutputStream output = new ByteArrayOutputStream();
            byte[] chunk = new byte[8192];
            int read;
            while ((read = input.read(chunk)) != -1) {
                output.write(chunk, 0, read);
            }
            return new TitleMusicClassifier(output.toByteArray());
        }
    }

    public boolean isMusic(String title, String author) {
        return predictProbability(title, author) >= MUSIC_THRESHOLD;
    }

    public float predictProbability(String title, String author) {
        String safeTitle = title == null ? "" : title;
        String safeAuthor = author == null ? "" : author;
        String combined = safeTitle + " " + safeAuthor;
        char[] units = (" " + combined.toLowerCase(Locale.ROOT) + " ").toCharArray();
        int[] found = new int[Math.max(3, units.length * 3)];
        int foundCount = 0;
        for (int start = 0; start < units.length; start++) {
            int hash = FNV_OFFSET;
            for (int offset = 0; offset < 5; offset++) {
                int pos = start + offset;
                if (pos >= units.length) {
                    break;
                }
                hash = (hash ^ units[pos]) * FNV_PRIME;
                if (offset >= 2) {
                    found[foundCount++] = (hash ^ (hash >>> 16)) & mask;
                }
            }
        }
        Arrays.sort(found, 0, foundCount);
        int sum = 0;
        int used = 0;
        int previous = -1;
        for (int i = 0; i < foundCount; i++) {
            int bucket = found[i];
            if (bucket == previous) {
                continue;
            }
            previous = bucket;
            byte weight = table[bucket];
            if (weight != UNUSED) {
                sum += weight;
                used++;
            }
        }
        double logit = bias + scale * sum / Math.sqrt(Math.max(1, used));
        return (float) sigmoid(logit);
    }

    private static double sigmoid(double value) {
        if (value >= 0) {
            double exp = Math.exp(-value);
            return 1.0 / (1.0 + exp);
        }
        double exp = Math.exp(value);
        return exp / (1.0 + exp);
    }
}
