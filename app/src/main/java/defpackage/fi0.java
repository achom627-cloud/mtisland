package defpackage;

import android.hardware.camera2.CaptureResult;
import android.util.Log;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class fi0 implements kh0, AutoCloseable {
    public final fz4 U;
    public final gg3 V;
    public final tp1 W;
    public final di0 X;
    public final ei0 Y;
    public final int Z;

    public fi0(fz4 fz4Var, gg3 gg3Var, tp1 tp1Var, d83 d83Var, di0 di0Var, ei0 ei0Var) {
        fz4Var.getClass();
        gg3Var.getClass();
        tp1Var.getClass();
        d83Var.getClass();
        di0Var.getClass();
        ei0Var.getClass();
        this.U = fz4Var;
        this.V = gg3Var;
        this.W = tp1Var;
        this.X = di0Var;
        this.Y = ei0Var;
        lu luVar = gi0.a;
        luVar.getClass();
        this.Z = lu.b.incrementAndGet(luVar);
    }

    public static ei1 m(fi0 fi0Var, long j, int i) {
        Object obj;
        Boolean bool = Boolean.TRUE;
        Boolean bool2 = (i & 1) != 0 ? null : bool;
        Boolean bool3 = (i & 4) != 0 ? null : bool;
        long j2 = (i & 32) != 0 ? 3000000000L : j;
        if (fi0Var.U.a()) {
            ev2.p("Cannot call unlock3A on ", fi0Var, " after close.");
            return null;
        }
        tp1 tp1Var = fi0Var.W;
        Long l = new Long(j2);
        ei1 ei1Var = tp1.g;
        gg3 gg3Var = tp1Var.a;
        ui0 ui0Var = vi0.f;
        vi0 vi0Var = tp1Var.b;
        ui0Var.getClass();
        Boolean bool4 = !ui0.a(vi0Var) ? null : bool;
        boolean zN = false;
        if (!oz3.d(bool2, bool) && !oz3.d(bool4, bool) && !oz3.d(bool3, bool)) {
            return z19.a(new h66(0, null));
        }
        if (gg3Var.b.m() == null) {
            return ei1Var;
        }
        if (oz3.d(bool4, bool)) {
            Log.d("CXCP", "unlock3A - sending a request to unlock af first.");
            Map map = tp1.f;
            map.getClass();
            fg3 fg3Var = gg3Var.b;
            fg3Var.getClass();
            if (fg3Var.m() != null) {
                zN = fg3Var.a0.N(new zf3(map));
            } else {
                ev2.r("Cannot submit parameters without an active repeating request!");
            }
            if (!zN) {
                Log.d("CXCP", "unlock3A - failed to send a request to unlock af first.");
                return ei1Var;
            }
            og3.b(tp1Var.c, null, null, null, null, null, null, null, null, Boolean.FALSE, null, 767);
        }
        boolean zD = oz3.d(bool2, bool);
        boolean zD2 = oz3.d(bool4, bool);
        boolean zD3 = oz3.d(bool3, bool);
        if (zD || zD2 || zD3) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (zD) {
                linkedHashMap.put(CaptureResult.CONTROL_AE_STATE, tp1.h);
            }
            if (zD2) {
                linkedHashMap.put(CaptureResult.CONTROL_AF_STATE, tp1.i);
            }
            if (zD3) {
                linkedHashMap.put(CaptureResult.CONTROL_AWB_STATE, tp1.j);
            }
            obj = linkedHashMap;
        } else {
            obj = lr2.U;
        }
        i66 i66Var = new i66(new wv5(11, obj), 60, l);
        me4 me4Var = tp1Var.d;
        me4Var.getClass();
        me4Var.U.add(i66Var);
        Boolean bool5 = oz3.d(bool2, bool) ? Boolean.FALSE : null;
        Boolean bool6 = oz3.d(bool3, bool) ? Boolean.FALSE : null;
        if (bool5 != null || bool6 != null) {
            Log.d("CXCP", "unlock3A - updating graph state, aeLock=" + bool5 + ", awbLock=" + bool6);
            og3.b(tp1Var.c, null, null, null, null, null, null, null, bool5, null, bool6, 383);
        }
        gg3Var.e(tp1Var.c.a());
        return i66Var.X;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        synchronized (this.X.a) {
        }
        synchronized (this.Y.a) {
        }
        this.U.b();
    }

    public final ei1 h() {
        p8 p8Var = null;
        if (this.U.a()) {
            ev2.p("Cannot call setTorchOn on ", this, " after close.");
            return null;
        }
        tp1 tp1Var = this.W;
        p8 p8Var2 = ((oz6) tp1Var.c.a.a).a;
        List list = p8.b;
        if ((p8Var2 == null || p8Var2.a != 1) && (p8Var2 == null || p8Var2.a != 0)) {
            p8Var = new p8(1);
        }
        return tp1.a(tp1Var, p8Var, null, null, new o03(2), null, null, null, 118);
    }

    public final String toString() {
        return "CameraGraph.Session-" + this.Z;
    }
}
