package com.ylight.app.dsp;

import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Built-in AutoEq profiles shipped as classpath resources under
 * {@code /autoeq} (see the README and license note in that folder).
 *
 * <p>Resources travel inside the core jar, so the app and the JVM tests read
 * exactly the same data through {@link Class#getResourceAsStream(String)}.
 */
public final class AutoEqPresets {

    private static final String ROOT = "/autoeq/";
    private static final Charset UTF8 = Charset.forName("UTF-8");

    /** One bundled profile: display name plus resource file. */
    public static final class Preset {
        public final String name;
        public final String file;

        Preset(String name, String file) {
            this.name = name;
            this.file = file;
        }

        @Override
        public String toString() {
            return name;
        }
    }

    private AutoEqPresets() {
    }

    /** Profiles listed in {@code /autoeq/index.txt}; empty when missing. */
    public static List<Preset> list() {
        InputStream in = open("index.txt");
        if (in == null) {
            return Collections.emptyList();
        }
        List<Preset> presets = new ArrayList<>();
        try (BufferedReader reader =
                     new BufferedReader(new InputStreamReader(in, UTF8))) {
            String line;
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty() || line.startsWith("#")) {
                    continue;
                }
                int bar = line.indexOf('|');
                if (bar <= 0 || bar == line.length() - 1) {
                    continue;
                }
                presets.add(new Preset(line.substring(0, bar).trim(),
                        line.substring(bar + 1).trim()));
            }
        } catch (IOException ignored) {
            // A broken index just yields fewer presets.
        }
        return presets;
    }

    /** Parses a bundled profile; {@code null} when the resource is missing. */
    public static AutoEq.Profile load(Preset preset) {
        try (InputStream in = open(preset.file)) {
            if (in == null) {
                return null;
            }
            ByteArrayOutputStream out = new ByteArrayOutputStream();
            byte[] buf = new byte[4096];
            int read;
            while ((read = in.read(buf)) > 0) {
                out.write(buf, 0, read);
            }
            return AutoEq.parse(new String(out.toByteArray(), UTF8));
        } catch (IOException e) {
            return null;
        }
    }

    private static InputStream open(String file) {
        return AutoEqPresets.class.getResourceAsStream(ROOT + file);
    }
}
