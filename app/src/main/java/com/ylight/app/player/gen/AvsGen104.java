package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class AvsGen104 {
private AvsGen104() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Winamp 5 Picks/el-vis - soundscape III (skupers remix).avs|F2.0.1|0", new P0());
m.put("Winamp 5 Picks/el-vis - soundscape III (skupers remix).avs|F2.0.1|1", new P1());
m.put("Winamp 5 Picks/el-vis - soundscape III (skupers remix).avs|F2.0.1|3", new P2());
m.put("Winamp 5 Picks/el-vis - soundscape III (skupers remix).avs|F2.0.2|0", new P3());
m.put("Winamp 5 Picks/el-vis - soundscape III (skupers remix).avs|F2.0.2|3", new P4());
m.put("Winamp 5 Picks/el-vis - soundscape III (skupers remix).avs|F2.0.3|0", new P5());
m.put("Winamp 5 Picks/el-vis - soundscape III (skupers remix).avs|F2.0.3|3", new P6());
m.put("Winamp 5 Picks/el-vis - soundscape III (skupers remix).avs|F2.0.4|0", new P7());
m.put("Winamp 5 Picks/el-vis - soundscape III (skupers remix).avs|F2.0.4|3", new P8());
m.put("Winamp 5 Picks/el-vis - soundscape III (skupers remix).avs|F2.0.5|0", new P9());
m.put("Winamp 5 Picks/el-vis - soundscape III (skupers remix).avs|F2.0.5|3", new P10());
m.put("Winamp 5 Picks/el-vis - soundscape III (skupers remix).avs|F2.0.6|0", new P11());
m.put("Winamp 5 Picks/el-vis - soundscape III (skupers remix).avs|F2.0.6|3", new P12());
m.put("Winamp 5 Picks/el-vis - soundscape III (skupers remix).avs|F2.0.7|0", new P13());
m.put("Winamp 5 Picks/el-vis - soundscape III (skupers remix).avs|F2.0.7|3", new P14());
m.put("Winamp 5 Picks/el-vis - soundscape III (skupers remix).avs|F2.0.8|0", new P15());
m.put("Winamp 5 Picks/el-vis - soundscape III (skupers remix).avs|F2.0.8|3", new P16());
m.put("Winamp 5 Picks/el-vis - soundscape III (skupers remix).avs|F2.0.9|0", new P17());
m.put("Winamp 5 Picks/el-vis - soundscape III (skupers remix).avs|F2.0.9|3", new P18());
m.put("Winamp 5 Picks/el-vis - soundscape III (skupers remix).avs|F3|0", new P19());
m.put("Winamp 5 Picks/el-vis - soundscape III (skupers remix).avs|F3|1", new P20());
m.put("Winamp 5 Picks/el-vis - soundscape III (skupers remix).avs|F3|2", new P21());
m.put("Winamp 5 Picks/el-vis - soundscape III (skupers remix).avs|F3|3", new P22());
m.put("Winamp 5 Picks/el-vis - soundscape III (skupers remix).avs|F4|0", new P23());
m.put("Winamp 5 Picks/el-vis - soundscape III (skupers remix).avs|F4|3", new P24());
}
public static final class P0 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
private int _s4;
private int _s5;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("i");
_s1 = ctx.slotFor("y");
_s2 = ctx.slotFor("x");
_s3 = ctx.slotFor("red");
_s4 = ctx.slotFor("green");
_s5 = ctx.slotFor("blue");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((2.0f) * ((ctx.values[_s0])))) - (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (-(1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((0.7f) * ((ctx.values[_s0])))) * ((ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (ctx.values[_s3]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (ctx.values[_s4]))));
}
}
public static final class P1 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("h");
_s1 = ctx.slotFor("n");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (ctx.values[_s0]))));
}
}
public static final class P2 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("ct");
_s1 = ctx.slotFor("nr");
_s2 = ctx.slotFor("h");
_s3 = ctx.slotFor("n");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 4.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((_t0 = (2.0f)) != 0f ? ((ctx.values[_s2])) / _t0 : 0f))));
}
}
public static final class P3 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
private int _s4;
private int _s5;
private int _s6;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("i");
_s1 = ctx.slotFor("col");
_s2 = ctx.slotFor("y");
_s3 = ctx.slotFor("xp");
_s4 = ctx.slotFor("x");
_s5 = ctx.slotFor("green");
_s6 = ctx.slotFor("blue");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((0.5f) + (((0.5f) * ((Math.abs(((float) Math.sin((((ctx.values[_s0])) * (19.5f)))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((0.9f) * ((EelRuntime.visBandAvg(ctx.spec, 0.01f, 0.1f) * 0.5f)))) * ((-((ctx.values[_s0]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((-(0.95f))) + ((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((((_t0 = (2.0f)) != 0f ? ((((ctx.values[_s0])) * ((ctx.values[_s0])))) / _t0 : 0f)) * ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((((ctx.values[_s0])) * ((ctx.values[_s0])))) * ((ctx.values[_s1]))))));
}
}
public static final class P4 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("ct");
_s1 = ctx.slotFor("nr");
_s2 = ctx.slotFor("n");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 4.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 200.0f)));
}
}
public static final class P5 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
private int _s4;
private int _s5;
private int _s6;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("i");
_s1 = ctx.slotFor("col");
_s2 = ctx.slotFor("y");
_s3 = ctx.slotFor("xp");
_s4 = ctx.slotFor("x");
_s5 = ctx.slotFor("blue");
_s6 = ctx.slotFor("green");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((0.5f) + (((0.5f) * ((Math.abs(((float) Math.sin((((ctx.values[_s0])) * (10.0f)))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((0.05f) + ((((EelRuntime.visBandAvg(ctx.spec, 0.1f, 0.1f) * 0.5f)) * ((-((ctx.values[_s0]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((-(0.9f))) + ((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((((ctx.values[_s0])) * ((ctx.values[_s0])))) * ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((((ctx.values[_s0])) * ((ctx.values[_s0])))) * ((ctx.values[_s1]))))));
}
}
public static final class P6 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("ct");
_s1 = ctx.slotFor("nr");
_s2 = ctx.slotFor("n");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 4.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 100.0f)));
}
}
public static final class P7 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
private int _s4;
private int _s5;
private int _s6;
private int _s7;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("i");
_s1 = ctx.slotFor("col");
_s2 = ctx.slotFor("y");
_s3 = ctx.slotFor("xp");
_s4 = ctx.slotFor("x");
_s5 = ctx.slotFor("red");
_s6 = ctx.slotFor("blue");
_s7 = ctx.slotFor("green");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((0.5f) + (((0.5f) * ((Math.abs(((float) Math.sin((((ctx.values[_s0])) * (10.0f)))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((0.1f) + ((((EelRuntime.visBandAvg(ctx.spec, 0.2f, 0.1f) * 0.5f)) * ((-((ctx.values[_s0]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((-(0.85f))) + ((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((((ctx.values[_s0])) * ((ctx.values[_s0])))) * ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((((ctx.values[_s0])) * ((ctx.values[_s0])))) * ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((((ctx.values[_s0])) * ((ctx.values[_s0])))) * ((ctx.values[_s1]))))));
}
}
public static final class P8 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("ct");
_s1 = ctx.slotFor("nr");
_s2 = ctx.slotFor("n");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 4.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 100.0f)));
}
}
public static final class P9 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
private int _s4;
private int _s5;
private int _s6;
private int _s7;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("i");
_s1 = ctx.slotFor("col");
_s2 = ctx.slotFor("y");
_s3 = ctx.slotFor("xp");
_s4 = ctx.slotFor("x");
_s5 = ctx.slotFor("red");
_s6 = ctx.slotFor("green");
_s7 = ctx.slotFor("blue");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((0.5f) + (((0.5f) * ((Math.abs(((float) Math.sin((((ctx.values[_s0])) * (10.0f)))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((0.15f) + ((((EelRuntime.visBandAvg(ctx.spec, 0.3f, 0.1f) * 0.5f)) * ((-((ctx.values[_s0]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((-(0.8f))) + ((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((((ctx.values[_s0])) * ((ctx.values[_s0])))) * ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((((ctx.values[_s0])) * ((ctx.values[_s0])))) * ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((((_t0 = (2.0f)) != 0f ? ((((ctx.values[_s0])) * ((ctx.values[_s0])))) / _t0 : 0f)) * ((ctx.values[_s1]))))));
}
}
public static final class P10 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("ct");
_s1 = ctx.slotFor("nr");
_s2 = ctx.slotFor("n");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 4.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 100.0f)));
}
}
public static final class P11 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
private int _s4;
private int _s5;
private int _s6;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("i");
_s1 = ctx.slotFor("col");
_s2 = ctx.slotFor("y");
_s3 = ctx.slotFor("xp");
_s4 = ctx.slotFor("x");
_s5 = ctx.slotFor("red");
_s6 = ctx.slotFor("green");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((0.5f) + (((0.5f) * ((Math.abs(((float) Math.sin((((ctx.values[_s0])) * (10.0f)))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((0.2f) + ((((EelRuntime.visBandAvg(ctx.spec, 0.4f, 0.1f) * 0.5f)) * ((-((ctx.values[_s0]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((-(0.75f))) + ((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((((ctx.values[_s0])) * ((ctx.values[_s0])))) * ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((((((ctx.values[_s0])) * ((ctx.values[_s0])))) * (0.5f))) * ((ctx.values[_s1]))))));
}
}
public static final class P12 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("ct");
_s1 = ctx.slotFor("nr");
_s2 = ctx.slotFor("n");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 4.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 100.0f)));
}
}
public static final class P13 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
private int _s4;
private int _s5;
private int _s6;
private int _s7;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("i");
_s1 = ctx.slotFor("col");
_s2 = ctx.slotFor("y");
_s3 = ctx.slotFor("xp");
_s4 = ctx.slotFor("x");
_s5 = ctx.slotFor("red");
_s6 = ctx.slotFor("blue");
_s7 = ctx.slotFor("green");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((0.5f) + (((0.5f) * ((Math.abs(((float) Math.sin((((ctx.values[_s0])) * (10.0f)))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((0.25f) + ((((((EelRuntime.visBandAvg(ctx.spec, 0.5f, 0.1f) * 0.5f)) * ((-((ctx.values[_s0])))))) * (2.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((-(0.7f))) + ((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((((ctx.values[_s0])) * ((ctx.values[_s0])))) * ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", 0.0f)));
}
}
public static final class P14 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("ct");
_s1 = ctx.slotFor("nr");
_s2 = ctx.slotFor("n");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 4.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 100.0f)));
}
}
public static final class P15 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
private int _s4;
private int _s5;
private int _s6;
private int _s7;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("i");
_s1 = ctx.slotFor("col");
_s2 = ctx.slotFor("y");
_s3 = ctx.slotFor("xp");
_s4 = ctx.slotFor("x");
_s5 = ctx.slotFor("blue");
_s6 = ctx.slotFor("red");
_s7 = ctx.slotFor("green");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((0.5f) + (((0.5f) * ((Math.abs(((float) Math.sin((((ctx.values[_s0])) * (10.0f)))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((0.3f) + ((((((EelRuntime.visBandAvg(ctx.spec, 0.6f, 0.1f) * 0.5f)) * ((-((ctx.values[_s0])))))) * (2.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((-(0.65f))) + ((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((((_t0 = (3.0f)) != 0f ? ((((ctx.values[_s0])) * ((ctx.values[_s0])))) / _t0 : 0f)) * ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((((((ctx.values[_s0])) * ((ctx.values[_s0])))) * (0.8f))) * ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((((ctx.values[_s0])) * ((ctx.values[_s0])))) * ((ctx.values[_s1]))))));
}
}
public static final class P16 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("ct");
_s1 = ctx.slotFor("nr");
_s2 = ctx.slotFor("n");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 4.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 100.0f)));
}
}
public static final class P17 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
private int _s4;
private int _s5;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("i");
_s1 = ctx.slotFor("col");
_s2 = ctx.slotFor("y");
_s3 = ctx.slotFor("xp");
_s4 = ctx.slotFor("x");
_s5 = ctx.slotFor("green");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((0.5f) + (((0.5f) * ((Math.abs(((float) Math.sin((((ctx.values[_s0])) * (10.0f)))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((0.35f) + ((((((EelRuntime.visBandAvg(ctx.spec, 0.7f, 0.1f) * 0.5f)) * ((-((ctx.values[_s0])))))) * (2.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((-(0.6f))) + ((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((((ctx.values[_s0])) * ((ctx.values[_s0])))) * ((ctx.values[_s1]))))));
}
}
public static final class P18 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("ct");
_s1 = ctx.slotFor("nr");
_s2 = ctx.slotFor("n");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 4.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 100.0f)));
}
}
public static final class P19 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
private int _s4;
private int _s5;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("x");
_s1 = ctx.slotFor("y");
_s2 = ctx.slotFor("x1");
_s3 = ctx.slotFor("y1");
_s4 = ctx.slotFor("xm");
_s5 = ctx.slotFor("z");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s0])) * (((float) Math.cos((((((ctx.values[_s1])) * ((((ctx.values[_s1])) + (1.0f))))) * (0.5f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((1.5f) * ((ctx.values[_s1])))) - (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((0.5f) + ((((ctx.values[_s4])) * ((ctx.values[_s0]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((_t0 = (((1.0f) + ((ctx.values[_s5]))))) != 0f ? ((ctx.values[_s2])) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((_t1 = (((1.0f) + ((ctx.values[_s5]))))) != 0f ? ((ctx.values[_s3])) / _t1 : 0f))));
}
}
public static final class P20 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("xm");
_s1 = ctx.slotFor("xmc");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((((ctx.values[_s0])) * (0.9f))) + ((((ctx.values[_s1])) * (0.1f)))))));
}
}
public static final class P21 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("xmc");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((((_t0 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 120.0f))) / _t0 : 0f)) - (0.6f)))));
}
}
public static final class P22 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("xmc");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((((_t0 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 120.0f))) / _t0 : 0f)) - (0.6f)))));
}
}
public static final class P23 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("i");
_s1 = ctx.slotFor("x");
_s2 = ctx.slotFor("y");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((2.0f) * ((ctx.values[_s0])))) - (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (-(1.0f)))));
}
}
public static final class P24 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("n");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 2.0f)));
}
}
}
