package com.ylight.app.player;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Random;

/**
 * Minimal interpreter for the EEL expression language used by Winamp AVS
 * effect code and MilkDrop preset code: assignments, arithmetic,
 * comparisons, ternary, if/else, while/for loops, function calls and
 * spec[]/wave[] array access. Unknown variables read as 0 and are
 * created on assignment; unknown functions return 0. Callers catch the
 * compile-time failure of malformed code and treat it as empty.
 */
public final class Eel {

    private Eel() {
    }

    public static final class Context {
        private final HashMap<String, Integer> index = new HashMap<>();
        private float[] values = new float[64];
        public float[] spec;
        public float[] wave;
        public final Random random = new Random(1234);

        public float get(String name) {
            if ("$pi".equals(name)) {
                return (float) Math.PI;
            }
            if ("$e".equals(name)) {
                return (float) Math.E;
            }
            Integer slot = index.get(name);
            return slot == null ? 0f : values[slot];
        }

        public void set(String name, float value) {
            // slot() may grow the values array; resolve it before touching
            // the field, otherwise the store hits the pre-growth array.
            int s = slot(name);
            values[s] = value;
        }

        private int slot(String name) {
            Integer slot = index.get(name);
            if (slot == null) {
                slot = index.size();
                index.put(name, slot);
                if (slot >= values.length) {
                    float[] grown = new float[values.length * 2];
                    System.arraycopy(values, 0, grown, 0, values.length);
                    values = grown;
                }
            }
            return slot;
        }

        public float arrayGet(String name, float at) {
            float[] arr = "spec".equals(name) ? spec
                    : "wave".equals(name) ? wave : null;
            if (arr == null || at < 0f || at >= arr.length) {
                return 0f;
            }
            return arr[(int) at];
        }

        public void arraySet(String name, float at, float value) {
            float[] arr = "spec".equals(name) ? spec
                    : "wave".equals(name) ? wave : null;
            if (arr != null && at >= 0f && at < arr.length) {
                arr[(int) at] = value;
            }
        }
    }

    public interface Program {
        void exec(Context ctx);
    }

    private interface Expr {
        float eval(Context ctx);
    }

    private interface Stmt {
        void exec(Context ctx);
    }

    public static Program compile(String code) {
        if (code == null || code.trim().isEmpty()) {
            return ctx -> {
            };
        }
        Parser parser = new Parser(code);
        List<Stmt> body = parser.parseProgram();
        return ctx -> {
            for (Stmt stmt : body) {
                stmt.exec(ctx);
            }
        };
    }

