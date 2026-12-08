package com.ylight.app.pot;

import org.json.JSONObject;
import org.json.JSONTokener;
import org.junit.Test;

import java.io.File;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

/**
 * Smoke test for the BotGuard challenge extraction: tv_config stores "R" as
 * a JSON string inside JSON, the homepage stores it as a JS literal with
 * hex escapes. Both must decode into an object with bgChallenge.
 * Runs against captured fixtures when they exist; synthesised otherwise.
 */
public class ChallengeParseTest {

    private static final Pattern CHALLENGE_PARAMS =
            Pattern.compile("\"challengeParams\":\\{\"R\":\"(.*?)\",\"T\"");

    @Test
    public void tvConfigRIsAJsonStringAndDecodesWithTokener() throws Exception {
        String page = fixture("/pot/tvcfg.json", syntheticTvConfig());
        Matcher m = CHALLENGE_PARAMS.matcher(page);
        assertTrue("challengeParams present", m.find());

        // The value sits inside JSON quotes: the JSONTokener turns the
        // escaped literal into the real string in one step.
        Object value = new JSONTokener("\"" + m.group(1) + "\"").nextValue();
        assertTrue(value instanceof String);
        String decoded = (String) value;
        assertFalse("still escaped", decoded.contains("\\\"responseContext"));
        assertTrue(decoded.startsWith("{\""));
        assertNotNull("has bgChallenge",
                new JSONObject(decoded).optJSONObject("bgChallenge"));
    }

    @Test
    public void homepageRDecodesFromJsLiteral() throws Exception {
        String page = fixture("/pot/homepage.html", syntheticHome());
        Matcher att = Pattern.compile(
                "window\\.ytAtN\\(\\s*(\\{[\\s\\S]*?\\})\\s*\\)").matcher(page);
        assertTrue("ytAtN present", att.find());
        Matcher r = Pattern.compile("[\"']R[\"']\\s*:\\s*([\"'])").matcher(att.group(1));
        assertTrue("R present", r.find());
        char quote = r.group(1).charAt(0);
        String value = readJsString(att.group(1), r.end(), quote);
        assertNotNull(value);
        JSONObject obj = new JSONObject(value);
        assertEquals("trayride", obj.getJSONObject("bgChallenge").getString("globalName"));
    }

    @Test
    public void generateItAnswersBothShapes() {
        String classic = "[\"aGVsbG8tdG9rZW4=\",43200,100]";
        String newer = "[null,43200,null,\"aGVsbG8tdG9rZW4=\",1]";
        assertEquals("aGVsbG8tdG9rZW4=", firstToken(classic));
        assertEquals("aGVsbG8tdG9rZW4=", firstToken(newer));
    }

    private static String firstToken(String raw) {
        org.json.JSONArray data = new org.json.JSONArray(raw);
        for (int i = 0; i < data.length(); i++) {
            Object value = data.opt(i);
            if (value instanceof String && ((String) value).length() > 8) {
                return (String) value;
            }
        }
        return null;
    }

    /** Same reader the app uses for the homepage's JS literal. */
    private static String readJsString(String literal, int start, char quote) {
        StringBuilder out = new StringBuilder();
        int i = start;
        while (i < literal.length()) {
            char c = literal.charAt(i);
            if (c == '\\' && i + 1 < literal.length()) {
                char next = literal.charAt(i + 1);
                if (next == 'x' && i + 3 < literal.length()) {
                    out.append((char) Integer.parseInt(literal.substring(i + 2, i + 4), 16));
                    i += 4;
                    continue;
                }
                out.append(next);
                i += 2;
                continue;
            }
            if (c == quote) {
                return out.toString();
            }
            out.append(c);
            i++;
        }
        return null;
    }

    /** Fixture from the test classpath; synthetic data when absent. */
    private static String fixture(String resource, String fallback) throws Exception {
        java.io.InputStream in = ChallengeParseTest.class.getResourceAsStream(resource);
        if (in == null) {
            return fallback;
        }
        try (java.io.InputStream stream = in) {
            java.io.ByteArrayOutputStream out = new java.io.ByteArrayOutputStream();
            byte[] buffer = new byte[8192];
            int read;
            while ((read = stream.read(buffer)) != -1) {
                out.write(buffer, 0, read);
            }
            return new String(out.toByteArray(), StandardCharsets.UTF_8);
        }
    }

    private static String syntheticTvConfig() {
        return "{\"challengeRequestKey\":\"K\",\"challengeParams\":{\"R\":"
                + "\"{\\\"bgChallenge\\\":{\\\"interpreterHash\\\":\\\"h\\\"}}\",\"T\":1}}";
    }

    private static String syntheticHome() {
        return "<script>window.ytAtN( {'R': '\\x7b\\x22bgChallenge\\x22:\\x7b\\x22globalName\\x22:\\x22trayride\\x22\\x7d\\x7d'} );</script>";
    }
}