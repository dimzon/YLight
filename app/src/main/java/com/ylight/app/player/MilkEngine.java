package com.ylight.app.player;

import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.TreeMap;

import com.ylight.app.player.gen.GeneratedEel;

/**
 * Simplified CPU MilkDrop2 engine: parses bundled .milk presets ([preset00]
 * params plus per-frame/per-pixel/warp/comp EEL code fragments) and renders
 * a warp-feedback image at 192x144. This is an approximation of the DirectX
 * shader pipeline (warp transform, decay feedback, comp multipliers, wave
 * overlay), not a bit-exact port. Preset code blocks were transpiled
 * to Java at build time (see gen/GeneratedEel); no EEL interpreter.
 */
public final class MilkEngine {

    public static final int WIDTH = 192;
    public static final int HEIGHT = 144;

    private static final int SPEC_POINTS = 256;
    private static final int AUTO_CYCLE_FRAMES = 60 * 12;
    private static final float DEFAULT_DECAY = 0.98f;

    private final Eel.Context ctx = new Eel.Context();
    private File presetDirRoot;
    private final List<File> presetFiles = new ArrayList<>();
    // Bundled mode: preset relative paths from the classpath index
    // (src/main/resources/presets/milk/index.txt), read via the
    // classloader; no files on the device.
    private List<String> bundledPresets;
    private int presetIndex = -1;
    private String presetName = "";
    private Eel.Program initCode;
    private Eel.Program frameCode;
    private Eel.Program warpCode;
    private Eel.Program pixelCode;
    private Eel.Program compCode;
    private boolean presetLoaded;

    private int[] prev = new int[WIDTH * HEIGHT];
    private int[] curr = new int[WIDTH * HEIGHT];
    private final float[] spec256 = new float[SPEC_POINTS];
    private final float[] wave256 = new float[SPEC_POINTS];

    // Per-frame variable slots resolved once against the single
    // long-lived context (the engine used to do ~18 HashMap lookups
    // and 512 string concatenations per pixel/frame by name).
    private int[] specSlots;
    private int[] waveSlots;
    private int slotX = -1;
    private int slotY;
    private int slotRad;
    private int slotAng;
    private int slotZoom;
    private int slotRot;
    private int slotCx;
    private int slotCy;
    private int slotDx;
    private int slotDy;
    private int slotWarp;
    private int slotSx;
    private int slotSy;
    private int slotRed;
    private int slotGreen;
    private int slotBlue;
    private int slotAlpha;
    private int slotZoomExp;
    private float[] radTable;
    private float[] angTable;

    private void ensureFrameSlots() {
        if (slotX >= 0) {
            return;
        }
        slotX = ctx.slotFor("x");
        slotY = ctx.slotFor("y");
        slotRad = ctx.slotFor("rad");
        slotAng = ctx.slotFor("ang");
        slotZoom = ctx.slotFor("zoom");
        slotRot = ctx.slotFor("rot");
        slotCx = ctx.slotFor("cx");
        slotCy = ctx.slotFor("cy");
        slotDx = ctx.slotFor("dx");
        slotDy = ctx.slotFor("dy");
        slotWarp = ctx.slotFor("warp");
        slotSx = ctx.slotFor("sx");
        slotSy = ctx.slotFor("sy");
        slotRed = ctx.slotFor("red");
        slotGreen = ctx.slotFor("green");
        slotBlue = ctx.slotFor("blue");
        slotAlpha = ctx.slotFor("alpha");
        slotZoomExp = ctx.slotFor("fZoomExponent");
        specSlots = new int[SPEC_POINTS];
        waveSlots = new int[SPEC_POINTS];
        for (int i = 0; i < SPEC_POINTS; i++) {
            specSlots[i] = ctx.slotFor("spec_" + i);
            waveSlots[i] = ctx.slotFor("wave_" + i);
        }
        radTable = new float[WIDTH * HEIGHT];
        angTable = new float[WIDTH * HEIGHT];
        for (int py = 0; py < HEIGHT; py++) {
            float y01 = (py + 0.5f) / HEIGHT;
            float y = y01 * 2f - 1f;
            for (int px = 0; px < WIDTH; px++) {
                float x01 = (px + 0.5f) / WIDTH;
                float x = x01 * 2f - 1f;
                int idx = py * WIDTH + px;
                radTable[idx] = (float) Math.sqrt(x * x + y * y);
                angTable[idx] = (float) Math.atan2(y, x);
            }
        }
    }

