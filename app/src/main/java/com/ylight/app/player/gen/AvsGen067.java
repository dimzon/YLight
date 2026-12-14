package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class AvsGen067 {
private AvsGen067() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Winamp 5 Picks/S_KuPeRS - Upward Current.avs|F1.1|0", new P0());
m.put("Winamp 5 Picks/S_KuPeRS - Upward Current.avs|F1.1|1", new P1());
m.put("Winamp 5 Picks/S_KuPeRS - Upward Current.avs|F1.1|2", new P2());
m.put("Winamp 5 Picks/S_KuPeRS - Upward Current.avs|F1.1|3", new P3());
m.put("Winamp 5 Picks/S_KuPeRS - Upward Current.avs|F1.2|0", new P4());
m.put("Winamp 5 Picks/S_KuPeRS - Upward Current.avs|F1.2|1", new P5());
m.put("Winamp 5 Picks/S_KuPeRS - Upward Current.avs|F1.2|2", new P6());
m.put("Winamp 5 Picks/S_KuPeRS - Upward Current.avs|F1.2|3", new P7());
m.put("Winamp 5 Picks/S_KuPeRS - Upward Current.avs|F1.3|0", new P8());
m.put("Winamp 5 Picks/S_KuPeRS - Upward Current.avs|F1.3|1", new P9());
m.put("Winamp 5 Picks/S_KuPeRS - Upward Current.avs|F1.3|2", new P10());
m.put("Winamp 5 Picks/S_KuPeRS - Upward Current.avs|F1.3|3", new P11());
m.put("Winamp 5 Picks/S_KuPeRS - Upward Current.avs|F1.4|0", new P12());
m.put("Winamp 5 Picks/S_KuPeRS - Upward Current.avs|F1.4|1", new P13());
m.put("Winamp 5 Picks/S_KuPeRS - Upward Current.avs|F1.4|2", new P14());
m.put("Winamp 5 Picks/S_KuPeRS - Upward Current.avs|F1.4|3", new P15());
m.put("Winamp 5 Picks/S_KuPeRS - Upward Current.avs|F1.7|0", new P16());
m.put("Winamp 5 Picks/S_KuPeRS - Upward Current.avs|F1.7|1", new P17());
m.put("Winamp 5 Picks/S_KuPeRS - Upward Current.avs|F1.7|2", new P18());
m.put("Winamp 5 Picks/S_KuPeRS - Upward Current.avs|F3|0", new P19());
m.put("Winamp 5 Picks/S_KuPeRS - Upward Current.avs|F3|1", new P20());
m.put("Winamp 5 Picks/S_KuPeRS - Upward Current.avs|F3|2", new P21());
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("i");
_s1 = ctx.slotFor("x");
_s2 = ctx.slotFor("v");
_s3 = ctx.slotFor("y");
_s4 = ctx.slotFor("rm");
_s5 = ctx.slotFor("t");
_s6 = ctx.slotFor("red");
_s7 = ctx.slotFor("blue");
_s8 = ctx.slotFor("green");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((((ctx.values[_s0])) * (2.0f))) - (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((0.99f) - ((((Math.abs((ctx.values[_s2])))) * (0.1f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((((((float) Math.sin((((((ctx.values[_s0])) * ((ctx.values[_s4])))) + ((ctx.values[_s5])))))) * (0.5f))) + (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((((((float) Math.sin((((((ctx.values[_s0])) * (8.0f))) + ((((ctx.values[_s5])) * (0.45f))))))) * (0.5f))) + (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((((((float) Math.sin((((((ctx.values[_s0])) * (16.0f))) + ((((ctx.values[_s5])) * (2.03f))))))) * (0.5f))) + (0.5f)))));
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
_s0 = ctx.slotFor("rm");
_s1 = ctx.slotFor("rmc");
_s2 = ctx.slotFor("t");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((((ctx.values[_s0])) * (0.9f))) + ((((ctx.values[_s1])) * (0.1f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) + (0.05f)))));
}
}
public static final class P2 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("rmc");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((((_t0 = (3.0f)) != 0f ? ((EelRuntime.rand(ctx, 20.0f))) / _t0 : 0f)) + (1.0f)))));
}
}
public static final class P3 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("h");
_s1 = ctx.slotFor("n");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((_t0 = (2.0f)) != 0f ? ((ctx.values[_s0])) / _t0 : 0f))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("i");
_s1 = ctx.slotFor("x");
_s2 = ctx.slotFor("v");
_s3 = ctx.slotFor("y");
_s4 = ctx.slotFor("rm");
_s5 = ctx.slotFor("t");
_s6 = ctx.slotFor("blue");
_s7 = ctx.slotFor("red");
_s8 = ctx.slotFor("green");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((((ctx.values[_s0])) * (2.0f))) - (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((0.99f) + ((((Math.abs((ctx.values[_s2])))) * (0.1f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((((((float) Math.sin((((((ctx.values[_s0])) * ((ctx.values[_s4])))) + ((ctx.values[_s5])))))) * (0.5f))) + (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((((((float) Math.sin((((((ctx.values[_s0])) * (4.0f))) + ((((ctx.values[_s5])) * (0.45f))))))) * (0.5f))) + (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((((((float) Math.sin((((((ctx.values[_s0])) * (16.0f))) + ((((ctx.values[_s5])) * (2.03f))))))) * (0.5f))) + (0.5f)))));
}
}
public static final class P5 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("rm");
_s1 = ctx.slotFor("rmc");
_s2 = ctx.slotFor("t");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((((ctx.values[_s0])) * (0.9f))) + ((((ctx.values[_s1])) * (0.1f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) + (0.05f)))));
}
}
public static final class P6 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("rmc");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((((_t0 = (3.0f)) != 0f ? ((EelRuntime.rand(ctx, 20.0f))) / _t0 : 0f)) + (1.0f)))));
}
}
public static final class P7 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("h");
_s1 = ctx.slotFor("n");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((_t0 = (2.0f)) != 0f ? ((ctx.values[_s0])) / _t0 : 0f))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("i");
_s1 = ctx.slotFor("y");
_s2 = ctx.slotFor("v");
_s3 = ctx.slotFor("x");
_s4 = ctx.slotFor("rm");
_s5 = ctx.slotFor("t");
_s6 = ctx.slotFor("red");
_s7 = ctx.slotFor("blue");
_s8 = ctx.slotFor("green");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((((ctx.values[_s0])) * (2.0f))) - (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((0.99f) - ((((Math.abs((ctx.values[_s2])))) * (0.1f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((((((float) Math.sin((((((ctx.values[_s0])) * ((ctx.values[_s4])))) + ((ctx.values[_s5])))))) * (0.5f))) + (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((((((float) Math.sin((((((ctx.values[_s0])) * (21.0f))) + ((((ctx.values[_s5])) * (0.45f))))))) * (0.5f))) + (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((((((float) Math.sin((((((ctx.values[_s0])) * (16.0f))) + ((((ctx.values[_s5])) * (2.03f))))))) * (0.5f))) + (0.5f)))));
}
}
public static final class P9 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("rm");
_s1 = ctx.slotFor("rmc");
_s2 = ctx.slotFor("t");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((((ctx.values[_s0])) * (0.9f))) + ((((ctx.values[_s1])) * (0.1f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) + (0.05f)))));
}
}
public static final class P10 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("rmc");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((((_t0 = (3.0f)) != 0f ? ((EelRuntime.rand(ctx, 20.0f))) / _t0 : 0f)) + (1.0f)))));
}
}
public static final class P11 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("h");
_s1 = ctx.slotFor("n");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((_t0 = (2.0f)) != 0f ? ((ctx.values[_s0])) / _t0 : 0f))));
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
_s0 = ctx.slotFor("i");
_s1 = ctx.slotFor("y");
_s2 = ctx.slotFor("v");
_s3 = ctx.slotFor("x");
_s4 = ctx.slotFor("rm");
_s5 = ctx.slotFor("t");
_s6 = ctx.slotFor("red");
_s7 = ctx.slotFor("blue");
_s8 = ctx.slotFor("green");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((((ctx.values[_s0])) * (2.0f))) - (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((-(0.99f))) + ((((Math.abs((ctx.values[_s2])))) * (0.1f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((((((float) Math.sin((((((ctx.values[_s0])) * ((ctx.values[_s4])))) + ((ctx.values[_s5])))))) * (0.5f))) + (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((((((float) Math.sin((((((ctx.values[_s0])) * (17.0f))) + ((((ctx.values[_s5])) * (0.45f))))))) * (0.5f))) + (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((((((float) Math.sin((((((ctx.values[_s0])) * (16.0f))) + ((((ctx.values[_s5])) * (2.03f))))))) * (0.5f))) + (0.5f)))));
}
}
public static final class P13 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("rm");
_s1 = ctx.slotFor("rmc");
_s2 = ctx.slotFor("t");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((((ctx.values[_s0])) * (0.9f))) + ((((ctx.values[_s1])) * (0.1f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) + (0.05f)))));
}
}
public static final class P14 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("rmc");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((((_t0 = (3.0f)) != 0f ? ((EelRuntime.rand(ctx, 20.0f))) / _t0 : 0f)) + (1.0f)))));
}
}
public static final class P15 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("h");
_s1 = ctx.slotFor("n");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((_t0 = (2.0f)) != 0f ? ((ctx.values[_s0])) / _t0 : 0f))));
}
}
public static final class P16 implements Eel.Program {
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
_s0 = ctx.slotFor("x");
_s1 = ctx.slotFor("xm");
_s2 = ctx.slotFor("y");
_s3 = ctx.slotFor("ym");
_s4 = ctx.slotFor("d");
_s5 = ctx.slotFor("r");
_s6 = ctx.slotFor("b1");
_s7 = ctx.slotFor("dm");
_s8 = ctx.slotFor("d1");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) + ((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((float) Math.sqrt(Math.max(0f, (((((ctx.values[_s0])) * ((ctx.values[_s0])))) + ((((ctx.values[_s2])) * ((ctx.values[_s2])))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((float) Math.atan2((ctx.values[_s0]), (ctx.values[_s2]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((ctx.values[_s4])) * (((1.02f) + ((((ctx.values[_s6])) * (0.02f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s5])) + (((((float) Math.sin((((((ctx.values[_s4])) * ((ctx.values[_s7])))) + ((ctx.values[_s8])))))) * (((0.05f) + ((((ctx.values[_s6])) * (0.05f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((((((float) Math.sin((ctx.values[_s5])))) * ((ctx.values[_s4])))) - ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((((float) Math.cos((ctx.values[_s5])))) * ((ctx.values[_s4])))) - ((ctx.values[_s3]))))));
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
private int _s6;
private int _s7;
private int _s8;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("d1");
_s1 = ctx.slotFor("d1r");
_s2 = ctx.slotFor("dm");
_s3 = ctx.slotFor("dmc");
_s4 = ctx.slotFor("xm");
_s5 = ctx.slotFor("xmc");
_s6 = ctx.slotFor("ym");
_s7 = ctx.slotFor("ymc");
_s8 = ctx.slotFor("b1");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((((ctx.values[_s2])) * (0.9f))) + ((((ctx.values[_s3])) * (0.1f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((((ctx.values[_s4])) * (0.9f))) + ((((ctx.values[_s5])) * (0.1f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((((ctx.values[_s6])) * (0.9f))) + ((((ctx.values[_s7])) * (0.1f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((ctx.values[_s8])) * (0.9f)))));
}
}
public static final class P18 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
private int _s4;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("d1r");
_s1 = ctx.slotFor("dmc");
_s2 = ctx.slotFor("xmc");
_s3 = ctx.slotFor("ymc");
_s4 = ctx.slotFor("b1");
}
float _t0;
float _t1;
float _t2;
float _t3;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((((_t0 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 10.0f))) / _t0 : 0f)) - (0.05f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((_t1 = (10.0f)) != 0f ? ((EelRuntime.rand(ctx, 20.0f))) / _t1 : 0f)) + (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((_t2 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 150.0f))) / _t2 : 0f)) - (0.75f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((_t3 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 150.0f))) / _t3 : 0f)) - (0.75f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", 1.0f)));
}
}
public static final class P19 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("r");
_s1 = ctx.slotFor("r1");
_s2 = ctx.slotFor("d");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) * (0.5f)))));
}
}
public static final class P20 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("r1");
_s1 = ctx.slotFor("r1r");
_s2 = ctx.slotFor("r1c");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((((ctx.values[_s1])) * (0.8f))) + ((((ctx.values[_s2])) * (0.2f)))))));
}
}
public static final class P21 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("r1c");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((((_t0 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 10.0f))) / _t0 : 0f)) - (0.05f)))));
}
}
}
