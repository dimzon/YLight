package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class AvsGen035 {
private AvsGen035() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Winamp 5 Picks/Duo - Brainstorm.avs|F1.1|0", new P0());
m.put("Winamp 5 Picks/Duo - Brainstorm.avs|F1.1|1", new P1());
m.put("Winamp 5 Picks/Duo - Brainstorm.avs|F1.1|2", new P2());
m.put("Winamp 5 Picks/Duo - Brainstorm.avs|F1.1|3", new P3());
m.put("Winamp 5 Picks/Duo - Brainstorm.avs|F1.2|0", new P4());
m.put("Winamp 5 Picks/Duo - Brainstorm.avs|F1.2|1", new P5());
m.put("Winamp 5 Picks/Duo - Brainstorm.avs|F1.2|2", new P6());
m.put("Winamp 5 Picks/Duo - Brainstorm.avs|F1.2|3", new P7());
m.put("Winamp 5 Picks/Duo - Brainstorm.avs|F1.3|0", new P8());
m.put("Winamp 5 Picks/Duo - Brainstorm.avs|F1.3|1", new P9());
m.put("Winamp 5 Picks/Duo - Brainstorm.avs|F1.3|2", new P10());
m.put("Winamp 5 Picks/Duo - Brainstorm.avs|F1.3|3", new P11());
m.put("Winamp 5 Picks/Duo - Brainstorm.avs|F5.0|0", new P12());
m.put("Winamp 5 Picks/Duo - Brainstorm.avs|F5.0|1", new P13());
m.put("Winamp 5 Picks/Duo - Brainstorm.avs|F5.0|2", new P14());
m.put("Winamp 5 Picks/Duo - Brainstorm.avs|F5.0|3", new P15());
}
public static final class P0 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
private int _s4;
private int _s5;
private int _s6;
private int _s7;
private int _s8;
private int _s9;
private int _s10;
private int _s11;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("i");
_s1 = ctx.slotFor("pi");
_s2 = ctx.slotFor("c");
_s3 = ctx.slotFor("dm");
_s4 = ctx.slotFor("pby");
_s5 = ctx.slotFor("x");
_s6 = ctx.slotFor("v");
_s7 = ctx.slotFor("pbx");
_s8 = ctx.slotFor("y");
_s9 = ctx.slotFor("red");
_s10 = ctx.slotFor("green");
_s11 = ctx.slotFor("blue");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((((ctx.values[_s0])) * ((ctx.values[_s1])))) * (2.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", 0.5f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s4])) - (0.4f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((((ctx.values[_s6])) * (((0.3f) + ((ctx.values[_s4])))))) - ((ctx.values[_s7]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((((1.0f) + ((ctx.values[_s4])))) + ((EelRuntime.visBandAvg(ctx.wave, 0.0f, 0.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((ctx.values[_s4])) - ((ctx.values[_s6]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (((EelRuntime.visBandAvg(ctx.wave, 0.0f, 0.0f))) * (80.0f)))));
}
}
public static final class P1 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("pbx");
_s1 = ctx.slotFor("pby");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((float) Math.cos((ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (-(((float) Math.sin((ctx.values[_s1]))))))));
}
}
public static final class P2 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("pbx");
_s1 = ctx.slotFor("pby");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((_t0 = (10.0f)) != 0f ? ((EelRuntime.rand(ctx, 10.0f))) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((_t1 = (10.0f)) != 0f ? ((EelRuntime.rand(ctx, 10.0f))) / _t1 : 0f))));
}
}
public static final class P3 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("n");
_s1 = ctx.slotFor("pi");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 10.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 3.14159f)));
}
}
public static final class P4 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
private int _s4;
private int _s5;
private int _s6;
private int _s7;
private int _s8;
private int _s9;
private int _s10;
private int _s11;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("i");
_s1 = ctx.slotFor("pi");
_s2 = ctx.slotFor("c");
_s3 = ctx.slotFor("dm");
_s4 = ctx.slotFor("pby");
_s5 = ctx.slotFor("x");
_s6 = ctx.slotFor("v");
_s7 = ctx.slotFor("pbx");
_s8 = ctx.slotFor("y");
_s9 = ctx.slotFor("red");
_s10 = ctx.slotFor("green");
_s11 = ctx.slotFor("blue");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((((ctx.values[_s0])) * ((ctx.values[_s1])))) * (2.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", 0.5f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s4])) + (0.4f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((((ctx.values[_s6])) * (((0.3f) + ((ctx.values[_s4])))))) + ((ctx.values[_s7]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((((1.0f) + ((ctx.values[_s4])))) + ((EelRuntime.visBandAvg(ctx.wave, 0.0f, 0.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((ctx.values[_s4])) - ((ctx.values[_s6]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (((EelRuntime.visBandAvg(ctx.wave, 0.0f, 0.0f))) * (80.0f)))));
}
}
public static final class P5 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("pbx");
_s1 = ctx.slotFor("pby");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((float) Math.cos((ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (-(((float) Math.sin((ctx.values[_s1]))))))));
}
}
public static final class P6 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("pbx");
_s1 = ctx.slotFor("pby");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((_t0 = (10.0f)) != 0f ? ((EelRuntime.rand(ctx, 10.0f))) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((_t1 = (10.0f)) != 0f ? ((EelRuntime.rand(ctx, 10.0f))) / _t1 : 0f))));
}
}
public static final class P7 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("n");
_s1 = ctx.slotFor("pi");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 10.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 3.14159f)));
}
}
public static final class P8 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
private int _s4;
private int _s5;
private int _s6;
private int _s7;
private int _s8;
private int _s9;
private int _s10;
private int _s11;
private int _s12;
private int _s13;
private int _s14;
private int _s15;
private int _s16;
private int _s17;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("x");
_s1 = ctx.slotFor("rdn");
_s2 = ctx.slotFor("pfx");
_s3 = ctx.slotFor("dxA");
_s4 = ctx.slotFor("y");
_s5 = ctx.slotFor("pfy");
_s6 = ctx.slotFor("dyA");
_s7 = ctx.slotFor("d");
_s8 = ctx.slotFor("pfr");
_s9 = ctx.slotFor("dxB");
_s10 = ctx.slotFor("dyB");
_s11 = ctx.slotFor("dxC");
_s12 = ctx.slotFor("dyC");
_s13 = ctx.slotFor("dx");
_s14 = ctx.slotFor("dy");
_s15 = ctx.slotFor("r");
_s16 = ctx.slotFor("rA");
_s17 = ctx.slotFor("ds");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((float) Math.cos((((((ctx.values[_s0])) * ((ctx.values[_s1])))) + ((ctx.values[_s2])))))) * (0.2f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((((float) Math.cos((((((ctx.values[_s4])) * ((ctx.values[_s1])))) + ((ctx.values[_s5])))))) * (0.2f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((ctx.values[_s7])) * (((0.55f) * (((float) Math.sin(((float) Math.cos((ctx.values[_s8]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((ctx.values[_s7])) * (((0.55f) * (((float) Math.sin(((float) Math.cos((ctx.values[_s8]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", ((((float) Math.cos((((((ctx.values[_s7])) * (3.0f))) + ((ctx.values[_s2])))))) * (0.2f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", ((((float) Math.sin((((((ctx.values[_s7])) * (3.0f))) + ((ctx.values[_s5])))))) * (0.2f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", ((((((ctx.values[_s1])) > (10.0f)) ? 1f : 0f)) != 0f ? (((((((ctx.values[_s1])) > (20.0f)) ? 1f : 0f)) != 0f ? ((ctx.values[_s11])) : ((ctx.values[_s3])))) : ((ctx.values[_s9]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", ((((((ctx.values[_s1])) > (10.0f)) ? 1f : 0f)) != 0f ? (((((((ctx.values[_s1])) > (20.0f)) ? 1f : 0f)) != 0f ? ((ctx.values[_s12])) : ((ctx.values[_s6])))) : ((ctx.values[_s10]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((((ctx.values[_s13])) * ((ctx.values[_s14])))) + ((ctx.values[_s7]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", (((ctx.values[_s15])) + (((((float) Math.sin((((ctx.values[_s7])) * (5.0f))))) * (((0.1f) - ((Math.abs(((((float) Math.cos((ctx.values[_s8])))) * (0.2f)))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", ((((((ctx.values[_s1])) > (20.0f)) ? 1f : 0f)) != 0f ? ((ctx.values[_s16])) : ((((ctx.values[_s15])) - ((((((ctx.values[_s8])) * (((float) Math.sin((((((ctx.values[_s7])) * ((ctx.values[_s17])))) * (0.5f))))))) * (0.02f)))))))));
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
private int _s8;
private int _s9;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("pfd");
_s1 = ctx.slotFor("pbd");
_s2 = ctx.slotFor("ds");
_s3 = ctx.slotFor("dc");
_s4 = ctx.slotFor("pfx");
_s5 = ctx.slotFor("pbx");
_s6 = ctx.slotFor("pfy");
_s7 = ctx.slotFor("pby");
_s8 = ctx.slotFor("pfr");
_s9 = ctx.slotFor("pbr");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((float) Math.sin((ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((float) Math.cos((ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((((ctx.values[_s4])) + ((ctx.values[_s5])))) - ((((ctx.values[_s4])) * (0.1f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((((ctx.values[_s6])) + ((ctx.values[_s7])))) - ((((ctx.values[_s6])) * (0.1f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((((ctx.values[_s8])) + ((ctx.values[_s9])))) - ((((ctx.values[_s8])) * (0.01f)))))));
}
}
public static final class P10 implements Eel.Program {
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
_s0 = ctx.slotFor("bc");
_s1 = ctx.slotFor("lmt");
_s2 = ctx.slotFor("bcn");
_s3 = ctx.slotFor("pbd");
_s4 = ctx.slotFor("pbr");
_s5 = ctx.slotFor("pbx");
_s6 = ctx.slotFor("pby");
_s7 = ctx.slotFor("rdn");
}
float _t0;
float _t1;
float _t2;
float _t3;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((((((ctx.values[_s0])) == ((ctx.values[_s1]))) ? 1f : 0f)) != 0f ? ((ctx.values[_s2])) : ((((ctx.values[_s0])) + (1.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((_t0 = (400.0f)) != 0f ? ((EelRuntime.rand(ctx, 50.0f))) / _t0 : 0f)) - (0.01f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((_t1 = (500.0f)) != 0f ? ((EelRuntime.rand(ctx, 50.0f))) / _t1 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((((_t2 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 50.0f))) / _t2 : 0f)) - (0.02f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((((_t3 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 50.0f))) / _t3 : 0f)) - (0.02f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((2.0f) + ((EelRuntime.rand(ctx, 30.0f)))))));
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
_s0 = ctx.slotFor("pbd");
_s1 = ctx.slotFor("pbr");
_s2 = ctx.slotFor("pbx");
_s3 = ctx.slotFor("pby");
_s4 = ctx.slotFor("bc");
_s5 = ctx.slotFor("lmt");
_s6 = ctx.slotFor("bcn");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", 15.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (-(1.0f)))));
}
}
public static final class P12 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
private int _s4;
private int _s5;
private int _s6;
private int _s7;
private int _s8;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("y");
_s1 = ctx.slotFor("x");
_s2 = ctx.slotFor("pfx");
_s3 = ctx.slotFor("dc");
_s4 = ctx.slotFor("x1");
_s5 = ctx.slotFor("pfy");
_s6 = ctx.slotFor("y1");
_s7 = ctx.slotFor("z1");
_s8 = ctx.slotFor("pbx");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((((((ctx.values[_s0])) * (((float) Math.sin((((ctx.values[_s1])) + ((((ctx.values[_s2])) * (0.5f))))))))) * (0.2f))) + ((((ctx.values[_s1])) * (((float) Math.cos(((float) Math.cos((((ctx.values[_s3])) * (0.4f)))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((((((ctx.values[_s1])) * (((float) Math.sin((((ctx.values[_s0])) + ((((ctx.values[_s5])) * (0.5f))))))))) * (0.2f))) + ((((ctx.values[_s0])) * (((float) Math.cos(((float) Math.cos((((ctx.values[_s3])) * (0.4f)))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((float) Math.sqrt(Math.max(0f, (((((((ctx.values[_s4])) * ((ctx.values[_s4])))) * ((ctx.values[_s6])))) * ((ctx.values[_s6])))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((_t0 = (((1.0f) + ((ctx.values[_s7]))))) != 0f ? ((ctx.values[_s4])) / _t0 : 0f)) + (((float) Math.sin(((((((float) Math.cos((ctx.values[_s2])))) * (0.2f))) * ((ctx.values[_s8]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((((_t1 = (((1.0f) + ((ctx.values[_s7]))))) != 0f ? ((ctx.values[_s6])) / _t1 : 0f)) + (((float) Math.sin(((((((float) Math.cos((ctx.values[_s5])))) * (0.2f))) * ((ctx.values[_s8]))))))))));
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
_s0 = ctx.slotFor("pfd");
_s1 = ctx.slotFor("pbd");
_s2 = ctx.slotFor("ds");
_s3 = ctx.slotFor("dc");
_s4 = ctx.slotFor("pfx");
_s5 = ctx.slotFor("pbx");
_s6 = ctx.slotFor("pfy");
_s7 = ctx.slotFor("pby");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((float) Math.sin((ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((float) Math.cos((ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((((ctx.values[_s4])) + ((ctx.values[_s5])))) - ((((ctx.values[_s4])) * (0.01f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((((ctx.values[_s6])) + ((ctx.values[_s7])))) - ((((ctx.values[_s6])) * (0.01f)))))));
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
_s0 = ctx.slotFor("pbd");
_s1 = ctx.slotFor("pbx");
_s2 = ctx.slotFor("pby");
}
float _t0;
float _t1;
float _t2;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((((_t0 = (400.0f)) != 0f ? ((EelRuntime.rand(ctx, 50.0f))) / _t0 : 0f)) - (0.01f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((_t1 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 50.0f))) / _t1 : 0f)) - (0.02f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((_t2 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 50.0f))) / _t2 : 0f)) - (0.02f)))));
}
}
public static final class P15 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("pbd");
_s1 = ctx.slotFor("pbx");
_s2 = ctx.slotFor("pby");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 0.0f)));
}
}
}
