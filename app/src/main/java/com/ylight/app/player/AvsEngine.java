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
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.IdentityHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Random;

import com.ylight.app.player.gen.GeneratedEel;

/**
 * Subset AVS (Advanced Visualization Studio) engine: parses Winamp .avs
 * preset files (signature, mode byte, effect chunks) and renders the
 * common built-in effects into a low-res ARGB framebuffer. Effect ids
 * follow the registration order in rlib.cpp initfx(); external APE
 * effects that are not in this repository are skipped in place. EEL code
 * from bundled presets (superscope/dynamic movement/color modifier) was
 * transpiled to Java at build time (see gen/GeneratedEel); there is no
 * EEL interpreter in the app.
 */
public final class AvsEngine {

    public static final int WIDTH = 320;
    public static final int HEIGHT = 200;

    private static final int DLLRENDERBASE = 16384;
    private static final int LIST_ID = -2;
    static final int SPEC_POINTS = 576;
    private static final int GLOBAL_BUFFERS = 8;
    private static final int MAX_PRESET_BYTES = 1024 * 1024;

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
        // indices/inverts for blend mode 12. Defaults mirror the Winamp
        // C_RenderListClass constructor (r_list.cpp).
        int inblend = 128;
        int outblend = 128;
        int bufferin;
        int bufferout;
        int ininvert;
        int outinvert;
        int beatRender;
        int beatRenderFrames = 1;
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
        // ColorMap state (e_colormap).
        int cmKey;
        int cmBlend;
        int cmCycle;
        int cmAlpha;
        int cmSpeed;
        boolean cmDontSkip;
        boolean[] cmMapEnabled;
        int[][] cmBaked;
        int cmCurrent;
        int cmNext;
        int cmStep;
        // Texer II config/state (e_texer2).
        String texerImage;
        int texerVersion;
        boolean texerResize;
        boolean texerWrap;
        boolean texerColorize;
        boolean texerInited;
        int[][] texerVariants;
        int texerW;
        int texerH;
        // MultiFilter toggle state.
        boolean mfToggleState;
        // Interleave smoothed spacing state (cur_x/cur_y in r_interleave).
        float interCurX;
        float interCurY;
        boolean interInit;
        // Trans/Movement warp table cache (r_trans trans_tab).
        int[] transTab;
        boolean transSubpixel;
        boolean transBuilt;
    }

    private int[] fb = new int[WIDTH * HEIGHT];
    private int[] fbout = new int[WIDTH * HEIGHT];
    private int[] prevSnapshot = new int[WIDTH * HEIGHT];
    private int[] convoPad;
    private int[] convoTapOff;
    private int[] convoTapOff2;
    private int[] convoTapVal;
    private int[] mirrorBuf;
    private float[] dmGridX;
    private float[] dmGridY;
    private float[] dmGridA;
    private int[] dmColI0;
    private float[] dmColFx;
    private float[] dmColOneFx;
    private int[] transColSrc;
    private final int[][] globalBuffers = new int[GLOBAL_BUFFERS][];

    private final float[] spec576 = new float[SPEC_POINTS];
    private final float[] wave576 = new float[SPEC_POINTS];
    private float bass;
    private float mid;
    private float treb;
    private float bassAtt;
    private float midAtt;
    private float trebAtt;
    private final AvsBeatDetector beatDetector;
    private boolean beat;
    private long frameIndex;
    private long startMs = -1L;
    private int lineBlendMode;
    private final Random random = new Random(1234);

    private List<Fx> effects = new ArrayList<>();
    private List<Fx> flatEffectsCache;
    private ListHeader rootHeader = new ListHeader();

    private List<File> presetFiles = new ArrayList<>();
    private File presetDirRoot;
    // Bundled mode: preset relative paths from the classpath index
    // (src/main/resources/presets/avs/index.txt), read via the
    // classloader; no files on the device.
    private List<String> bundledPresets;
    private Map<String, String> bundledTexer;
    private int presetIndex = -1;
    private String presetName = "";

    public AvsEngine() {
        this(new WinampAvsBeatDetector()); // Use BassAvsBeatDetector for the original YLight behavior.
    }

    AvsEngine(AvsBeatDetector beatDetector) {
        this.beatDetector = beatDetector;
    }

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

    /** Scans a directory (recursively) for .avs presets, sorted by path. */
    public void loadPresetDir(File dir) {
        presetDirRoot = dir;
        bundledPresets = null;
        bundledTexer = null;
        List<File> found = new ArrayList<>();
        if (dir != null && dir.isDirectory()) {
            collectAvs(dir, found);
        }
        Collections.sort(found, (a, b) -> a.getPath().compareTo(b.getPath()));
        presetFiles = found;
        presetIndex = -1;
    }

    /**
     * Loads the bundled preset index from classpath resources
     * (presets/avs/index.txt, same relative-path order as the
     * directory scan) plus the Texer image index. Used by the app;
     * loadPresetDir remains for desktop bench tools.
     */
    public boolean loadBundledPresets() {
        List<String> lines = readResourceLines("presets/avs/index.txt");
        if (lines == null || lines.isEmpty()) {
            return false;
        }
        presetDirRoot = null;
        presetFiles = new ArrayList<>();
        bundledPresets = lines;
        bundledTexer = new HashMap<>();
        List<String> texer = readResourceLines("presets/avs/texer-index.txt");
        if (texer != null) {
            for (String rel : texer) {
                String key = baseName(rel).toLowerCase(Locale.ROOT);
                if (!bundledTexer.containsKey(key)) {
                    bundledTexer.put(key, rel);
                }
            }
        }
        presetIndex = -1;
        return true;
    }

    private static List<String> readResourceLines(String path) {
        InputStream in = AvsEngine.class.getClassLoader()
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

    private static byte[] readResourceLimited(String rel, int max)
            throws IOException {
        InputStream in = AvsEngine.class.getClassLoader()
                .getResourceAsStream("presets/avs/" + rel);
        if (in == null) {
            return null;
        }
        try {
            return readStreamLimited(in, max);
        } finally {
            in.close();
        }
    }

    private static byte[] readStreamLimited(InputStream in, int max)
            throws IOException {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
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
        return out.toByteArray();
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

    private void attachGlobals(List<Fx> list) {
        for (Fx fx : list) {
            if (fx.ctx != null) {
                fx.ctx.globals = globals;
            }
            if (fx.subList != null) {
                attachGlobals(fx.subList.effects);
            }
        }
    }

    /** Loads the preset at the given index (mod count); falls back to a built-in demo. */
    public boolean loadPreset(int index) {
        int count = presetCount();
        if (count == 0) {
            loadDemoPreset();
            return false;
        }
        int idx = ((index % count) + count) % count;
        if (idx == presetIndex) {
            return true;
        }
        String rel = bundledPresets != null ? bundledPresets.get(idx)
                : relPresetPath(presetFiles.get(idx));
        try {
            byte[] data = bundledPresets != null
                    ? readResourceLimited(rel, MAX_PRESET_BYTES)
                    : readFileLimited(presetFiles.get(idx), MAX_PRESET_BYTES);
            if (data == null) {
                return false;
            }
            ParsedList parsed = parsePresetFile(data);
            if (parsed == null) {
                return false;
            }
            rootHeader = parsed.header;
            effects = parsed.effects;
            flatEffectsCache = null;
            attachGlobals(effects);
            attachGenerated(rel);
            presetIndex = idx;
            presetName = baseName(rel);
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
        // Handwritten equivalents of the demo codeTexts above (the demo
        // scope runs point code [0], frame code [1] and init code [3]).
        scope.codeProgs[0] = ctx -> {
            float d = ctx.get("i") + ctx.get("v") * 0.2f;
            ctx.set("d", d);
            float r = ctx.get("t") + ctx.get("i") * ctx.get("$PI") * 4f;
            ctx.set("r", r);
            ctx.set("x", (float) Math.cos(r) * d);
            ctx.set("y", (float) Math.sin(r) * d);
        };
        scope.codeProgs[1] = ctx -> ctx.set("t", ctx.get("t") - 0.05f);
        scope.codeProgs[3] = ctx -> ctx.set("n", 800f);
        effects.add(scope);
        flatEffectsCache = null;
        attachGlobals(effects);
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
            // Extended ints are present only up to ext = topByte(mode)+5
            // (r_list.cpp load_config): older lists carry ext size 28 and
            // stop after the first six ints; reading all eight would eat
            // the first chunk header and empty the whole sublist.
            int ext = ((mode >> 24) & 0xFF) + 5;
            if (cur.pos - off < ext) {
                parsed.header.inblend = cur.readInt();
            }
            if (cur.pos - off < ext) {
                parsed.header.outblend = cur.readInt();
            }
            if (cur.pos - off < ext) {
                parsed.header.bufferin = cur.readInt();
            }
            if (cur.pos - off < ext) {
                parsed.header.bufferout = cur.readInt();
            }
            if (cur.pos - off < ext) {
                parsed.header.ininvert = cur.readInt();
            }
            if (cur.pos - off < ext) {
                parsed.header.outinvert = cur.readInt();
            }
            if (cur.pos - off < ext - 4) {
                parsed.header.beatRender = cur.readInt();
            }
            if (cur.pos - off < ext - 4) {
                parsed.header.beatRenderFrames = cur.readInt();
            }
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
            if (id >= DLLRENDERBASE && ("Winamp EELib based effect list"
                    .equals(name) || "AVS 2.8+ Effect List Config"
                    .equals(name))) {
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
            case "Acko.net: Texer II": return FX_TEXER2;
            case "Color Map": return FX_COLORMAP;
            case "Holden03: Convolution Filter": return FX_CONVOLUTION;
            case "Jheriko : MULTIFILTER": return FX_MULTIFILTER;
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
            case FX_TEXER2:
            case FX_COLORMAP:
            case FX_CONVOLUTION:
            case FX_MULTIFILTER:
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
        } else if (id == FX_TRANS) {
            parseTrans(fx);
        } else if (id == FX_BUMP) {
            parseBump(fx);
        } else if (id == FX_COLORMAP) {
            parseColormap(fx);
        } else if (id == FX_CONVOLUTION) {
            parseConvolution(fx);
        } else if (id == FX_TEXER2) {
            parseTexer2(fx);
        }
        if (id == FX_SUPER_SCOPE) {
            // r_sscope load_config only reads what the chunk contains;
            // absent tail ints keep the constructor defaults
            // (which_ch=2, num_colors=1 white, mode=0 dots).
            int whichCh = fx.ints.length > 0 ? fx.ints[0] : 2;
            int numColors = fx.ints.length > 1 ? fx.ints[1] : 1;
            if (numColors < 0 || numColors > 16) {
                numColors = 0;
            }
            fx.colors = new int[numColors];
            if (numColors > 0) {
                fx.colors[0] = 0xFFFFFF;
            }
            for (int i = 0; i < numColors; i++) {
                if (fx.ints.length > 2 + i) {
                    fx.colors[i] = fx.ints[2 + i];
                }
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
    // grandchild/vis_avs integrated APEs (originals by Steven Wittens,
    // Tom Holden, Semi Essessi; BSD license in that repository).
    private static final int FX_TEXER2 = 1005;
    private static final int FX_COLORMAP = 1006;
    private static final int FX_CONVOLUTION = 1007;
    private static final int FX_MULTIFILTER = 1008;

    // Built-in Trans eval descriptions (r_trans.cpp descriptions[18..23]).
    private static final String[] TRANS_EVAL = {
            null, null, null, null, null, null, null, null, null,
            null, null, null, null, null, null, null, null, null,
            "d = d * (1 - (sin((r-$PI*0.5) * 7) * .03));\r\nr = r + (cos(d * 12) * .03);",
            "d = d * (1 - (sin((r - $PI*0.5) * 12) * .05));\r\nr = r + (cos(d * 18) * .05);\r\nd = d * (1-((d - .4) * .03));\r\nr = r + ((d - .4) * .13)",
            "x = x + (cos(y * 18) * .02);\r\ny = y + (sin(x * 14) * .03);",
            "x = x + (cos(abs(y-.5) * 8) * .02);\r\ny = y + (sin(abs(x-.5) * 8) * .05);\r\nx = x * .95;\r\ny = y * .95;",
            "y = y * ( 1 + (sin(r + $PI/2) * .3) );\r\nx = x * ( 1 + (cos(r + $PI/2) * .3) );\r\nx = x * .995;\r\ny = y * .995;",
            "y = (r*6)/($PI); x = d;",
    };

    private static boolean transBuiltinRect(int effect) {
        return effect >= 20 && effect <= 23;
    }

    // Trans/Movement config (r_trans.cpp load_config): effect int; for
    // custom effect 32767 an optional "!rect " prefix plus a length-
    // prefixed (byte 1) or legacy 256-byte code string; then tail ints
    // blend/sourcemapped/rectangular/subpixel/wrap; old files with
    // effect > 15 store 0 first and the real effect after the tail.
    private static void parseTrans(Fx fx) {
        Cursor cur = new Cursor(fx.data, 0, fx.data.length);
        int effect = cur.remaining() >= 4 ? cur.readInt() : 1;
        String code = "";
        int rectangular = 0;
        if (effect == 32767) {
            if (cur.remaining() >= 6 && fx.data[cur.pos] == '!'
                    && fx.data[cur.pos + 1] == 'r' && fx.data[cur.pos + 2] == 'e'
                    && fx.data[cur.pos + 3] == 'c' && fx.data[cur.pos + 4] == 't'
                    && fx.data[cur.pos + 5] == ' ') {
                rectangular = 1;
                cur.pos += 6;
            }
            if (cur.remaining() > 0 && (fx.data[cur.pos] & 0xFF) == 1) {
                cur.pos++;
                code = cur.readString();
            } else if (cur.remaining() >= 256) {
                code = cur.readFixed(256 - (rectangular != 0 ? 6 : 0));
            }
        }
        int blend = cur.remaining() >= 4 ? cur.readInt() : 0;
        int sourcemapped = cur.remaining() >= 4 ? cur.readInt() : 0;
        if (cur.remaining() >= 4) {
            rectangular = cur.readInt();
        }
        int subpixel = cur.remaining() >= 4 ? cur.readInt() : 0;
        int wrap = cur.remaining() >= 4 ? cur.readInt() : 0;
        if (effect == 0 && cur.remaining() >= 4) {
            effect = cur.readInt();
        }
        if (effect != 32767 && (effect > 23 || effect < 0)) {
            effect = 0;
        }
        if (effect >= 18 && effect <= 23) {
            code = TRANS_EVAL[effect];
        }
        fx.codeTexts = new String[]{code};
        compileCodes(fx);
        fx.ints = new int[]{effect, blend, sourcemapped, rectangular,
                subpixel, wrap};
    }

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

    // ColorMap legacy config (e_colormap.cpp load_legacy): key/blend/cycle
    // ints, 4 flag bytes, 8 map headers (60 bytes each), then per-map
    // color stops (position, color, id).
    private static void parseColormap(Fx fx) {
        Cursor cur = new Cursor(fx.data, 0, fx.data.length);
        fx.cmKey = cur.readInt();
        fx.cmBlend = cur.readInt();
        fx.cmCycle = cur.readInt();
        fx.cmAlpha = cur.remaining() > 0 ? fx.data[cur.pos++] & 0xFF : 0;
        if (cur.remaining() > 0) {
            cur.pos++; // unused byte
        }
        fx.cmDontSkip = cur.remaining() > 0 && fx.data[cur.pos++] != 0;
        fx.cmSpeed = cur.remaining() > 0 ? fx.data[cur.pos++] & 0xFF : 0;
        fx.cmMapEnabled = new boolean[8];
        fx.cmBaked = new int[8][];
        int[] mapLengths = new int[8];
        for (int m = 0; m < 8; m++) {
            fx.cmMapEnabled[m] = cur.readInt() != 0;
            mapLengths[m] = Math.max(0, cur.readInt());
            cur.readInt(); // map id (unused)
            cur.pos += 48; // filepath (unused by renderer)
        }
        boolean foundFirst = false;
        for (int m = 0; m < 8; m++) {
            List<int[]> colors = new ArrayList<>();
            for (int i = 0; i < mapLengths[m]; i++) {
                int position = clamp255(cur.readInt());
                int color = cur.readInt() & 0xFFFFFF;
                cur.readInt(); // color id (unused)
                colors.add(new int[]{position, color});
            }
            if (fx.cmMapEnabled[m] && !foundFirst) {
                fx.cmCurrent = m;
                foundFirst = true;
            }
            fx.cmBaked[m] = bakeColormap(colors);
        }
        if (!foundFirst) {
            fx.cmCurrent = 0;
        }
        fx.cmNext = 0;
        fx.cmStep = 0;
    }

    private static int[] bakeColormap(List<int[]> colors) {
        int[] baked = new int[256];
        if (colors.isEmpty()) {
            return baked;
        }
        colors.sort((a, b) -> Integer.compare(a[0], b[0]));
        int idx = 0;
        int[] first = colors.get(0);
        while (idx < first[0] && idx < 256) {
            baked[idx++] = first[1];
        }
        for (int i = 0; i + 1 < colors.size(); i++) {
            int[] from = colors.get(i);
            int[] to = colors.get(i + 1);
            int w = to[0] - from[0];
            while (idx < to[0] && idx < 256) {
                int rel = idx - from[0];
                int lerp = w != 0 ? (int) (256f * rel / (float) w) : 0;
                baked[idx] = blendAdjustableLut(from[1], to[1], lerp);
                idx++;
            }
        }
        int[] last = colors.get(colors.size() - 1);
        while (idx < 256) {
            baked[idx++] = last[1];
        }
        return baked;
    }

    // Convolution legacy config (e_convolution.cpp load_legacy):
    // enabled, wrap, absolute, two_pass, kernel[49], bias, scale.
    private static void parseConvolution(Fx fx) {
        Cursor cur = new Cursor(fx.data, 0, fx.data.length);
        fx.ints = new int[55];
        for (int i = 0; i < fx.ints.length; i++) {
            fx.ints[i] = cur.readInt();
        }
        if (fx.ints[54] == 0) {
            fx.ints[54] = 1;
        }
    }

    // Texer II legacy config (e_texer2.cpp load_legacy): version int,
    // 260-byte image path, resize/wrap/colorize/unused ints, then
    // init/frame/beat/point length-prefixed code strings.
    private static void parseTexer2(Fx fx) {
        Cursor cur = new Cursor(fx.data, 0, fx.data.length);
        fx.texerVersion = cur.readInt();
        if (fx.texerVersion < 0 || fx.texerVersion > 1) {
            fx.texerVersion = 0;
        }
        int imgBytes = Math.min(cur.remaining(), 260);
        int end = cur.pos;
        while (end < cur.pos + imgBytes && fx.data[end] != 0) {
            end++;
        }
        fx.texerImage = new String(fx.data, cur.pos, end - cur.pos,
                StandardCharsets.ISO_8859_1);
        cur.pos += imgBytes;
        fx.texerResize = cur.readInt() != 0;
        fx.texerWrap = cur.readInt() != 0;
        fx.texerColorize = cur.readInt() != 0;
        cur.readInt(); // unused
        fx.codeTexts = new String[4];
        for (int i = 0; i < 4; i++) {
            fx.codeTexts[i] = cur.readString();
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

    private static final Eel.Program NOOP_PROGRAM = ctx -> {
    };

    private static void compileCodes(Fx fx) {
        // Placeholder no-ops; loadPreset replaces them with the
        // transpiled Java programs for bundled presets.
        fx.codeProgs = new Eel.Program[fx.codeTexts.length];
        Arrays.fill(fx.codeProgs, NOOP_PROGRAM);
    }

    private final IdentityHashMap<ListHeader, Eel.Program> headerFramePrograms =
            new IdentityHashMap<>();

    private String relPresetPath(File f) {
        String root = presetDirRoot == null ? "" : presetDirRoot.getPath();
        String p = f.getPath();
        String r = root.isEmpty() || !p.startsWith(root) ? p : p.substring(root.length());
        while (r.startsWith("/") || r.startsWith("\\")) {
            r = r.substring(1);
        }
        return r.replace('\\', '/');
    }

    private void attachGenerated(String rel) {
        headerFramePrograms.clear();
        Eel.Program root = GeneratedEel.program(rel + "|HR|frame");
        headerFramePrograms.put(rootHeader, root != null ? root : NOOP_PROGRAM);
        attachGeneratedList(effects, rel, "");
    }

    private void attachGeneratedList(List<Fx> list, String rel, String prefix) {
        for (int i = 0; i < list.size(); i++) {
            Fx fx = list.get(i);
            String path = prefix.isEmpty() ? Integer.toString(i) : prefix + "." + i;
            if (fx.codeProgs != null) {
                for (int b = 0; b < fx.codeProgs.length; b++) {
                    Eel.Program p = GeneratedEel.program(rel + "|F" + path + "|" + b);
                    fx.codeProgs[b] = p != null ? p : NOOP_PROGRAM;
                }
            }
            if (fx.subList != null) {
                Eel.Program sp = GeneratedEel.program(rel + "|H" + path + "|frame");
                headerFramePrograms.put(fx.subList.header,
                        sp != null ? sp : NOOP_PROGRAM);
                attachGeneratedList(fx.subList.effects, rel, path);
            }
        }
    }

    // ---- per-frame entry ----

    public int[] frame(float[] bands, float[] wave) {
        return frame(bands, wave, null);
    }

    /** Renders one frame, optionally using a window of 576 interleaved stereo pairs for beats. */
    public int[] frame(float[] bands, float[] wave, float[] stereo) {
        long nowMs = System.currentTimeMillis();
        if (startMs < 0) {
            startMs = nowMs;
        }
        computeInputs(bands, wave);
        beat = beatDetector.update(bass, stereo, wave576, nowMs);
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
        for (Fx fx : allEffects()) {
            if (fx.ctx != null) {
                fx.ctx.spec = spec576;
                fx.ctx.wave = wave576;
            }
        }
    }

    private List<Fx> allEffects() {
        if (flatEffectsCache == null) {
            List<Fx> out = new ArrayList<>(effects);
            collect(effects, out);
            flatEffectsCache = out;
        }
        return flatEffectsCache;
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
        Eel.Program frameProgram = headerFramePrograms.get(header);
        if (frameProgram != null) {
            try {
                frameProgram.exec(ctx);
            } catch (RuntimeException ignored) {
            }
        }
        return ctx;
    }

    // Shared EEL global registers (reg00-reg99 + gmegabuf) for this engine
    // instance; attached to every effect/list context after preset load.
    private final Eel.Globals globals = new Eel.Globals();

    private Eel.Context listCodeCtx(ListHeader header) {
        // One context per header object is kept in a transient field via ctx cache map.
        Eel.Context ctx = headerCodeCtx.computeIfAbsent(header,
                h -> new Eel.Context());
        ctx.globals = globals;
        return ctx;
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

    // BLEND_LINE switch (r_defs.h): line blend modes 0..9.
    private int blendLinePixel(int dst, int src, int kind) {
        switch (kind) {
            case 1:
                return blendAdd(dst, src);
            case 2:
                return blendMax(dst, src);
            case 3:
                return blendAvg(dst, src);
            case 4:
                return blendSub(dst, src);
            case 5:
                return blendSub(src, dst);
            case 6:
                return blendMul(dst, src);
            case 7:
                return blendAdj(dst, src,
                        255 - ((lineBlendMode >> 8) & 0xFF));
            case 8:
                return ((dst ^ src) & 0xFFFFFF) | 0xFF000000;
            case 9:
                return blendMin(dst, src);
            default:
                return src;
        }
    }

    private void plotBlend(int x, int y, int argb, int blendKind) {
        if (x < 0 || y < 0 || x >= WIDTH || y >= HEIGHT) {
            return;
        }
        int i = y * WIDTH + x;
        fb[i] = blendLinePixel(fb[i], argb, blendKind);
    }

    // Faithful port of linedraw.cpp line(): Bresenham with clipping to
    // the framebuffer and lw clamped to [1,255]. The previous unclipped
    // DDA rasterized every step of off-screen segments (preset 26 cost
    // 4.8 s/frame) and did not match the reference pixels.
    private void drawLine(int x1, int y1, int x2, int y2, int color, int lw) {
        int blendKind = lineBlendMode & 0xFF;
        if ((color & 0xFFFFFF) == 0 && blendKind == 1) {
            return;
        }
        int[] buf = fb;
        int dy = Math.abs(y2 - y1);
        int dx = Math.abs(x2 - x1);
        if (lw < 1) {
            lw = 1;
        } else if (lw > 255) {
            lw = 255;
        }
        int lw2 = lw / 2;
        if (dx == 0) {
            x1 -= lw2;
            if (x1 + lw >= 0 && x1 < WIDTH) {
                int d = Math.max(Math.min(y1, y2), 0);
                int ye = Math.min(Math.max(y1, y2), HEIGHT - 1);
                if (x1 < 0) {
                    lw += x1;
                    x1 = 0;
                }
                if (x1 + lw >= WIDTH) {
                    lw = WIDTH - x1;
                }
                int offs = d * WIDTH + x1;
                int stride = WIDTH - lw;
                if (lw > 0) {
                    while (d++ < ye) {
                        int x = lw;
                        while (x-- > 0) {
                            blendAt(buf, offs++, color, blendKind);
                        }
                        offs += stride;
                    }
                }
            }
            return;
        }
        if (y1 == y2) {
            y1 -= lw2;
            if (y1 + lw >= 0 && y1 < HEIGHT) {
                int d = Math.max(Math.min(x1, x2), 0);
                int xe = Math.min(Math.max(x1, x2), WIDTH - 1);
                if (y1 < 0) {
                    lw += y1;
                    y1 = 0;
                }
                if (y1 + lw >= HEIGHT) {
                    lw = HEIGHT - y1;
                }
                int offs = y1 * WIDTH + d;
                int stride = WIDTH - (xe - d);
                int y = lw;
                while (y-- > 0) {
                    int lt = d;
                    while (lt++ < xe) {
                        blendAt(buf, offs++, color, blendKind);
                    }
                    offs += stride;
                }
            }
            return;
        }
        if (dy <= dx) {
            if (x2 < x1) {
                int t = x1; x1 = x2; x2 = t;
                t = y1; y1 = y2; y2 = t;
            }
            int yincr = y2 > y1 ? 1 : -1;
            int offsincr = y2 > y1 ? WIDTH : -WIDTH;
            y1 -= lw2;
            int offs = y1 * WIDTH + x1;
            int d = dy + dy - dx;
            int eincr = dy + dy;
            int neincr = d - dx;
            if (x2 >= 0 && x1 < WIDTH) {
                if (x1 < 0) {
                    int v = yincr * -x1;
                    if (dx != 0) {
                        v = (v * dy) / dx;
                    }
                    y1 += v;
                    offs += v * WIDTH - x1;
                    x1 = 0;
                }
                if (x2 > WIDTH) {
                    x2 = WIDTH;
                }
                while (x1 < x2) {
                    int yp = y1;
                    int ype = y1 + lw;
                    int noffs = offs;
                    if (yp < 0) {
                        noffs -= yp * WIDTH;
                        yp = 0;
                    }
                    if (ype > HEIGHT) {
                        ype = HEIGHT;
                    }
                    while (yp++ < ype) {
                        blendAt(buf, noffs, color, blendKind);
                        noffs += WIDTH;
                    }
                    if (d < 0) {
                        d += eincr;
                    } else {
                        d += neincr;
                        y1 += yincr;
                        offs += offsincr;
                    }
                    offs++;
                    x1++;
                }
            }
        } else {
            if (y2 < y1) {
                int t = x1; x1 = x2; x2 = t;
                t = y1; y1 = y2; y2 = t;
            }
            int yincr = x2 > x1 ? 1 : -1;
            int d = dx + dx - dy;
            int eincr = dx + dx;
            int neincr = d - dy;
            x1 -= lw2;
            int offs = y1 * WIDTH + x1;
            if (y2 >= 0 && y1 < HEIGHT) {
                if (y1 < 0) {
                    int v = yincr * -y1;
                    if (dy != 0) {
                        v = (v * dx) / dy;
                    }
                    x1 += v;
                    offs += v - y1 * WIDTH;
                    y1 = 0;
                }
                if (y2 > HEIGHT) {
                    y2 = HEIGHT;
                }
                while (y1 < y2) {
                    int xp = x1;
                    int xpe = x1 + lw;
                    int noffs = offs;
                    if (xp < 0) {
                        noffs -= xp;
                        xp = 0;
                    }
                    if (xpe > WIDTH) {
                        xpe = WIDTH;
                    }
                    while (xp++ < xpe) {
                        blendAt(buf, noffs++, color, blendKind);
                    }
                    if (d < 0) {
                        d += eincr;
                    } else {
                        d += neincr;
                        x1 += yincr;
                        offs += yincr;
                    }
                    offs += WIDTH;
                    y1++;
                }
            }
        }
    }

    private void blendAt(int[] buf, int i, int color, int blendKind) {
        buf[i] = blendLinePixel(buf[i], color, blendKind);
    }

    private int sampleBilinear(int[] src, float fx, float fy) {
        // (int) cast truncates toward zero; adjust to floor for negatives.
        int x0 = (int) fx;
        if (fx < 0f && fx > -2147483648f && fx < x0) {
            x0--;
        }
        int y0 = (int) fy;
        if (fy < 0f && fy > -2147483648f && fy < y0) {
            y0--;
        }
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
            case FX_COLORMAP: return fxColormap(fx);
            case FX_CONVOLUTION: return fxConvolution(fx);
            case FX_MULTIFILTER: return fxMultiFilter(fx);
            case FX_TEXER2: return fxTexer2(fx);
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

    private static final int[][] BLUR_TAPS_4 = {{0, -1}, {0, 1}, {-1, 0}, {1, 0}};
    private static final int[][] BLUR_TAPS_8 = {
            {-1, -1}, {0, -1}, {1, -1}, {-1, 0}, {1, 0}, {-1, 1}, {0, 1}, {1, 1}};

    private boolean fxBlur(Fx fx) {
        if (intAt(fx, 0) == 0) {
            return false;
        }
        int roundmode = intAt(fx, 1);
        int[][] taps = roundmode == 0 ? BLUR_TAPS_4 : BLUR_TAPS_8;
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
                boolean interior = x > 0 && x < WIDTH - 1 && y > 0 && y < HEIGHT - 1;
                int base = y * WIDTH + x;
                for (int[] tap : taps) {
                    int cc = interior ? fb[base + tap[1] * WIDTH + tap[0]]
                            : sampleClamp(fb, x + tap[0], y + tap[1]);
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

    // r_sscope makeint(): truncating 0..1 -> 0..255 conversion.
    private static int makeint255(float t) {
        if (t <= 0f) {
            return 0;
        }
        if (t >= 1f) {
            return 255;
        }
        return (int) (t * 255f);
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
        // r_sscope: bit 2 clear = waveform, set = spectrum (low bits are
        // the channel: 0 left, 1 right, >=2 mid; mono input here).
        boolean waveform = (whichCh & 4) == 0;
        int color = cycleColor(fx);
        Eel.Context ctx = fx.ctx;
        setCommonVars(ctx);
        // r_sscope sets n=100 only when variables are (re)registered;
        // the init code then owns it. x/y/i/v persist across frames
        // (i/v are overwritten per point; x/y may be kept conditionally).
        if (!fx.inited) {
            ctx.set("n", 100f);
        }
        ctx.set("skip", 0f);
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
        if (n > 128 * 1024) {
            n = 128 * 1024;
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
            // Spectrum v in r_sscope is byte/128-1 (range -1..0), not
            // remapped to -1..1 like the waveform scale.
            float v = waveform ? waveAt(frac) : specAt(frac) - 1f;
            ctx.set("v", v);
            ctx.set("i", frac);
            ctx.set("skip", 0f);
            fx.codeProgs[0].exec(ctx);
            int x = (int) ((ctx.get("x") + 1f) * WIDTH * 0.5f);
            int y = (int) ((ctx.get("y") + 1f) * HEIGHT * 0.5f);
            if (ctx.get("skip") < 0.00001f) {
                int r = makeint255(ctx.get("red"));
                int g = makeint255(ctx.get("green"));
                int b = makeint255(ctx.get("blue"));
                int thisColor = 0xFF000000 | (r << 16) | (g << 8) | b;
                if (ctx.get("drawmode") < 0.00001f) {
                    plotBlend(x, y, thisColor, lineBlendMode & 0xFF);
                } else if (candraw) {
                    drawLine(lx, ly, x, y, thisColor,
                            Math.max(1, (int) (ctx.get("linesize") + 0.5f)));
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
        int gridSize = gx * gy;
        if (dmGridX == null || dmGridX.length < gridSize) {
            dmGridX = new float[gridSize];
            dmGridY = new float[gridSize];
            dmGridA = new float[gridSize];
        }
        float[] gridX = dmGridX;
        float[] gridY = dmGridY;
        float[] gridA = dmGridA;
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
                int gi = j * gx + i;
                gridX[gi] = sx;
                gridY[gi] = sy;
                gridA[gi] = clamp01(ctx.get("alpha"));
            }
        }
        int[] src = fb;
        if (buffern > 0) {
            int[] buf = globalBuffer(buffern - 1, false);
            if (buf != null) {
                src = buf;
            }
        }
        // Per-column interpolation weights are identical for every row;
        // computing them once per call removes a float division and a
        // cast from each of the WIDTH*HEIGHT pixel iterations.
        if (dmColI0 == null) {
            dmColI0 = new int[WIDTH];
            dmColFx = new float[WIDTH];
            dmColOneFx = new float[WIDTH];
        }
        for (int x = 0; x < WIDTH; x++) {
            float gxf = gx > 1 ? x * (float) (gx - 1) / (WIDTH - 1) : 0f;
            int i0 = Math.min((int) gxf, gx - 2);
            float fx2 = gxf - i0;
            dmColI0[x] = i0;
            dmColFx[x] = fx2;
            dmColOneFx[x] = 1f - fx2;
        }
        for (int y = 0; y < HEIGHT; y++) {
            float gyf = gy > 1 ? y * (float) (gy - 1) / (HEIGHT - 1) : 0f;
            int j0 = Math.min((int) gyf, gy - 2);
            float fy = gyf - j0;
            float oneFy = 1f - fy;
            for (int x = 0; x < WIDTH; x++) {
                int i0 = dmColI0[x];
                float fx2 = dmColFx[x];
                float oneFx = dmColOneFx[x];
                int gb = j0 * gx + i0;
                float al = gridA[gb] * oneFx * oneFy + gridA[gb + 1] * fx2 * oneFy
                        + gridA[gb + gx] * oneFx * fy + gridA[gb + gx + 1] * fx2 * fy;
                int idx = y * WIDTH + x;
                if (nomove != 0) {
                    // r_dmove nomove path modifies the framebuffer in
                    // place: sequential source (global buffer when
                    // buffern set, else fade toward black), blended by
                    // the per-pixel alpha field; warp coords ignored.
                    int srcPix = buffern > 0 ? src[idx] : 0xFF000000;
                    fb[idx] = blendAdj(fb[idx], srcPix,
                            Math.round(al * 255f));
                    continue;
                }
                float sx = gridX[gb] * oneFx * oneFy + gridX[gb + 1] * fx2 * oneFy
                        + gridX[gb + gx] * oneFx * fy + gridX[gb + gx + 1] * fx2 * fy;
                float sy = gridY[gb] * oneFx * oneFy + gridY[gb + 1] * fx2 * oneFy
                        + gridY[gb + gx] * oneFx * fy + gridY[gb + gx + 1] * fx2 * fy;
                if (wrap != 0) {
                    sx = ((sx % WIDTH) + WIDTH) % WIDTH;
                    sy = ((sy % HEIGHT) + HEIGHT) % HEIGHT;
                }
                int sampled;
                if (subpixel != 0) {
                    sampled = sampleBilinear(src, sx, sy);
                } else {
                    int cx = Math.max(0, Math.min(WIDTH - 1, Math.round(sx)));
                    int cy = Math.max(0, Math.min(HEIGHT - 1, Math.round(sy)));
                    sampled = src[cy * WIDTH + cx];
                }
                int out = sampled;
                if (blend != 0) {
                    out = blendAdj(fb[idx], sampled,
                            Math.round(al * 255f));
                }
                fbout[idx] = out;
            }
        }
        return nomove == 0;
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
        if (mirrorBuf == null || mirrorBuf.length < fb.length) {
            mirrorBuf = new int[fb.length];
        }
        int[] orig = mirrorBuf;
        System.arraycopy(fb, 0, orig, 0, fb.length);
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

    private boolean fxColormap(Fx fx) {
        if (fx.cmBaked == null) {
            return false;
        }
        int[] map = animateColormap(fx);
        for (int i = 0; i < fb.length; i++) {
            int p = fb[i];
            int mapped = map[colormapKey(fx.cmKey, p)] & 0xFFFFFF;
            int out;
            switch (fx.cmBlend) {
                case 1:
                    out = blendAdd(p, mapped);
                    break;
                case 2:
                    out = blendMax(p, mapped);
                    break;
                case 3:
                    out = blendMin(p, mapped);
                    break;
                case 4:
                    out = blendAvg(p, mapped);
                    break;
                case 5:
                    // SUB1: framebuffer minus mapped (helper semantics).
                    out = blendSub(p, mapped);
                    break;
                case 6:
                    // SUB2: mapped minus framebuffer. (grandchild port
                    // writes this into a temp and loses it; intended
                    // semantics by helper naming is the mirror of SUB1.)
                    out = blendSub(mapped, p);
                    break;
                case 7:
                    out = blendMul(p, mapped);
                    break;
                case 8:
                    out = (p ^ mapped) | 0xFF000000;
                    break;
                case 9:
                    out = blendAdjustableLut(mapped, p, fx.cmAlpha);
                    break;
                default:
                    out = mapped | 0xFF000000;
                    break;
            }
            fb[i] = out;
        }
        return false;
    }

    private int[] animateColormap(Fx fx) {
        fx.cmNext = ((fx.cmNext % 8) + 8) % 8;
        if (fx.cmCycle == 0) {
            fx.cmStep = 0;
            return fx.cmBaked[fx.cmCurrent];
        }
        fx.cmStep = Math.min(fx.cmStep + fx.cmSpeed, 256);
        if (beat && (!fx.cmDontSkip || fx.cmStep == 256)) {
            boolean anyEnabled = false;
            for (boolean en : fx.cmMapEnabled) {
                if (en) {
                    anyEnabled = true;
                    break;
                }
            }
            if (anyEnabled) {
                do {
                    if (fx.cmCycle == 1) {
                        fx.cmNext = random.nextInt(8);
                    } else {
                        fx.cmNext = (fx.cmNext + 1) % 8;
                    }
                } while (!fx.cmMapEnabled[fx.cmNext]);
            }
            fx.cmStep = 0;
        }
        if (fx.cmStep == 256) {
            fx.cmCurrent = fx.cmNext;
            return fx.cmBaked[fx.cmCurrent];
        }
        if (fx.cmStep == 0 || fx.cmCurrent == fx.cmNext) {
            return fx.cmBaked[fx.cmCurrent];
        }
        int[] tween = new int[256];
        int[] from = fx.cmBaked[fx.cmCurrent];
        int[] to = fx.cmBaked[fx.cmNext];
        for (int i = 0; i < 256; i++) {
            tween[i] = blendAdjustableLut(from[i], to[i], fx.cmStep);
        }
        return tween;
    }

    private static int colormapKey(int mode, int pixel) {
        int r = (pixel >> 16) & 0xFF;
        int g = (pixel >> 8) & 0xFF;
        int b = pixel & 0xFF;
        switch (mode) {
            case 0:
                return r;
            case 1:
                return g;
            case 2:
                return b;
            case 3:
                return Math.min((r + g + b) / 2, 255);
            case 4:
                return Math.max(r, Math.max(g, b));
            default:
                return (r + g + b) / 3;
        }
    }

    // blend_adjustable_1px (blend.cpp): per-channel
    // lut[src1][v] + lut[src2][255-v] with lut[a][b] = a*b/255.
    private static int blendAdjustableLut(int src1, int src2, int param) {
        int v = param & 0xFF;
        int iv = 0xFF - v;
        int r = (((src1 >> 16) & 0xFF) * v) / 255
                + (((src2 >> 16) & 0xFF) * iv) / 255;
        int g = (((src1 >> 8) & 0xFF) * v) / 255
                + (((src2 >> 8) & 0xFF) * iv) / 255;
        int b = ((src1 & 0xFF) * v) / 255
                + ((src2 & 0xFF) * iv) / 255;
        return 0xFF000000 | (r << 16) | (g << 8) | b;
    }

    private boolean fxConvolution(Fx fx) {
        if (intAt(fx, 0) != 1) {
            return false;
        }
        boolean wrap = intAt(fx, 1) == 1;
        boolean absolute = intAt(fx, 2) == 1;
        boolean twoPass = intAt(fx, 3) == 1;
        int bias = intAt(fx, 53);
        int scale = intAt(fx, 54);
        if (scale == 0) {
            scale = 1;
        }
        // Edge-padded source copy (clamp-to-edge) + nonzero-tap lists:
        // the naive per-tap clamping dominated frame time on CPU renders.
        int padW = WIDTH + 6;
        if (convoPad == null || convoPad.length < padW * (HEIGHT + 6)) {
            convoPad = new int[padW * (HEIGHT + 6)];
        }
        int[] padded = convoPad;
        for (int y = 0; y < HEIGHT + 6; y++) {
            int sy = Math.max(0, Math.min(HEIGHT - 1, y - 3));
            int srcRow = sy * WIDTH;
            int dstRow = y * padW;
            System.arraycopy(fb, srcRow, padded, dstRow + 3, WIDTH);
            int first = fb[srcRow];
            int last = fb[srcRow + WIDTH - 1];
            padded[dstRow] = first;
            padded[dstRow + 1] = first;
            padded[dstRow + 2] = first;
            padded[dstRow + WIDTH + 3] = last;
            padded[dstRow + WIDTH + 4] = last;
            padded[dstRow + WIDTH + 5] = last;
        }
        if (convoTapOff == null) {
            convoTapOff = new int[49];
            convoTapOff2 = new int[49];
            convoTapVal = new int[49];
        }
        int[] tapOff = convoTapOff;
        int[] tapOff2 = convoTapOff2;
        int[] tapVal = convoTapVal;
        int tapCount = 0;
        for (int ky = 0; ky < 7; ky++) {
            for (int kx = 0; kx < 7; kx++) {
                int kv = fx.ints[4 + ky * 7 + kx];
                if (kv == 0) {
                    continue;
                }
                tapOff[tapCount] = (ky - 3) * padW + (kx - 3);
                tapOff2[tapCount] = (kx - 3) * padW + (3 - ky);
                tapVal[tapCount] = kv;
                tapCount++;
            }
        }
        long bias256 = (long) bias * 256L;
        for (int y = 0; y < HEIGHT; y++) {
            int base = (y + 3) * padW + 3;
            for (int x = 0; x < WIDTH; x++) {
                long accR = bias256;
                long accG = bias256;
                long accB = bias256;
                int idx = base + x;
                for (int t = 0; t < tapCount; t++) {
                    int kv = tapVal[t];
                    int p = padded[idx + tapOff[t]];
                    accR += (long) kv * ((p >> 16) & 0xFF);
                    accG += (long) kv * ((p >> 8) & 0xFF);
                    accB += (long) kv * (p & 0xFF);
                    if (twoPass) {
                        int p2 = padded[idx + tapOff2[t]];
                        accR += (long) kv * ((p2 >> 16) & 0xFF);
                        accG += (long) kv * ((p2 >> 8) & 0xFF);
                        accB += (long) kv * (p2 & 0xFF);
                    }
                }
                if (twoPass) {
                    accR += bias256;
                    accG += bias256;
                    accB += bias256;
                }
                fbout[y * WIDTH + x] = 0xFF000000
                        | (convoFinish(accR, scale, wrap, absolute) << 16)
                        | (convoFinish(accG, scale, wrap, absolute) << 8)
                        | convoFinish(accB, scale, wrap, absolute);
            }
        }
        return true;
    }

    private static int convoFinish(long acc, int scale, boolean wrap,
                                   boolean absolute) {
        long v = acc / scale;
        if (absolute) {
            v = Math.abs(v);
        }
        if (wrap && !absolute) {
            return (int) (v & 0xFF);
        }
        if (v < 0) {
            return 0;
        }
        return v > 255 ? 255 : (int) v;
    }

    private boolean fxMultiFilter(Fx fx) {
        if (intAt(fx, 0) == 0) {
            return false;
        }
        int effect = intAt(fx, 1);
        boolean toggleOnBeat = intAt(fx, 2) != 0;
        if (toggleOnBeat) {
            if (beat) {
                fx.mfToggleState = !fx.mfToggleState;
            }
            if (!fx.mfToggleState) {
                return false;
            }
        }
        if (effect == 3) {
            // Infinite root + border convolution (in-place sequential,
            // exactly as e_multifilter.cpp infroot_borderconvo).
            for (int y = 0; y < HEIGHT; y++) {
                for (int x = 0; x < WIDTH; x++) {
                    int i = y * WIDTH + x;
                    if ((fb[i] & 0xFFFFFF) != 0) {
                        fb[i] = 0xFFFFFFFF;
                        if (y > 0) {
                            fb[i - WIDTH] = 0xFFFFFFFF;
                        }
                        if (x > 0) {
                            fb[i - 1] = 0xFFFFFFFF;
                        }
                    } else {
                        fb[i] = 0xFF000000;
                    }
                }
            }
            return false;
        }
        int passes = effect == 1 ? 2 : effect == 2 ? 3 : 1;
        for (int i = 0; i < fb.length; i++) {
            int c = fb[i];
            int r = (c >> 16) & 0xFF;
            int g = (c >> 8) & 0xFF;
            int b = c & 0xFF;
            for (int p = 0; p < passes; p++) {
                r = chromeChannel(r);
                g = chromeChannel(g);
                b = chromeChannel(b);
            }
            fb[i] = 0xFF000000 | (r << 16) | (g << 8) | b;
        }
        return false;
    }

    private static int chromeChannel(int v) {
        return v < 128 ? v * 2 : 510 - v * 2;
    }

    private boolean fxTexer2(Fx fx) {
        ensureTexerImage(fx);
        if (fx.texerVariants == null) {
            return false;
        }
        Eel.Context ctx = fx.ctx;
        setCommonVars(ctx);
        ctx.set("i", 0f);
        ctx.set("x", 0f);
        ctx.set("y", 0f);
        ctx.set("v", 0f);
        ctx.set("iw", fx.texerW);
        ctx.set("ih", fx.texerH);
        ctx.set("sizex", 1f);
        ctx.set("sizey", 1f);
        ctx.set("red", 1f);
        ctx.set("green", 1f);
        ctx.set("blue", 1f);
        ctx.set("skip", 0f);
        if (!fx.texerInited) {
            ctx.set("n", 0f);
            if (fx.codeProgs != null && fx.codeProgs.length > 0) {
                fx.codeProgs[0].exec(ctx);
            }
            fx.texerInited = true;
        }
        if (fx.codeProgs != null && fx.codeProgs.length > 1) {
            fx.codeProgs[1].exec(ctx);
        }
        if (beat && fx.codeProgs != null && fx.codeProgs.length > 2) {
            fx.codeProgs[2].exec(ctx);
        }
        int n = (int) Math.round(ctx.get("n"));
        n = Math.max(0, Math.min(65536, n));
        if (n <= 0) {
            return false;
        }
        double step = 1.0 / (n - 1);
        double iVal = 0.0;
        for (int j = 0; j < n; j++) {
            ctx.set("i", (float) iVal);
            iVal += step;
            ctx.set("skip", 0f);
            int widx = j * 575 / n;
            float s = ctx.arrayGet("wave", widx);
            ctx.set("v", s * 0.5f + 0.5f);
            if (fx.codeProgs != null && fx.codeProgs.length > 3) {
                fx.codeProgs[3].exec(ctx);
            }
            if (ctx.get("skip") != 0f) {
                continue;
            }
            double szx = Math.abs(ctx.get("sizex"));
            double szy = Math.abs(ctx.get("sizey"));
            if (szx <= .01 || szy <= .01) {
                continue;
            }
            int color = texerColorComponent(ctx.get("blue"))
                    | (texerColorComponent(ctx.get("green")) << 8)
                    | (texerColorComponent(ctx.get("red")) << 16);
            if (!fx.texerColorize) {
                color = 0xFFFFFF;
            }
            int variant = 0;
            if (ctx.get("sizex") < 0 && ctx.get("sizey") > 0) {
                variant = 2;
            } else if (ctx.get("sizex") > 0 && ctx.get("sizey") < 0) {
                variant = 1;
            } else if (ctx.get("sizex") < 0 && ctx.get("sizey") < 0) {
                variant = 3;
            }
            double x = ctx.get("x");
            double y = ctx.get("y");
            double wx = x;
            double wy = y;
            if (fx.texerWrap) {
                double ovx;
                double ovy;
                if (fx.texerVersion == 0) {
                    wx = x - wrapOnceDiff(x);
                    wy = y - wrapOnceDiff(y);
                    ovx = overlapsEdge(x, szx, fx.texerW, WIDTH) ? 1 : 0;
                    ovy = overlapsEdge(y, szy, fx.texerH, HEIGHT) ? 1 : 0;
                } else {
                    wx = x - wrapDiff(x);
                    wy = y - wrapDiff(y);
                    ovx = overlapsEdge(wx, szx, fx.texerW, WIDTH) ? 1 : 0;
                    ovy = overlapsEdge(wy, szy, fx.texerH, HEIGHT) ? 1 : 0;
                }
                double signX2 = wx > 0 ? 2.0 : -2.0;
                double signY2 = wy > 0 ? 2.0 : -2.0;
                if (ovx != 0) {
                    drawTexerParticle(fx, variant, wx - signX2, wy,
                            szx, szy, color);
                }
                if (ovy != 0) {
                    drawTexerParticle(fx, variant, wx, wy - signY2,
                            szx, szy, color);
                }
                if (ovx != 0 && ovy != 0) {
                    drawTexerParticle(fx, variant, wx - signX2, wy - signY2,
                            szx, szy, color);
                }
            }
            drawTexerParticle(fx, variant, wx, wy, szx, szy, color);
        }
        return false;
    }

    private static int texerColorComponent(float v) {
        int c = (int) Math.round(255f * v);
        return c < 0 ? 0 : Math.min(c, 255);
    }

    private static double wrapDiff(double x) {
        double q = Math.floor(Math.abs(x) / 2.0 + 0.5);
        return Math.signum(x) * q * 2.0;
    }

    private static double wrapOnceDiff(double x) {
        return x > 1.0 ? 2.0 : x < -1.0 ? -2.0 : 0.0;
    }

    private static boolean overlapsEdge(double coord, double imgSize,
                                        int imgPx, int screenPx) {
        double relHalf = imgSize * (imgPx - 1) / (double) screenPx;
        double a = Math.abs(coord);
        return (a + relHalf > 1.0) && (a - relHalf < 1.0);
    }

    private void drawTexerParticle(Fx fx, int variant, double x, double y,
                                   double szx, double szy, int colorRgb) {
        int[] tex = fx.texerVariants[variant];
        int tw = fx.texerW;
        int th = fx.texerH;
        int wDec = WIDTH - 1;
        int hDec = HEIGHT - 1;
        int iwDec = tw - 1;
        int ihDec = th - 1;
        int kind = lineBlendMode & 0xFF;
        int adjAlpha = (lineBlendMode >> 8) & 0xFF;
        if (fx.texerResize) {
            double left = -iwDec * .5 * szx + 0.5 + (x * .5 + .5) * wDec;
            double top = -ihDec * .5 * szy + 0.5 + (y * .5 + .5) * hDec;
            double right = (iwDec - 1) * .5 * szx + 0.5 + (x * .5 + .5) * wDec;
            double bottom = (ihDec - 1) * .5 * szy + 0.5
                    + (y * .5 + .5) * hDec;
            int l = (int) Math.round(left);
            int t = (int) Math.round(top);
            int r = (int) Math.round(right);
            int b = (int) Math.round(bottom);
            if (r < 0 || l > wDec || b < 0 || t > hDec) {
                return;
            }
            double x0 = (0.5 - fractional(left + 0.5)) / (right - left);
            double y0 = (0.5 - fractional(top + 0.5)) / (bottom - top);
            if (left < 0) {
                x0 = -left / (right - left);
                l = 0;
            }
            if (top < 0) {
                y0 = -top / (bottom - top);
                t = 0;
            }
            if (right > wDec) {
                r = wDec;
            }
            if (bottom > hDec) {
                b = hDec;
            }
            if (r <= l || b <= t) {
                return;
            }
            double fx0 = x0 * iwDec;
            double fy0 = y0 * ihDec;
            double scx = (iwDec - 1) / (right - left + 1);
            double scy = (ihDec - 1) / (bottom - top + 1);
            for (int py = t; py <= b; py++) {
                double vv = fy0 + 0.5 + (py - t) * scy;
                for (int px = l; px <= r; px++) {
                    double uu = fx0 + 0.5 + (px - l) * scx;
                    int filtered = sampleTexerBilinear(tex, tw, th, uu, vv,
                            colorRgb, fx.texerColorize);
                    int idx = py * WIDTH + px;
                    fb[idx] = texerBlendPixel(fb[idx], filtered, kind, adjAlpha);
                }
            }
            return;
        }
        int l = (int) Math.round((x * .5 + .5) * wDec) - iwDec / 2;
        int t = (int) Math.round((y * .5 + .5) * hDec) - ihDec / 2;
        int r = l + iwDec - 1;
        int b = t + ihDec - 1;
        if (r < 0 || l > wDec || b < 0 || t > hDec) {
            return;
        }
        double x0 = 0.0;
        double y0 = 0.0;
        if (l < 0) {
            x0 = -(double) l / (double) (r - l);
            l = 0;
        }
        if (t < 0) {
            y0 = -(double) t / (double) (b - t);
            t = 0;
        }
        if (r > wDec) {
            r = wDec;
        }
        if (b > hDec) {
            b = hDec;
        }
        if (r <= l || b <= t) {
            return;
        }
        int cx0 = (int) Math.round(x0 * iwDec);
        int cy0 = (int) Math.round(y0 * ihDec);
        for (int py = t; py <= b; py++) {
            int ty = cy0 + (py - t);
            if (ty < 0 || ty >= th) {
                continue;
            }
            for (int px = l; px <= r; px++) {
                int tx = cx0 + (px - l);
                if (tx < 0 || tx >= tw) {
                    continue;
                }
                int texel = tex[ty * tw + tx];
                int filtered = fx.texerColorize
                        ? filterTexel(texel, colorRgb) : texel;
                int idx = py * WIDTH + px;
                fb[idx] = texerBlendPixel(fb[idx], filtered, kind, adjAlpha);
            }
        }
    }

    private static double fractional(double f) {
        return f - (int) f;
    }

    private static int filterTexel(int texel, int colorRgb) {
        int r = (((texel >> 16) & 0xFF) * ((colorRgb >> 16) & 0xFF)) >> 8;
        int g = (((texel >> 8) & 0xFF) * ((colorRgb >> 8) & 0xFF)) >> 8;
        int b = ((texel & 0xFF) * (colorRgb & 0xFF)) >> 8;
        return (r << 16) | (g << 8) | b;
    }

    private static int sampleTexerBilinear(int[] tex, int tw, int th,
                                           double u, double v, int colorRgb,
                                           boolean colorize) {
        double cu = u < 0 ? 0 : Math.min(u, tw - 1);
        double cv = v < 0 ? 0 : Math.min(v, th - 1);
        int x0 = (int) Math.floor(cu);
        int y0 = (int) Math.floor(cv);
        int x1 = Math.min(x0 + 1, tw - 1);
        int y1 = Math.min(y0 + 1, th - 1);
        double fu = cu - x0;
        double fv = cv - y0;
        int a = tex[y0 * tw + x0];
        int bpx = tex[y0 * tw + x1];
        int c = tex[y1 * tw + x0];
        int d = tex[y1 * tw + x1];
        int packed = 0;
        for (int shift = 16; shift >= 0; shift -= 8) {
            double top = ((a >> shift) & 0xFF) * (1 - fu)
                    + ((bpx >> shift) & 0xFF) * fu;
            double bot = ((c >> shift) & 0xFF) * (1 - fu)
                    + ((d >> shift) & 0xFF) * fu;
            int val = (int) Math.round(top * (1 - fv) + bot * fv);
            packed |= val << shift;
        }
        return colorize ? filterTexel(packed, colorRgb) : packed;
    }

    private static int texerBlendPixel(int fbPix, int filtered, int kind,
                                       int adjAlpha) {
        int f = filtered & 0xFFFFFF;
        switch (kind) {
            case 1:
                return blendAdd(fbPix, f);
            case 2:
                return blendMax(fbPix, f);
            case 3:
                return blendAvg(fbPix, f);
            case 4:
                return blendSub(fbPix, f);
            case 5:
                return blendSub(f, fbPix);
            case 6: {
                int r = (((fbPix >> 16) & 0xFF) * ((f >> 16) & 0xFF)) >> 8;
                int g = (((fbPix >> 8) & 0xFF) * ((f >> 8) & 0xFF)) >> 8;
                int b = ((fbPix & 0xFF) * (f & 0xFF)) >> 8;
                return 0xFF000000 | (r << 16) | (g << 8) | b;
            }
            case 7: {
                int a = adjAlpha & 0xFF;
                int r = (((fbPix >> 16) & 0xFF) * a
                        + ((f >> 16) & 0xFF) * (256 - a)) >> 8;
                int g = (((fbPix >> 8) & 0xFF) * a
                        + ((f >> 8) & 0xFF) * (256 - a)) >> 8;
                int b = ((fbPix & 0xFF) * a + (f & 0xFF) * (256 - a)) >> 8;
                return 0xFF000000 | (r << 16) | (g << 8) | b;
            }
            case 8:
                return (fbPix ^ f) | 0xFF000000;
            case 9:
                return blendMin(fbPix, f);
            default:
                return f | 0xFF000000;
        }
    }

    private void ensureTexerImage(Fx fx) {
        if (fx.texerVariants != null) {
            return;
        }
        byte[] imgBytes = null;
        String name = fx.texerImage;
        if (name != null && !name.isEmpty()
                && !"(default image)".equals(name)) {
            imgBytes = readTexerBytes(baseName(name));
        }
        if (imgBytes == null) {
            imgBytes = readTexerBytes(
                    "avsres_texer_circle_heavyblur_21x21.bmp");
        }
        int[][] decoded = imgBytes != null ? decodeBmp(imgBytes) : null;
        int[] pixels;
        int w;
        int h;
        if (decoded != null) {
            w = decoded[0][0];
            h = decoded[0][1];
            pixels = decoded[1];
        } else {
            w = 21;
            h = 21;
            pixels = new int[w * h];
            for (int y = 0; y < h; y++) {
                for (int x = 0; x < w; x++) {
                    double dx = x - 10;
                    double dy = y - 10;
                    double dist = Math.sqrt(dx * dx + dy * dy);
                    double fall = Math.max(0.0, 1.0 - (dist / 10.5) * (dist / 10.5));
                    int v = (int) Math.round(255 * fall);
                    pixels[y * w + x] = (v << 16) | (v << 8) | v;
                }
            }
        }
        fx.texerW = w;
        fx.texerH = h;
        int[] flipped = new int[pixels.length];
        int[] mirrored = new int[pixels.length];
        int[] rot180 = new int[pixels.length];
        for (int y = 0; y < h; y++) {
            for (int x = 0; x < w; x++) {
                int v = pixels[y * w + x];
                flipped[(h - 1 - y) * w + x] = v;
                mirrored[y * w + (w - 1 - x)] = v;
                rot180[(h - 1 - y) * w + (w - 1 - x)] = v;
            }
        }
        fx.texerVariants = new int[][]{pixels, flipped, mirrored, rot180};
    }

    private static String baseName(String path) {
        String p = path.replace('\\', '/');
        int slash = p.lastIndexOf('/');
        return slash >= 0 ? p.substring(slash + 1) : p;
    }

    private byte[] readTexerBytes(String name) {
        if (name == null || name.isEmpty()) {
            return null;
        }
        if (bundledPresets != null) {
            String rel = bundledTexer == null ? null
                    : bundledTexer.get(name.toLowerCase(Locale.ROOT));
            if (rel == null) {
                return null;
            }
            try {
                return readResourceLimited(rel, MAX_PRESET_BYTES);
            } catch (IOException e) {
                return null;
            }
        }
        File file = findTexerFile(name);
        if (file == null) {
            return null;
        }
        try {
            return readFileLimited(file, MAX_PRESET_BYTES);
        } catch (IOException e) {
            return null;
        }
    }

    private File findTexerFile(String name) {
        if (presetDirRoot == null || name == null || name.isEmpty()) {
            return null;
        }
        List<File> found = new ArrayList<>();
        collectNamed(presetDirRoot, name, found);
        Collections.sort(found, (a, b) -> a.getPath().compareTo(b.getPath()));
        return found.isEmpty() ? null : found.get(0);
    }

    private static void collectNamed(File dir, String name, List<File> out) {
        File[] kids = dir.listFiles();
        if (kids == null) {
            return;
        }
        for (File kid : kids) {
            if (kid.isDirectory()) {
                collectNamed(kid, name, out);
            } else if (kid.getName().equalsIgnoreCase(name)) {
                out.add(kid);
            }
        }
    }

    // Minimal uncompressed BMP loader (24/32bpp BI_RGB), returns
    // {{width, height}, pixels} with pixels as 0x00RRGGBB, or null.
    private static int[][] decodeBmp(byte[] d) {
        if (d == null || d.length < 54 || d[0] != 'B' || d[1] != 'M') {
            return null;
        }
        int offset = le32(d, 10);
        int headerSize = le32(d, 14);
        if (headerSize < 40) {
            return null;
        }
        int w = le32(d, 18);
        int hRaw = le32(d, 22);
        int bpp = d[28] & 0xFF | ((d[29] & 0xFF) << 8);
        int compression = le32(d, 30);
        if (w <= 0 || hRaw == 0 || (bpp != 24 && bpp != 32) || compression != 0) {
            return null;
        }
        boolean topDown = hRaw < 0;
        int h = Math.abs(hRaw);
        int stride = ((bpp * w + 31) / 32) * 4;
        int bytesPerPixel = bpp / 8;
        int[] pixels = new int[w * h];
        for (int y = 0; y < h; y++) {
            int row = topDown ? y : h - 1 - y;
            int base = offset + row * stride;
            if (base + w * bytesPerPixel > d.length) {
                return null;
            }
            for (int x = 0; x < w; x++) {
                int o = base + x * bytesPerPixel;
                int b = d[o] & 0xFF;
                int g = d[o + 1] & 0xFF;
                int r = d[o + 2] & 0xFF;
                pixels[y * w + x] = (r << 16) | (g << 8) | b;
            }
        }
        return new int[][]{{w, h}, pixels};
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
        boolean ystat = ty == 0; // r_interleave: if (!ty) ystat=1;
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
            // Bilinear with wrapped neighbours (wx/wy are >= 0 here).
            int x0 = (int) wx;
            int y0 = (int) wy;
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

    // Trans/Movement (r_trans.cpp): static per-pixel warp table built
    // once (built-in radial maps or the custom EEL code), then applied
    // gather (normal) or scatter-max (sourcemapped) into fbout.
    private boolean fxTrans(Fx fx) {
        int effect = intAt(fx, 0);
        if (effect == 0) {
            return false;
        }
        int blend = intAt(fx, 1);
        int sourcemapped = intAt(fx, 2);
        if (!fx.transBuilt) {
            buildTransTable(fx, effect);
        }
        if ((sourcemapped & 2) != 0 && beat) {
            sourcemapped ^= 1;
            if (fx.ints != null && fx.ints.length > 2) {
                fx.ints[2] = sourcemapped;
            }
        }
        int[] tab = fx.transTab;
        if ((sourcemapped & 1) != 0) {
            if (blend == 0) {
                Arrays.fill(fbout, 0);
            } else {
                System.arraycopy(fb, 0, fbout, 0, fb.length);
            }
            for (int i = 0; i < fb.length; i++) {
                int dest = tab[i] & ((1 << 22) - 1);
                fbout[dest] = blendMax(fb[i], fbout[dest]);
            }
            if (blend != 0) {
                for (int i = 0; i < fb.length; i++) {
                    fbout[i] = blendAvg(fbout[i], fb[i]);
                }
            }
            return true;
        }
        if (fx.transSubpixel) {
            for (int i = 0; i < fb.length; i++) {
                int e = tab[i];
                int offs = e & ((1 << 22) - 1);
                float sx = (offs % WIDTH) + ((e >> 27) & 31) / 32f;
                float sy = (offs / WIDTH) + ((e >> 22) & 31) / 32f;
                int sampled = sampleBilinear(fb, sx, sy);
                fbout[i] = blend != 0 ? blendAvg(fb[i], sampled) : sampled;
            }
        } else if (blend != 0) {
            for (int i = 0; i < fb.length; i++) {
                fbout[i] = blendAvg(fb[i], fb[tab[i]]);
            }
        } else {
            for (int i = 0; i < fb.length; i++) {
                fbout[i] = fb[tab[i]];
            }
        }
        return true;
    }

    private static int packTrans(double tmp1, double tmp2,
                                   boolean subpixel, int wrap) {
        int w = WIDTH;
        int h = HEIGHT;
        if (subpixel) {
            int oh = (int) tmp1;
            int ow = (int) tmp2;
            int xpartial = (int) (32.0 * (tmp2 - ow));
            int ypartial = (int) (32.0 * (tmp1 - oh));
            if (wrap != 0) {
                ow %= (w - 1);
                oh %= (h - 1);
                if (ow < 0) {
                    ow += w - 1;
                }
                if (oh < 0) {
                    oh += h - 1;
                }
            } else {
                if (ow < 0) {
                    xpartial = 0;
                    ow = 0;
                }
                if (ow >= w - 1) {
                    xpartial = 31;
                    ow = w - 2;
                }
                if (oh < 0) {
                    ypartial = 0;
                    oh = 0;
                }
                if (oh >= h - 1) {
                    ypartial = 31;
                    oh = h - 2;
                }
            }
            return (ow + oh * w) | (ypartial << 22) | (xpartial << 27);
        }
        tmp1 += 0.5;
        tmp2 += 0.5;
        int oh = (int) tmp1;
        int ow = (int) tmp2;
        if (wrap != 0) {
            ow %= w;
            oh %= h;
            if (ow < 0) {
                ow += w;
            }
            if (oh < 0) {
                oh += h;
            }
        } else {
            if (ow < 0) {
                ow = 0;
            }
            if (ow >= w) {
                ow = w - 1;
            }
            if (oh < 0) {
                oh = 0;
            }
            if (oh >= h) {
                oh = h - 1;
            }
        }
        return ow + oh * w;
    }

    private void buildTransTable(Fx fx, int effect) {
        int w = WIDTH;
        int h = HEIGHT;
        int total = w * h;
        int[] tab = new int[total];
        fx.transTab = tab;
        int subpixelCfg = intAt(fx, 4);
        int wrap = intAt(fx, 5);
        boolean subpixel = subpixelCfg != 0 && total < (1 << 22)
                && ((effect >= 3 && effect <= 23 && effect != 7)
                || effect == 32767);
        fx.transSubpixel = subpixel;
        double maxd = Math.sqrt((double) w * w + (double) h * h) / 2.0;
        if (effect == 1) {
            java.util.Random rnd = new java.util.Random(1234);
            for (int i = 0; i < total; i++) {
                int r = i + (rnd.nextInt(3) - 1) + ((rnd.nextInt(3) - 1) * w);
                tab[i] = Math.max(0, Math.min(total - 1, r));
            }
        } else if (effect == 2) {
            int lp = w / 64;
            for (int y = 0; y < h; y++) {
                int base = y * w;
                for (int x = 0; x < w; x++) {
                    tab[base + x] = base + lp;
                    lp++;
                    if (lp >= w) {
                        lp -= w;
                    }
                }
            }
        } else if (effect == 7) {
            for (int y = 0; y < h; y++) {
                for (int x = 0; x < w; x++) {
                    int idx = y * w + x;
                    if ((x & 2) != 0 || (y & 2) != 0) {
                        tab[idx] = idx;
                    } else {
                        int xp = w / 2 + (((x & ~1) - w / 2) * 7) / 8;
                        int yp = h / 2 + (((y & ~1) - h / 2) * 7) / 8;
                        tab[idx] = xp + yp * w;
                    }
                }
            }
        } else if (effect >= 3 && effect <= 17) {
            for (int y = 0; y < h; y++) {
                for (int x = 0; x < w; x++) {
                    double xd = x - w / 2.0;
                    double yd = y - h / 2.0;
                    double r = Math.atan2(yd, xd);
                    double d = Math.sqrt(xd * xd + yd * yd);
                    int xo = 0;
                    int yo = 0;
                    double t;
                    switch (effect) {
                        case 3:
                            r += 0.1 - 0.2 * (d / maxd);
                            d *= 0.96;
                            break;
                        case 4:
                            d *= 0.99 * (1.0 - Math.sin(r) / 32.0);
                            r += 0.03 * Math.sin(d / maxd * Math.PI * 4);
                            break;
                        case 5:
                            d *= 0.94 + (Math.cos(r * 32.0) * 0.06);
                            break;
                        case 6:
                            d *= 1.01 + (Math.cos(r * 4.0) * 0.04);
                            r += 0.03 * Math.sin(d / maxd * Math.PI * 4);
                            break;
                        case 8:
                            r += 0.1 * Math.sin(d / maxd * Math.PI * 5);
                            break;
                        case 9:
                            t = Math.sin(d / maxd * Math.PI);
                            d -= 8 * t * t * t * t * t;
                            break;
                        case 10:
                            t = Math.sin(d / maxd * Math.PI);
                            d -= 8 * t * t * t * t * t;
                            t = Math.cos((d / maxd) * Math.PI / 2.0);
                            r += 0.1 * t * t * t;
                            break;
                        case 11:
                            d *= 0.95 + (Math.cos(r * 5.0 - Math.PI / 2.50) * 0.03);
                            break;
                        case 12:
                            r += 0.04;
                            d *= 0.96 + Math.cos(d / maxd * Math.PI) * 0.05;
                            break;
                        case 13:
                            t = Math.cos(d / maxd * Math.PI);
                            r += 0.07 * t;
                            d *= 0.98 + t * 0.10;
                            break;
                        case 14:
                            r += 0.1 - 0.2 * (d / maxd);
                            d *= 0.96;
                            xo = 8;
                            break;
                        case 15:
                            d = maxd * 0.15;
                            break;
                        case 16:
                            r = Math.cos(r * 3);
                            break;
                        case 17:
                            d *= (1 - (((d / maxd) - .35) * .5));
                            r += .1;
                            break;
                        default:
                            break;
                    }
                    double tmp1 = (h / 2) + Math.sin(r) * d + (yo * h) / 256.0;
                    double tmp2 = (w / 2) + Math.cos(r) * d + (xo * w) / 256.0;
                    tab[y * w + x] = packTrans(tmp1, tmp2, subpixel, wrap);
                }
            }
        } else if (effect == 32767 || (effect >= 18 && effect <= 23)) {
            boolean rect = effect == 32767
                    ? intAt(fx, 3) != 0 : transBuiltinRect(effect);
            Eel.Context ctx = fx.ctx;
            ctx.set("sw", w);
            ctx.set("sh", h);
            Eel.Program prog = fx.codeProgs != null && fx.codeProgs.length > 0
                    ? fx.codeProgs[0] : null;
            double w2 = w / 2.0;
            double h2 = h / 2.0;
            double xsc = 1.0 / w2;
            double ysc = 1.0 / h2;
            for (int y = 0; y < h; y++) {
                for (int x = 0; x < w; x++) {
                    double xd = x - w2;
                    double yd = y - h2;
                    ctx.set("x", (float) (xd * xsc));
                    ctx.set("y", (float) (yd * ysc));
                    double d = Math.sqrt(xd * xd + yd * yd) / maxd;
                    double r = Math.atan2(yd, xd) + Math.PI * 0.5;
                    ctx.set("d", (float) d);
                    ctx.set("r", (float) r);
                    if (prog != null) {
                        prog.exec(ctx);
                    }
                    double dd = ctx.get("d");
                    double rr = ctx.get("r");
                    double tmp1;
                    double tmp2;
                    if (!rect) {
                        dd *= maxd;
                        rr -= Math.PI / 2.0;
                        tmp1 = (h / 2) + Math.sin(rr) * dd;
                        tmp2 = (w / 2) + Math.cos(rr) * dd;
                    } else {
                        tmp1 = (ctx.get("y") + 1.0) * h2;
                        tmp2 = (ctx.get("x") + 1.0) * w2;
                    }
                    tab[y * w + x] = packTrans(tmp1, tmp2, subpixel, wrap);
                }
            }
        } else {
            for (int i = 0; i < total; i++) {
                tab[i] = i;
            }
        }
        fx.transBuilt = true;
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

    private static final int[] CHAN_MODES = {
            CHAN_RGB, CHAN_RBG, CHAN_GBR, CHAN_GRB, CHAN_BRG, CHAN_BGR};
    private static final int[] CHAN_PERM_RBG = {0, 2, 1};
    private static final int[] CHAN_PERM_GBR = {1, 2, 0};
    private static final int[] CHAN_PERM_GRB = {1, 0, 2};
    private static final int[] CHAN_PERM_BRG = {2, 0, 1};
    private static final int[] CHAN_PERM_BGR = {2, 1, 0};

    private boolean fxChannelShift(Fx fx) {
        int mode = intAt(fx, 0);
        int onbeat = intAt(fx, 1);
        if (onbeat != 0 && beat) {
            mode = CHAN_MODES[random.nextInt(CHAN_MODES.length)];
            fx.ints[0] = mode;
        }
        int[] perm;
        switch (mode) {
            case CHAN_RBG: perm = CHAN_PERM_RBG; break;
            case CHAN_GBR: perm = CHAN_PERM_GBR; break;
            case CHAN_GRB: perm = CHAN_PERM_GRB; break;
            case CHAN_BRG: perm = CHAN_PERM_BRG; break;
            case CHAN_BGR: perm = CHAN_PERM_BGR; break;
            default: return false;
        }
        int p0 = perm[0];
        int p1 = perm[1];
        int p2 = perm[2];
        for (int i = 0; i < fb.length; i++) {
            int c = fb[i];
            int r = (c >> 16) & 0xFF;
            int g = (c >> 8) & 0xFF;
            int b = c & 0xFF;
            int nr = p0 == 0 ? r : p0 == 1 ? g : b;
            int ng = p1 == 0 ? r : p1 == 1 ? g : b;
            int nb = p2 == 0 ? r : p2 == 1 ? g : b;
            fb[i] = 0xFF000000 | (nr << 16) | (ng << 8) | nb;
        }
        return false;
    }

    private static final float[] MULTIPLIER_FACTORS = {
            1f, 8f, 4f, 2f, 0.5f, 0.25f, 0.125f, 1f};

    private boolean fxMultiplier(Fx fx) {
        int ml = intAt(fx, 0);
        float[] factors = MULTIPLIER_FACTORS;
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