    private static float callFunction(String name, List<Expr> args, Context ctx) {
        switch (name) {
            case "if":
                if (args.size() >= 3) {
                    return args.get(0).eval(ctx) != 0f
                            ? args.get(1).eval(ctx) : args.get(2).eval(ctx);
                }
                return 0f;
            case "sin":
                return (float) Math.sin(arg(args, 0, ctx));
            case "cos":
                return (float) Math.cos(arg(args, 0, ctx));
            case "tan":
                return (float) Math.tan(arg(args, 0, ctx));
            case "asin":
                return (float) Math.asin(clamp(arg(args, 0, ctx), -1f, 1f));
            case "acos":
                return (float) Math.acos(clamp(arg(args, 0, ctx), -1f, 1f));
            case "atan":
                return (float) Math.atan(arg(args, 0, ctx));
            case "atan2":
                return (float) Math.atan2(arg(args, 0, ctx), arg(args, 1, ctx));
            case "sinh":
                return (float) Math.sinh(arg(args, 0, ctx));
            case "cosh":
                return (float) Math.cosh(arg(args, 0, ctx));
            case "tanh":
                return (float) Math.tanh(arg(args, 0, ctx));
            case "abs":
                return Math.abs(arg(args, 0, ctx));
            case "sqrt":
                return (float) Math.sqrt(Math.max(0f, arg(args, 0, ctx)));
            case "exp":
                return (float) Math.exp(arg(args, 0, ctx));
            case "log":
                return (float) Math.log(Math.max(1e-12f, arg(args, 0, ctx)));
            case "log2":
                return (float) (Math.log(Math.max(1e-12f, arg(args, 0, ctx))) / Math.log(2));
            case "log10":
                return (float) Math.log10(Math.max(1e-12f, arg(args, 0, ctx)));
            case "pow":
                return (float) Math.pow(arg(args, 0, ctx), arg(args, 1, ctx));
            case "min":
                return Math.min(arg(args, 0, ctx), arg(args, 1, ctx));
            case "max":
                return Math.max(arg(args, 0, ctx), arg(args, 1, ctx));
            case "clamp":
                return clamp(arg(args, 0, ctx), arg(args, 1, ctx), arg(args, 2, ctx));
            case "floor":
                return (float) Math.floor(arg(args, 0, ctx));
            case "ceil":
                return (float) Math.ceil(arg(args, 0, ctx));
            case "int":
            case "trunc":
                return (float) (int) arg(args, 0, ctx);
            case "sign":
            case "sgn": {
                float v = arg(args, 0, ctx);
                return v > 0f ? 1f : v < 0f ? -1f : 0f;
            }
            case "sqr": {
                float v = arg(args, 0, ctx);
                return v * v;
            }
            case "rand": {
                float limit = args.isEmpty() ? 1f : arg(args, 0, ctx);
                return ctx.random.nextFloat() * limit;
            }
            case "above":
                return arg(args, 0, ctx) > arg(args, 1, ctx) ? 1f : 0f;
            case "below":
                return arg(args, 0, ctx) < arg(args, 1, ctx) ? 1f : 0f;
            case "equal":
                return arg(args, 0, ctx) == arg(args, 1, ctx) ? 1f : 0f;
            case "inv":
                return 1f / arg(args, 0, ctx);
            case "not":
                return arg(args, 0, ctx) == 0f ? 1f : 0f;
            case "getosc":
                return visBandAvg(ctx.wave, arg(args, 0, ctx), arg(args, 1, ctx));
            case "getspec":
                return visBandAvg(ctx.spec, arg(args, 0, ctx), arg(args, 1, ctx)) * 0.5f;
            case "gettime": {
                float sc = arg(args, 0, ctx);
                float now = ctx.get("time");
                if ((sc > -1.001f && sc < -0.999f)
                        || (sc > -2.001f && sc < -1.999f)) {
                    // Song position abuse: no position source; use elapsed.
                    return now;
                }
                return now - sc;
            }
            default:
                return 0f;
        }
    }

    // AVS getosc/getspec band average (avs_eelif.cpp getvis): band/width
    // are fractions of the 576-point visdata; channel is ignored here
    // because both engines feed mono-mixed spec/wave arrays.
    private static float visBandAvg(float[] data, float band, float width) {
        if (data == null || data.length == 0) {
            return 0f;
        }
        int bc = (int) (band * 576f);
        int bw = (int) (width * 576f);
        if (bc < 0) {
            bc = 0;
        }
        if (bc > 575) {
            bc = 575;
        }
        if (bw < 1) {
            bw = 1;
        }
        if (bc + bw > data.length) {
            bw = data.length - bc;
        }
        if (bw < 1) {
            return 0f;
        }
        float sum = 0f;
        for (int i = 0; i < bw; i++) {
            sum += data[bc + i];
        }
        return sum / bw;
    }

    private static float arg(List<Expr> args, int i, Context ctx) {
        return i < args.size() ? args.get(i).eval(ctx) : 0f;
    }

    private static float clamp(float v, float lo, float hi) {
        return v < lo ? lo : Math.min(v, hi);
    }

    // ---- tokenizer ----

    private static final int T_NUM = 0;
    private static final int T_ID = 1;
    private static final int T_OP = 2;
    private static final int T_EOF = 3;

    private static final class Token {
        int kind;
        float num;
        String text = "";
    }

