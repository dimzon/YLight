package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class AvsGen091 {
private AvsGen091() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Winamp 5 Picks/nixa - smell of music (skupers remix).avs|F2.1|0", new P0());
m.put("Winamp 5 Picks/nixa - smell of music (skupers remix).avs|F2.1|1", new P1());
m.put("Winamp 5 Picks/nixa - smell of music (skupers remix).avs|F2.1|2", new P2());
m.put("Winamp 5 Picks/nixa - smell of music (skupers remix).avs|F2.2|0", new P3());
m.put("Winamp 5 Picks/nixa - smell of music (skupers remix).avs|F2.2|1", new P4());
m.put("Winamp 5 Picks/nixa - smell of music (skupers remix).avs|F2.2|2", new P5());
m.put("Winamp 5 Picks/nixa - smell of music (skupers remix).avs|F2.3|0", new P6());
m.put("Winamp 5 Picks/nixa - smell of music (skupers remix).avs|F2.3|1", new P7());
m.put("Winamp 5 Picks/nixa - smell of music (skupers remix).avs|F2.3|2", new P8());
m.put("Winamp 5 Picks/nixa - smell of music (skupers remix).avs|F2.4|0", new P9());
m.put("Winamp 5 Picks/nixa - smell of music (skupers remix).avs|F2.4|1", new P10());
m.put("Winamp 5 Picks/nixa - smell of music (skupers remix).avs|F2.4|2", new P11());
m.put("Winamp 5 Picks/nixa - smell of music (skupers remix).avs|F2.5|0", new P12());
m.put("Winamp 5 Picks/nixa - smell of music (skupers remix).avs|F2.5|1", new P13());
m.put("Winamp 5 Picks/nixa - smell of music (skupers remix).avs|F2.5|2", new P14());
m.put("Winamp 5 Picks/nixa - smell of music (skupers remix).avs|F2.6|0", new P15());
m.put("Winamp 5 Picks/nixa - smell of music (skupers remix).avs|F2.6|1", new P16());
m.put("Winamp 5 Picks/nixa - smell of music (skupers remix).avs|F2.6|2", new P17());
m.put("Winamp 5 Picks/nixa - smell of music (skupers remix).avs|F2.7|0", new P18());
m.put("Winamp 5 Picks/nixa - smell of music (skupers remix).avs|F2.7|1", new P19());
m.put("Winamp 5 Picks/nixa - smell of music (skupers remix).avs|F2.7|2", new P20());
m.put("Winamp 5 Picks/nixa - smell of music (skupers remix).avs|F2.8|0", new P21());
m.put("Winamp 5 Picks/nixa - smell of music (skupers remix).avs|F2.8|1", new P22());
m.put("Winamp 5 Picks/nixa - smell of music (skupers remix).avs|F2.8|2", new P23());
m.put("Winamp 5 Picks/nixa - smell of music (skupers remix).avs|F2.9|0", new P24());
m.put("Winamp 5 Picks/nixa - smell of music (skupers remix).avs|F2.9|1", new P25());
m.put("Winamp 5 Picks/nixa - smell of music (skupers remix).avs|F2.9|2", new P26());
m.put("Winamp 5 Picks/nixa - smell of music (skupers remix).avs|F4|0", new P27());
m.put("Winamp 5 Picks/nixa - smell of music (skupers remix).avs|F4|1", new P28());
m.put("Winamp 5 Picks/nixa - smell of music (skupers remix).avs|F4|2", new P29());
m.put("Winamp 5 Picks/nixa - smell of music (skupers remix).avs|F5|0", new P30());
m.put("Winamp 5 Picks/nixa - smell of music (skupers remix).avs|F6.0|0", new P31());
m.put("Winamp 5 Picks/nixa - smell of music (skupers remix).avs|F6.0|3", new P32());
m.put("Winamp 5 Picks/nixa - smell of music (skupers remix).avs|F6.1|0", new P33());
m.put("Winamp 5 Picks/nixa - smell of music (skupers remix).avs|F8|0", new P34());
m.put("Winamp 5 Picks/nixa - smell of music (skupers remix).avs|F11|0", new P35());
m.put("Winamp 5 Picks/nixa - smell of music (skupers remix).avs|F11|1", new P36());
m.put("Winamp 5 Picks/nixa - smell of music (skupers remix).avs|F11|2", new P37());
m.put("Winamp 5 Picks/nixa - smell of music (skupers remix).avs|F12|0", new P38());
m.put("Winamp 5 Picks/nixa - smell of music (skupers remix).avs|F12|1", new P39());
m.put("Winamp 5 Picks/nixa - smell of music (skupers remix).avs|F12|2", new P40());
m.put("Winamp 5 Picks/nixa - smell of music (skupers remix).avs|F12|3", new P41());
}
public static final class P0 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("u");
_s1 = ctx.slotFor("i");
_s2 = ctx.slotFor("x");
_s3 = ctx.slotFor("y");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((EelRuntime.nz((ctx.values[_s0]))) ? 0f : 1f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((_t0 = (3.0f)) != 0f ? ((((((ctx.values[_s1])) * (2.0f))) - (1.0f))) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((_t1 = (3.0f)) != 0f ? ((((ctx.values[_s0])) != 0f ? (1.0f) : ((-(1.0f))))) / _t1 : 0f))));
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
private int _s6;
private int _s7;
private int _s8;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("rd");
_s1 = ctx.slotFor("red");
_s2 = ctx.slotFor("gr");
_s3 = ctx.slotFor("green");
_s4 = ctx.slotFor("bl");
_s5 = ctx.slotFor("blue");
_s6 = ctx.slotFor("w");
_s7 = ctx.slotFor("b");
_s8 = ctx.slotFor("n");
}
float _t0;
float _t1;
float _t2;
float _t3;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((_t0 = (255.0f)) != 0f ? ((ctx.values[_s0])) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((_t1 = (255.0f)) != 0f ? ((ctx.values[_s2])) / _t1 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((_t2 = (255.0f)) != 0f ? ((ctx.values[_s4])) / _t2 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((((_t3 = (3.0f)) != 0f ? ((ctx.values[_s6])) / _t3 : 0f)) * ((ctx.values[_s7]))))));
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
_s0 = ctx.slotFor("rd");
_s1 = ctx.slotFor("gr");
_s2 = ctx.slotFor("bl");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (EelRuntime.rand(ctx, 256.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (EelRuntime.rand(ctx, 256.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (EelRuntime.rand(ctx, 256.0f)))));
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
_s0 = ctx.slotFor("u");
_s1 = ctx.slotFor("i");
_s2 = ctx.slotFor("x");
_s3 = ctx.slotFor("y");
}
float _t0;
float _t1;
float _t2;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((EelRuntime.nz((ctx.values[_s0]))) ? 0f : 1f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((_t0 = (3.0f)) != 0f ? ((((((ctx.values[_s1])) * (2.0f))) - (1.0f))) / _t0 : 0f)) - (((_t1 = (3.0f)) != 0f ? (2.0f) / _t1 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((_t2 = (3.0f)) != 0f ? ((((ctx.values[_s0])) != 0f ? (1.0f) : ((-(1.0f))))) / _t2 : 0f))));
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
_s0 = ctx.slotFor("rd");
_s1 = ctx.slotFor("red");
_s2 = ctx.slotFor("gr");
_s3 = ctx.slotFor("green");
_s4 = ctx.slotFor("bl");
_s5 = ctx.slotFor("blue");
_s6 = ctx.slotFor("w");
_s7 = ctx.slotFor("b");
_s8 = ctx.slotFor("n");
}
float _t0;
float _t1;
float _t2;
float _t3;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((_t0 = (255.0f)) != 0f ? ((ctx.values[_s0])) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((_t1 = (255.0f)) != 0f ? ((ctx.values[_s2])) / _t1 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((_t2 = (255.0f)) != 0f ? ((ctx.values[_s4])) / _t2 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((((_t3 = (3.0f)) != 0f ? ((ctx.values[_s6])) / _t3 : 0f)) * ((ctx.values[_s7]))))));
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
_s0 = ctx.slotFor("rd");
_s1 = ctx.slotFor("gr");
_s2 = ctx.slotFor("bl");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (EelRuntime.rand(ctx, 256.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (EelRuntime.rand(ctx, 256.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (EelRuntime.rand(ctx, 256.0f)))));
}
}
public static final class P6 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("u");
_s1 = ctx.slotFor("i");
_s2 = ctx.slotFor("x");
_s3 = ctx.slotFor("y");
}
float _t0;
float _t1;
float _t2;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((EelRuntime.nz((ctx.values[_s0]))) ? 0f : 1f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((_t0 = (3.0f)) != 0f ? ((((((ctx.values[_s1])) * (2.0f))) - (1.0f))) / _t0 : 0f)) + (((_t1 = (3.0f)) != 0f ? (2.0f) / _t1 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((_t2 = (3.0f)) != 0f ? ((((ctx.values[_s0])) != 0f ? (1.0f) : ((-(1.0f))))) / _t2 : 0f))));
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
private int _s8;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("rd");
_s1 = ctx.slotFor("red");
_s2 = ctx.slotFor("gr");
_s3 = ctx.slotFor("green");
_s4 = ctx.slotFor("bl");
_s5 = ctx.slotFor("blue");
_s6 = ctx.slotFor("w");
_s7 = ctx.slotFor("b");
_s8 = ctx.slotFor("n");
}
float _t0;
float _t1;
float _t2;
float _t3;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((_t0 = (255.0f)) != 0f ? ((ctx.values[_s0])) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((_t1 = (255.0f)) != 0f ? ((ctx.values[_s2])) / _t1 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((_t2 = (255.0f)) != 0f ? ((ctx.values[_s4])) / _t2 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((((_t3 = (3.0f)) != 0f ? ((ctx.values[_s6])) / _t3 : 0f)) * ((ctx.values[_s7]))))));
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
_s0 = ctx.slotFor("rd");
_s1 = ctx.slotFor("gr");
_s2 = ctx.slotFor("bl");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (EelRuntime.rand(ctx, 256.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (EelRuntime.rand(ctx, 256.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (EelRuntime.rand(ctx, 256.0f)))));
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
_s0 = ctx.slotFor("u");
_s1 = ctx.slotFor("i");
_s2 = ctx.slotFor("x");
_s3 = ctx.slotFor("y");
}
float _t0;
float _t1;
float _t2;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((EelRuntime.nz((ctx.values[_s0]))) ? 0f : 1f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((_t0 = (3.0f)) != 0f ? ((((((ctx.values[_s1])) * (2.0f))) - (1.0f))) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((_t1 = (3.0f)) != 0f ? ((((ctx.values[_s0])) != 0f ? (1.0f) : ((-(1.0f))))) / _t1 : 0f)) + (((_t2 = (3.0f)) != 0f ? (2.0f) / _t2 : 0f))))));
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
private int _s8;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("rd");
_s1 = ctx.slotFor("red");
_s2 = ctx.slotFor("gr");
_s3 = ctx.slotFor("green");
_s4 = ctx.slotFor("bl");
_s5 = ctx.slotFor("blue");
_s6 = ctx.slotFor("w");
_s7 = ctx.slotFor("b");
_s8 = ctx.slotFor("n");
}
float _t0;
float _t1;
float _t2;
float _t3;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((_t0 = (255.0f)) != 0f ? ((ctx.values[_s0])) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((_t1 = (255.0f)) != 0f ? ((ctx.values[_s2])) / _t1 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((_t2 = (255.0f)) != 0f ? ((ctx.values[_s4])) / _t2 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((((_t3 = (3.0f)) != 0f ? ((ctx.values[_s6])) / _t3 : 0f)) * ((ctx.values[_s7]))))));
}
}
public static final class P11 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("rd");
_s1 = ctx.slotFor("gr");
_s2 = ctx.slotFor("bl");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (EelRuntime.rand(ctx, 256.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (EelRuntime.rand(ctx, 256.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (EelRuntime.rand(ctx, 256.0f)))));
}
}
public static final class P12 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("u");
_s1 = ctx.slotFor("i");
_s2 = ctx.slotFor("x");
_s3 = ctx.slotFor("y");
}
float _t0;
float _t1;
float _t2;
float _t3;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((EelRuntime.nz((ctx.values[_s0]))) ? 0f : 1f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((_t0 = (3.0f)) != 0f ? ((((((ctx.values[_s1])) * (2.0f))) - (1.0f))) / _t0 : 0f)) + (((_t1 = (3.0f)) != 0f ? (2.0f) / _t1 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((_t2 = (3.0f)) != 0f ? ((((ctx.values[_s0])) != 0f ? (1.0f) : ((-(1.0f))))) / _t2 : 0f)) + (((_t3 = (3.0f)) != 0f ? (2.0f) / _t3 : 0f))))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("rd");
_s1 = ctx.slotFor("red");
_s2 = ctx.slotFor("gr");
_s3 = ctx.slotFor("green");
_s4 = ctx.slotFor("bl");
_s5 = ctx.slotFor("blue");
_s6 = ctx.slotFor("w");
_s7 = ctx.slotFor("b");
_s8 = ctx.slotFor("n");
}
float _t0;
float _t1;
float _t2;
float _t3;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((_t0 = (255.0f)) != 0f ? ((ctx.values[_s0])) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((_t1 = (255.0f)) != 0f ? ((ctx.values[_s2])) / _t1 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((_t2 = (255.0f)) != 0f ? ((ctx.values[_s4])) / _t2 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((((_t3 = (3.0f)) != 0f ? ((ctx.values[_s6])) / _t3 : 0f)) * ((ctx.values[_s7]))))));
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
_s0 = ctx.slotFor("rd");
_s1 = ctx.slotFor("gr");
_s2 = ctx.slotFor("bl");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (EelRuntime.rand(ctx, 256.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (EelRuntime.rand(ctx, 256.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (EelRuntime.rand(ctx, 256.0f)))));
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
_s0 = ctx.slotFor("u");
_s1 = ctx.slotFor("i");
_s2 = ctx.slotFor("x");
_s3 = ctx.slotFor("y");
}
float _t0;
float _t1;
float _t2;
float _t3;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((EelRuntime.nz((ctx.values[_s0]))) ? 0f : 1f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((_t0 = (3.0f)) != 0f ? ((((((ctx.values[_s1])) * (2.0f))) - (1.0f))) / _t0 : 0f)) - (((_t1 = (3.0f)) != 0f ? (2.0f) / _t1 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((_t2 = (3.0f)) != 0f ? ((((ctx.values[_s0])) != 0f ? (1.0f) : ((-(1.0f))))) / _t2 : 0f)) + (((_t3 = (3.0f)) != 0f ? (2.0f) / _t3 : 0f))))));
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
_s0 = ctx.slotFor("rd");
_s1 = ctx.slotFor("red");
_s2 = ctx.slotFor("gr");
_s3 = ctx.slotFor("green");
_s4 = ctx.slotFor("bl");
_s5 = ctx.slotFor("blue");
_s6 = ctx.slotFor("w");
_s7 = ctx.slotFor("b");
_s8 = ctx.slotFor("n");
}
float _t0;
float _t1;
float _t2;
float _t3;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((_t0 = (255.0f)) != 0f ? ((ctx.values[_s0])) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((_t1 = (255.0f)) != 0f ? ((ctx.values[_s2])) / _t1 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((_t2 = (255.0f)) != 0f ? ((ctx.values[_s4])) / _t2 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((((_t3 = (3.0f)) != 0f ? ((ctx.values[_s6])) / _t3 : 0f)) * ((ctx.values[_s7]))))));
}
}
public static final class P17 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("rd");
_s1 = ctx.slotFor("gr");
_s2 = ctx.slotFor("bl");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (EelRuntime.rand(ctx, 256.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (EelRuntime.rand(ctx, 256.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (EelRuntime.rand(ctx, 256.0f)))));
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
_s0 = ctx.slotFor("u");
_s1 = ctx.slotFor("i");
_s2 = ctx.slotFor("x");
_s3 = ctx.slotFor("y");
}
float _t0;
float _t1;
float _t2;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((EelRuntime.nz((ctx.values[_s0]))) ? 0f : 1f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((_t0 = (3.0f)) != 0f ? ((((((ctx.values[_s1])) * (2.0f))) - (1.0f))) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((_t1 = (3.0f)) != 0f ? ((((ctx.values[_s0])) != 0f ? (1.0f) : ((-(1.0f))))) / _t1 : 0f)) - (((_t2 = (3.0f)) != 0f ? (2.0f) / _t2 : 0f))))));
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
private int _s6;
private int _s7;
private int _s8;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("rd");
_s1 = ctx.slotFor("red");
_s2 = ctx.slotFor("gr");
_s3 = ctx.slotFor("green");
_s4 = ctx.slotFor("bl");
_s5 = ctx.slotFor("blue");
_s6 = ctx.slotFor("w");
_s7 = ctx.slotFor("b");
_s8 = ctx.slotFor("n");
}
float _t0;
float _t1;
float _t2;
float _t3;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((_t0 = (255.0f)) != 0f ? ((ctx.values[_s0])) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((_t1 = (255.0f)) != 0f ? ((ctx.values[_s2])) / _t1 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((_t2 = (255.0f)) != 0f ? ((ctx.values[_s4])) / _t2 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((((_t3 = (3.0f)) != 0f ? ((ctx.values[_s6])) / _t3 : 0f)) * ((ctx.values[_s7]))))));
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
_s0 = ctx.slotFor("rd");
_s1 = ctx.slotFor("gr");
_s2 = ctx.slotFor("bl");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (EelRuntime.rand(ctx, 256.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (EelRuntime.rand(ctx, 256.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (EelRuntime.rand(ctx, 256.0f)))));
}
}
public static final class P21 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("u");
_s1 = ctx.slotFor("i");
_s2 = ctx.slotFor("x");
_s3 = ctx.slotFor("y");
}
float _t0;
float _t1;
float _t2;
float _t3;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((EelRuntime.nz((ctx.values[_s0]))) ? 0f : 1f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((_t0 = (3.0f)) != 0f ? ((((((ctx.values[_s1])) * (2.0f))) - (1.0f))) / _t0 : 0f)) - (((_t1 = (3.0f)) != 0f ? (2.0f) / _t1 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((_t2 = (3.0f)) != 0f ? ((((ctx.values[_s0])) != 0f ? (1.0f) : ((-(1.0f))))) / _t2 : 0f)) - (((_t3 = (3.0f)) != 0f ? (2.0f) / _t3 : 0f))))));
}
}
public static final class P22 implements Eel.Program {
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
_s0 = ctx.slotFor("rd");
_s1 = ctx.slotFor("red");
_s2 = ctx.slotFor("gr");
_s3 = ctx.slotFor("green");
_s4 = ctx.slotFor("bl");
_s5 = ctx.slotFor("blue");
_s6 = ctx.slotFor("w");
_s7 = ctx.slotFor("b");
_s8 = ctx.slotFor("n");
}
float _t0;
float _t1;
float _t2;
float _t3;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((_t0 = (255.0f)) != 0f ? ((ctx.values[_s0])) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((_t1 = (255.0f)) != 0f ? ((ctx.values[_s2])) / _t1 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((_t2 = (255.0f)) != 0f ? ((ctx.values[_s4])) / _t2 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((((_t3 = (3.0f)) != 0f ? ((ctx.values[_s6])) / _t3 : 0f)) * ((ctx.values[_s7]))))));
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
_s0 = ctx.slotFor("rd");
_s1 = ctx.slotFor("gr");
_s2 = ctx.slotFor("bl");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (EelRuntime.rand(ctx, 256.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (EelRuntime.rand(ctx, 256.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (EelRuntime.rand(ctx, 256.0f)))));
}
}
public static final class P24 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("u");
_s1 = ctx.slotFor("i");
_s2 = ctx.slotFor("x");
_s3 = ctx.slotFor("y");
}
float _t0;
float _t1;
float _t2;
float _t3;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((EelRuntime.nz((ctx.values[_s0]))) ? 0f : 1f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((_t0 = (3.0f)) != 0f ? ((((((ctx.values[_s1])) * (2.0f))) - (1.0f))) / _t0 : 0f)) + (((_t1 = (3.0f)) != 0f ? (2.0f) / _t1 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((_t2 = (3.0f)) != 0f ? ((((ctx.values[_s0])) != 0f ? (1.0f) : ((-(1.0f))))) / _t2 : 0f)) - (((_t3 = (3.0f)) != 0f ? (2.0f) / _t3 : 0f))))));
}
}
public static final class P25 implements Eel.Program {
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
_s0 = ctx.slotFor("rd");
_s1 = ctx.slotFor("red");
_s2 = ctx.slotFor("gr");
_s3 = ctx.slotFor("green");
_s4 = ctx.slotFor("bl");
_s5 = ctx.slotFor("blue");
_s6 = ctx.slotFor("w");
_s7 = ctx.slotFor("b");
_s8 = ctx.slotFor("n");
}
float _t0;
float _t1;
float _t2;
float _t3;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((_t0 = (255.0f)) != 0f ? ((ctx.values[_s0])) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((_t1 = (255.0f)) != 0f ? ((ctx.values[_s2])) / _t1 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((_t2 = (255.0f)) != 0f ? ((ctx.values[_s4])) / _t2 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((((_t3 = (3.0f)) != 0f ? ((ctx.values[_s6])) / _t3 : 0f)) * ((ctx.values[_s7]))))));
}
}
public static final class P26 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("rd");
_s1 = ctx.slotFor("gr");
_s2 = ctx.slotFor("bl");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (EelRuntime.rand(ctx, 256.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (EelRuntime.rand(ctx, 256.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (EelRuntime.rand(ctx, 256.0f)))));
}
}
public static final class P27 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("am");
_s1 = ctx.slotFor("alpha");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (ctx.values[_s0]))));
}
}
public static final class P28 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("am");
_s1 = ctx.slotFor("amc");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((((ctx.values[_s0])) * (0.9f))) + ((((ctx.values[_s1])) * (0.1f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((ctx.values[_s1])) * (0.9f)))));
}
}
public static final class P29 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("amc");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 2.0f)));
}
}
public static final class P30 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("d");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) * (5.0f)))));
}
}
public static final class P31 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("i");
_s1 = ctx.slotFor("y");
_s2 = ctx.slotFor("x");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((_t0 = (5.0f)) != 0f ? ((((((ctx.values[_s0])) * (2.0f))) - (1.0f))) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 0.0f)));
}
}
public static final class P32 implements Eel.Program {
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
public static final class P33 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("x");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
}
}
public static final class P34 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("y");
_s1 = ctx.slotFor("x");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + ((((EelRuntime.visBandAvg(ctx.wave, ((((_t0 = (2.0f)) != 0f ? ((ctx.values[_s1])) / _t0 : 0f)) + (0.5f)), 0.075f))) * (0.5f)))))));
}
}
public static final class P35 implements Eel.Program {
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
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((((ctx.values[_s0])) * (2.0f))) - (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 0.0f)));
}
}
public static final class P36 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("t");
_s1 = ctx.slotFor("c");
_s2 = ctx.slotFor("n");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((((2.0f) * ((ctx.values[_s1])))) * (((((ctx.values[_s0])) < (8.0f)) ? 1f : 0f)))) + (((2.0f) * (((((ctx.values[_s0])) > (7.0f)) ? 1f : 0f))))))));
}
}
public static final class P37 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("c");
_s1 = ctx.slotFor("t");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((EelRuntime.nz((ctx.values[_s0]))) ? 0f : 1f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 0.0f)));
}
}
public static final class P38 implements Eel.Program {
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
_s2 = ctx.slotFor("alpha");
_s3 = ctx.slotFor("k1");
_s4 = ctx.slotFor("k2");
_s5 = ctx.slotFor("t1");
_s6 = ctx.slotFor("r");
_s7 = ctx.slotFor("t2");
_s8 = ctx.slotFor("d");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((Math.abs((((ctx.values[_s0])) + ((((EelRuntime.visBandAvg(ctx.wave, ((((_t0 = (2.0f)) != 0f ? ((ctx.values[_s1])) / _t0 : 0f)) + (0.5f)), 0.075f))) * (0.5f))))))) * (1.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((ctx.values[_s1])) + ((((ctx.values[_s3])) * (0.7f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + ((((ctx.values[_s4])) * (0.7f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((((float) Math.atan2((ctx.values[_s1]), (-((ctx.values[_s0])))))) + ((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((float) Math.log(Math.max(1e-12f, ((((float) Math.sqrt(Math.max(0f, (((((ctx.values[_s1])) * ((ctx.values[_s1])))) + ((((ctx.values[_s0])) * ((ctx.values[_s0]))))))))) * (((1.0f) + (((float) Math.sin((ctx.values[_s7])))))))))))));
}
}
public static final class P39 implements Eel.Program {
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
_s0 = ctx.slotFor("t1");
_s1 = ctx.slotFor("t1c");
_s2 = ctx.slotFor("t2");
_s3 = ctx.slotFor("t2c");
_s4 = ctx.slotFor("k1");
_s5 = ctx.slotFor("k1c");
_s6 = ctx.slotFor("k2");
_s7 = ctx.slotFor("k2c");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((((ctx.values[_s0])) * (0.9f))) + ((((ctx.values[_s1])) * (0.1f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((((ctx.values[_s2])) * (0.9f))) + ((((ctx.values[_s3])) * (0.1f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((((ctx.values[_s4])) * (0.9f))) + ((((ctx.values[_s5])) * (0.1f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((((ctx.values[_s6])) * (0.9f))) + ((((ctx.values[_s7])) * (0.1f)))))));
}
}
public static final class P40 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
private int _s4;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("t1c");
_s1 = ctx.slotFor("pi");
_s2 = ctx.slotFor("t2c");
_s3 = ctx.slotFor("k1c");
_s4 = ctx.slotFor("k2c");
}
float _t0;
float _t1;
float _t2;
float _t3;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((((((EelRuntime.rand(ctx, 100.0f))) > (50.0f)) ? 1f : 0f)) != 0f ? ((ctx.values[_s0])) : (((_t0 = (100.0f)) != 0f ? ((((ctx.values[_s1])) * ((EelRuntime.rand(ctx, 200.0f))))) / _t0 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((((EelRuntime.rand(ctx, 100.0f))) > (50.0f)) ? 1f : 0f)) != 0f ? ((ctx.values[_s2])) : (((_t1 = (100.0f)) != 0f ? ((((ctx.values[_s1])) * ((EelRuntime.rand(ctx, 200.0f))))) / _t1 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((((EelRuntime.rand(ctx, 100.0f))) > (50.0f)) ? 1f : 0f)) != 0f ? ((ctx.values[_s3])) : (((((_t2 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 200.0f))) / _t2 : 0f)) - (1.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((((EelRuntime.rand(ctx, 100.0f))) > (50.0f)) ? 1f : 0f)) != 0f ? ((ctx.values[_s4])) : (((((_t3 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 200.0f))) / _t3 : 0f)) - (1.0f)))))));
}
}
public static final class P41 implements Eel.Program {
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
