package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class AvsGen037 {
private AvsGen037() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Community Picks/el-vis - rittaufdemfeuerstrahl.avs|F1.2|0", new P0());
m.put("Community Picks/el-vis - rittaufdemfeuerstrahl.avs|F1.2|1", new P1());
m.put("Community Picks/el-vis - rittaufdemfeuerstrahl.avs|F1.2|2", new P2());
m.put("Community Picks/el-vis - rittaufdemfeuerstrahl.avs|F1.2|3", new P3());
m.put("Community Picks/el-vis - rittaufdemfeuerstrahl.avs|F1.3|0", new P4());
m.put("Community Picks/el-vis - rittaufdemfeuerstrahl.avs|F1.3|1", new P5());
m.put("Community Picks/el-vis - rittaufdemfeuerstrahl.avs|F1.3|2", new P6());
m.put("Community Picks/el-vis - rittaufdemfeuerstrahl.avs|F1.3|3", new P7());
m.put("Community Picks/el-vis - rittaufdemfeuerstrahl.avs|F1.12|0", new P8());
m.put("Community Picks/el-vis - rittaufdemfeuerstrahl.avs|F1.12|1", new P9());
m.put("Community Picks/el-vis - rittaufdemfeuerstrahl.avs|F1.12|2", new P10());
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
_s0 = ctx.slotFor("xp");
_s1 = ctx.slotFor("r");
_s2 = ctx.slotFor("i");
_s3 = ctx.slotFor("p2");
_s4 = ctx.slotFor("x");
_s5 = ctx.slotFor("yp");
_s6 = ctx.slotFor("y");
_s7 = ctx.slotFor("red");
_s8 = ctx.slotFor("blue");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((ctx.values[_s0])) + ((((((ctx.values[_s1])) * ((ctx.values[_s2])))) * (((float) Math.sin((((((ctx.values[_s3])) * ((ctx.values[_s2])))) * (30.0f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((ctx.values[_s5])) + ((((((ctx.values[_s1])) * ((ctx.values[_s2])))) * (((float) Math.cos((((((ctx.values[_s3])) * ((ctx.values[_s2])))) * (30.0f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((0.8f) - ((ctx.values[_s2]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((1.0f) - (((0.6f) * ((ctx.values[_s2]))))))));
}
}
public static final class P1 implements Eel.Program {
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
_s0 = ctx.slotFor("fry");
_s1 = ctx.slotFor("bfry");
_s2 = ctx.slotFor("frx");
_s3 = ctx.slotFor("bfrx");
_s4 = ctx.slotFor("xp");
_s5 = ctx.slotFor("yp");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) + ((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((float) Math.sin((ctx.values[_s2]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((float) Math.cos((ctx.values[_s0]))))));
}
}
public static final class P2 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
private int _s4;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("rd");
_s1 = ctx.slotFor("bl");
_s2 = ctx.slotFor("gr");
_s3 = ctx.slotFor("bfry");
_s4 = ctx.slotFor("bfrx");
}
float _t0;
float _t1;
float _t2;
float _t3;
float _t4;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((_t0 = (10.0f)) != 0f ? ((EelRuntime.rand(ctx, 10.0f))) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((_t1 = (10.0f)) != 0f ? ((EelRuntime.rand(ctx, 10.0f))) / _t1 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((_t2 = (10.0f)) != 0f ? ((EelRuntime.rand(ctx, 10.0f))) / _t2 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((_t3 = (200.0f)) != 0f ? ((EelRuntime.rand(ctx, 10.0f))) / _t3 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((_t4 = (200.0f)) != 0f ? ((EelRuntime.rand(ctx, 10.0f))) / _t4 : 0f))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("ds");
_s1 = ctx.slotFor("n");
_s2 = ctx.slotFor("r");
_s3 = ctx.slotFor("p");
_s4 = ctx.slotFor("p2");
_s5 = ctx.slotFor("p3");
_s6 = ctx.slotFor("yp");
_s7 = ctx.slotFor("r1");
}
float _t0;
float _t1;
float _t2;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((((_t0 = (1000.0f)) != 0f ? ((EelRuntime.rand(ctx, 30.0f))) / _t0 : 0f)) + (0.01f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 800.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 0.1f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", 3.1415927f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((2.0f) * ((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((_t1 = ((ctx.values[_s3]))) != 0f ? (180.0f) / _t1 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((((_t2 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 200.0f))) / _t2 : 0f)) * ((ctx.values[_s3]))))));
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
_s0 = ctx.slotFor("xp");
_s1 = ctx.slotFor("r");
_s2 = ctx.slotFor("i");
_s3 = ctx.slotFor("p2");
_s4 = ctx.slotFor("x");
_s5 = ctx.slotFor("yp");
_s6 = ctx.slotFor("y");
_s7 = ctx.slotFor("blue");
_s8 = ctx.slotFor("green");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((ctx.values[_s0])) + ((((((ctx.values[_s1])) * ((ctx.values[_s2])))) * (((float) Math.sin((((((ctx.values[_s3])) * ((ctx.values[_s2])))) * (30.0f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((ctx.values[_s5])) + ((((((ctx.values[_s1])) * ((ctx.values[_s2])))) * (((float) Math.cos((((((ctx.values[_s3])) * ((ctx.values[_s2])))) * (30.0f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((0.8f) - ((ctx.values[_s2]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((1.0f) - (((0.6f) * ((ctx.values[_s2]))))))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("fry");
_s1 = ctx.slotFor("bfry");
_s2 = ctx.slotFor("frx");
_s3 = ctx.slotFor("bfrx");
_s4 = ctx.slotFor("xp");
_s5 = ctx.slotFor("yp");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) + ((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((float) Math.sin((ctx.values[_s2]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((float) Math.cos((ctx.values[_s0]))))));
}
}
public static final class P6 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
private int _s4;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("rd");
_s1 = ctx.slotFor("bl");
_s2 = ctx.slotFor("gr");
_s3 = ctx.slotFor("bfry");
_s4 = ctx.slotFor("bfrx");
}
float _t0;
float _t1;
float _t2;
float _t3;
float _t4;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((_t0 = (10.0f)) != 0f ? ((EelRuntime.rand(ctx, 10.0f))) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((_t1 = (10.0f)) != 0f ? ((EelRuntime.rand(ctx, 10.0f))) / _t1 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((_t2 = (10.0f)) != 0f ? ((EelRuntime.rand(ctx, 10.0f))) / _t2 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((_t3 = (200.0f)) != 0f ? ((EelRuntime.rand(ctx, 10.0f))) / _t3 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((_t4 = (200.0f)) != 0f ? ((EelRuntime.rand(ctx, 10.0f))) / _t4 : 0f))));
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
_s0 = ctx.slotFor("ds");
_s1 = ctx.slotFor("n");
_s2 = ctx.slotFor("r");
_s3 = ctx.slotFor("p");
_s4 = ctx.slotFor("p2");
_s5 = ctx.slotFor("p3");
_s6 = ctx.slotFor("yp");
_s7 = ctx.slotFor("r1");
}
float _t0;
float _t1;
float _t2;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((((_t0 = (1000.0f)) != 0f ? ((EelRuntime.rand(ctx, 30.0f))) / _t0 : 0f)) + (0.01f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 800.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 0.1f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", 3.1415927f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((2.0f) * ((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((_t1 = ((ctx.values[_s3]))) != 0f ? (180.0f) / _t1 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((((_t2 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 200.0f))) / _t2 : 0f)) * ((ctx.values[_s3]))))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("d");
_s1 = ctx.slotFor("fr1");
_s2 = ctx.slotFor("x");
_s3 = ctx.slotFor("fr2");
_s4 = ctx.slotFor("y");
_s5 = ctx.slotFor("fr3");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) * (((1.0f) - (((((((((((float) Math.cos((ctx.values[_s1])))) * ((ctx.values[_s2])))) + (((((float) Math.sin((ctx.values[_s3])))) * ((ctx.values[_s4])))))) * (0.6f))) * ((Math.abs(((float) Math.sin((ctx.values[_s5]))))))))))))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("fr1");
_s1 = ctx.slotFor("bfr1");
_s2 = ctx.slotFor("fr2");
_s3 = ctx.slotFor("bfr2");
_s4 = ctx.slotFor("fr3");
_s5 = ctx.slotFor("bfr3");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) + ((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((ctx.values[_s4])) + ((ctx.values[_s5]))))));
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
_s0 = ctx.slotFor("bfr1");
_s1 = ctx.slotFor("bfr2");
_s2 = ctx.slotFor("bfr3");
}
float _t0;
float _t1;
float _t2;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((_t0 = (1000.0f)) != 0f ? ((EelRuntime.rand(ctx, 40.0f))) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((_t1 = (1000.0f)) != 0f ? ((EelRuntime.rand(ctx, 40.0f))) / _t1 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((_t2 = (1000.0f)) != 0f ? ((EelRuntime.rand(ctx, 40.0f))) / _t2 : 0f))));
}
}
}
