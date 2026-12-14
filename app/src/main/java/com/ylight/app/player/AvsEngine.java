package com.ylight.app.player;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Random;

/**
 * Subset AVS (Advanced Visualization Studio) engine: parses Winamp .avs
 * preset files (signature, mode byte, effect chunks) and renders the
 * common built-in effects into a low-res ARGB framebuffer. Effect ids
 * follow the registration order in rlib.cpp initfx(); external APE
 * effects that are not in this repository are skipped in place. EEL code
 * from presets (superscope/dynamic movement/color modifier) is executed
 * by {@link Eel}.
 */
public final class AvsEngine {

    public static final int WIDTH = 320;
    public static final int HEIGHT = 200;

    private static final int DLLRENDERBASE = 16384;
    private static final int LIST_ID = -2;
    private static final int SPEC_POINTS = 576;
    private static final int GLOBAL_BUFFERS = 8;
    private static final int MAX_PRESET_BYTES = 1024 * 1024;
    private static final long BEAT_MIN_INTERVAL_MS = 150L;

    // Built-in effect ids (rlib.cpp initfx registration order).
    private static final int FX_SIMPLE_SPECTRUM = 0;
    private static final int FX_DOT_PLANE = 1;
    private static final int FX_OSC_STARS = 2;
    private static final int FX_FADEOUT = 3;
    private static final int FX_BLITTER_FB = 4;
    private static final int FX_NFCLEAR = 5;
    private static final int FX_BLUR = 6;
    private static final int FX_BSPIN = 7;
    private static final int FX_PARTS = 8;
    private static final int FX_ROT_BLIT = 9;
    private static final int FX_COLOR_FADE = 11;
    private static final int FX_CONTRAST = 12;
    private static final int FX_ROT_STAR = 13;
    private static final int FX_OSC_RINGS = 14;
    private static final int FX_TRANS = 15;
    private static final int FX_SCatter = 16;
    private static final int FX_DOT_GRID = 17;
    private static final int FX_STACK = 18;
    private static final int FX_DOT_FOUNTAIN = 19;
    private static final int FX_WATER = 20;
    private static final int FX_COMMENT = 21;
    private static final int FX_BRIGHTNESS = 22;
    private static final int FX_INTERLEAVE = 23;
    private static final int FX_GRAIN = 24;
    private static final int FX_CLEAR = 25;
    private static final int FX_MIRROR = 26;
    private static final int FX_STARFIELD = 27;
    private static final int FX_MOSAIC = 30;
    private static final int FX_BPM = 33;
    private static final int FX_DDM = 35;
    private static final int FX_SUPER_SCOPE = 36;
    private static final int FX_INVERT = 37;
    private static final int FX_ONETONE = 38;
    private static final int FX_TIMESCOPE = 39;
    private static final int FX_LINE_MODE = 40;
    private static final int FX_SHIFT = 42;
    private static final int FX_DYNAMIC_MOVEMENT = 43;
    private static final int FX_FAST_BRIGHT = 44;
    private static final int FX_DYNAMIC_COLOR_MOD = 45;

    // Channel Shift dialog control ids (resource.h), used as mode values.
    private static final int CHAN_RGB = 1183;
    private static final int CHAN_RBG = 1020;
    private static final int CHAN_GBR = 1018;
    private static final int CHAN_GRB = 1022;
    private static final int CHAN_BRG = 1019;
    private static final int CHAN_BGR = 1021;

    // Mirror effect bits (r_mirror.cpp).
    private static final int MIRROR_HORIZONTAL_1 = 1;
    private static final int MIRROR_HORIZONTAL_2 = 2;
    private static final int MIRROR_VERTICAL_1 = 4;
    private static final int MIRROR_VERTICAL_2 = 8;

    private static final class Cursor {
        final byte[] data;
        int pos;
        final int end;

        Cursor(byte[] data, int pos, int end) {
            this.data = data;
            this.pos = pos;
            this.end = end;
        }

        int remaining() {
            return end - pos;
        }

        int readInt() {
            if (remaining() < 4) {
                return 0;
            }
            int v = (data[pos] & 0xFF) | ((data[pos + 1] & 0xFF) << 8)
                    | ((data[pos + 2] & 0xFF) << 16)
                    | ((data[pos + 3] & 0xFF) << 24);
            pos += 4;
            return v;
        }

        float readFloat() {
            return Float.intBitsToFloat(readInt());
        }

        String readString() {
            int size = readInt();
            if (size <= 0 || remaining() < size) {
                return "";
            }
            int len = size;
            if (len > 0 && data[pos + len - 1] == 0) {
                len--;
            }
            String s = new String(data, pos, len, StandardCharsets.ISO_8859_1);
            pos += size;
            return s;
        }

        String readFixed(int bytes) {
            if (remaining() < bytes) {
                return "";
            }
            int len = 0;
            while (len < bytes && data[pos + len] != 0) {
                len++;
            }
            String s = new String(data, pos, len, StandardCharsets.ISO_8859_1);
            pos += bytes;
            return s;
        }
    }

    private static final class ListHeader {
        int mode;
        // Blend modes are packed into mode bits (r_list.h):
        // blendin = (mode>>8)&31, blendout = ((mode>>16)&31)^1.
        int blendIn;
        int blendOut;
        // Extended-data ints: adjust alphas (blend mode 10) and buffer
        // indices/inverts for blend mode 12.
        int inblend;
        int outblend;
        int bufferin;
        int bufferout;
        int ininvert;
        int outinvert;
        int beatRender;
        int beatRenderFrames;
        boolean useCode;
        String codeInit = "";
        String codeFrame = "";
    }

    private static final class ParsedList {
        final ListHeader header = new ListHeader();
        final List<Fx> effects = new ArrayList<>();
    }

    private static final class Fx {
        int id;
        String name;
        int[] ints;
        int[] colors;
        String[] codeTexts;
        Eel.Program[] codeProgs;
        Eel.Context ctx;
        boolean inited;
        int colorPos;
        int fcounter;
        int count;
        int skipCount;
        long arbLastMs;
        int dirCh;
        float transProgress;
        // Parts particle state.
        float partX;
        float partY;
        float partVx;
        float partVy;
        float partCx;
        float partCy;
        int partSizePos;
        // Dynamic color modifier table (256 per channel).
        int[] colorTable;
        boolean colorTableValid;
        // Starfield state.
        float[] starX;
        float[] starY;
        float[] starZ;
        float[] starSpeed;
        float starCurrentSpeed;
        float starIncBeat;
        int starBeatFrames;
        // Nested list.
        ParsedList subList;
        int[] listBuffer;
        int fakeEnabled;
        // Raw effect chunk (parsed on demand by individual effects).
        byte[] data;
        // Mosaic beat-animation frame counter.
        int nF;
        // ColorFade fader positions (r_colorfade faderpos).
        int[] fadePos;
        // Bump state (r_bump thisDepth/nF/initted).
        int bumpDepth;
        int bumpNF;
        boolean bumpInited;
        // Interleave smoothed spacing state (cur_x/cur_y in r_interleave).
        float interCurX;
        float interCurY;
        boolean interInit;
    }

    private int[] fb = new int[WIDTH * HEIGHT];
    private int[] fbout = new int[WIDTH * HEIGHT];
    private int[] prevSnapshot = new int[WIDTH * HEIGHT];
    private final int[][] globalBuffers = new int[GLOBAL_BUFFERS][];

    private final float[] spec576 = new float[SPEC_POINTS];
    private final float[] wave576 = new float[SPEC_POINTS];
    private float bass;
    private float mid;
    private float treb;
    private float bassAtt;
    private float midAtt;
    private float trebAtt;
    private float bassEma;
    private boolean beat;
    private long lastBeatMs;
    private long frameIndex;
    private long startMs = -1L;
    private int lineBlendMode;
    private final Random random = new Random(1234);