    private static List<Token> tokenize(String code) {
        List<Token> out = new ArrayList<>();
        int i = 0;
        int n = code.length();
        while (i < n) {
            char c = code.charAt(i);
            if (c <= ' ' || c == '\r') {
                i++;
                continue;
            }
            if (c == '/' && i + 1 < n && code.charAt(i + 1) == '/') {
                while (i < n && code.charAt(i) != '\n') {
                    i++;
                }
                continue;
            }
            if (c == '/' && i + 1 < n && code.charAt(i + 1) == '*') {
                int end = code.indexOf("*/", i + 2);
                i = end < 0 ? n : end + 2;
                continue;
            }
            Token t = new Token();
            if (Character.isDigit(c) || (c == '.' && i + 1 < n
                    && Character.isDigit(code.charAt(i + 1)))) {
                int start = i;
                if (c == '0' && i + 1 < n
                        && (code.charAt(i + 1) == 'x' || code.charAt(i + 1) == 'X')) {
                    i += 2;
                    while (i < n && Character.digit(code.charAt(i), 16) >= 0) {
                        i++;
                    }
                    t.kind = T_NUM;
                    t.num = Integer.parseInt(code.substring(start + 2, i), 16);
                } else {
                    while (i < n && (Character.isDigit(code.charAt(i))
                            || code.charAt(i) == '.')) {
                        i++;
                    }
                    if (i < n && (code.charAt(i) == 'e' || code.charAt(i) == 'E')) {
                        i++;
                        if (i < n && (code.charAt(i) == '+' || code.charAt(i) == '-')) {
                            i++;
                        }
                        while (i < n && Character.isDigit(code.charAt(i))) {
                            i++;
                        }
                    }
                    t.kind = T_NUM;
                    t.num = Float.parseFloat(code.substring(start, i));
                }
                out.add(t);
                continue;
            }
            if (Character.isLetter(c) || c == '_' || c == '$') {
                int start = i;
                while (i < n) {
                    char d = code.charAt(i);
                    if (Character.isLetterOrDigit(d) || d == '_' || d == '$') {
                        i++;
                    } else {
                        break;
                    }
                }
                t.kind = T_ID;
                t.text = code.substring(start, i);
                out.add(t);
                continue;
            }
            t.kind = T_OP;
            if (i + 1 < n) {
                String two = code.substring(i, i + 2);
                if (two.equals("==") || two.equals("!=") || two.equals("<=")
                        || two.equals(">=") || two.equals("&&") || two.equals("||")
                        || two.equals("+=") || two.equals("-=") || two.equals("*=")
                        || two.equals("/=") || two.equals("%=") || two.equals("++")
                        || two.equals("--")) {
                    t.text = two;
                    i += 2;
                    out.add(t);
                    continue;
                }
            }
            t.text = String.valueOf(c);
            i++;
            out.add(t);
        }
        Token eof = new Token();
        eof.kind = T_EOF;
        out.add(eof);
        return out;
    }

    // ---- parser ----

    private static final class Parser {
        private final List<Token> toks;
        private int pos;

        Parser(String code) {
            this.toks = tokenize(code);
        }

        List<Stmt> parseProgram() {
            List<Stmt> body = new ArrayList<>();
            while (peek().kind != T_EOF) {
                Stmt s = parseStatement();
                if (s != null) {
                    body.add(s);
                }
            }
            return body;
        }

        private Token peek() {
            return toks.get(Math.min(pos, toks.size() - 1));
        }

        private Token next() {
            Token t = peek();
            if (pos < toks.size() - 1) {
                pos++;
            }
            return t;
        }

        private boolean atOp(String op) {
            Token t = peek();
            return t.kind == T_OP && t.text.equals(op);
        }

        private boolean eatOp(String op) {
            if (atOp(op)) {
                pos++;
                return true;
            }
            return false;
        }

        private void expectOp(String op) {
            if (!eatOp(op)) {
                throw new IllegalArgumentException(
                        "expected '" + op + "' near token " + pos);
            }
        }

        private boolean atId(String id) {
            Token t = peek();
            return t.kind == T_ID && t.text.equals(id);
        }

