package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class AvsGen087 {
private AvsGen087() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Winamp 5 Picks/mig - Spintronics - Backspin.avs|F0.9|0", new P0());
m.put("Winamp 5 Picks/mig - Spintronics - Backspin.avs|F2|0", new P1());
m.put("Winamp 5 Picks/mig - Spintronics - Backspin.avs|F3|0", new P2());
m.put("Winamp 5 Picks/mig - Spintronics - Backspin.avs|F4|0", new P3());
m.put("Winamp 5 Picks/mig - Spintronics - Backspin.avs|F4|1", new P4());
m.put("Winamp 5 Picks/mig - Spintronics - Backspin.avs|F4|2", new P5());
m.put("Winamp 5 Picks/mig - Spintronics - Backspin.avs|F4|3", new P6());
m.put("Winamp 5 Picks/mig - Spintronics - Backspin.avs|F5.0|0", new P7());
m.put("Winamp 5 Picks/mig - Spintronics - Backspin.avs|F5.0|1", new P8());
m.put("Winamp 5 Picks/mig - Spintronics - Backspin.avs|F5.0|2", new P9());
m.put("Winamp 5 Picks/mig - Spintronics - Backspin.avs|F5.0|3", new P10());
m.put("Winamp 5 Picks/mig - Spintronics - Backspin.avs|F6.0|0", new P11());
m.put("Winamp 5 Picks/mig - Spintronics - Backspin.avs|F6.0|1", new P12());
m.put("Winamp 5 Picks/mig - Spintronics - Backspin.avs|F6.0|2", new P13());
m.put("Winamp 5 Picks/mig - Spintronics - Backspin.avs|F6.0|3", new P14());
m.put("Winamp 5 Picks/mig - Spintronics - Backspin.avs|F7.0|0", new P15());
m.put("Winamp 5 Picks/mig - Spintronics - Backspin.avs|F7.0|1", new P16());
m.put("Winamp 5 Picks/mig - Spintronics - Backspin.avs|F7.0|2", new P17());
m.put("Winamp 5 Picks/mig - Spintronics - Backspin.avs|F7.0|3", new P18());
m.put("Winamp 5 Picks/mig - Spintronics - Backspin.avs|F9|0", new P19());
}
public static final class P0 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("d");
_s1 = ctx.slotFor("r");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) * (1.15f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((ctx.values[_s1])) + (0.1f)))));
}
}
public static final class P1 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("d");
_s1 = ctx.slotFor("r");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (ctx.values[_s0]))));
}
}
public static final class P2 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("x");
_s1 = ctx.slotFor("y");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) * (1.75f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((ctx.values[_s1])) * (0.8f)))));
}
}
public static final class P3 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("r");
_s1 = ctx.slotFor("dt");
_s2 = ctx.slotFor("d");
_s3 = ctx.slotFor("ct");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) - ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) * ((ctx.values[_s3]))))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("f");
_s1 = ctx.slotFor("c");
_s2 = ctx.slotFor("t");
_s3 = ctx.slotFor("m");
_s4 = ctx.slotFor("dt");
_s5 = ctx.slotFor("ct");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((_t0 = ((ctx.values[_s1]))) != 0f ? ((((((ctx.values[_s0])) * (2.0f))) * (3.1415f))) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((float) Math.sin((ctx.values[_s2])))) * ((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((((1.0f) - (((((float) Math.sin((ctx.values[_s2])))) * (0.05f))))) - (0.35f)))));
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
_s0 = ctx.slotFor("f");
_s1 = ctx.slotFor("c");
_s2 = ctx.slotFor("m");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (ctx.values[_s0]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((((EelRuntime.rand(ctx, 100.0f))) * (0.02f))) + (1.0f)))));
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
_s0 = ctx.slotFor("c");
_s1 = ctx.slotFor("f");
_s2 = ctx.slotFor("m");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 200.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 1.5f)));
}
}
public static final class P7 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("r");
_s1 = ctx.slotFor("dt");
_s2 = ctx.slotFor("d");
_s3 = ctx.slotFor("ct");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) - ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) * ((ctx.values[_s3]))))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("f");
_s1 = ctx.slotFor("c");
_s2 = ctx.slotFor("t");
_s3 = ctx.slotFor("m");
_s4 = ctx.slotFor("dt");
_s5 = ctx.slotFor("n");
_s6 = ctx.slotFor("ct");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((_t0 = ((ctx.values[_s1]))) != 0f ? ((((((ctx.values[_s0])) * (2.0f))) * (3.1415f))) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((float) Math.sin((ctx.values[_s2])))) * ((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((1.0f) - (((((float) Math.cos((ctx.values[_s2])))) * ((ctx.values[_s5]))))))));
}
}
public static final class P9 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("f");
_s1 = ctx.slotFor("c");
_s2 = ctx.slotFor("m");
_s3 = ctx.slotFor("n");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (ctx.values[_s0]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((((EelRuntime.rand(ctx, 100.0f))) * (0.02f))) + (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((((EelRuntime.rand(ctx, 100.0f))) * (0.0025f))) + (0.25f)))));
}
}
public static final class P10 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("c");
_s1 = ctx.slotFor("f");
_s2 = ctx.slotFor("m");
_s3 = ctx.slotFor("n");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 200.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 1.5f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", 0.5f)));
}
}
public static final class P11 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("r");
_s1 = ctx.slotFor("dt");
_s2 = ctx.slotFor("d");
_s3 = ctx.slotFor("ct");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) * ((ctx.values[_s3]))))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("f");
_s1 = ctx.slotFor("c");
_s2 = ctx.slotFor("t");
_s3 = ctx.slotFor("m");
_s4 = ctx.slotFor("dt");
_s5 = ctx.slotFor("n");
_s6 = ctx.slotFor("ct");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((_t0 = ((ctx.values[_s1]))) != 0f ? ((((((ctx.values[_s0])) * (2.0f))) * (3.1415f))) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((float) Math.sin((ctx.values[_s2])))) * ((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((1.0f) - (((((float) Math.cos((((ctx.values[_s2])) + (3.1415f))))) * ((ctx.values[_s5]))))))));
}
}
public static final class P13 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("f");
_s1 = ctx.slotFor("c");
_s2 = ctx.slotFor("m");
_s3 = ctx.slotFor("n");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (ctx.values[_s0]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((((EelRuntime.rand(ctx, 100.0f))) * (0.02f))) + (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((((EelRuntime.rand(ctx, 100.0f))) * (0.0025f))) + (0.25f)))));
}
}
public static final class P14 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("c");
_s1 = ctx.slotFor("f");
_s2 = ctx.slotFor("m");
_s3 = ctx.slotFor("n");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 200.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 1.5f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", 0.5f)));
}
}
public static final class P15 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("r");
_s1 = ctx.slotFor("dt");
_s2 = ctx.slotFor("d");
_s3 = ctx.slotFor("ct");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) * ((ctx.values[_s3]))))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("f");
_s1 = ctx.slotFor("c");
_s2 = ctx.slotFor("t");
_s3 = ctx.slotFor("m");
_s4 = ctx.slotFor("dt");
_s5 = ctx.slotFor("n");
_s6 = ctx.slotFor("ct");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((_t0 = ((ctx.values[_s1]))) != 0f ? ((((((ctx.values[_s0])) * (2.0f))) * (3.1415f))) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((float) Math.sin((ctx.values[_s2])))) * ((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((1.0f) - (((((float) Math.sin((ctx.values[_s2])))) * ((ctx.values[_s5]))))))));
}
}
public static final class P17 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("f");
_s1 = ctx.slotFor("c");
_s2 = ctx.slotFor("m");
_s3 = ctx.slotFor("n");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (ctx.values[_s0]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((((EelRuntime.rand(ctx, 100.0f))) * (0.02f))) + (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((((EelRuntime.rand(ctx, 100.0f))) * (0.005f))) + (0.25f)))));
}
}
public static final class P18 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("c");
_s1 = ctx.slotFor("f");
_s2 = ctx.slotFor("m");
_s3 = ctx.slotFor("n");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 200.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 1.5f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", 0.5f)));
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
_s0 = ctx.slotFor("red");
_s1 = ctx.slotFor("green");
_s2 = ctx.slotFor("blue");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((((Math.min(1.0f, (((ctx.values[_s0])) * (2.0f))))) - ((ctx.values[_s0])))) * (2.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((((Math.min(1.0f, (((ctx.values[_s0])) * (2.0f))))) - ((ctx.values[_s0])))) * (2.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (ctx.values[_s0]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (ctx.values[_s0]))));
}
}
}
