package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class AvsGen085 {
private AvsGen085() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Winamp 5 Picks/mig - Reverb - Deep Net.avs|F3.1|0", new P0());
m.put("Winamp 5 Picks/mig - Reverb - Deep Net.avs|F3.2.2|0", new P1());
m.put("Winamp 5 Picks/mig - Reverb - Deep Net.avs|F3.2.2|1", new P2());
m.put("Winamp 5 Picks/mig - Reverb - Deep Net.avs|F3.2.2|2", new P3());
m.put("Winamp 5 Picks/mig - Reverb - Deep Net.avs|F3.2.2|3", new P4());
m.put("Winamp 5 Picks/mig - Reverb - Deep Net.avs|F3.2.16|0", new P5());
m.put("Winamp 5 Picks/mig - Reverb - Deep Net.avs|F4|0", new P6());
m.put("Winamp 5 Picks/mig - Reverb - Deep Net.avs|F9.0|0", new P7());
}
public static final class P0 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("r");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((float) Math.cos((((ctx.values[_s0])) * (3.0f)))))));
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
_s0 = ctx.slotFor("i");
_s1 = ctx.slotFor("x");
_s2 = ctx.slotFor("y");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((((ctx.values[_s0])) - (0.5f))) * (2.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 0.0f)));
}
}
public static final class P2 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("f");
_s1 = ctx.slotFor("c");
_s2 = ctx.slotFor("t");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((_t0 = ((ctx.values[_s1]))) != 0f ? ((((ctx.values[_s0])) * (3.1415f))) / _t0 : 0f))));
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
_s0 = ctx.slotFor("f");
_s1 = ctx.slotFor("c");
_s2 = ctx.slotFor("zx");
_s3 = ctx.slotFor("zy");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (ctx.values[_s0]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((_t0 = (6.0f)) != 0f ? ((EelRuntime.rand(ctx, 100.0f))) % _t0 : 0f)) + (2.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((_t1 = (5.0f)) != 0f ? ((EelRuntime.rand(ctx, 100.0f))) % _t1 : 0f)) + (3.0f)))));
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
_s0 = ctx.slotFor("n");
_s1 = ctx.slotFor("c");
_s2 = ctx.slotFor("f");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 200.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 200.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 0.0f)));
}
}
public static final class P5 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("d");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) * (0.7f)))));
}
}
public static final class P6 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("d");
_s1 = ctx.slotFor("r");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) * (((1.0f) - ((((((ctx.values[_s0])) - (0.35f))) * (0.75f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((ctx.values[_s1])) + (((float) Math.sin(((((1.0f) - ((ctx.values[_s0])))) * (4.0f)))))))));
}
}
public static final class P7 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("x");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (-((ctx.values[_s0]))))));
}
}
}