        private Stmt parseStatement() {
            if (eatOp(";")) {
                return ctx -> {
                };
            }
            if (atOp("{")) {
                next();
                List<Stmt> body = new ArrayList<>();
                while (!atOp("}") && peek().kind != T_EOF) {
                    Stmt s = parseStatement();
                    if (s != null) {
                        body.add(s);
                    }
                }
                expectOp("}");
                return ctx -> {
                    for (Stmt s : body) {
                        s.exec(ctx);
                    }
                };
            }
            if (atId("if")) {
                next();
                expectOp("(");
                Expr cond = parseExpr();
                expectOp(")");
                Stmt then = parseStatement();
                Stmt els = null;
                if (atId("else")) {
                    next();
                    els = parseStatement();
                }
                Stmt elseBranch = els;
                return ctx -> {
                    if (cond.eval(ctx) != 0f) {
                        if (then != null) {
                            then.exec(ctx);
                        }
                    } else if (elseBranch != null) {
                        elseBranch.exec(ctx);
                    }
                };
            }
            if (atId("while")) {
                next();
                expectOp("(");
                Expr cond = parseExpr();
                expectOp(")");
                Stmt body = parseStatement();
                return ctx -> {
                    int guard = 0;
                    while (cond.eval(ctx) != 0f && guard++ < 100000) {
                        if (body != null) {
                            body.exec(ctx);
                        }
                    }
                };
            }
            if (atId("for")) {
                next();
                expectOp("(");
                Stmt init = atOp(";") ? null : parseSimpleStatement();
                expectOp(";");
                Expr cond = atOp(";") ? null : parseExpr();
                expectOp(";");
                Expr iter = atOp(")") ? null : parseExpr();
                expectOp(")");
                Stmt body = parseStatement();
                return ctx -> {
                    if (init != null) {
                        init.exec(ctx);
                    }
                    int guard = 0;
                    while ((cond == null || cond.eval(ctx) != 0f) && guard++ < 100000) {
                        if (body != null) {
                            body.exec(ctx);
                        }
                        if (iter != null) {
                            iter.eval(ctx);
                        }
                    }
                };
            }
            return parseSimpleStatement();
        }

        private Stmt parseSimpleStatement() {
            Expr e = parseExpr();
            eatOp(";");
            return ctx -> e.eval(ctx);
        }

        private Expr parseExpr() {
            return parseAssign();
        }

        private Expr parseAssign() {
            Expr lhs = parseTernary();
            Token t = peek();
            if (t.kind == T_OP && (t.text.equals("=") || t.text.equals("+=")
                    || t.text.equals("-=") || t.text.equals("*=")
                    || t.text.equals("/=") || t.text.equals("%="))) {
                String op = next().text;
                Expr rhs = parseAssign();
                return ctx -> {
                    float rv = rhs.eval(ctx);
                    if (lhs instanceof VarExpr) {
                        String name = ((VarExpr) lhs).name;
                        float nv = applyAssign(op, ctx.get(name), rv);
                        ctx.set(name, nv);
                        return nv;
                    }
                    if (lhs instanceof IndexExpr) {
                        IndexExpr ix = (IndexExpr) lhs;
                        float cur = ctx.arrayGet(ix.name, ix.index.eval(ctx));
                        float nv = applyAssign(op, cur, rv);
                        ctx.arraySet(ix.name, ix.index.eval(ctx), nv);
                        return nv;
                    }
                    return rv;
                };
            }
            return lhs;
        }

        private static float applyAssign(String op, float cur, float rv) {
            switch (op) {
                case "+=":
                    return cur + rv;
                case "-=":
                    return cur - rv;
                case "*=":
                    return cur * rv;
                case "/=":
                    return rv != 0f ? cur / rv : 0f;
                case "%=":
                    return rv != 0f ? cur % rv : 0f;
                default:
                    return rv;
            }
        }

        private Expr parseTernary() {
            Expr cond = parseBinary(0);
            if (eatOp("?")) {
                Expr then = parseExpr();
                expectOp(":");
                Expr els = parseTernary();
                return ctx -> cond.eval(ctx) != 0f ? then.eval(ctx) : els.eval(ctx);
            }
            return cond;
        }

        private static final String[][] PRECEDENCE = {
                {"||"},
                {"&&"},
                {"==", "!="},
                {"<", ">", "<=", ">="},
                {"+", "-"},
                {"*", "/", "%"},
        };

        private Expr parseBinary(int level) {
            if (level >= PRECEDENCE.length) {
                return parsePower();
            }
            Expr left = parseBinary(level + 1);
            while (true) {
                Token t = peek();
                if (t.kind != T_OP || !contains(PRECEDENCE[level], t.text)) {
                    break;
                }
                String op = next().text;
                Expr right = parseBinary(level + 1);
                Expr l = left;
                left = ctx -> applyBinary(op, l, right, ctx);
            }
            return left;
        }

        private static boolean contains(String[] arr, String v) {
            for (String s : arr) {
                if (s.equals(v)) {
                    return true;
                }
            }
            return false;
        }