    private float bass;
    private float mid;
    private float treb;
    private float bassAtt;
    private float midAtt;
    private float trebAtt;
    private long frameIndex;
    private long startMs = -1L;
    private int framesSinceLoad;

    public int width() {
        return WIDTH;
    }

    public int height() {
        return HEIGHT;
    }

    public String presetName() {
        return presetName;
    }

    public int presetCount() {
        return bundledPresets != null ? bundledPresets.size()
                : presetFiles.size();
    }

    public void loadPresetDir(File dir) {
        presetDirRoot = dir;
        bundledPresets = null;
        List<File> found = new ArrayList<>();
        if (dir != null && dir.isDirectory()) {
            collect(dir, found);
        }
        Collections.sort(found, (a, b) -> a.getPath().compareTo(b.getPath()));
        presetFiles.clear();
        presetFiles.addAll(found);
        presetIndex = -1;
    }

    /**
     * Loads the bundled preset index from classpath resources
     * (presets/milk/index.txt, same relative-path order as the
     * directory scan). Used by the app; loadPresetDir remains for
     * desktop bench tools.
     */
    public boolean loadBundledPresets() {
        List<String> lines = readResourceLines("presets/milk/index.txt");
        if (lines == null || lines.isEmpty()) {
            return false;
        }
        presetDirRoot = null;
        presetFiles.clear();
        bundledPresets = lines;
        presetIndex = -1;
        presetLoaded = false;
        return true;
    }

