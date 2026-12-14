package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class AvsGen078 {
private AvsGen078() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Winamp 5 Picks/Tuggummi - Multiple Orgasms.avs|F3.1|0", new P0());
m.put("Winamp 5 Picks/Tuggummi - Multiple Orgasms.avs|F3.1|1", new P1());
m.put("Winamp 5 Picks/Tuggummi - Multiple Orgasms.avs|F3.1|3", new P2());
m.put("Winamp 5 Picks/Tuggummi - Multiple Orgasms.avs|F3.2|0", new P3());
m.put("Winamp 5 Picks/Tuggummi - Multiple Orgasms.avs|F3.2|1", new P4());
m.put("Winamp 5 Picks/Tuggummi - Multiple Orgasms.avs|F3.2|3", new P5());
m.put("Winamp 5 Picks/Tuggummi - Multiple Orgasms.avs|F3.3|0", new P6());
m.put("Winamp 5 Picks/Tuggummi - Multiple Orgasms.avs|F3.3|1", new P7());
m.put("Winamp 5 Picks/Tuggummi - Multiple Orgasms.avs|F3.3|3", new P8());
m.put("Winamp 5 Picks/Tuggummi - Multiple Orgasms.avs|F3.4|0", new P9());
m.put("Winamp 5 Picks/Tuggummi - Multiple Orgasms.avs|F3.4|1", new P10());
m.put("Winamp 5 Picks/Tuggummi - Multiple Orgasms.avs|F3.4|3", new P11());
m.put("Winamp 5 Picks/Tuggummi - Multiple Orgasms.avs|F3.5|0", new P12());
m.put("Winamp 5 Picks/Tuggummi - Multiple Orgasms.avs|F3.5|1", new P13());
m.put("Winamp 5 Picks/Tuggummi - Multiple Orgasms.avs|F3.5|2", new P14());
m.put("Winamp 5 Picks/Tuggummi - Multiple Orgasms.avs|F3.5|3", new P15());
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("s");
_s1 = ctx.slotFor("i");
_s2 = ctx.slotFor("x");
_s3 = ctx.slotFor("y");
_s4 = ctx.slotFor("pi");
_s5 = ctx.slotFor("t");
_s6 = ctx.slotFor("c");
_s7 = ctx.slotFor("red");
_s8 = ctx.slotFor("blue");
_s9 = ctx.slotFor("green");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((EelRuntime.nz((ctx.values[_s0]))) ? 0f : 1f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((((ctx.values[_s1])) * (2.0f))) - (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((((ctx.values[_s0])) * (0.25f))) - (0.225f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((((((float) Math.sin((((((((ctx.values[_s1])) * ((ctx.values[_s4])))) * (2.0f))) + ((ctx.values[_s5])))))) * (0.5f))) + (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (ctx.values[_s6]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (ctx.values[_s6]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (ctx.values[_s6]))));
}
}
public static final class P1 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("w");
_s1 = ctx.slotFor("n");
_s2 = ctx.slotFor("t");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((((ctx.values[_s0])) * (0.75f))) + (2.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) + (0.25f)))));
}
}
public static final class P2 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("pi");
_s1 = ctx.slotFor("t");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((float) Math.acos(EelRuntime.clamp((-(1.0f)), -1f, 1f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((float) Math.acos(EelRuntime.clamp((-(1.0f)), -1f, 1f))))));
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
private int _s7;
private int _s8;
private int _s9;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("s");
_s1 = ctx.slotFor("i");
_s2 = ctx.slotFor("y");
_s3 = ctx.slotFor("x");
_s4 = ctx.slotFor("pi");
_s5 = ctx.slotFor("t");
_s6 = ctx.slotFor("c");
_s7 = ctx.slotFor("red");
_s8 = ctx.slotFor("blue");
_s9 = ctx.slotFor("green");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((EelRuntime.nz((ctx.values[_s0]))) ? 0f : 1f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((((ctx.values[_s1])) * (2.0f))) - (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((((ctx.values[_s0])) * (0.25f))) - (0.225f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((((((float) Math.sin((((((((ctx.values[_s1])) * ((ctx.values[_s4])))) * (2.0f))) + ((ctx.values[_s5])))))) * (0.5f))) + (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (ctx.values[_s6]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (ctx.values[_s6]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (ctx.values[_s6]))));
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
_s0 = ctx.slotFor("h");
_s1 = ctx.slotFor("n");
_s2 = ctx.slotFor("t");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((((ctx.values[_s0])) * (0.75f))) + (2.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) + (0.25f)))));
}
}
public static final class P5 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("pi");
_s1 = ctx.slotFor("t");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((float) Math.acos(EelRuntime.clamp((-(1.0f)), -1f, 1f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((float) Math.acos(EelRuntime.clamp((-(1.0f)), -1f, 1f))))));
}
}
public static final class P6 implements Eel.Program {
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
_s0 = ctx.slotFor("s");
_s1 = ctx.slotFor("i");
_s2 = ctx.slotFor("y");
_s3 = ctx.slotFor("x");
_s4 = ctx.slotFor("pi");
_s5 = ctx.slotFor("t");
_s6 = ctx.slotFor("c");
_s7 = ctx.slotFor("red");
_s8 = ctx.slotFor("blue");
_s9 = ctx.slotFor("green");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((EelRuntime.nz((ctx.values[_s0]))) ? 0f : 1f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((((ctx.values[_s1])) * (2.0f))) - (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((((ctx.values[_s0])) * (0.25f))) + (0.025f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((((((float) Math.sin((((((((ctx.values[_s1])) * ((ctx.values[_s4])))) * (2.0f))) + ((ctx.values[_s5])))))) * (0.5f))) + (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (ctx.values[_s6]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (ctx.values[_s6]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (ctx.values[_s6]))));
}
}
public static final class P7 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("h");
_s1 = ctx.slotFor("n");
_s2 = ctx.slotFor("t");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((((ctx.values[_s0])) * (0.75f))) + (2.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) + (0.25f)))));
}
}
public static final class P8 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("pi");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((float) Math.acos(EelRuntime.clamp((-(1.0f)), -1f, 1f))))));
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
_s0 = ctx.slotFor("s");
_s1 = ctx.slotFor("i");
_s2 = ctx.slotFor("x");
_s3 = ctx.slotFor("y");
_s4 = ctx.slotFor("pi");
_s5 = ctx.slotFor("t");
_s6 = ctx.slotFor("c");
_s7 = ctx.slotFor("red");
_s8 = ctx.slotFor("blue");
_s9 = ctx.slotFor("green");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((EelRuntime.nz((ctx.values[_s0]))) ? 0f : 1f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((((ctx.values[_s1])) * (2.0f))) - (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((((ctx.values[_s0])) * (0.25f))) + (0.025f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((((((float) Math.sin((((((((ctx.values[_s1])) * ((ctx.values[_s4])))) * (2.0f))) + ((ctx.values[_s5])))))) * (0.5f))) + (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (ctx.values[_s6]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (ctx.values[_s6]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (ctx.values[_s6]))));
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
_s0 = ctx.slotFor("w");
_s1 = ctx.slotFor("n");
_s2 = ctx.slotFor("t");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((((ctx.values[_s0])) * (0.75f))) + (2.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) + (0.25f)))));
}
}
public static final class P11 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("pi");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((float) Math.acos(EelRuntime.clamp((-(1.0f)), -1f, 1f))))));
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
private int _s9;
private int _s10;
private int _s11;
private int _s12;
private int _s13;
private int _s14;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("x");
_s1 = ctx.slotFor("x1");
_s2 = ctx.slotFor("y");
_s3 = ctx.slotFor("y1");
_s4 = ctx.slotFor("yt");
_s5 = ctx.slotFor("xt");
_s6 = ctx.slotFor("d");
_s7 = ctx.slotFor("r");
_s8 = ctx.slotFor("cyt");
_s9 = ctx.slotFor("sxt");
_s10 = ctx.slotFor("rt");
_s11 = ctx.slotFor("rt2");
_s12 = ctx.slotFor("rt3");
_s13 = ctx.slotFor("yt3");
_s14 = ctx.slotFor("xt3");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (ctx.values[_s0]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (ctx.values[_s2]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + (((((float) Math.sin((((((ctx.values[_s2])) * (0.75f))) + ((ctx.values[_s4])))))) * (0.4f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) + (((((float) Math.cos((((((ctx.values[_s0])) * (0.75f))) + ((ctx.values[_s5])))))) * (0.4f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((float) Math.sqrt(Math.max(0f, (((EelRuntime.sqr((ctx.values[_s0])))) + ((EelRuntime.sqr((ctx.values[_s2])))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((((((float) Math.atan2((ctx.values[_s0]), (ctx.values[_s2])))) * ((((((ctx.values[_s6])) * (0.25f))) + (0.75f))))) * (1.25f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((_t0 = ((((((((ctx.values[_s6])) + (0.4f))) + ((((ctx.values[_s2])) * ((ctx.values[_s8])))))) + ((((ctx.values[_s0])) * ((ctx.values[_s9]))))))) != 0f ? ((ctx.values[_s6])) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((((Math.abs((((ctx.values[_s7])) * (1.5f))))) + (((((float) Math.sin((((((ctx.values[_s6])) * (6.0f))) + ((ctx.values[_s10])))))) * (0.75f))))) + ((ctx.values[_s11]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((((((float) Math.sin((((((ctx.values[_s7])) * (0.75f))) + ((ctx.values[_s12])))))) * ((ctx.values[_s6])))) + (((((float) Math.sin((((ctx.values[_s2])) + ((ctx.values[_s13])))))) * (0.3f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((((float) Math.cos((((((ctx.values[_s7])) * (0.75f))) + ((ctx.values[_s12])))))) * ((ctx.values[_s6])))) + (((((float) Math.cos((((ctx.values[_s0])) + ((ctx.values[_s14])))))) * (0.3f)))))));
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
private int _s18;
private int _s19;
private int _s20;
private int _s21;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("vol");
_s1 = ctx.slotFor("spd");
_s2 = ctx.slotFor("xt");
_s3 = ctx.slotFor("xts");
_s4 = ctx.slotFor("xt2");
_s5 = ctx.slotFor("xts2");
_s6 = ctx.slotFor("xt3");
_s7 = ctx.slotFor("xts3");
_s8 = ctx.slotFor("yt");
_s9 = ctx.slotFor("yts");
_s10 = ctx.slotFor("yt2");
_s11 = ctx.slotFor("yts2");
_s12 = ctx.slotFor("yt3");
_s13 = ctx.slotFor("yts3");
_s14 = ctx.slotFor("rt");
_s15 = ctx.slotFor("rts");
_s16 = ctx.slotFor("rt2");
_s17 = ctx.slotFor("rts2");
_s18 = ctx.slotFor("rt3");
_s19 = ctx.slotFor("rts3");
_s20 = ctx.slotFor("sxt");
_s21 = ctx.slotFor("cyt");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((((ctx.values[_s0])) * (0.85f))) + ((EelRuntime.visBandAvg(ctx.spec, 0.5f, 1.0f) * 0.5f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((ctx.values[_s0])) * (0.0045f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) + ((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((ctx.values[_s4])) + ((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((ctx.values[_s6])) + ((ctx.values[_s7]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((ctx.values[_s8])) + ((ctx.values[_s9]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((ctx.values[_s10])) + ((ctx.values[_s11]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (((ctx.values[_s12])) + ((ctx.values[_s13]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", (((ctx.values[_s14])) + ((ctx.values[_s15]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", (((ctx.values[_s16])) + ((ctx.values[_s17]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", (((ctx.values[_s18])) + ((ctx.values[_s19]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", ((((float) Math.sin((ctx.values[_s4])))) * (0.2f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", ((((float) Math.cos((ctx.values[_s10])))) * (0.2f)))));
}
}
public static final class P14 implements Eel.Program {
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
_s0 = ctx.slotFor("spd");
_s1 = ctx.slotFor("xts");
_s2 = ctx.slotFor("xts2");
_s3 = ctx.slotFor("xts3");
_s4 = ctx.slotFor("yts");
_s5 = ctx.slotFor("yts2");
_s6 = ctx.slotFor("yts3");
_s7 = ctx.slotFor("rts");
_s8 = ctx.slotFor("rts2");
_s9 = ctx.slotFor("rts3");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((((EelRuntime.rand(ctx, 81.0f))) - (40.0f))) * ((ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((((EelRuntime.rand(ctx, 81.0f))) - (40.0f))) * ((ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((((EelRuntime.rand(ctx, 81.0f))) - (40.0f))) * ((ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((((EelRuntime.rand(ctx, 81.0f))) - (40.0f))) * ((ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((((EelRuntime.rand(ctx, 81.0f))) - (40.0f))) * ((ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((((EelRuntime.rand(ctx, 81.0f))) - (40.0f))) * ((ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((((EelRuntime.rand(ctx, 81.0f))) - (40.0f))) * ((ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((((EelRuntime.rand(ctx, 81.0f))) - (40.0f))) * ((ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((((EelRuntime.rand(ctx, 81.0f))) - (40.0f))) * ((ctx.values[_s0]))))));
}
}
public static final class P15 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("pi");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((float) Math.acos(EelRuntime.clamp((-(1.0f)), -1f, 1f))))));
}
}
}