        private static float applyBinary(String op, Expr l, Expr r, Context ctx) {
            switch (op) {
                case "||":
                    return (l.eval(ctx) != 0f || r.eval(ctx) != 0f) ? 1f : 0f;
                case "&&":
                    return (l.eval(ctx) != 0f && r.eval(ctx) != 0f) ? 1f : 0f;
                case "==":
                    return l.eval(ctx) == r.eval(ctx) ? 1f : 0f;
                case "!=":
                    return l.eval(ctx) != r.eval(ctx) ? 1f : 0f;
                case "<":
                    return l.eval(ctx) < r.eval(ctx) ? 1f : 0f;
                case ">":
                    return l.eval(ctx) > r.eval(ctx) ? 1f : 0f;
                case "<=":
                    return l.eval(ctx) <= r.eval(ctx) ? 1f : 0f;
                case ">=":
                    return l.eval(ctx) >= r.eval(ctx) ? 1f : 0f;
                case "+":
                    return l.eval(ctx) + r.eval(ctx);
                case "-":
                    return l.eval(ctx) - r.eval(ctx);
                case "*":
                    return l.eval(ctx) * r.eval(ctx);
                case "/": {
                    float rv = r.eval(ctx);
                    return rv != 0f ? l.eval(ctx) / rv : 0f;
                }
                case "%": {
                    float rv = r.eval(ctx);
                    return rv != 0f ? l.eval(ctx) % rv : 0f;
                }
                default:
                    return 0f;
            }
        }

        private Expr parsePower() {
            Expr base = parseUnary();
            if (eatOp("^")) {
                Expr exp = parsePower();
                return ctx -> (float) Math.pow(base.eval(ctx), exp.eval(ctx));
            }
            return base;
        }

        private Expr parseUnary() {
            if (eatOp("-")) {
                Expr e = parseUnary();
                return ctx -> -e.eval(ctx);
            }
            if (eatOp("!")) {
                Expr e = parseUnary();
                return ctx -> e.eval(ctx) == 0f ? 1f : 0f;
            }
            if (eatOp("~")) {
                Expr e = parseUnary();
                return ctx -> (float) ~(int) e.eval(ctx);
            }
            if (atOp("++") || atOp("--")) {
                String op = next().text;
                Expr target = parseUnary();
                return ctx -> {
                    float delta = op.equals("++") ? 1f : -1f;
                    if (target instanceof VarExpr) {
                        String name = ((VarExpr) target).name;
                        float nv = ctx.get(name) + delta;
                        ctx.set(name, nv);
                        return nv;
                    }
                    return target.eval(ctx);
                };
            }
            Expr e = parsePrimary();
            while (atOp("++") || atOp("--")) {
                String op = next().text;
                Expr target = e;
                e = ctx -> {
                    float old = target.eval(ctx);
                    if (target instanceof VarExpr) {
                        String name = ((VarExpr) target).name;
                        ctx.set(name, old + (op.equals("++") ? 1f : -1f));
                    }
                    return old;
                };
            }
            return e;
        }

        private Expr parsePrimary() {
            Token t = next();
            if (t.kind == T_NUM) {
                float v = t.num;
                return ctx -> v;
            }
            if (t.kind == T_OP && t.text.equals("(")) {
                Expr e = parseExpr();
                expectOp(")");
                return e;
            }
            if (t.kind == T_ID) {
                String name = t.text;
                if (eatOp("(")) {
                    List<Expr> args = new ArrayList<>();
                    if (!atOp(")")) {
                        args.add(parseExpr());
                        while (eatOp(",")) {
                            args.add(parseExpr());
                        }
                    }
                    expectOp(")");
                    return ctx -> callFunction(name, args, ctx);
                }
                if (eatOp("[")) {
                    Expr index = parseExpr();
                    expectOp("]");
                    return new IndexExpr(name, index);
                }
                return new VarExpr(name);
            }
            throw new IllegalArgumentException("unexpected token '" + t.text + "'");
        }
    }

    private static final class VarExpr implements Expr {
        final String name;

        VarExpr(String name) {
            this.name = name;
        }

        @Override
        public float eval(Context ctx) {
            return ctx.get(name);
        }
    }

    private static final class IndexExpr implements Expr {
        final String name;
        final Expr index;

        IndexExpr(String name, Expr index) {
            this.name = name;
            this.index = index;
        }

        @Override
        public float eval(Context ctx) {
            return ctx.arrayGet(name, index.eval(ctx));
        }
    }
}