    private static List<String> readResourceLines(String path) {
        InputStream in = MilkEngine.class.getClassLoader()
                .getResourceAsStream(path);
        if (in == null) {
            return null;
        }
        List<String> out = new ArrayList<>();
        try {
            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(in, StandardCharsets.UTF_8));
            String line;
            while ((line = reader.readLine()) != null) {
                if (!line.isEmpty()) {
                    out.add(line);
                }
            }
            reader.close();
        } catch (IOException e) {
            return null;
        }
        return out;
    }

    private static void collect(File dir, List<File> out) {
        File[] kids = dir.listFiles();
        if (kids == null) {
            return;
        }
        for (File kid : kids) {
            if (kid.isDirectory()) {
                collect(kid, out);
            } else if (kid.getName().toLowerCase().endsWith(".milk")) {
                out.add(kid);
            }
        }
    }

    public boolean loadPreset(int index) {
        int count = presetCount();
        if (count == 0) {
            loadBuiltinPreset();
            return false;
        }
        int idx = ((index % count) + count) % count;
        if (idx == presetIndex && presetLoaded) {
            return true;
        }
        String rel = bundledPresets != null ? bundledPresets.get(idx)
                : relPresetPath(presetFiles.get(idx));
        try {
            String text = bundledPresets != null
                    ? readResourceText(rel)
                    : readText(presetFiles.get(idx));
            if (text == null || !parsePreset(text, rel)) {
                return false;
            }
            presetIndex = idx;
            int slash = rel.lastIndexOf('/');
            presetName = slash >= 0 ? rel.substring(slash + 1) : rel;
            return true;
        } catch (IOException e) {
            return false;
        }
    }

    private static String readResourceText(String rel) throws IOException {
        InputStream in = MilkEngine.class.getClassLoader()
                .getResourceAsStream("presets/milk/" + rel);
        if (in == null) {
            return null;
        }
        try {
            ByteArrayOutputStream out = new ByteArrayOutputStream();
            byte[] buf = new byte[8192];
            int n;
            while ((n = in.read(buf)) > 0) {
                out.write(buf, 0, n);
            }
            return new String(out.toByteArray(), StandardCharsets.ISO_8859_1);
        } finally {
            in.close();
        }
    }

    private void loadBuiltinPreset() {
        presetName = "builtin";
        presetLoaded = true;
        presetIndex = -1;
        initCode = null;
        frameCode = null;
        warpCode = null;
        pixelCode = null;
        compCode = null;
        ctx.set("fDecay", DEFAULT_DECAY);
        ctx.set("zoom", 1.01f);
        ctx.set("rot", 0.01f);
        ctx.set("cx", 0.5f);
        ctx.set("cy", 0.5f);
        ctx.set("dx", 0f);
        ctx.set("dy", 0f);
        ctx.set("warp", 0.02f);
        ctx.set("sx", 1f);
        ctx.set("sy", 1f);
        ctx.set("nWaveMode", 1f);
        ctx.set("wave_r", 1f);
        ctx.set("wave_g", 1f);
        ctx.set("wave_b", 1f);
        ctx.set("wave_y", 0.5f);
        ctx.set("wave_scale", 1f);
    }

    private static String readText(File file) throws IOException {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        FileInputStream in = new FileInputStream(file);
        try {
            byte[] buf = new byte[8192];
            int n;
            while ((n = in.read(buf)) > 0) {
                out.write(buf, 0, n);
            }
        } finally {
            in.close();
        }
        return new String(out.toByteArray(), StandardCharsets.ISO_8859_1);
    }

    private String relPresetPath(File f) {
        String root = presetDirRoot == null ? "" : presetDirRoot.getPath();
        String p = f.getPath();
        String r = root.isEmpty() || !p.startsWith(root) ? p : p.substring(root.length());
        while (r.startsWith("/") || r.startsWith("\\")) {
            r = r.substring(1);
        }
        return r.replace('\\', '/');
    }

    private boolean parsePreset(String text, String rel) {
        TreeMap<Integer, StringBuilder> frameInit = new TreeMap<>();
        TreeMap<Integer, StringBuilder> frame = new TreeMap<>();
        TreeMap<Integer, StringBuilder> warp = new TreeMap<>();
        TreeMap<Integer, StringBuilder> pixel = new TreeMap<>();
        TreeMap<Integer, StringBuilder> comp = new TreeMap<>();
        java.util.HashMap<String, Float> params = new java.util.HashMap<>();
        String section = "";
        for (String rawLine : text.split("\r?\n")) {
            String line = rawLine.trim();
            if (line.startsWith("[") && line.endsWith("]")) {
                section = line.substring(1, line.length() - 1).trim();
                continue;
            }
            if (!"preset00".equals(section)) {
                continue;
            }
            int eq = line.indexOf('=');
            if (eq < 0) {
                continue;
            }
            String key = line.substring(0, eq).trim();
            String value = line.substring(eq + 1).trim();
            TreeMap<Integer, StringBuilder> codeTarget = null;
            Integer fragIndex = null;
            if (key.startsWith("per_frame_init_")) {
                codeTarget = frameInit;
                fragIndex = parseSuffix(key.substring("per_frame_init_".length()));
            } else if (key.startsWith("per_frame_")) {
                codeTarget = frame;
                fragIndex = parseSuffix(key.substring("per_frame_".length()));
            } else if (key.startsWith("warp_")) {
                codeTarget = warp;
                fragIndex = parseSuffix(key.substring("warp_".length()));
            } else if (key.startsWith("per_pixel_")) {
                codeTarget = pixel;
                fragIndex = parseSuffix(key.substring("per_pixel_".length()));
            } else if (key.startsWith("comp_")) {
                codeTarget = comp;
                fragIndex = parseSuffix(key.substring("comp_".length()));
            }
            if (codeTarget != null && fragIndex != null) {
                StringBuilder sb = codeTarget.get(fragIndex);
                if (sb == null) {
                    sb = new StringBuilder();
                    codeTarget.put(fragIndex, sb);
                }
                sb.append(value).append('\n');
                continue;
            }
            try {
                params.put(key, Float.parseFloat(value));
            } catch (NumberFormatException ignored) {
            }
        }
        // Reset preset variables: params first, code variables default 0.
        for (java.util.Map.Entry<String, Float> e : params.entrySet()) {
            ctx.set(e.getKey(), e.getValue());
        }
        for (int i = 1; i <= 8; i++) {
            ctx.set("q" + i, 0f);
            ctx.set("t" + i, 0f);
        }
        // Transpiled Java programs for the bundled preset of this path;
        // unknown/user presets simply have no script programs.
        initCode = GeneratedEel.program(rel + "|M|init");
        frameCode = GeneratedEel.program(rel + "|M|frame");
        warpCode = GeneratedEel.program(rel + "|M|warp");
        pixelCode = GeneratedEel.program(rel + "|M|pixel");
        compCode = GeneratedEel.program(rel + "|M|comp");
        presetLoaded = true;
        framesSinceLoad = 0;
        java.util.Arrays.fill(prev, 0xFF000000);
        java.util.Arrays.fill(curr, 0xFF000000);
        if (initCode != null) {
            try {
                initCode.exec(ctx);
            } catch (RuntimeException ignored) {
            }
        }
        return true;
    }

    private static Integer parseSuffix(String s) {
        try {
            return Integer.parseInt(s.trim());
        } catch (NumberFormatException e) {
            return null;
        }
    }

    private static String joinFragments(TreeMap<Integer, StringBuilder> frags) {
        StringBuilder sb = new StringBuilder();
        for (StringBuilder part : frags.values()) {
            sb.append(part);
        }
        return sb.toString();
    }

    private float param(String name, float fallback) {
        float v = ctx.get(name);
        return v == 0f && !hasParam(name) ? fallback : v;
    }

    private boolean hasParam(String name) {
        return ctx.get(name) != 0f || name.startsWith("f") || name.startsWith("n")
                || name.startsWith("b") || name.startsWith("ob_")
                || name.startsWith("ib_");
    }

    public int[] frame(float[] bands, float[] wave) {
        if (startMs < 0) {
            startMs = System.currentTimeMillis();
            if (!presetLoaded) {
                loadPreset(0);
            }
        }
        if (presetCount() > 0
                && framesSinceLoad++ >= AUTO_CYCLE_FRAMES) {
            loadPreset(presetIndex + 1);
            framesSinceLoad = 0;
        }
        computeInputs(bands, wave);
        ctx.spec = spec256;
        ctx.wave = wave256;
        ctx.set("time", (System.currentTimeMillis() - startMs) / 1000f);
        ctx.set("frame", (float) frameIndex);
        ctx.set("fps", 60f);
        ctx.set("bass", bass);
        ctx.set("mid", mid);
        ctx.set("treb", treb);
        ctx.set("bass_att", bassAtt);
        ctx.set("mid_att", midAtt);
        ctx.set("treb_att", trebAtt);
        ensureFrameSlots();
        for (int i = 0; i < SPEC_POINTS; i++) {
            ctx.values[specSlots[i]] = spec256[i];
            ctx.values[waveSlots[i]] = wave256[i];
        }
        if (frameCode != null) {
            try {
                frameCode.exec(ctx);
            } catch (RuntimeException ignored) {
            }
        }
        float decay = param("fDecay", DEFAULT_DECAY);
        decay = Math.max(0f, Math.min(1f, decay));
        for (int i = 0; i < prev.length; i++) {
            int c = prev[i];
            int r = Math.round(((c >> 16) & 0xFF) * decay);
            int g = Math.round(((c >> 8) & 0xFF) * decay);
            int b = Math.round((c & 0xFF) * decay);
            prev[i] = 0xFF000000 | (r << 16) | (g << 8) | b;
        }
        float gamma = param("fGammaAdj", 1f);
        for (int py = 0; py < HEIGHT; py++) {
            float y01 = (py + 0.5f) / HEIGHT;
            for (int px = 0; px < WIDTH; px++) {
                float x01 = (px + 0.5f) / WIDTH;
                float x = x01 * 2f - 1f;
                float y = y01 * 2f - 1f;
                int pixIdx = py * WIDTH + px;
                ctx.values[slotX] = x;
                ctx.values[slotY] = y;
                ctx.values[slotRad] = radTable[pixIdx];
                ctx.values[slotAng] = angTable[pixIdx];
                // param(name, fallback) with no f/n/b prefix is:
                // value != 0 ? value : fallback (and the result is
                // stored back), exactly as the old per-pixel code did.
                if (ctx.values[slotZoom] == 0f) {
                    ctx.values[slotZoom] = 1f;
                }
                if (ctx.values[slotCx] == 0f) {
                    ctx.values[slotCx] = 0.5f;
                }
                if (ctx.values[slotCy] == 0f) {
                    ctx.values[slotCy] = 0.5f;
                }
                if (ctx.values[slotSx] == 0f) {
                    ctx.values[slotSx] = 1f;
                }
                if (ctx.values[slotSy] == 0f) {
                    ctx.values[slotSy] = 1f;
                }
                if (warpCode != null) {
                    try {
                        warpCode.exec(ctx);
                    } catch (RuntimeException ignored) {
                    }
                }
                if (pixelCode != null) {
                    try {
                        pixelCode.exec(ctx);
                    } catch (RuntimeException ignored) {
                    }
                }
                float zoom = ctx.values[slotZoom];
                float rot = ctx.values[slotRot];
                float cx = ctx.values[slotCx];
                float cy = ctx.values[slotCy];
                float dx = ctx.values[slotDx];
                float dy = ctx.values[slotDy];
                float warp = ctx.values[slotWarp];
                float sx = ctx.values[slotSx];
                float sy = ctx.values[slotSy];
                float ppx = (x01 - cx) * sx;
                float ppy = (y01 - cy) * sy;
                float cos = (float) Math.cos(rot);
                float sin = (float) Math.sin(rot);
                float rx = ppx * cos - ppy * sin;
                float ry = ppx * sin + ppy * cos;
                // f-prefixed param: hasParam is always true, so this
                // is just the raw variable value.
                float zoomExp = ctx.values[slotZoomExp];
                if (zoomExp != 1f) {
                    float len = (float) Math.sqrt(rx * rx + ry * ry);
                    if (len > 0.0001f) {
                        float scale = (float) Math.pow(len, zoomExp - 1f);
                        rx *= scale;
                        ry *= scale;
                    }
                }
                rx *= zoom;
                ry *= zoom;
                float suvX = cx + rx + dx;
                float suvY = cy + ry + dy;
                if (warp != 0f) {
                    suvX += warp * (float) Math.sin((cy + ry) * Math.PI);
                    suvY += warp * (float) Math.cos((cx + rx) * Math.PI);
                }
                int sampled = samplePrev(suvX, suvY);
                ctx.values[slotRed] = 1f;
                ctx.values[slotGreen] = 1f;
                ctx.values[slotBlue] = 1f;
                ctx.values[slotAlpha] = 1f;
                if (compCode != null) {
                    try {
                        compCode.exec(ctx);
                    } catch (RuntimeException ignored) {
                    }
                }
                int sr = (sampled >> 16) & 0xFF;
                int sg = (sampled >> 8) & 0xFF;
                int sb = sampled & 0xFF;
                int or = clamp255(Math.round(sr * ctx.values[slotRed]));
                int og = clamp255(Math.round(sg * ctx.values[slotGreen]));
                int ob = clamp255(Math.round(sb * ctx.values[slotBlue]));
                if (gamma != 1f) {
                    or = clamp255((int) Math.round(
                            Math.pow(or / 255f, gamma) * 255f));
                    og = clamp255((int) Math.round(
                            Math.pow(og / 255f, gamma) * 255f));
                    ob = clamp255((int) Math.round(
                            Math.pow(ob / 255f, gamma) * 255f));
                }
                curr[py * WIDTH + px] = 0xFF000000 | (or << 16) | (og << 8) | ob;
            }
        }
        drawWaveOverlay();
        int[] swap = prev;
        prev = curr;
        curr = swap;
        frameIndex++;
        return prev;
    }

    private void computeInputs(float[] bands, float[] wave) {
        int n = bands == null ? 0 : bands.length;
        for (int i = 0; i < SPEC_POINTS; i++) {
            if (n == 0) {
                spec256[i] = 0f;
                continue;
            }
            float pos = (float) i / (SPEC_POINTS - 1) * (n - 1);
            int lo = (int) pos;
            int hi = Math.min(lo + 1, n - 1);
            float f = pos - lo;
            spec256[i] = bands[lo] * (1f - f) + bands[hi] * f;
        }
        int wn = wave == null ? 0 : wave.length;
        for (int i = 0; i < SPEC_POINTS; i++) {
            if (wn == 0) {
                wave256[i] = 0f;
                continue;
            }
            int idx = (int) ((long) i * wn / SPEC_POINTS);
            float s = wave[idx];
            wave256[i] = s < -1f ? -1f : Math.min(s, 1f);
        }
        bass = avgBands(bands, 0, 6);
        mid = avgBands(bands, 8, 24);
        treb = avgBands(bands, 32, 56);
        bassAtt += (bass - bassAtt) * (bass > bassAtt ? 0.2f : 0.02f);
        midAtt += (mid - midAtt) * (mid > midAtt ? 0.2f : 0.02f);
        trebAtt += (treb - trebAtt) * (treb > trebAtt ? 0.2f : 0.02f);
    }

    private static float avgBands(float[] bands, int lo, int hi) {
        if (bands == null || bands.length == 0) {
            return 0f;
        }
        int a = Math.max(0, lo);
        int b = Math.min(bands.length, hi);
        if (b <= a) {
            return 0f;
        }
        float sum = 0f;
        for (int i = a; i < b; i++) {
            sum += bands[i];
        }
        return sum / (b - a);
    }

    private int samplePrev(float suvX, float suvY) {
        float fx = suvX * WIDTH - 0.5f;
        float fy = suvY * HEIGHT - 0.5f;
        int x0 = (int) Math.floor(fx);
        int y0 = (int) Math.floor(fy);
        float tx = fx - x0;
        float ty = fy - y0;
        int c00 = sampleClamp(x0, y0);
        int c10 = sampleClamp(x0 + 1, y0);
        int c01 = sampleClamp(x0, y0 + 1);
        int c11 = sampleClamp(x0 + 1, y0 + 1);
        int r = bilinear(c00, c10, c01, c11, 16, tx, ty);
        int g = bilinear(c00, c10, c01, c11, 8, tx, ty);
        int b = bilinear(c00, c10, c01, c11, 0, tx, ty);
        return 0xFF000000 | (r << 16) | (g << 8) | b;
    }

    private int sampleClamp(int x, int y) {
        int cx = Math.max(0, Math.min(WIDTH - 1, x));
        int cy = Math.max(0, Math.min(HEIGHT - 1, y));
        return prev[cy * WIDTH + cx];
    }

    private static int bilinear(int c00, int c10, int c01, int c11,
                                int shift, float tx, float ty) {
        float v00 = (c00 >> shift) & 0xFF;
        float v10 = (c10 >> shift) & 0xFF;
        float v01 = (c01 >> shift) & 0xFF;
        float v11 = (c11 >> shift) & 0xFF;
        float v = v00 * (1 - tx) * (1 - ty) + v10 * tx * (1 - ty)
                + v01 * (1 - tx) * ty + v11 * tx * ty;
        int iv = Math.round(v);
        return iv < 0 ? 0 : Math.min(iv, 255);
    }

    private void drawWaveOverlay() {
        int waveMode = (int) ctx.get("nWaveMode");
        if (waveMode == 0) {
            return;
        }
        float waveY = param("wave_y", 0.5f);
        float waveScale = param("wave_scale", 1f);
        float wr = clamp01(ctx.get("wave_r"));
        float wg = clamp01(ctx.get("wave_g"));
        float wb = clamp01(ctx.get("wave_b"));
        int color = 0xFF000000 | (Math.round(wr * 255f) << 16)
                | (Math.round(wg * 255f) << 8) | Math.round(wb * 255f);
        boolean dots = ctx.get("bWaveDots") != 0f;
        float centerY = (1f - waveY) * (HEIGHT - 1);
        float prevY = centerY;
        for (int x = 0; x < WIDTH; x++) {
            float frac = WIDTH > 1 ? x / (float) (WIDTH - 1) : 0f;
            float s = waveAt(frac);
            float y = centerY - s * waveScale * HEIGHT * 0.5f;
            if (dots) {
                plot(x, Math.round(y), color);
            } else if (x > 0) {
                drawLine(x - 1, Math.round(prevY), x, Math.round(y), color);
            }
            prevY = y;
        }
    }

    private float waveAt(float frac) {
        float pos = frac * (SPEC_POINTS - 1);
        int lo = (int) pos;
        int hi = Math.min(lo + 1, SPEC_POINTS - 1);
        float f = pos - lo;
        return wave256[lo] * (1f - f) + wave256[hi] * f;
    }

    private void plot(int x, int y, int argb) {
        if (x >= 0 && y >= 0 && x < WIDTH && y < HEIGHT) {
            curr[y * WIDTH + x] = argb;
        }
    }

    private void drawLine(int x0, int y0, int x1, int y1, int argb) {
        int steps = Math.max(Math.abs(x1 - x0), Math.abs(y1 - y0)) * 2 + 1;
        for (int s = 0; s <= steps; s++) {
            float f = steps == 0 ? 0f : s / (float) steps;
            plot(Math.round(x0 + (x1 - x0) * f),
                    Math.round(y0 + (y1 - y0) * f), argb);
        }
    }

    private static int clamp255(int v) {
        return v < 0 ? 0 : Math.min(v, 255);
    }

    private static float clamp01(float v) {
        return v < 0f ? 0f : Math.min(v, 1f);
    }
}