    private List<Fx> effects = new ArrayList<>();
    private ListHeader rootHeader = new ListHeader();
    private List<File> presetFiles = new ArrayList<>();
    private int presetIndex = -1;
    private String presetName = "";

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
        return presetFiles.size();
    }

    /** Scans a directory (recursively) for .avs presets, sorted by path. */
    public void loadPresetDir(File dir) {
        List<File> found = new ArrayList<>();
        if (dir != null && dir.isDirectory()) {
            collectAvs(dir, found);
        }
        Collections.sort(found, (a, b) -> a.getPath().compareTo(b.getPath()));
        presetFiles = found;
        presetIndex = -1;
    }

    private static void collectAvs(File dir, List<File> out) {
        File[] kids = dir.listFiles();
        if (kids == null) {
            return;
        }
        for (File kid : kids) {
            if (kid.isDirectory()) {
                collectAvs(kid, out);
            } else if (kid.getName().toLowerCase().endsWith(".avs")) {
                out.add(kid);
            }
        }
    }

    /** Loads the preset at the given index (mod count); falls back to a built-in demo. */
    public boolean loadPreset(int index) {
        if (presetFiles.isEmpty()) {
            loadDemoPreset();
            return false;
        }
        int idx = ((index % presetFiles.size()) + presetFiles.size())
                % presetFiles.size();
        if (idx == presetIndex) {
            return true;
        }
        try {
            byte[] data = readFileLimited(presetFiles.get(idx),
                    MAX_PRESET_BYTES);
            ParsedList parsed = parsePresetFile(data);
            if (parsed == null) {
                return false;
            }
            rootHeader = parsed.header;
            effects = parsed.effects;
            presetIndex = idx;
            presetName = presetFiles.get(idx).getName();
            return true;
        } catch (IOException e) {
            return false;
        }
    }

    private static byte[] readFileLimited(File file, int max) throws IOException {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        FileInputStream in = new FileInputStream(file);
        try {
            byte[] buf = new byte[8192];
            int total = 0;
            int n;
            while ((n = in.read(buf)) > 0) {
                total += n;
                if (total > max) {
                    break;
                }
                out.write(buf, 0, n);
            }
        } finally {
            in.close();
        }
        return out.toByteArray();
    }

    private void loadDemoPreset() {
        // Superscope spiral + fadeout, mirroring the built-in demo preset.
        effects = new ArrayList<>();
        rootHeader = new ListHeader();
        presetName = "builtin";
        Fx fade = newFxRaw(FX_FADEOUT);
        fade.ints = new int[]{8, 0};
        effects.add(fade);
        Fx scope = newFxRaw(FX_SUPER_SCOPE);
        scope.codeTexts = new String[]{
                "d=i+v*0.2; r=t+i*$PI*4; x=cos(r)*d; y=sin(r)*d",
                "t=t-0.05", "", "n=800"};
        scope.ints = new int[]{2, 0};
        scope.colors = new int[]{0xFFFFFF};
        compileCodes(scope);
        effects.add(scope);
    }

    // ---- preset parsing ----

    private static ParsedList parsePresetFile(byte[] data) {
        String sig = "Nullsoft AVS Preset 0.";
        if (data.length < 25) {
            return null;
        }
        for (int i = 0; i < sig.length(); i++) {
            if (data[i] != (byte) sig.charAt(i)) {
                return null;
            }
        }
        char version = (char) (data[sig.length()] & 0xFF);
        if (version < '1' || version > '2'
                || data[sig.length() + 1] != 0x1A) {
            return null;
        }
        return parseList(data, sig.length() + 2, data.length);
    }

    private static ParsedList parseList(byte[] data, int off, int end) {
        ParsedList parsed = new ParsedList();
        Cursor cur = new Cursor(data, off, end);
        if (cur.remaining() < 1) {
            return parsed;
        }
        int modeByte = data[cur.pos++] & 0xFF;
        int mode = modeByte & 0x7F;
        if ((modeByte & 0x80) != 0) {
            mode |= cur.readInt();
            parsed.header.inblend = cur.readInt();
            parsed.header.outblend = cur.readInt();
            parsed.header.bufferin = cur.readInt();
            parsed.header.bufferout = cur.readInt();
            parsed.header.ininvert = cur.readInt();
            parsed.header.outinvert = cur.readInt();
            parsed.header.beatRender = cur.readInt();
            parsed.header.beatRenderFrames = cur.readInt();
        }
        parsed.header.mode = mode;
        parsed.header.blendIn = (mode >> 8) & 31;
        parsed.header.blendOut = ((mode >> 16) & 31) ^ 1;
        while (cur.remaining() >= 4) {
            int id = cur.readInt();
            String name = null;
            if (id >= DLLRENDERBASE) {
                if (cur.remaining() < 32) {
                    break;
                }
                int nul = 0;
                while (nul < 32 && data[cur.pos + nul] != 0) {
                    nul++;
                }
                name = new String(data, cur.pos, nul, StandardCharsets.ISO_8859_1);
                cur.pos += 32;
            }
            if (cur.remaining() < 4) {
                break;
            }
            int len = cur.readInt();
            if (len < 0 || cur.remaining() < len) {
                break;
            }
            byte[] chunk = Arrays.copyOfRange(data, cur.pos, cur.pos + len);
            cur.pos += len;
            if (id >= DLLRENDERBASE && "Winamp EELib based effect list"
                    .equals(name)) {
                parseListCode(chunk, parsed.header);
                continue;
            }
            int mappedId = mapNamedEffect(id, name);
            if (mappedId == LIST_ID) {
                Fx fx = newFxRaw(LIST_ID);
                fx.subList = parseList(chunk, 0, chunk.length);
                parsed.effects.add(fx);
                continue;
            }
            Fx fx = createEffect(mappedId, name, chunk);
            if (fx != null) {
                parsed.effects.add(fx);
            }
        }
        return parsed;
    }

    private static void parseListCode(byte[] chunk, ListHeader header) {
        Cursor cur = new Cursor(chunk, 0, chunk.length);
        int useCode = cur.readInt();
        header.useCode = useCode != 0;
        header.codeInit = cur.readString();
        header.codeFrame = cur.readString();
    }

    private static int mapNamedEffect(int id, String name) {
        if (id != LIST_ID && id < DLLRENDERBASE) {
            return id;
        }
        if (name == null) {
            return id == LIST_ID ? LIST_ID : -999;
        }
        switch (name) {
            case "Winamp Brightness APE v1": return FX_BRIGHTNESS;
            case "Winamp Interleave APE v1": return FX_INTERLEAVE;
            case "Winamp Grain APE v1": return FX_GRAIN;
            case "Winamp ClearScreen APE v1": return FX_CLEAR;
            case "Nullsoft MIRROR v1": return FX_MIRROR;
            case "Winamp Starfield v1": return FX_STARFIELD;
            case "Winamp Text v1": return 28;
            case "Winamp Bump v1": return 29;
            case "Winamp Mosaic v1": return FX_MOSAIC;
            case "Winamp AVIAPE v1": return 32;
            case "Nullsoft Picture Rendering v1": return 34;
            case "Winamp Interf APE v1": return 41;
            case "Channel Shift": return 1000;
            case "Color Reduction": return 1001;
            case "Multiplier": return 1002;
            case "Holden04: Video Delay": return 1003;
            case "Holden05: Multi Delay": return 1004;
            default: return -999;
        }
    }

    private static Fx newFxRaw(int id) {
        Fx fx = new Fx();
        fx.id = id;
        fx.ctx = new Eel.Context();
        return fx;
    }

    private static int[] intsOf(byte[] data, int count) {
        int[] out = new int[count];
        Cursor cur = new Cursor(data, 0, data.length);
        for (int i = 0; i < count; i++) {
            out[i] = cur.readInt();
        }
        return out;
    }

    private static String[] readCodeStrings(byte[] data, int fixedBytes, int count) {
        String[] codes = new String[count];
        Arrays.fill(codes, "");
        if (data.length == 0) {
            return codes;
        }
        Cursor cur = new Cursor(data, 0, data.length);
        if ((data[0] & 0xFF) == 1) {
            cur.pos++;
            for (int i = 0; i < count; i++) {
                codes[i] = cur.readString();
            }
        } else if (fixedBytes > 0 && data.length >= fixedBytes) {
            int each = fixedBytes / count;
            for (int i = 0; i < count; i++) {
                codes[i] = cur.readFixed(each);
            }
        }
        return codes;
    }

    private static int[] tailInts(byte[] data, int skip) {
        Cursor cur = new Cursor(data, Math.min(skip, data.length), data.length);
        List<Integer> out = new ArrayList<>();
        while (cur.remaining() >= 4) {
            out.add(cur.readInt());
        }
        int[] result = new int[out.size()];
        for (int i = 0; i < out.size(); i++) {
            result[i] = out.get(i);
        }
        return result;
    }

    private static Fx createEffect(int id, String name, byte[] data) {
        Fx fx = newFxRaw(id);
        fx.name = name;
        fx.data = data;
        switch (id) {
            case FX_CLEAR:
            case FX_NFCLEAR:
            case FX_FADEOUT:
            case FX_BLUR:
            case FX_SIMPLE_SPECTRUM:
            case FX_TIMESCOPE:
            case FX_MIRROR:
            case FX_INVERT:
            case FX_FAST_BRIGHT:
            case FX_BRIGHTNESS:
            case FX_COLOR_FADE:
            case FX_ONETONE:
            case FX_GRAIN:
            case FX_CONTRAST:
            case FX_INTERLEAVE:
            case FX_MOSAIC:
            case FX_BLITTER_FB:
            case FX_ROT_BLIT:
            case FX_STACK:
            case FX_PARTS:
            case FX_BPM:
            case FX_LINE_MODE:
            case FX_DOT_GRID:
            case FX_OSC_RINGS:
            case FX_OSC_STARS:
            case FX_DOT_PLANE:
            case FX_DOT_FOUNTAIN:
            case FX_ROT_STAR:
            case FX_BSPIN:
            case FX_SCATTER_ID:
            case FX_STARFIELD:
            case FX_COMMENT:
            case FX_SHIFT:
            case FX_SUPER_SCOPE:
            case FX_DYNAMIC_MOVEMENT:
            case FX_DDM:
            case FX_DYNAMIC_COLOR_MOD:
            case FX_TRANS:
            case FX_BUMP:
            case 1000:
            case 1001:
            case 1002:
                break;
            default:
                return null;
        }
        fx.ints = intsOf(data, Math.min(16, data.length / 4));
        // Code-bearing effects: compile their EEL programs now.
        if (id == FX_SUPER_SCOPE || id == FX_DYNAMIC_MOVEMENT
                || id == FX_DYNAMIC_COLOR_MOD) {
            parseCodesAndTail(fx, 1024, 4);
        } else if (id == FX_DDM) {
            parseCodesAndTail(fx, 1024, 4);
        } else if (id == FX_SHIFT) {
            parseCodesAndTail(fx, 768, 3);
        } else if (id == FX_BUMP) {
            parseBump(fx);
        }
        if (id == FX_SUPER_SCOPE) {
            int whichCh = fx.ints.length > 0 ? fx.ints[0] : 2;
            int numColors = fx.ints.length > 1 ? fx.ints[1] : 0;
            if (numColors < 0 || numColors > 16) {
                numColors = 0;
            }
            fx.colors = new int[numColors];
            for (int i = 0; i < numColors; i++) {
                fx.colors[i] = fx.ints.length > 2 + i ? fx.ints[2 + i] : 0;
            }
            int mode = fx.ints.length > 2 + numColors
                    ? fx.ints[2 + numColors] : 0;
            fx.ints = new int[]{whichCh, mode};
        }
        return fx;
    }

    // Named id used above but not in the initfx numbering.
    private static final int FX_SCATTER_ID = FX_SCatter;
    private static final int FX_BUMP = 29;

    // Bump config (r_bump.cpp load_config): 7 ints, 3 length-prefixed
    // code strings, then showlight/invert/oldstyle/buffern ints.
    private static void parseBump(Fx fx) {
        Cursor cur = new Cursor(fx.data, 0, fx.data.length);
        fx.ints = new int[11];
        for (int i = 0; i < 7; i++) {
            fx.ints[i] = cur.readInt();
        }
        fx.codeTexts = new String[3];
        for (int i = 0; i < 3; i++) {
            fx.codeTexts[i] = cur.readString();
        }
        for (int i = 7; i < 11; i++) {
            fx.ints[i] = cur.readInt();
        }
        compileCodes(fx);
    }

    private static void parseCodesAndTail(Fx fx, int fixedBytes, int count) {
        fx.codeTexts = new String[count];
        Arrays.fill(fx.codeTexts, "");
        Cursor cur = new Cursor(fx.data, 0, fx.data.length);
        if (fx.data.length > 0 && (fx.data[0] & 0xFF) == 1) {
            cur.pos++;
            for (int i = 0; i < count; i++) {
                fx.codeTexts[i] = cur.readString();
            }
        } else if (fixedBytes > 0 && fx.data.length >= fixedBytes) {
            int each = fixedBytes / count;
            for (int i = 0; i < count; i++) {
                fx.codeTexts[i] = cur.readFixed(each);
            }
        }
        List<Integer> tail = new ArrayList<>();
        while (cur.remaining() >= 4 && tail.size() < 32) {
            tail.add(cur.readInt());
        }
        fx.ints = new int[tail.size()];
        for (int i = 0; i < tail.size(); i++) {
            fx.ints[i] = tail.get(i);
        }
        compileCodes(fx);
    }

    private static void compileCodes(Fx fx) {
        fx.codeProgs = new Eel.Program[fx.codeTexts.length];
        for (int i = 0; i < fx.codeTexts.length; i++) {
            try {
                fx.codeProgs[i] = Eel.compile(fx.codeTexts[i]);
            } catch (RuntimeException e) {
                fx.codeProgs[i] = ctx -> {
                };
            }
        }
    }

    // ---- per-frame entry ----

    public int[] frame(float[] bands, float[] wave) {
        if (startMs < 0) {
            startMs = System.currentTimeMillis();
        }
        computeInputs(bands, wave);
        System.arraycopy(fb, 0, prevSnapshot, 0, fb.length);
        lineBlendMode = 0;
        renderList(effects, rootHeader, true);
        frameIndex++;
        return fb;
    }

    private void computeInputs(float[] bands, float[] wave) {
        int n = bands == null ? 0 : bands.length;
        for (int i = 0; i < SPEC_POINTS; i++) {
            if (n == 0) {
                spec576[i] = 0f;
                continue;
            }
            float pos = (float) i / (SPEC_POINTS - 1) * (n - 1);
            int lo = (int) pos;
            int hi = Math.min(lo + 1, n - 1);
            float f = pos - lo;
            spec576[i] = bands[lo] * (1f - f) + bands[hi] * f;
        }
        int wn = wave == null ? 0 : wave.length;
        for (int i = 0; i < SPEC_POINTS; i++) {
            if (wn == 0) {
                wave576[i] = 0f;
                continue;
            }
            int idx = (int) ((long) i * wn / SPEC_POINTS);
            float s = wave[idx];
            wave576[i] = s < -1f ? -1f : Math.min(s, 1f);
        }
        bass = avgBands(bands, 0, 6);
        mid = avgBands(bands, 8, 24);
        treb = avgBands(bands, 32, 56);
        bassAtt += (bass - bassAtt) * (bass > bassAtt ? 0.2f : 0.02f);
        midAtt += (mid - midAtt) * (mid > midAtt ? 0.2f : 0.02f);
        trebAtt += (treb - trebAtt) * (treb > trebAtt ? 0.2f : 0.02f);
        float ema = bassEma;
        bassEma = ema * 0.9f + bass * 0.1f;
        long now = System.currentTimeMillis();
        beat = ema > 0.01f && bass > ema * 1.25f + 0.04f
                && now - lastBeatMs >= BEAT_MIN_INTERVAL_MS;
        if (beat) {
            lastBeatMs = now;
        }
        for (Fx fx : allEffects()) {
            if (fx.ctx != null) {
                fx.ctx.spec = spec576;
                fx.ctx.wave = wave576;
            }
        }
    }

    private List<Fx> allEffects() {
        List<Fx> out = new ArrayList<>(effects);
        collect(effects, out);
        return out;
    }

    private void collect(List<Fx> list, List<Fx> out) {
        for (Fx fx : list) {
            if (fx.subList != null) {
                out.addAll(fx.subList.effects);
                collect(fx.subList.effects, out);
            }
        }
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

    private void setCommonVars(Eel.Context ctx) {
        ctx.set("w", WIDTH);
        ctx.set("h", HEIGHT);
        ctx.set("b", beat ? 1f : 0f);
        ctx.set("frame", (float) frameIndex);
        ctx.set("time", (System.currentTimeMillis() - startMs) / 1000f);
        ctx.set("bass", bass);
        ctx.set("mid", mid);
        ctx.set("treb", treb);
        ctx.set("bass_att", bassAtt);
        ctx.set("mid_att", midAtt);
        ctx.set("treb_att", trebAtt);
    }

    // ---- list rendering ----

    private void renderList(List<Fx> list, ListHeader header, boolean isRoot) {
        if (header.useCode) {
            // Root list code runs before its children (r_list.cpp render()).
            Eel.Context ctx = execListCode(header, true);
            if (ctx.get("clear") > 0.1f) {
                Arrays.fill(fb, 0xFF000000);
            }
        } else if (isRoot && (header.mode & 1) != 0) {
            Arrays.fill(fb, 0xFF000000);
        }
        renderChildren(list);
    }

    private void renderChildren(List<Fx> list) {
        for (Fx fx : list) {
            renderEffect(fx);
        }
    }

    // Runs one list-level EEL frame program (vars per r_list.cpp render()):
    // beat/enabled/clear/alphain/alphaout/w/h seeded, code may override.
    private Eel.Context execListCode(ListHeader header, boolean enabledSeed) {
        Eel.Context ctx = listCodeCtx(header);
        setCommonVars(ctx);
        ctx.set("enabled", enabledSeed ? 1f : 0f);
        ctx.set("clear", (header.mode & 1) != 0 ? 1f : 0f);
        ctx.set("alphain", header.inblend / 255f);
        ctx.set("alphaout", header.outblend / 255f);
        try {
            Eel.compile(header.codeFrame).exec(ctx);
        } catch (RuntimeException ignored) {
        }
        return ctx;
    }

    private Eel.Context listCodeCtx(ListHeader header) {
        // One context per header object is kept in a transient field via ctx cache map.
        return headerCodeCtx.computeIfAbsent(header, h -> new Eel.Context());
    }

    private final java.util.IdentityHashMap<ListHeader, Eel.Context> headerCodeCtx =
            new java.util.IdentityHashMap<>();

    private void renderEffect(Fx fx) {
        try {
            boolean swapped;
            switch (fx.id) {
                case LIST_ID:
                    swapped = renderNestedList(fx);
                    break;
                default:
                    swapped = renderSingle(fx);
                    break;
            }
            if (swapped) {
                int[] tmp = fb;
                fb = fbout;
                fbout = tmp;
            }
        } catch (RuntimeException ignored) {
            // A broken effect must not kill the preset.
        }
    }

    private boolean renderNestedList(Fx fx) {
        if (fx.subList == null) {
            return false;
        }
        ListHeader header = fx.subList.header;
        if (beat && header.beatRender != 0) {
            fx.fakeEnabled = header.beatRenderFrames;
        }
        // enabled() = ((mode&2)^2) || fake_enabled>0 (r_list.h).
        boolean useEnabled = (header.mode & 2) == 0 || fx.fakeEnabled > 0;
        fx.fakeEnabled--;
        boolean useClear = (header.mode & 1) != 0;
        int inVal = header.inblend;
        int outVal = header.outblend;
        if (header.useCode) {
            Eel.Context ctx = execListCode(header, useEnabled);
            useEnabled = ctx.get("enabled") > 0.1f || ctx.get("enabled") < -0.1f;
            useClear = ctx.get("clear") > 0.1f || ctx.get("clear") < -0.1f;
            inVal = Math.round(ctx.get("alphain") * 255f);
            outVal = Math.round(ctx.get("alphaout") * 255f);
            inVal = Math.max(0, Math.min(255, inVal));
            outVal = Math.max(0, Math.min(255, outVal));
        }
        if (!useEnabled) {
            return false;
        }
        if (fx.listBuffer == null || fx.listBuffer.length != fb.length) {
            fx.listBuffer = new int[fb.length];
        }
        // Original order: clear thisfb, blend parent in, render, blend out.
        if (useClear) {
            Arrays.fill(fx.listBuffer, 0xFF000000);
        }
        int blendIn = header.blendIn;
        if (blendIn == 10 && inVal >= 255) {
            blendIn = 1;
        }
        applyListBlend(fx.listBuffer, fb, blendIn, inVal,
                header.bufferin, header.ininvert, true);
        int[] parentFb = fb;
        int[] parentOut = fbout;
        fb = fx.listBuffer;
        fbout = parentOut;
        renderChildren(fx.subList.effects);
        int[] result = fb;
        fb = parentFb;
        fbout = parentOut;
        // Keep the list buffer object stable (never alias the parent pair).
        if (result != fx.listBuffer) {
            System.arraycopy(result, 0, fx.listBuffer, 0,
                    Math.min(result.length, fx.listBuffer.length));
        }
        int blendOut = header.blendOut;
        if (blendOut == 10 && outVal >= 255) {
            blendOut = 1;
        }
        applyListBlend(parentFb, fx.listBuffer, blendOut, outVal,
                header.bufferout, header.outinvert, false);
        return false;
    }

    // Blend modes of C_RenderListClass (blendin switch in r_list.cpp).
    private void applyListBlend(int[] dst, int[] src, int mode, int alphaVal,
                                int bufferIndex, int invert, boolean isInBlend) {
        int n = Math.min(dst.length, src.length);
        switch (mode) {
            case 1:
                System.arraycopy(src, 0, dst, 0, n);
                break;
            case 2:
                for (int i = 0; i < n; i++) {
                    dst[i] = blendAvg(dst[i], src[i]);
                }
                break;
            case 3:
                for (int i = 0; i < n; i++) {
                    dst[i] = blendMax(dst[i], src[i]);
                }
                break;
            case 4:
                for (int i = 0; i < n; i++) {
                    dst[i] = blendAdd(dst[i], src[i]);
                }
                break;
            case 5:
                for (int i = 0; i < n; i++) {
                    dst[i] = blendSub(dst[i], src[i]);
                }
                break;
            case 6:
                for (int i = 0; i < n; i++) {
                    dst[i] = blendSub(src[i], dst[i]);
                }
                break;
            case 7:
                for (int y = 0; y < HEIGHT; y += 2) {
                    System.arraycopy(src, y * WIDTH, dst, y * WIDTH,
                            Math.min(WIDTH, n - y * WIDTH));
                }
                break;
            case 8:
                for (int i = 0; i < n; i++) {
                    if (((i % WIDTH) & 1) == ((i / WIDTH) & 1)) {
                        dst[i] = src[i];
                    }
                }
                break;
            case 9:
                for (int i = 0; i < n; i++) {
                    dst[i] = (dst[i] ^ src[i]) | 0xFF000000;
                }
                break;
            case 10: {
                int a = Math.max(0, Math.min(255, alphaVal));
                for (int i = 0; i < n; i++) {
                    dst[i] = blendAdj(dst[i], src[i], a);
                }
                break;
            }
            case 11:
                for (int i = 0; i < n; i++) {
                    dst[i] = blendMul(dst[i], src[i]);
                }
                break;
            case 12: {
                int[] buf = globalBuffer(bufferIndex, false);
                if (buf != null) {
                    for (int i = 0; i < n; i++) {
                        int depth = depthOf(buf[i], invert != 0);
                        dst[i] = blendAdj(dst[i], src[i], depth);
                    }
                }
                break;
            }
            case 13:
                for (int i = 0; i < n; i++) {
                    dst[i] = blendMin(dst[i], src[i]);
                }
                break;
            default:
                break;
        }
    }

    private int[] globalBuffer(int which, boolean create) {
        int idx = Math.max(0, Math.min(GLOBAL_BUFFERS - 1, which));
        if (globalBuffers[idx] == null && create) {
            globalBuffers[idx] = new int[WIDTH * HEIGHT];
        }
        return globalBuffers[idx];
    }

    private static int depthOf(int argb, boolean invert) {
        int r = (argb >> 16) & 0xFF;
        int g = (argb >> 8) & 0xFF;
        int b = argb & 0xFF;
        int m = Math.max(r, Math.max(g, b));
        return invert ? 255 - m : m;
    }

    // ---- color helpers (AVS ints are 0x00BBGGRR) ----

    private static int avsToArgb(int c) {
        int b = c & 0xFF;
        int g = (c >> 8) & 0xFF;
        int r = (c >> 16) & 0xFF;
        return 0xFF000000 | (r << 16) | (g << 8) | b;
    }

    private static int clamp255(int v) {
        return v < 0 ? 0 : Math.min(v, 255);
    }

    private static int blendAdd(int a, int b) {
        int r = Math.min(255, ((a >> 16) & 0xFF) + ((b >> 16) & 0xFF));
        int g = Math.min(255, ((a >> 8) & 0xFF) + ((b >> 8) & 0xFF));
        int bl = Math.min(255, (a & 0xFF) + (b & 0xFF));
        return 0xFF000000 | (r << 16) | (g << 8) | bl;
    }

    private static int blendAvg(int a, int b) {
        int r = (((a >> 16) & 0xFF) + ((b >> 16) & 0xFF)) / 2;
        int g = (((a >> 8) & 0xFF) + ((b >> 8) & 0xFF)) / 2;
        int bl = ((a & 0xFF) + (b & 0xFF)) / 2;
        return 0xFF000000 | (r << 16) | (g << 8) | bl;
    }

    private static int blendAdj(int dst, int src, int alpha255) {
        int a = Math.max(0, Math.min(255, alpha255));
        int r = ((dst >> 16) & 0xFF) + ((((src >> 16) & 0xFF) - ((dst >> 16) & 0xFF)) * a) / 255;
        int g = ((dst >> 8) & 0xFF) + ((((src >> 8) & 0xFF) - ((dst >> 8) & 0xFF)) * a) / 255;
        int b = (dst & 0xFF) + (((src & 0xFF) - (dst & 0xFF)) * a) / 255;
        return 0xFF000000 | (clamp255(r) << 16) | (clamp255(g) << 8) | clamp255(b);
    }

    private static int blendSub(int a, int b) {
        int r = Math.max(0, ((a >> 16) & 0xFF) - ((b >> 16) & 0xFF));
        int g = Math.max(0, ((a >> 8) & 0xFF) - ((b >> 8) & 0xFF));
        int bl = Math.max(0, (a & 0xFF) - (b & 0xFF));
        return 0xFF000000 | (r << 16) | (g << 8) | bl;
    }

    private static int blendMax(int a, int b) {
        int r = Math.max((a >> 16) & 0xFF, (b >> 16) & 0xFF);
        int g = Math.max((a >> 8) & 0xFF, (b >> 8) & 0xFF);
        int bl = Math.max(a & 0xFF, b & 0xFF);
        return 0xFF000000 | (r << 16) | (g << 8) | bl;
    }

    private static int blendMin(int a, int b) {
        int r = Math.min((a >> 16) & 0xFF, (b >> 16) & 0xFF);
        int g = Math.min((a >> 8) & 0xFF, (b >> 8) & 0xFF);
        int bl = Math.min(a & 0xFF, b & 0xFF);
        return 0xFF000000 | (r << 16) | (g << 8) | bl;
    }

    private static int blendMul(int a, int b) {
        int r = (((a >> 16) & 0xFF) * ((b >> 16) & 0xFF)) / 255;
        int g = (((a >> 8) & 0xFF) * ((b >> 8) & 0xFF)) / 255;
        int bl = ((a & 0xFF) * (b & 0xFF)) / 255;
        return 0xFF000000 | (r << 16) | (g << 8) | bl;
    }

    private static int applyBlend(int dst, int src, int blend, int blendavg) {
        if (blend == 1 || blend == 2) {
            return blendAdd(dst, src);
        }
        if (blendavg != 0) {
            return blendAvg(dst, src);
        }
        return src;
    }

    private int cycleColor(Fx fx) {
        if (fx.colors == null || fx.colors.length == 0) {
            return 0xFFFFFFFF;
        }
        fx.colorPos++;
        int cycle = fx.colors.length * 64;
        if (fx.colorPos >= cycle) {
            fx.colorPos = 0;
        }
        int p = fx.colorPos / 64;
        int r = fx.colorPos & 63;
        int c1 = fx.colors[p];
        int c2 = fx.colors[p + 1 < fx.colors.length ? p + 1 : 0];
        int b1 = c1 & 0xFF;
        int g1 = (c1 >> 8) & 0xFF;
        int r1 = (c1 >> 16) & 0xFF;
        int b2 = c2 & 0xFF;
        int g2 = (c2 >> 8) & 0xFF;
        int r2 = (c2 >> 16) & 0xFF;
        int rr = (r1 * (63 - r) + r2 * r) / 64;
        int gg = (g1 * (63 - r) + g2 * r) / 64;
        int bb = (b1 * (63 - r) + b2 * r) / 64;
        return 0xFF000000 | (rr << 16) | (gg << 8) | bb;
    }

    private float[] parseTailFloats(Fx fx) {
        return new float[0];
    }

    private void plotBlend(int x, int y, int argb, int blendKind) {
        if (x < 0 || y < 0 || x >= WIDTH || y >= HEIGHT) {
            return;
        }
        int i = y * WIDTH + x;
        switch (blendKind) {
            case 1:
                fb[i] = blendAdd(fb[i], argb);
                break;
            case 2:
                fb[i] = blendMax(fb[i], argb);
                break;
            case 3:
                fb[i] = blendAvg(fb[i], argb);
                break;
            default:
                fb[i] = argb;
                break;
        }
    }

    private void drawLine(int x0, int y0, int x1, int y1, int argb, int width) {
        int blendKind = lineBlendMode & 0xFF;
        int radius = Math.max(0, (width - 1) / 2);
        int dx = x1 - x0;
        int dy = y1 - y0;
        int steps = Math.max(Math.abs(dx), Math.abs(dy)) * 2 + 1;
        for (int s = 0; s <= steps; s++) {
            float f = steps == 0 ? 0f : s / (float) steps;
            int px = Math.round(x0 + dx * f);
            int py = Math.round(y0 + dy * f);
            for (int oy = -radius; oy <= radius; oy++) {
                for (int ox = -radius; ox <= radius; ox++) {
                    plotBlend(px + ox, py + oy, argb, blendKind);
                }
            }
        }
    }

    private int sampleBilinear(int[] src, float fx, float fy) {
        int x0 = (int) Math.floor(fx);
        int y0 = (int) Math.floor(fy);
        float tx = fx - x0;
        float ty = fy - y0;
        int x1 = x0 + 1;
        int y1 = y0 + 1;
        int c00 = sampleClamp(src, x0, y0);
        int c10 = sampleClamp(src, x1, y0);
        int c01 = sampleClamp(src, x0, y1);
        int c11 = sampleClamp(src, x1, y1);
        int r = bilinearChannel(c00, c10, c01, c11, 16, tx, ty);
        int g = bilinearChannel(c00, c10, c01, c11, 8, tx, ty);
        int b = bilinearChannel(c00, c10, c01, c11, 0, tx, ty);
        return 0xFF000000 | (r << 16) | (g << 8) | b;
    }

    private int sampleClamp(int[] src, int x, int y) {
        int cx = Math.max(0, Math.min(WIDTH - 1, x));
        int cy = Math.max(0, Math.min(HEIGHT - 1, y));
        return src[cy * WIDTH + cx];
    }

    private static int bilinearChannel(int c00, int c10, int c01, int c11,
                                       int shift, float tx, float ty) {
        float v00 = (c00 >> shift) & 0xFF;
        float v10 = (c10 >> shift) & 0xFF;
        float v01 = (c01 >> shift) & 0xFF;
        float v11 = (c11 >> shift) & 0xFF;
        float v = v00 * (1 - tx) * (1 - ty) + v10 * tx * (1 - ty)
                + v01 * (1 - tx) * ty + v11 * tx * ty;
        return clamp255(Math.round(v));
    }

    // ---- effect dispatch ----

    private boolean renderSingle(Fx fx) {
        switch (fx.id) {
            case FX_CLEAR: return fxClear(fx);
            case FX_FADEOUT: return fxFadeOut(fx);
            case FX_BLUR: return fxBlur(fx);
            case FX_SIMPLE_SPECTRUM: return fxSimpleSpectrum(fx);
            case FX_TIMESCOPE: return fxTimescope(fx);
            case FX_SUPER_SCOPE: return fxSuperScope(fx);
            case FX_DYNAMIC_MOVEMENT: return fxDynamicMovement(fx);
            case FX_DDM: return fxDdm(fx);
            case FX_SHIFT: return fxShift(fx);
            case FX_MIRROR: return fxMirror(fx);
            case FX_INVERT: return fxInvert(fx);
            case FX_FAST_BRIGHT: return fxFastBright(fx);
            case FX_BRIGHTNESS: return fxBrightness(fx);
            case FX_COLOR_FADE: return fxColorFade(fx);
            case FX_BUMP: return fxBump(fx);
            case FX_ONETONE: return fxOnetone(fx);
            case FX_GRAIN: return fxGrain(fx);
            case FX_CONTRAST: return fxContrast(fx);
            case 1001: return fxColorReduction(fx);
            case FX_INTERLEAVE: return fxInterleave(fx);
            case FX_MOSAIC: return fxMosaic(fx);
            case FX_NFCLEAR: return fxNfClear(fx);
            case FX_BLITTER_FB: return fxBlitterFb(fx);
            case FX_ROT_BLIT: return fxRotBlit(fx);
            case FX_STACK: return fxStack(fx);
            case FX_TRANS: return fxTrans(fx);
            case FX_PARTS: return fxParts(fx);
            case FX_BPM: return fxBpm(fx);
            case FX_LINE_MODE: return fxLineMode(fx);
            case FX_DYNAMIC_COLOR_MOD: return fxDynamicColorMod(fx);
            case FX_DOT_GRID: return fxDotGrid(fx);
            case FX_STARFIELD: return fxStarfield(fx);
            case FX_BSPIN: return fxBspin(fx);
            case FX_SCATTER_ID: return fxScatter(fx);
            case FX_OSC_STARS: return fxOscStars(fx);
            case FX_OSC_RINGS: return fxOscRings(fx);
            case FX_ROT_STAR: return fxRotStar(fx);
            case FX_DOT_PLANE: return fxDotPlane(fx);
            case FX_DOT_FOUNTAIN: return fxDotFountain(fx);
            case 1000: return fxChannelShift(fx);
            case 1002: return fxMultiplier(fx);
            default:
                return false;
        }
    }

    private static int intAt(Fx fx, int idx) {
        return fx.ints != null && idx < fx.ints.length ? fx.ints[idx] : 0;
    }

    private boolean fxClear(Fx fx) {
        if (intAt(fx, 0) == 0) {
            return false;
        }
        if (intAt(fx, 4) != 0 && fx.fcounter > 0) {
            return false;
        }
        fx.fcounter++;
        int color = avsToArgb(intAt(fx, 1));
        int blend = intAt(fx, 2);
        int blendavg = intAt(fx, 3);
        for (int i = 0; i < fb.length; i++) {
            fb[i] = applyBlend(fb[i], color, blend, blendavg);
        }
        return false;
    }

    private boolean fxNfClear(Fx fx) {
        if (!beat) {
            return false;
        }
        int nf = intAt(fx, 2);
        if (nf != 0 && ++fx.fcounter < nf) {
            return false;
        }
        fx.fcounter = 0;
        int color = avsToArgb(intAt(fx, 0));
        int blend = intAt(fx, 1);
        for (int i = 0; i < fb.length; i++) {
            fb[i] = blend != 0 ? blendAvg(fb[i], color) : color;
        }
        return false;
    }

    private boolean fxFadeOut(Fx fx) {
        int fadelen = intAt(fx, 0);
        if (fadelen == 0) {
            return false;
        }
        int color = intAt(fx, 1);
        if (color != 0) {
            int tr = (color >> 16) & 0xFF;
            int tg = (color >> 8) & 0xFF;
            int tb = color & 0xFF;
            float f = fadelen / 256f;
            for (int i = 0; i < fb.length; i++) {
                int c = fb[i];
                int r = (c >> 16) & 0xFF;
                int g = (c >> 8) & 0xFF;
                int b = c & 0xFF;
                r = Math.round(r + (tr - r) * f);
                g = Math.round(g + (tg - g) * f);
                b = Math.round(b + (tb - b) * f);
                fb[i] = 0xFF000000 | (clamp255(r) << 16) | (clamp255(g) << 8)
                        | clamp255(b);
            }
        } else {
            for (int i = 0; i < fb.length; i++) {
                int c = fb[i];
                int r = Math.max(0, ((c >> 16) & 0xFF) - fadelen);
                int g = Math.max(0, ((c >> 8) & 0xFF) - fadelen);
                int b = Math.max(0, (c & 0xFF) - fadelen);
                fb[i] = 0xFF000000 | (r << 16) | (g << 8) | b;
            }
        }
        return false;
    }

    private boolean fxBlur(Fx fx) {
        if (intAt(fx, 0) == 0) {
            return false;
        }
        int roundmode = intAt(fx, 1);
        for (int y = 0; y < HEIGHT; y++) {
            for (int x = 0; x < WIDTH; x++) {
                int c = fb[y * WIDTH + x];
                int r = (c >> 16) & 0xFF;
                int g = (c >> 8) & 0xFF;
                int b = c & 0xFF;
                int sr = (c >> 16) & 0xFF;
                int sg = (c >> 8) & 0xFF;
                int sb = c & 0xFF;
                int wr = 0;
                int wg = 0;
                int wb = 0;
                int[][] taps = roundmode == 0
                        ? new int[][]{{0, -1}, {0, 1}, {-1, 0}, {1, 0}}
                        : new int[][]{{-1, -1}, {0, -1}, {1, -1}, {-1, 0},
                                {1, 0}, {-1, 1}, {0, 1}, {1, 1}};
                for (int[] tap : taps) {
                    int cc = sampleClamp(fb, x + tap[0], y + tap[1]);
                    wr += (cc >> 16) & 0xFF;
                    wg += (cc >> 8) & 0xFF;
                    wb += cc & 0xFF;
                }
                int div = taps.length + 4;
                r = (r * 4 + wr) / div;
                g = (g * 4 + wg) / div;
                b = (b * 4 + wb) / div;
                fbout[y * WIDTH + x] = 0xFF000000 | (r << 16) | (g << 8) | b;
            }
        }
        return true;
    }

    private float specAt(float frac) {
        float pos = clamp01(frac) * (SPEC_POINTS - 1);
        int lo = (int) pos;
        int hi = Math.min(lo + 1, SPEC_POINTS - 1);
        float f = pos - lo;
        return spec576[lo] * (1f - f) + spec576[hi] * f;
    }

    private float waveAt(float frac) {
        float pos = clamp01(frac) * (SPEC_POINTS - 1);
        int lo = (int) pos;
        int hi = Math.min(lo + 1, SPEC_POINTS - 1);
        float f = pos - lo;
        return wave576[lo] * (1f - f) + wave576[hi] * f;
    }

    private static float clamp01(float v) {
        return v < 0f ? 0f : Math.min(v, 1f);
    }

    private boolean fxSimpleSpectrum(Fx fx) {
        int effect = intAt(fx, 0);
        int numColors = intAt(fx, 1);
        if (numColors <= 0 || numColors > 16) {
            return false;
        }
        fx.colors = new int[numColors];
        for (int i = 0; i < numColors; i++) {
            fx.colors[i] = intAt(fx, 2 + i);
        }
        int color = cycleColor(fx);
        int whichCh = (effect >> 2) & 3;
        boolean waveform = (whichCh & 1) != 0;
        int yPos = (effect >> 4) & 3;
        boolean dots = (effect & (1 << 6)) != 0;
        int subtype = effect & 3;
        float yscale = HEIGHT / 2f / 256f;
        if (dots) {
            if (subtype == 2) {
                int yh = yPos * HEIGHT / 2;
                if (yPos == 2) {
                    yh = HEIGHT / 4;
                }
                for (int x = 0; x < WIDTH; x++) {
                    float yr = waveAt(x / (float) WIDTH) * 128f + 128f;
                    int y = yh + (int) (yr * yscale);
                    if (yPos == 0) {
                        y = yh + (int) (yscale * 128f);
                    }
                    plotBlend(x, y, color, 0);
                }
            } else {
                int h2 = HEIGHT / 2;
                float ys = yscale;
                int adj = 1;
                if (yPos != 1) {
                    ys = -ys;
                    adj = 0;
                }
                if (yPos == 2) {
                    h2 -= (int) (ys * 256 / 2);
                }
                for (int x = 0; x < WIDTH; x++) {
                    float yr = specAt(x / (float) WIDTH) * 255f;
                    int y = h2 + adj + (int) (yr * ys - 1f);
                    plotBlend(x, y, color, 0);
                }
            }
            return false;
        }
        if (subtype == 0) {
            int h2 = HEIGHT / 2;
            float ys = yscale;
            int adj = 1;
            if (yPos != 1) {
                ys = -ys;
                adj = 0;
            }
            if (yPos == 2) {
                h2 -= (int) (ys * 256 / 2);
            }
            for (int x = 0; x < WIDTH; x++) {
                float yr = specAt(x / (float) WIDTH) * 255f;
                int yTop = h2 + adj + (int) (yr * ys - 1f);
                drawLine(x, h2 - adj, x, yTop, color,
                        Math.max(1, (lineBlendMode >> 16) & 0xFF));
            }
        } else if (subtype == 1) {
            int h2 = HEIGHT / 2;
            float ys = yscale;
            if (yPos != 1) {
                ys = -ys;
            }
            if (yPos == 2) {
                h2 -= (int) (ys * 256 / 2);
            }
            int prevX = 0;
            int prevY = h2 + (int) (specAt(0f) * 255f * ys);
            for (int x = 1; x < WIDTH; x++) {
                int y = h2 + (int) (specAt(x / (float) WIDTH) * 255f * ys);
                drawLine(prevX, prevY, x, y, color,
                        Math.max(1, (lineBlendMode >> 16) & 0xFF));
                prevX = x;
                prevY = y;
            }
        }
        return false;
    }

    private boolean fxTimescope(Fx fx) {
        if (intAt(fx, 0) == 0) {
            return false;
        }
        int color = avsToArgb(intAt(fx, 1));
        int blend = intAt(fx, 2);
        int blendavg = intAt(fx, 3);
        int nbands = intAt(fx, 5);
        if (nbands <= 0) {
            nbands = 200;
        }
        fx.count = (fx.count + 1) % WIDTH;
        int cr = (color >> 16) & 0xFF;
        int cg = (color >> 8) & 0xFF;
        int cb = color & 0xFF;
        for (int i = 0; i < HEIGHT; i++) {
            float lvl = specAt((float) (i * nbands / HEIGHT) / SPEC_POINTS);
            int c255 = Math.round(clamp01(lvl) * 255f);
            int px = 0xFF000000 | (((cr * c255) / 256) << 16)
                    | (((cg * c255) / 256) << 8) | ((cb * c255) / 256);
            int idx = i * WIDTH + fx.count;
            if (blend == 2) {
                fb[idx] = blendAdd(fb[idx], px);
            } else if (blend == 1) {
                fb[idx] = blendAdd(fb[idx], px);
            } else if (blendavg != 0) {
                fb[idx] = blendAvg(fb[idx], px);
            } else {
                fb[idx] = px;
            }
        }
        return false;
    }

    private boolean fxSuperScope(Fx fx) {
        if (fx.colors == null || fx.colors.length == 0) {
            return false;
        }
        int whichCh = intAt(fx, 0);
        boolean waveform = (whichCh & 1) != 0;
        int color = cycleColor(fx);
        Eel.Context ctx = fx.ctx;
        setCommonVars(ctx);
        boolean hasPointCode = fx.codeTexts != null
                && fx.codeTexts[0] != null && !fx.codeTexts[0].trim().isEmpty();
        if (!hasPointCode) {
            // Default plot: wave/spectrum trace.
            int prevX = 0;
            int prevY = 0;
            boolean first = true;
            for (int x = 0; x < WIDTH; x++) {
                float v = waveform ? waveAt(x / (float) WIDTH)
                        : specAt(x / (float) WIDTH) * 2f - 1f;
                int y = Math.round((1f - (v * 0.5f + 0.5f)) * (HEIGHT - 1));
                if (!first) {
                    drawLine(prevX, prevY, x, y, color,
                            Math.max(1, (lineBlendMode >> 16) & 0xFF));
                }
                prevX = x;
                prevY = y;
                first = false;
            }
            return false;
        }
        ctx.set("n", 100f);
        ctx.set("x", 0f);
        ctx.set("y", 0f);
        ctx.set("i", 0f);
        ctx.set("v", 0f);
        ctx.set("red", ((color >> 16) & 0xFF) / 255f);
        ctx.set("green", ((color >> 8) & 0xFF) / 255f);
        ctx.set("blue", (color & 0xFF) / 255f);
        ctx.set("linesize", (lineBlendMode >> 16) & 0xFF);
        ctx.set("drawmode", intAt(fx, 1) != 0 ? 1f : 0f);
        if (!fx.inited && fx.codeProgs != null && fx.codeProgs.length > 3) {
            fx.codeProgs[3].exec(ctx);
            fx.inited = true;
        }
        if (fx.codeProgs != null && fx.codeProgs.length > 1) {
            fx.codeProgs[1].exec(ctx);
        }
        if (beat && fx.codeProgs != null && fx.codeProgs.length > 2) {
            fx.codeProgs[2].exec(ctx);
        }
        int n = (int) ctx.get("n");
        if (n > 4096) {
            n = 4096;
        }
        if (n <= 0) {
            return false;
        }
        int mode = intAt(fx, 1);
        ctx.set("drawmode", mode != 0 ? 1f : 0f);
        boolean candraw = false;
        int lx = 0;
        int ly = 0;
        for (int a = 0; a < n; a++) {
            float frac = n > 1 ? a / (float) (n - 1) : 0f;
            float v = waveform ? waveAt(frac) : specAt(frac) * 2f - 1f;
            ctx.set("v", v);
            ctx.set("i", frac);
            ctx.set("skip", 0f);
            fx.codeProgs[0].exec(ctx);
            int x = (int) ((ctx.get("x") + 1f) * WIDTH * 0.5f);
            int y = (int) ((ctx.get("y") + 1f) * HEIGHT * 0.5f);
            if (ctx.get("skip") < 0.00001f) {
                int r = Math.round(clamp01(ctx.get("red")) * 255f);
                int g = Math.round(clamp01(ctx.get("green")) * 255f);
                int b = Math.round(clamp01(ctx.get("blue")) * 255f);
                int thisColor = 0xFF000000 | (r << 16) | (g << 8) | b;
                if (ctx.get("drawmode") < 0.00001f) {
                    plotBlend(x, y, thisColor, 0);
                } else if (candraw) {
                    drawLine(lx, ly, x, y, thisColor,
                            Math.max(1, (int) ctx.get("linesize")));
                }
            }
            candraw = true;
            lx = x;
            ly = y;
        }
        return false;
    }

    private boolean fxDynamicMovement(Fx fx) {
        int subpixel = intAt(fx, 0);
        int rectcoords = intAt(fx, 1);
        int xres = intAt(fx, 2);
        int yres = intAt(fx, 3);
        int blend = intAt(fx, 4);
        int wrap = intAt(fx, 5);
        int buffern = intAt(fx, 6);
        int nomove = intAt(fx, 7);
        // smp_begin: XRES=m_xres+1 clamped to [2,256]; missing tail ints
        // keep the constructor default resolution of 32.
        int gx = Math.max(2, Math.min(256,
                fx.ints != null && fx.ints.length > 2 ? xres + 1 : 33));
        int gy = Math.max(2, Math.min(256,
                fx.ints != null && fx.ints.length > 3 ? yres + 1 : 33));
        Eel.Context ctx = fx.ctx;
        setCommonVars(ctx);
        ctx.set("alpha", 0.5f);
        if (!fx.inited && fx.codeProgs != null && fx.codeProgs.length > 3) {
            fx.codeProgs[3].exec(ctx);
            fx.inited = true;
        }
        if (fx.codeProgs != null && fx.codeProgs.length > 1) {
            fx.codeProgs[1].exec(ctx);
        }
        if (beat && fx.codeProgs != null && fx.codeProgs.length > 2) {
            fx.codeProgs[2].exec(ctx);
        }
        float[][] gridX = new float[gy][gx];
        float[][] gridY = new float[gy][gx];
        float[][] gridA = new float[gy][gx];
        float maxD = (float) (Math.sqrt((double) WIDTH * WIDTH
                + (double) HEIGHT * HEIGHT) * 0.5);
        for (int j = 0; j < gy; j++) {
            for (int i = 0; i < gx; i++) {
                float xd = -WIDTH / 2f + (gx > 1 ? i * (float) WIDTH / (gx - 1) : 0f);
                float yd = -HEIGHT / 2f + (gy > 1 ? j * (float) HEIGHT / (gy - 1) : 0f);
                ctx.set("x", gx > 1 ? (xd * 2f / WIDTH) : 0f);
                ctx.set("y", gy > 1 ? (yd * 2f / HEIGHT) : 0f);
                ctx.set("d", maxD > 0 ? (float) Math.sqrt(xd * xd + yd * yd) / maxD : 0f);
                ctx.set("r", (float) Math.atan2(yd, xd) + (float) Math.PI * 0.5f);
                if (fx.codeProgs != null && fx.codeProgs.length > 0) {
                    fx.codeProgs[0].exec(ctx);
                }
                float sx;
                float sy;
                if (rectcoords == 0) {
                    float d = ctx.get("d") * maxD;
                    float r = ctx.get("r") - (float) Math.PI * 0.5f;
                    sx = WIDTH / 2f + (float) Math.cos(r) * d;
                    sy = HEIGHT / 2f + (float) Math.sin(r) * d;
                } else {
                    sx = (ctx.get("x") + 1f) * WIDTH * 0.5f;
                    sy = (ctx.get("y") + 1f) * HEIGHT * 0.5f;
                }
                if (wrap == 0) {
                    sx = Math.max(0f, Math.min(WIDTH - 1, sx));
                    sy = Math.max(0f, Math.min(HEIGHT - 1, sy));
                }
                gridX[j][i] = sx;
                gridY[j][i] = sy;
                gridA[j][i] = clamp01(ctx.get("alpha"));
            }
        }
        int[] src = fb;
        if (buffern > 0) {
            int[] buf = globalBuffer(buffern - 1, false);
            if (buf != null) {
                src = buf;
            }
        }
        for (int y = 0; y < HEIGHT; y++) {
            float gyf = gy > 1 ? y * (float) (gy - 1) / (HEIGHT - 1) : 0f;
            int j0 = Math.min((int) gyf, gy - 2);
            float fy = gyf - j0;
            for (int x = 0; x < WIDTH; x++) {
                float gxf = gx > 1 ? x * (float) (gx - 1) / (WIDTH - 1) : 0f;
                int i0 = Math.min((int) gxf, gx - 2);
                float fx2 = gxf - i0;
                float sx = bilinearGrid(gridX, i0, j0, fx2, fy);
                float sy = bilinearGrid(gridY, i0, j0, fx2, fy);
                float al = bilinearGrid(gridA, i0, j0, fx2, fy);
                int sampled;
                if (wrap != 0) {
                    sx = ((sx % WIDTH) + WIDTH) % WIDTH;
                    sy = ((sy % HEIGHT) + HEIGHT) % HEIGHT;
                }
                if (nomove != 0) {
                    sampled = src[y * WIDTH + x];
                } else if (subpixel != 0) {
                    sampled = sampleBilinear(src, sx, sy);
                } else {
                    sampled = sampleClamp(src,
                            Math.round(Math.max(0f, Math.min(WIDTH - 1, sx))),
                            Math.round(Math.max(0f, Math.min(HEIGHT - 1, sy))));
                }
                int out = sampled;
                if (blend != 0) {
                    out = blendAdj(fb[y * WIDTH + x], sampled,
                            Math.round(al * 255f));
                }
                fbout[y * WIDTH + x] = out;
            }
        }
        return nomove == 0;
    }

    private static float bilinearGrid(float[][] grid, int i0, int j0,
                                      float fx, float fy) {
        float v00 = grid[j0][i0];
        float v10 = grid[j0][i0 + 1];
        float v01 = grid[j0 + 1][i0];
        float v11 = grid[j0 + 1][i0 + 1];
        return v00 * (1 - fx) * (1 - fy) + v10 * fx * (1 - fy)
                + v01 * (1 - fx) * fy + v11 * fx * fy;
    }

    private boolean fxDdm(Fx fx) {
        int blend = intAt(fx, 0);
        int subpixel = intAt(fx, 1);
        Eel.Context ctx = fx.ctx;
        setCommonVars(ctx);
        if (!fx.inited && fx.codeProgs != null && fx.codeProgs.length > 3) {
            fx.codeProgs[3].exec(ctx);
            fx.inited = true;
        }
        if (fx.codeProgs != null && fx.codeProgs.length > 1) {
            fx.codeProgs[1].exec(ctx);
        }
        if (beat && fx.codeProgs != null && fx.codeProgs.length > 2) {
            fx.codeProgs[2].exec(ctx);
        }
        double maxD = Math.sqrt((double) WIDTH * WIDTH
                + (double) HEIGHT * HEIGHT) * 0.5;
        int imax = (int) (maxD + 32.9);
        if (imax < 33) {
            imax = 33;
        }
        int[] tab = new int[imax];
        for (int x = 0; x < imax - 32; x++) {
            ctx.set("d", maxD > 1 ? x / (float) (maxD - 1) : 0f);
            if (fx.codeProgs != null && fx.codeProgs.length > 0) {
                fx.codeProgs[0].exec(ctx);
            }
            tab[x] = (int) (ctx.get("d") * 256.0 * maxD / (x + 1));
        }
        for (int x = Math.max(0, imax - 32); x < imax; x++) {
            tab[x] = x > 0 ? tab[x - 1] : 0;
        }
        int w2 = WIDTH / 2;
        int h2 = HEIGHT / 2;
        for (int y = 0; y < HEIGHT; y++) {
            for (int x = 0; x < WIDTH; x++) {
                int relX = x - w2;
                int relY = y - h2;
                int dist = (int) Math.sqrt(relX * relX + relY * relY + 256);
                int qd = tab[Math.min(dist, imax - 1)];
                float sx = w2 + relX * qd / 256f;
                float sy = h2 + relY * qd / 256f;
                int sampled = subpixel != 0
                        ? sampleBilinear(fb, sx, sy)
                        : sampleClamp(fb,
                                Math.round(Math.max(0f, Math.min(WIDTH - 1, sx))),
                                Math.round(Math.max(0f, Math.min(HEIGHT - 1, sy))));
                fbout[y * WIDTH + x] = blend != 0
                        ? blendAvg(fb[y * WIDTH + x], sampled) : sampled;
            }
        }
        return true;
    }

    private boolean fxShift(Fx fx) {
        Eel.Context ctx = fx.ctx;
        setCommonVars(ctx);
        ctx.set("x", 0f);
        ctx.set("y", 0f);
        ctx.set("alpha", 0.5f);
        if (fx.codeProgs != null && fx.codeProgs.length > 0 && !fx.inited) {
            fx.codeProgs[0].exec(ctx);
            fx.inited = true;
        }
        if (fx.codeProgs != null && fx.codeProgs.length > 1) {
            fx.codeProgs[1].exec(ctx);
        }
        if (beat && fx.codeProgs != null && fx.codeProgs.length > 2) {
            fx.codeProgs[2].exec(ctx);
        }
        int blend = intAt(fx, 0);
        int subpixel = intAt(fx, 1);
        float dx = ctx.get("x");
        float dy = ctx.get("y");
        int ialpha = Math.round(ctx.get("alpha") * 255f);
        if (blend != 0 && ialpha <= 0) {
            return false;
        }
        for (int y = 0; y < HEIGHT; y++) {
            for (int x = 0; x < WIDTH; x++) {
                float sx = x - dx;
                float sy = y - dy;
                int sampled;
                if (sx < 0 || sy < 0 || sx > WIDTH - 1 || sy > HEIGHT - 1) {
                    sampled = 0xFF000000;
                } else if (subpixel != 0) {
                    sampled = sampleBilinear(fb, sx, sy);
                } else {
                    sampled = fb[Math.round(sy) * WIDTH + Math.round(sx)];
                }
                fbout[y * WIDTH + x] = blend != 0 && ialpha < 255
                        ? blendAdj(fb[y * WIDTH + x], sampled, ialpha)
                        : sampled;
            }
        }
        return true;
    }

    private boolean fxMirror(Fx fx) {
        if (intAt(fx, 0) == 0) {
            return false;
        }
        int mode = intAt(fx, 1);
        int mirrorMode = mode;
        if (intAt(fx, 2) != 0 && beat) {
            mirrorMode = random.nextInt(16) & mode;
        }
        int halfW = WIDTH / 2;
        int halfH = HEIGHT / 2;
        int[] orig = Arrays.copyOf(fb, fb.length);
        if ((mirrorMode & MIRROR_VERTICAL_1) != 0) {
            for (int y = 0; y < HEIGHT; y++) {
                for (int x = 0; x < halfW; x++) {
                    fb[y * WIDTH + (WIDTH - 1 - x)] = orig[y * WIDTH + x];
                }
            }
        }
        if ((mirrorMode & MIRROR_VERTICAL_2) != 0) {
            for (int y = 0; y < HEIGHT; y++) {
                for (int x = halfW; x < WIDTH; x++) {
                    fb[y * WIDTH + (WIDTH - 1 - x)] = orig[y * WIDTH + x];
                }
            }
        }
        if ((mirrorMode & MIRROR_HORIZONTAL_1) != 0) {
            for (int y = 0; y < halfH; y++) {
                System.arraycopy(orig, y * WIDTH, fb,
                        (HEIGHT - 1 - y) * WIDTH, WIDTH);
            }
        }
        if ((mirrorMode & MIRROR_HORIZONTAL_2) != 0) {
            for (int y = halfH; y < HEIGHT; y++) {
                System.arraycopy(orig, y * WIDTH, fb,
                        (HEIGHT - 1 - y) * WIDTH, WIDTH);
            }
        }
        return false;
    }

    private boolean fxInvert(Fx fx) {
        if (intAt(fx, 0) == 0) {
            return false;
        }
        for (int i = 0; i < fb.length; i++) {
            fb[i] ^= 0xFFFFFF;
        }
        return false;
    }

    private boolean fxFastBright(Fx fx) {
        int dir = intAt(fx, 0);
        for (int i = 0; i < fb.length; i++) {
            int c = fb[i];
            int r = (c >> 16) & 0xFF;
            int g = (c >> 8) & 0xFF;
            int b = c & 0xFF;
            if (dir == 0) {
                r = Math.min(255, r * 2);
                g = Math.min(255, g * 2);
                b = Math.min(255, b * 2);
            } else {
                r /= 2;
                g /= 2;
                b /= 2;
            }
            fb[i] = 0xFF000000 | (r << 16) | (g << 8) | b;
        }
        return false;
    }

    private boolean fxBrightness(Fx fx) {
        if (intAt(fx, 0) == 0) {
            return false;
        }
        int blend = intAt(fx, 1);
        int blendavg = intAt(fx, 2);
        float fr = (4096f + intAt(fx, 3)) / 4096f;
        float fg = (4096f + intAt(fx, 4)) / 4096f;
        float fb2 = (4096f + intAt(fx, 5)) / 4096f;
        int exclude = intAt(fx, 7);
        int color = avsToArgb(intAt(fx, 8));
        int distance = intAt(fx, 9);
        int cr = (color >> 16) & 0xFF;
        int cg = (color >> 8) & 0xFF;
        int cb = color & 0xFF;
        for (int i = 0; i < fb.length; i++) {
            int c = fb[i];
            int r = clamp255(Math.round(((c >> 16) & 0xFF) * fr));
            int g = clamp255(Math.round(((c >> 8) & 0xFF) * fg));
            int b = clamp255(Math.round((c & 0xFF) * fb2));
            int out = 0xFF000000 | (r << 16) | (g << 8) | b;
            if (exclude != 0) {
                int dr = r - cr;
                int dg = g - cg;
                int db = b - cb;
                if (dr * dr + dg * dg + db * db <= distance * distance) {
                    continue;
                }
            }
            fb[i] = applyBlend(c, out, blend, blendavg);
        }
        return false;
    }

    private boolean fxColorFade(Fx fx) {
        int enabled = intAt(fx, 0);
        if (enabled == 0) {
            return false;
        }
        // Faithful port of r_colorfade.cpp: per-pixel dominant-channel
        // region selects a rotation of the three faders; channels are
        // shifted by the rotated amounts (added, then clipped).
        int[] faders = {intAt(fx, 1), intAt(fx, 2), intAt(fx, 3)};
        int[] beatfaders = {
                fx.ints != null && fx.ints.length > 4 ? fx.ints[4] : faders[0],
                fx.ints != null && fx.ints.length > 5 ? fx.ints[5] : faders[1],
                fx.ints != null && fx.ints.length > 6 ? fx.ints[6] : faders[2]};
        if (fx.fadePos == null) {
            fx.fadePos = faders.clone();
        }
        int[] pos = fx.fadePos;
        // smp_begin smoothing steps (note original index quirk:
        // pos[1] chases faders[2], pos[2] chases faders[1]).
        if (pos[0] < faders[0]) pos[0]++;
        if (pos[1] < faders[2]) pos[1]++;
        if (pos[2] < faders[1]) pos[2]++;
        if (pos[0] > faders[0]) pos[0]--;
        if (pos[1] > faders[2]) pos[1]--;
        if (pos[2] > faders[1]) pos[2]--;
        if ((enabled & 4) == 0) {
            System.arraycopy(faders, 0, pos, 0, 3);
        } else if (beat && (enabled & 2) != 0) {
            pos[0] = random.nextInt(32) - 6;
            pos[1] = random.nextInt(64) - 32;
            if (pos[1] < 0 && pos[1] > -16) pos[1] = -32;
            if (pos[1] >= 0 && pos[1] < 16) pos[1] = 32;
            pos[2] = random.nextInt(32) - 6;
        } else if (beat) {
            System.arraycopy(beatfaders, 0, pos, 0, 3);
        }
        int fs1 = pos[0];
        int fs2 = pos[1];
        int fs3 = pos[2];
        int[][] ft = {
                {fs3, fs2, fs1},
                {fs2, fs1, fs3},
                {fs1, fs3, fs2},
                {fs3, fs3, fs3}};
        for (int i = 0; i < fb.length; i++) {
            int c = fb[i];
            int r = (c >> 16) & 0xFF;
            int g = (c >> 8) & 0xFF;
            int b = c & 0xFF;
            int xp = g - b;
            int yp = b - r;
            int region;
            if (xp > 0 && xp > -yp) {
                region = 0;
            } else if (yp < 0 && xp < -yp) {
                region = 1;
            } else if (xp < 0 && yp > 0) {
                region = 2;
            } else {
                region = 3;
            }
            int[] t = ft[region];
            r = clamp255(r + t[0]);
            g = clamp255(g + t[1]);
            b = clamp255(b + t[2]);
            fb[i] = 0xFF000000 | (r << 16) | (g << 8) | b;
        }
        return false;
    }

    private boolean fxBump(Fx fx) {
        // Faithful port of r_bump.cpp render(): light position/depth from
        // EEL code, per-pixel shading from the height gradient of the
        // depth source (framebuffer or a global buffer), written to fbout.
        int enabled = intAt(fx, 0);
        if (enabled == 0) {
            return false;
        }
        int onbeat = intAt(fx, 1);
        int durFrames = Math.max(1, intAt(fx, 2));
        int depth = intAt(fx, 3);
        int depth2 = intAt(fx, 4);
        int blend = intAt(fx, 5);
        int blendavg = intAt(fx, 6);
        int showlight = intAt(fx, 7);
        boolean invert = intAt(fx, 8) != 0;
        boolean oldstyle = intAt(fx, 9) != 0;
        int buffern = intAt(fx, 10);
        Eel.Context ctx = fx.ctx;
        setCommonVars(ctx);
        if (!fx.bumpInited) {
            ctx.set("bi", 1f);
            fx.bumpDepth = depth;
            if (fx.codeProgs != null && fx.codeProgs.length > 2) {
                fx.codeProgs[2].exec(ctx);
            }
            fx.bumpInited = true;
        }
        if (fx.codeProgs != null && fx.codeProgs.length > 0) {
            fx.codeProgs[0].exec(ctx);
        }
        if (beat && fx.codeProgs != null && fx.codeProgs.length > 1) {
            fx.codeProgs[1].exec(ctx);
        }
        ctx.set("isbeat", beat ? -1f : 1f);
        ctx.set("islbeat", fx.bumpNF != 0 ? -1f : 1f);
        if (onbeat != 0 && beat) {
            fx.bumpDepth = depth2;
            fx.bumpNF = durFrames;
        } else if (fx.bumpNF == 0) {
            fx.bumpDepth = depth;
        }
        Arrays.fill(fbout, 0);
        int cx = oldstyle
                ? (int) (ctx.get("x") / 100f * WIDTH)
                : (int) (ctx.get("x") * WIDTH);
        int cy = oldstyle
                ? (int) (ctx.get("y") / 100f * HEIGHT)
                : (int) (ctx.get("y") * HEIGHT);
        cx = Math.max(0, Math.min(WIDTH, cx));
        cy = Math.max(0, Math.min(HEIGHT, cy));
        if (showlight != 0 && cx < WIDTH && cy < HEIGHT) {
            fbout[cy * WIDTH + cx] = 0xFFFFFFFF;
        }
        float bi = clamp01(ctx.get("bi"));
        int depthNow = (int) (fx.bumpDepth * bi);
        int depthScaled = (depthNow << 8) / 100;
        int[] depthBuf = fb;
        boolean curbuf = true;
        if (buffern != 0) {
            int[] buf = globalBuffer(buffern - 1, false);
            if (buf == null) {
                return false;
            }
            depthBuf = buf;
            curbuf = false;
        }
        for (int y = 1; y < HEIGHT - 1; y++) {
            for (int x = 1; x < WIDTH - 1; x++) {
                int i = y * WIDTH + x;
                int m1 = depthBuf[i - 1];
                int p1 = depthBuf[i + 1];
                int mw = depthBuf[i - WIDTH];
                int pw = depthBuf[i + WIDTH];
                if (curbuf && m1 == 0 && p1 == 0 && mw == 0 && pw == 0) {
                    continue;
                }
                int coul1 = depthOf(p1, invert) - depthOf(m1, invert) - (x - cx);
                int coul2 = depthOf(pw, invert) - depthOf(mw, invert) - (y - cy);
                coul1 = 127 - Math.abs(coul1);
                coul2 = 127 - Math.abs(coul2);
                int base = fb[i];
                int out;
                if (coul1 <= 0 || coul2 <= 0) {
                    out = setdepth0(base);
                } else {
                    int shade = (coul1 * coul2 * depthScaled) >> 14;
                    out = setdepth(shade, base);
                }
                if (blend != 0) {
                    out = blendAdd(base, out);
                } else if (blendavg != 0) {
                    out = blendAvg(base, out);
                }
                fbout[i] = out;
            }
        }
        if (fx.bumpNF != 0) {
            fx.bumpNF--;
            if (fx.bumpNF != 0) {
                int a = Math.abs(depth - depth2) / durFrames;
                fx.bumpDepth += a * (depth2 > depth ? -1 : 1);
            }
        }
        return true;
    }

    private static int setdepth0(int c) {
        int r = Math.min(c & 0xFF, 254);
        int g = Math.min((c >> 8) & 0xFF, 254);
        int b = Math.min((c >> 16) & 0xFF, 254);
        return 0xFF000000 | (b << 16) | (g << 8) | r;
    }

    private static int setdepth(int shade, int c) {
        int r = Math.min((c & 0xFF) + shade, 254);
        int g = Math.min(((c >> 8) & 0xFF) + shade, 254);
        int b = Math.min(((c >> 16) & 0xFF) + shade, 254);
        return 0xFF000000 | (b << 16) | (g << 8) | r;
    }

    private boolean fxOnetone(Fx fx) {
        if (intAt(fx, 0) == 0) {
            return false;
        }
        int color = avsToArgb(intAt(fx, 1));
        int blend = intAt(fx, 2);
        int blendavg = intAt(fx, 3);
        boolean invert = intAt(fx, 4) != 0;
        int cr = (color >> 16) & 0xFF;
        int cg = (color >> 8) & 0xFF;
        int cb = color & 0xFF;
        for (int i = 0; i < fb.length; i++) {
            int c = fb[i];
            int r = (c >> 16) & 0xFF;
            int g = (c >> 8) & 0xFF;
            int b = c & 0xFF;
            int depth = Math.max(r, Math.max(g, b));
            if (invert) {
                depth = 255 - depth;
            }
            int out = 0xFF000000 | (((cr * depth) / 255) << 16)
                    | (((cg * depth) / 255) << 8) | ((cb * depth) / 255);
            fb[i] = applyBlend(c, out, blend, blendavg);
        }
        return false;
    }

    private boolean fxGrain(Fx fx) {
        if (intAt(fx, 0) == 0) {
            return false;
        }
        int blend = intAt(fx, 1);
        int blendavg = intAt(fx, 2);
        int smaxSc = intAt(fx, 3) * 255 / 100;
        boolean staticGrain = intAt(fx, 4) != 0;
        for (int y = 0; y < HEIGHT; y++) {
            for (int x = 0; x < WIDTH; x++) {
                int i = y * WIDTH + x;
                int c = fb[i];
                if (c == 0xFF000000) {
                    continue;
                }
                int roll = staticGrain
                        ? hashByte(x, y) : random.nextInt(256);
                if (roll >= smaxSc) {
                    continue;
                }
                int s = staticGrain ? hashByte(x * 3 + 1, y * 7 + 2)
                        : random.nextInt(256);
                int r = clamp255((((c >> 16) & 0xFF) * s) >> 8);
                int g = clamp255((((c >> 8) & 0xFF) * s) >> 8);
                int b = clamp255(((c & 0xFF) * s) >> 8);
                int out = 0xFF000000 | (r << 16) | (g << 8) | b;
                fb[i] = applyBlend(c, out, blend, blendavg);
            }
        }
        return false;
    }

    private static int hashByte(int x, int y) {
        int h = x * 374761393 + y * 668265263;
        h = (h ^ (h >> 13)) * 1274126177;
        return (h ^ (h >> 16)) & 0xFF;
    }

    private boolean fxContrast(Fx fx) {
        int enabled = intAt(fx, 0);
        if (enabled == 0) {
            return false;
        }
        int clip = avsToArgb(intAt(fx, 1));
        int clipOut = avsToArgb(intAt(fx, 2));
        int dist = intAt(fx, 3) * 2;
        long lim = (long) dist * dist;
        int cr = (clip >> 16) & 0xFF;
        int cg = (clip >> 8) & 0xFF;
        int cb = clip & 0xFF;
        for (int i = 0; i < fb.length; i++) {
            int c = fb[i];
            int r = (c >> 16) & 0xFF;
            int g = (c >> 8) & 0xFF;
            int b = c & 0xFF;
            boolean hit;
            if (enabled == 1) {
                hit = r <= cr && g <= cg && b <= cb;
            } else if (enabled == 2) {
                hit = r >= cr && g >= cg && b >= cb;
            } else {
                long dr = r - cr;
                long dg = g - cg;
                long db = b - cb;
                hit = dr * dr + dg * dg + db * db <= lim;
            }
            if (hit) {
                fb[i] = clipOut;
            }
        }
        return false;
    }

    private boolean fxColorReduction(Fx fx) {
        // Config struct: char fname[MAX_PATH]; int levels (offset 260).
        int levels = 7;
        if (fx.data != null && fx.data.length >= 264) {
            levels = le32(fx.data, 260);
        } else if (fx.ints != null && fx.ints.length > 65) {
            levels = fx.ints[65];
        }
        int shift = Math.max(0, Math.min(8, 8 - levels));
        int mask = (0xFF << shift) & 0xFF;
        for (int i = 0; i < fb.length; i++) {
            int c = fb[i];
            int r = ((c >> 16) & 0xFF) & mask;
            int g = ((c >> 8) & 0xFF) & mask;
            int b = (c & 0xFF) & mask;
            fb[i] = 0xFF000000 | (r << 16) | (g << 8) | b;
        }
        return false;
    }

    private static int le32(byte[] data, int pos) {
        return (data[pos] & 0xFF) | ((data[pos + 1] & 0xFF) << 8)
                | ((data[pos + 2] & 0xFF) << 16)
                | ((data[pos + 3] & 0xFF) << 24);
    }

    private boolean fxInterleave(Fx fx) {
        // Faithful port of r_interleave.cpp render(): alternating pure
        // color row bands of height ty and, inside kept rows, color
        // column segments of width tx (offset xos), with beat smoothing
        // of the spacing toward the configured x/y values.
        if (intAt(fx, 0) == 0) {
            return false;
        }
        int color = avsToArgb(intAt(fx, 3));
        int blend = intAt(fx, 4);
        int blendavg = intAt(fx, 5);
        int onbeat = intAt(fx, 6);
        int x2 = intAt(fx, 7);
        int y2 = intAt(fx, 8);
        int beatdur = fx.ints != null && fx.ints.length > 9 ? intAt(fx, 9) : 4;
        if (!fx.interInit) {
            fx.interCurX = intAt(fx, 1);
            fx.interCurY = intAt(fx, 2);
            fx.interInit = true;
        }
        double sc1 = (beatdur + 512.0 - 64.0) / 512.0;
        fx.interCurX = (float) (fx.interCurX * sc1 + intAt(fx, 1) * (1.0 - sc1));
        fx.interCurY = (float) (fx.interCurY * sc1 + intAt(fx, 2) * (1.0 - sc1));
        if (beat && onbeat != 0) {
            fx.interCurX = x2;
            fx.interCurY = y2;
        }
        int tx = (int) fx.interCurX;
        int ty = (int) fx.interCurY;
        int xos = tx > 0 ? (WIDTH % tx) / 2 : 0;
        int yp = ty > 0 ? (HEIGHT % ty) / 2 : 0;
        boolean ystat = false;
        for (int j = 0; j < HEIGHT; j++) {
            if (ty != 0 && ++yp >= ty) {
                ystat = !ystat;
                yp = 0;
            }
            int rowOff = j * WIDTH;
            if (!ystat) {
                for (int x = 0; x < WIDTH; x++) {
                    int i = rowOff + x;
                    fb[i] = applyBlend(fb[i], color, blend, blendavg);
                }
            } else if (tx != 0) {
                int xo = xos;
                boolean xstat = false;
                int remaining = WIDTH;
                int x = 0;
                while (remaining > 0) {
                    int l2 = Math.min(remaining, tx - xo);
                    if (l2 <= 0) {
                        break;
                    }
                    xo = 0;
                    remaining -= l2;
                    if (!xstat) {
                        for (int k = 0; k < l2; k++) {
                            int i = rowOff + x + k;
                            fb[i] = applyBlend(fb[i], color, blend, blendavg);
                        }
                    }
                    x += l2;
                    xstat = !xstat;
                }
            }
        }
        return false;
    }

    private boolean fxMosaic(Fx fx) {
        if (intAt(fx, 0) == 0) {
            return false;
        }
        int quality = intAt(fx, 1);
        int quality2 = intAt(fx, 2);
        int blend = intAt(fx, 3);
        int blendavg = intAt(fx, 4);
        int onbeat = intAt(fx, 5);
        int durFrames = Math.max(1, intAt(fx, 6));
        if (onbeat != 0 && beat) {
            fx.count = quality2;
            fx.nF = durFrames;
        } else if (fx.nF == 0) {
            fx.count = quality;
        }
        int q = fx.count;
        if (fx.nF > 0) {
            fx.nF--;
            if (fx.nF > 0) {
                int a = Math.abs(quality - quality2) / durFrames;
                fx.count += quality2 > quality ? -a : a;
                q = fx.count;
            }
        }
        if (q >= 100 || q <= 0) {
            return false;
        }
        for (int y = 0; y < HEIGHT; y++) {
            int srcY = Math.min(HEIGHT - 1, y * q / 100);
            for (int x = 0; x < WIDTH; x++) {
                int srcX = Math.min(WIDTH - 1, x * q / 100);
                int sampled = fb[srcY * WIDTH + srcX];
                int idx = y * WIDTH + x;
                fbout[idx] = applyBlend(fb[idx], sampled, blend, blendavg);
            }
        }
        return true;
    }

    private boolean fxBlitterFb(Fx fx) {
        int scale = intAt(fx, 0);
        int scale2 = intAt(fx, 1);
        int blend = intAt(fx, 2);
        int beatch = intAt(fx, 3);
        int subpixel = intAt(fx, 4);
        if (beat && beatch != 0) {
            fx.count = scale2;
        }
        int fval;
        if (scale < scale2) {
            fval = Math.max(fx.count, scale);
            fx.count -= 3;
        } else {
            fval = Math.min(fx.count, scale);
            fx.count += 3;
        }
        if (fval < 0) {
            fval = 0;
        }
        if (fval == 32) {
            return false;
        }
        zoomSample(fx, fval / 32f, blend != 0, subpixel != 0, 0f, 0f);
        return true;
    }

    private boolean fxRotBlit(Fx fx) {
        int zoomScale = intAt(fx, 0);
        int rotDir = intAt(fx, 1);
        int blend = intAt(fx, 2);
        int beatch = intAt(fx, 3);
        int beatchSpeed = intAt(fx, 4);
        int zoomScale2 = intAt(fx, 5);
        int beatchScale = intAt(fx, 6);
        int subpixel = intAt(fx, 7);
        if (fx.count == 0) {
            fx.count = zoomScale;
        }
        if (beat && beatch != 0) {
            fx.dirCh = -fx.dirCh;
        }
        if (beatch == 0) {
            fx.dirCh = 1;
        }
        fx.fcounter = fx.fcounter; // rotation state kept in transProgress sign below
        if (beat && beatchScale != 0) {
            fx.count = zoomScale2;
        }
        int fval;
        if (zoomScale < zoomScale2) {
            fval = Math.max(fx.count, zoomScale);
            fx.count -= 3;
        } else {
            fval = Math.min(fx.count, zoomScale);
            fx.count += 3;
        }
        double zoom = 1.0 + (fval - 31) / 31.0;
        double theta = (rotDir - 32) * (fx.dirCh == 0 ? 1 : fx.dirCh);
        zoomRotSample(fx, zoom, Math.toRadians(theta), blend != 0, subpixel != 0);
        return true;
    }

    private void zoomSample(Fx fx, float scaleFactor, boolean blend,
                            boolean subpixel, float unused, float unused2) {
        float cx = WIDTH / 2f;
        float cy = HEIGHT / 2f;
        for (int y = 0; y < HEIGHT; y++) {
            for (int x = 0; x < WIDTH; x++) {
                float sx = cx + (x - cx) * scaleFactor;
                float sy = cy + (y - cy) * scaleFactor;
                int sampled = sampleWrapped(fb, sx, sy, subpixel);
                fbout[y * WIDTH + x] = blend
                        ? blendAvg(fb[y * WIDTH + x], sampled) : sampled;
            }
        }
    }

    private void zoomRotSample(Fx fx, double zoom, double theta,
                               boolean blend, boolean subpixel) {
        double cos = Math.cos(theta) * zoom;
        double sin = Math.sin(theta) * zoom;
        float cx = WIDTH / 2f;
        float cy = HEIGHT / 2f;
        for (int y = 0; y < HEIGHT; y++) {
            for (int x = 0; x < WIDTH; x++) {
                float dx = x - cx;
                float dy = y - cy;
                float sx = cx + (float) (dx * cos - dy * sin);
                float sy = cy + (float) (dx * sin + dy * cos);
                int sampled = sampleWrapped(fb, sx, sy, subpixel);
                fbout[y * WIDTH + x] = blend
                        ? blendAvg(fb[y * WIDTH + x], sampled) : sampled;
            }
        }
    }

    private int sampleWrapped(int[] src, float sx, float sy, boolean subpixel) {
        float wx = ((sx % WIDTH) + WIDTH) % WIDTH;
        float wy = ((sy % HEIGHT) + HEIGHT) % HEIGHT;
        if (subpixel) {
            // Bilinear with wrapped neighbours.
            int x0 = (int) Math.floor(wx);
            int y0 = (int) Math.floor(wy);
            float tx = wx - x0;
            float ty = wy - y0;
            int x1 = (x0 + 1) % WIDTH;
            int y1 = (y0 + 1) % HEIGHT;
            int c00 = src[y0 * WIDTH + x0];
            int c10 = src[y0 * WIDTH + x1];
            int c01 = src[y1 * WIDTH + x0];
            int c11 = src[y1 * WIDTH + x1];
            int r = bilinearChannel(c00, c10, c01, c11, 16, tx, ty);
            int g = bilinearChannel(c00, c10, c01, c11, 8, tx, ty);
            int b = bilinearChannel(c00, c10, c01, c11, 0, tx, ty);
            return 0xFF000000 | (r << 16) | (g << 8) | b;
        }
        return src[Math.round(wy) % HEIGHT * WIDTH + Math.round(wx) % WIDTH];
    }

    private boolean fxStack(Fx fx) {
        int dir = intAt(fx, 0);
        int which = Math.max(0, Math.min(GLOBAL_BUFFERS - 1, intAt(fx, 1)));
        int blend = intAt(fx, 2);
        int adjblend = intAt(fx, 3);
        int[] buf = globalBuffer(which, dir != 1);
        if (buf == null) {
            return false;
        }
        int tDir;
        if (dir < 2) {
            tDir = dir;
        } else {
            tDir = (dir & 1) ^ fx.dirCh;
            fx.dirCh ^= 1;
        }
        int[] src = tDir == 0 ? fb : buf;
        int[] dst = tDir == 0 ? buf : fb;
        applyStackBlend(dst, src, blend, adjblend);
        return false;
    }

    private void applyStackBlend(int[] dst, int[] src, int blend, int adjblend) {
        switch (blend) {
            case 1:
                for (int i = 0; i < dst.length; i++) {
                    dst[i] = blendAvg(dst[i], src[i]);
                }
                break;
            case 2:
                for (int i = 0; i < dst.length; i++) {
                    dst[i] = blendAdd(dst[i], src[i]);
                }
                break;
            case 3:
                for (int y = 0; y < HEIGHT; y++) {
                    for (int x = (y & 1); x < WIDTH; x += 2) {
                        dst[y * WIDTH + x] = src[y * WIDTH + x];
                    }
                }
                break;
            case 4:
                for (int i = 0; i < dst.length; i++) {
                    dst[i] = blendSub(dst[i], src[i]);
                }
                break;
            case 5:
                for (int y = 0; y < HEIGHT; y += 2) {
                    System.arraycopy(src, y * WIDTH, dst, y * WIDTH, WIDTH);
                }
                break;
            case 6:
                for (int i = 0; i < dst.length; i++) {
                    dst[i] = (dst[i] ^ src[i]) | 0xFF000000;
                }
                break;
            case 7:
                for (int i = 0; i < dst.length; i++) {
                    dst[i] = blendMax(dst[i], src[i]);
                }
                break;
            case 8:
                for (int i = 0; i < dst.length; i++) {
                    dst[i] = blendMin(dst[i], src[i]);
                }
                break;
            case 9:
                for (int i = 0; i < dst.length; i++) {
                    dst[i] = blendSub(src[i], dst[i]);
                }
                break;
            case 10:
                for (int i = 0; i < dst.length; i++) {
                    dst[i] = blendMul(dst[i], src[i]);
                }
                break;
            case 11: {
                int a = Math.max(0, Math.min(255,
                        Math.round(adjblend / 100f * 255f)));
                for (int i = 0; i < dst.length; i++) {
                    dst[i] = blendAdj(dst[i], src[i], a);
                }
                break;
            }
            default:
                System.arraycopy(src, 0, dst, 0, Math.min(src.length, dst.length));
                break;
        }
    }

    private boolean fxTrans(Fx fx) {
        int effect = intAt(fx, 0);
        if (beat) {
            fx.transProgress = 0f;
        }
        fx.transProgress = Math.min(1f, fx.transProgress + 0.04f);
        float p = fx.transProgress;
        for (int y = 0; y < HEIGHT; y++) {
            for (int x = 0; x < WIDTH; x++) {
                int i = y * WIDTH + x;
                int cur = fb[i];
                int prev = prevSnapshot[i];
                int out;
                if (effect == 1) {
                    out = x < p * WIDTH ? cur : prev;
                } else if (effect == 2) {
                    int sx = (int) Math.round(x - (1f - p) * WIDTH);
                    out = sx >= 0 && sx < WIDTH ? fb[y * WIDTH + sx] : prev;
                } else {
                    int r = Math.round(
                            (((cur >> 16) & 0xFF) * p
                                    + ((prev >> 16) & 0xFF) * (1f - p)));
                    int g = Math.round(
                            (((cur >> 8) & 0xFF) * p
                                    + ((prev >> 8) & 0xFF) * (1f - p)));
                    int b = Math.round(
                            ((cur & 0xFF) * p + (prev & 0xFF) * (1f - p)));
                    out = 0xFF000000 | (r << 16) | (g << 8) | b;
                }
                fbout[i] = out;
            }
        }
        return true;
    }

    private boolean fxParts(Fx fx) {
        if ((intAt(fx, 0) & 1) == 0) {
            return false;
        }
        int color = avsToArgb(intAt(fx, 1));
        int maxdist = Math.max(1, intAt(fx, 2));
        int size = intAt(fx, 3);
        int size2 = intAt(fx, 4);
        int blend = intAt(fx, 5);
        if (fx.count == 0) {
            fx.partSizePos = size;
            fx.count = 1;
        }
        if (beat) {
            fx.partCx = (random.nextInt(33) - 16) / 48f;
            fx.partCy = (random.nextInt(33) - 16) / 48f;
        }
        fx.partVx -= 0.004f * (fx.partX - fx.partCx);
        fx.partVy -= 0.004f * (fx.partY - fx.partCy);
        fx.partX += fx.partVx;
        fx.partY += fx.partVy;
        fx.partVx *= 0.991f;
        fx.partVy *= 0.991f;
        int ss = Math.min(HEIGHT / 2, (WIDTH * 3) / 8);
        int xp = Math.round(fx.partX * ss * (maxdist / 32f)) + WIDTH / 2;
        int yp = Math.round(fx.partY * ss * (maxdist / 32f)) + HEIGHT / 2;
        if (beat && (intAt(fx, 0) & 2) != 0) {
            fx.partSizePos = size2;
        }
        int sz = fx.partSizePos;
        fx.partSizePos = (fx.partSizePos + size) / 2;
        if (sz <= 1) {
            if (xp >= 0 && yp >= 0 && xp < WIDTH && yp < HEIGHT) {
                int i = yp * WIDTH + xp;
                fb[i] = applyBlend(fb[i], color, blend == 2 ? 2 : blend, 0);
            }
            return false;
        }
        if (sz > 128) {
            sz = 128;
        }
        double md = sz * sz * 0.25;
        int top = yp - sz / 2;
        for (int yy = 0; yy < sz; yy++) {
            if (top + yy < 0 || top + yy >= HEIGHT) {
                continue;
            }
            double yd = yy - sz * 0.5;
            double inside = md - yd * yd;
            if (inside < 0) {
                continue;
            }
            int xs = (int) (Math.sqrt(inside) + 0.99);
            if (xs < 1) {
                xs = 1;
            }
            int xst = Math.max(0, xp - xs);
            int xe = Math.min(WIDTH, xp + xs);
            for (int x = xst; x < xe; x++) {
                int i = (top + yy) * WIDTH + x;
                fb[i] = applyBlend(fb[i], color, blend == 2 ? 2 : blend, 0);
            }
        }
        return false;
    }

    private boolean fxBpm(Fx fx) {
        if (intAt(fx, 0) == 0) {
            return false;
        }
        int arbitrary = intAt(fx, 1);
        int skip = intAt(fx, 2);
        int invert = intAt(fx, 3);
        int arbVal = intAt(fx, 4);
        int skipVal = intAt(fx, 5);
        int skipfirst = intAt(fx, 6);
        if (beat) {
            fx.count++;
        }
        if (skipfirst != 0 && fx.count <= skipfirst) {
            if (beat) {
                beat = false;
            }
            return false;
        }
        if (arbitrary != 0) {
            long now = System.currentTimeMillis();
            if (now > fx.arbLastMs + arbVal) {
                fx.arbLastMs = now;
                beat = true;
            } else {
                beat = false;
            }
            return false;
        }
        if (skip != 0) {
            if (beat && ++fx.skipCount >= skipVal + 1) {
                fx.skipCount = 0;
                beat = true;
            } else {
                beat = false;
            }
            return false;
        }
        if (invert != 0) {
            beat = !beat;
        }
        return false;
    }

    private boolean fxLineMode(Fx fx) {
        int newmode = intAt(fx, 0);
        if ((newmode & 0x80000000) != 0) {
            lineBlendMode = newmode & 0x7FFFFFFF;
        }
        return false;
    }

    private boolean fxDynamicColorMod(Fx fx) {
        if (fx.codeProgs == null || fx.codeProgs.length < 4) {
            return false;
        }
        Eel.Context ctx = fx.ctx;
        setCommonVars(ctx);
        if (!fx.inited) {
            fx.codeProgs[3].exec(ctx);
            fx.inited = true;
        }
        fx.codeProgs[1].exec(ctx);
        if (beat) {
            fx.codeProgs[2].exec(ctx);
        }
        boolean recompute = intAtTail(fx) != 0 || fx.colorTable == null;
        if (recompute) {
            if (fx.colorTable == null) {
                fx.colorTable = new int[768];
            }
            for (int v = 0; v < 256; v++) {
                float t = v / 255f;
                ctx.set("red", t);
                ctx.set("green", t);
                ctx.set("blue", t);
                fx.codeProgs[0].exec(ctx);
                fx.colorTable[v] = clamp255(Math.round(ctx.get("blue") * 255f));
                fx.colorTable[256 + v] = clamp255(Math.round(ctx.get("green") * 255f));
                fx.colorTable[512 + v] = clamp255(Math.round(ctx.get("red") * 255f));
            }
            fx.colorTableValid = true;
        }
        for (int i = 0; i < fb.length; i++) {
            int c = fb[i];
            int b = fx.colorTable[c & 0xFF];
            int g = fx.colorTable[256 + ((c >> 8) & 0xFF)];
            int r = fx.colorTable[512 + ((c >> 16) & 0xFF)];
            fb[i] = 0xFF000000 | (r << 16) | (g << 8) | b;
        }
        return false;
    }

    private static int intAtTail(Fx fx) {
        // m_recompute is the int after the four code strings.
        if (fx.codeTexts == null) {
            return 0;
        }
        int skip = 0;
        if (fx.data != null && fx.data.length > 0 && (fx.data[0] & 0xFF) == 1) {
            Cursor cur = new Cursor(fx.data, 1, fx.data.length);
            for (int i = 0; i < 4; i++) {
                cur.readString();
            }
            skip = cur.pos;
        } else {
            skip = 1024;
        }
        Cursor cur = new Cursor(fx.data, Math.min(skip, fx.data.length),
                fx.data.length);
        return cur.readInt();
    }

    private boolean fxDotGrid(Fx fx) {
        int numColors = intAt(fx, 0);
        if (numColors <= 0 || numColors > 16) {
            return false;
        }
        fx.colors = new int[numColors];
        for (int i = 0; i < numColors; i++) {
            fx.colors[i] = intAt(fx, 1 + i);
        }
        int spacing = Math.max(2, intAt(fx, 1 + numColors));
        int xMove = intAt(fx, 2 + numColors);
        int yMove = intAt(fx, 3 + numColors);
        int blend = intAt(fx, 4 + numColors);
        int color = avsToArgb(cycleColorRaw(fx));
        fx.count += xMove;
        fx.skipCount += yMove;
        int sx = ((fx.count >> 8) % spacing + spacing) % spacing;
        int sy = ((fx.skipCount >> 8) % spacing + spacing) % spacing;
        for (int y = sy; y < HEIGHT; y += spacing) {
            for (int x = sx; x < WIDTH; x += spacing) {
                int i = y * WIDTH + x;
                fb[i] = applyBlend(fb[i], color, blend, 0);
            }
        }
        return false;
    }

    private int cycleColorRaw(Fx fx) {
        // Colors in AVS ints (0xBBGGRR); cycleColor expects that layout.
        if (fx.colors == null || fx.colors.length == 0) {
            return 0xFFFFFF;
        }
        fx.colorPos++;
        int cycle = fx.colors.length * 64;
        if (fx.colorPos >= cycle) {
            fx.colorPos = 0;
        }
        int p = fx.colorPos / 64;
        int r = fx.colorPos & 63;
        int c1 = fx.colors[p];
        int c2 = fx.colors[p + 1 < fx.colors.length ? p + 1 : 0];
        int bb = (((c1 & 0xFF) * (63 - r)) + ((c2 & 0xFF) * r)) / 64;
        int gg = ((((c1 >> 8) & 0xFF) * (63 - r)) + (((c2 >> 8) & 0xFF) * r)) / 64;
        int rr = ((((c1 >> 16) & 0xFF) * (63 - r)) + (((c2 >> 16) & 0xFF) * r)) / 64;
        return bb | (gg << 8) | (rr << 16);
    }

    private boolean fxStarfield(Fx fx) {
        if (intAt(fx, 0) == 0) {
            return false;
        }
        int starColor = avsToArgb(intAt(fx, 1));
        int blend = intAt(fx, 2);
        int blendavg = intAt(fx, 3);
        float warpSpeed = floatAt(fx, 4);
        int maxStars = Math.max(1, Math.min(512, intAt(fx, 5)));
        boolean onbeat = intAt(fx, 6) != 0;
        float spdBeat = floatAt(fx, 7);
        int durFrames = Math.max(1, intAt(fx, 8));
        if (fx.starX == null || fx.starX.length != maxStars) {
            fx.starX = new float[maxStars];
            fx.starY = new float[maxStars];
            fx.starZ = new float[maxStars];
            fx.starSpeed = new float[maxStars];
            for (int i = 0; i < maxStars; i++) {
                createStar(fx, i);
            }
            fx.starCurrentSpeed = warpSpeed;
        }
        if (onbeat && beat) {
            fx.starCurrentSpeed = spdBeat;
            fx.starIncBeat = (warpSpeed - fx.starCurrentSpeed) / durFrames;
            fx.starBeatFrames = durFrames;
        }
        for (int i = 0; i < maxStars; i++) {
            if (fx.starZ[i] <= 0) {
                createStar(fx, i);
                continue;
            }
            int nx = Math.round((fx.starX[i] * 128f) / fx.starZ[i]) + WIDTH / 2;
            int ny = Math.round((fx.starY[i] * 128f) / fx.starZ[i]) + HEIGHT / 2;
            if (nx > 0 && nx < WIDTH && ny > 0 && ny < HEIGHT) {
                int gray = (int) ((255 - fx.starZ[i]) * fx.starSpeed[i]);
                int c = 0xFF000000 | (clamp255(gray) << 16)
                        | (clamp255(gray) << 8) | clamp255(gray);
                if (starColor != 0xFFFFFFFF) {
                    c = blendAdj(c, starColor, Math.max(0, Math.min(255, gray >> 4)));
                }
                int idx = ny * WIDTH + nx;
                fb[idx] = applyBlend(fb[idx], c, blend, blendavg);
                fx.starZ[i] -= fx.starSpeed[i] * fx.starCurrentSpeed;
            } else {
                createStar(fx, i);
            }
        }
        if (fx.starBeatFrames == 0) {
            fx.starCurrentSpeed = warpSpeed;
        } else {
            fx.starCurrentSpeed = Math.max(0f,
                    fx.starCurrentSpeed + fx.starIncBeat);
            fx.starBeatFrames--;
        }
        return false;
    }

    private void createStar(Fx fx, int i) {
        fx.starX[i] = (random.nextFloat() * 2f - 1f) * WIDTH;
        fx.starY[i] = (random.nextFloat() * 2f - 1f) * HEIGHT;
        fx.starZ[i] = 200f + random.nextFloat() * 55f;
        fx.starSpeed[i] = 0.5f + random.nextFloat();
    }

    private static float floatAt(Fx fx, int idx) {
        Cursor cur = new Cursor(fx.data, 0, fx.data.length);
        float v = 0f;
        for (int i = 0; i <= idx; i++) {
            v = cur.readFloat();
        }
        return v;
    }

    private boolean fxBspin(Fx fx) {
        int enabled = intAt(fx, 0);
        int color0 = avsToArgb(intAt(fx, 1));
        int color1 = avsToArgb(intAt(fx, 2));
        int mode = intAt(fx, 3);
        int ss = Math.min(HEIGHT / 2, (WIDTH * 3) / 8);
        for (int ch = 0; ch < 2; ch++) {
            if ((enabled & (1 << ch)) == 0) {
                continue;
            }
            int color = ch == 0 ? color0 : color1;
            int cx = ch == 0 ? WIDTH / 2 - ss / 2 : WIDTH / 2 + ss / 2;
            int cy = HEIGHT / 2;
            float sum = 0f;
            for (int x = 0; x < 44; x++) {
                sum += spec576[x] * 255f;
            }
            float vel = 0.7f * (Math.max(sum / (44f * 255f) * 255f - 104f, 12f) / 96f)
                    + 0.3f * fx.partVx;
            fx.partVx = vel;
            fx.partX += (float) (Math.PI / 6.0 * vel);
            double s = ss * (0.2f + 0.8f * clamp01(sum / (44f * 255f)));
            int px = (int) (Math.cos(fx.partX) * s) + cx;
            int py = (int) (Math.sin(fx.partX) * s) + cy;
            if (mode == 0) {
                drawLine(cx, cy, px, py, color,
                        Math.max(1, (lineBlendMode >> 16) & 0xFF));
                drawLine(cx, cy, cx - (px - cx), cy - (py - cy), color,
                        Math.max(1, (lineBlendMode >> 16) & 0xFF));
            } else {
                drawTriangle(cx, cy, px, py, color);
                drawTriangle(cx, cy, cx - (px - cx), cy - (py - cy), color);
            }
        }
        return false;
    }

    private void drawTriangle(int x0, int y0, int x1, int y1, int argb) {
        int minY = Math.max(0, Math.min(y0, y1));
        int maxY = Math.min(HEIGHT - 1, Math.max(y0, y1));
        for (int y = minY; y <= maxY; y++) {
            float f = y0 == y1 ? 0f : (y - y0) / (float) (y1 - y0);
            int lx = (int) Math.round(x0 + (x1 - x0) * f);
            for (int x = Math.min(x0, lx); x <= Math.max(x0, lx); x++) {
                plotBlend(x, y, argb, 0);
            }
        }
    }

    private boolean fxScatter(Fx fx) {
        if (intAt(fx, 0) == 0) {
            return false;
        }
        int[] fudge = new int[512];
        for (int x = 0; x < 512; x++) {
            int xp = (x % 8) - 4;
            int yp = (x / 8) % 8 - 4;
            if (xp < 0) {
                xp++;
            }
            if (yp < 0) {
                yp++;
            }
            fudge[x] = WIDTH * yp + xp;
        }
        int head = WIDTH * 4;
        System.arraycopy(fb, 0, fbout, 0, Math.min(head, fb.length));
        int mid = WIDTH * (HEIGHT - 8);
        for (int i = 0; i < mid; i++) {
            int srcIdx = head + i + fudge[random.nextInt(512)];
            if (srcIdx < 0) {
                srcIdx = 0;
            } else if (srcIdx >= fb.length) {
                srcIdx = fb.length - 1;
            }
            fbout[head + i] = fb[srcIdx];
        }
        System.arraycopy(fb, head + mid, fbout, head + mid,
                Math.min(WIDTH * 4, fb.length - head - mid));
        return true;
    }

    private boolean fxOscStars(Fx fx) {
        return fxOscillatingShape(fx, true);
    }

    private boolean fxOscRings(Fx fx) {
        return fxOscillatingShape(fx, false);
    }

    private boolean fxRotStar(Fx fx) {
        return fxOscillatingShape(fx, true);
    }

    private boolean fxOscillatingShape(Fx fx, boolean star) {
        int effect = intAt(fx, 0);
        int numColors = intAt(fx, 1);
        if (numColors <= 0 || numColors > 16) {
            return false;
        }
        fx.colors = new int[numColors];
        for (int i = 0; i < numColors; i++) {
            fx.colors[i] = intAt(fx, 2 + i);
        }
        int size = intAt(fx, 2 + numColors);
        int rot = intAt(fx, 3 + numColors);
        int color = avsToArgb(cycleColorRaw(fx));
        float cx = WIDTH / 2f;
        float cy = HEIGHT / 2f;
        float baseR = Math.max(4f, size);
        int points = 64;
        float prevX = 0f;
        float prevY = 0f;
        for (int i = 0; i <= points; i++) {
            float frac = i / (float) points;
            float ang = (float) (rot / 255.0 * Math.PI * 2 + frac * Math.PI * 2);
            float lvl = specAt(frac);
            float radius = baseR * (0.25f + 0.75f * lvl);
            float px = cx + (float) Math.cos(ang) * radius;
            float py = cy + (float) Math.sin(ang) * radius;
            if (star) {
                float innerR = radius * 0.45f;
                float ix = cx + (float) Math.cos(ang + Math.PI / points) * innerR;
                float iy = cy + (float) Math.sin(ang + Math.PI / points) * innerR;
                drawLine(Math.round(px), Math.round(py), Math.round(ix),
                        Math.round(iy), color, 1);
                drawLine(Math.round(ix), Math.round(iy), Math.round(cx),
                        Math.round(cy), color, 1);
            } else if (i > 0) {
                drawLine(Math.round(prevX), Math.round(prevY),
                        Math.round(px), Math.round(py), color, 1);
            }
            prevX = px;
            prevY = py;
        }
        return false;
    }

    private boolean fxDotPlane(Fx fx) {
        int rotvel = intAt(fx, 0);
        int[] cols = new int[5];
        for (int i = 0; i < 5; i++) {
            cols[i] = avsToArgb(intAt(fx, 1 + i));
        }
        int angle = intAt(fx, 6);
        float radius = intAt(fx, 7) / 32f;
        fx.transProgress += rotvel / 5f;
        double rot = Math.toRadians(fx.transProgress);
        double tilt = Math.toRadians(angle);
        int n = 24;
        for (int gy = 0; gy < n; gy++) {
            for (int gx = 0; gx < n; gx++) {
                float fracX = gx / (float) (n - 1);
                float height = specAt(fracX) * 64f;
                float x = (gx - n / 2f) * 8f;
                float z = (gy - n / 2f) * 8f;
                float y = -height;
                double x1 = x * Math.cos(rot) - z * Math.sin(rot);
                double z1 = x * Math.sin(rot) + z * Math.cos(rot);
                double y1 = y * Math.cos(tilt) - z1 * Math.sin(tilt);
                double z2 = y * Math.sin(tilt) + z1 * Math.cos(tilt);
                double persp = 440.0 / (400.0 + z2 * 0.1 + radius);
                int px = WIDTH / 2 + (int) (x1 * persp);
                int py = HEIGHT / 2 + (int) (y1 * persp);
                int color = cols[Math.min(4, (int) (clamp01(height / 64f) * 5))];
                plotBlend(px, py, color, 1);
            }
        }
        return false;
    }

    private boolean fxDotFountain(Fx fx) {
        int rotvel = intAt(fx, 0);
        int[] cols = new int[5];
        for (int i = 0; i < 5; i++) {
            cols[i] = avsToArgb(intAt(fx, 1 + i));
        }
        int angle = intAt(fx, 6);
        float radius = intAt(fx, 7) / 32f;
        fx.transProgress += rotvel / 5f;
        int points = 48;
        for (int i = 0; i < points; i++) {
            float frac = i / (float) points;
            float a = (float) (fx.transProgress * Math.PI / 180.0
                    + frac * Math.PI * 2);
            float lvl = waveAt(frac);
            float rr = radius * (20f + Math.abs(lvl) * 120f);
            float px = WIDTH / 2f + (float) Math.cos(a) * rr;
            float py = HEIGHT - 1 - (frac * HEIGHT * 0.7f);
            int color = cols[Math.min(4, (int) (frac * 5))];
            plotBlend(Math.round(px), Math.round(py), color, 1);
        }
        return false;
    }

    private boolean fxChannelShift(Fx fx) {
        int mode = intAt(fx, 0);
        int onbeat = intAt(fx, 1);
        int[] modes = {CHAN_RGB, CHAN_RBG, CHAN_GBR, CHAN_GRB, CHAN_BRG, CHAN_BGR};
        if (onbeat != 0 && beat) {
            mode = modes[random.nextInt(modes.length)];
            fx.ints[0] = mode;
        }
        int[] perm;
        switch (mode) {
            case CHAN_RBG: perm = new int[]{0, 2, 1}; break;
            case CHAN_GBR: perm = new int[]{1, 2, 0}; break;
            case CHAN_GRB: perm = new int[]{1, 0, 2}; break;
            case CHAN_BRG: perm = new int[]{2, 0, 1}; break;
            case CHAN_BGR: perm = new int[]{2, 1, 0}; break;
            default: return false;
        }
        for (int i = 0; i < fb.length; i++) {
            int c = fb[i];
            int[] ch = {(c >> 16) & 0xFF, (c >> 8) & 0xFF, c & 0xFF};
            fb[i] = 0xFF000000 | (ch[perm[0]] << 16) | (ch[perm[1]] << 8)
                    | ch[perm[2]];
        }
        return false;
    }

    private boolean fxMultiplier(Fx fx) {
        int ml = intAt(fx, 0);
        float[] factors = {1f, 8f, 4f, 2f, 0.5f, 0.25f, 0.125f, 1f};
        if (ml == 0 || ml == 7) {
            for (int i = 0; i < fb.length; i++) {
                int c = fb[i] & 0xFFFFFF;
                boolean white = ml == 0 ? c != 0 : c == 0xFFFFFF;
                fb[i] = white ? 0xFFFFFFFF : 0xFF000000;
            }
            return false;
        }
        float f = ml >= 1 && ml <= 6 ? factors[ml] : 1f;
        for (int i = 0; i < fb.length; i++) {
            int c = fb[i];
            int r = clamp255(Math.round(((c >> 16) & 0xFF) * f));
            int g = clamp255(Math.round(((c >> 8) & 0xFF) * f));
            int b = clamp255(Math.round((c & 0xFF) * f));
            fb[i] = 0xFF000000 | (r << 16) | (g << 8) | b;
        }
        return false;
    }
}
