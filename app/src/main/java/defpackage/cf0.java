package defpackage;

import android.os.SystemClock;
import android.util.Log;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class cf0 {
    public Map A;
    public dz6 B;
    public t04 C;
    public t04 D;
    public final gr1 a;
    public final he7 b;
    public final h27 c;
    public final uh0 d;
    public final gg3 e;
    public final h57 f;
    public final kf0 g;
    public final h11 h;
    public final kf1 i;
    public final yx5 j;
    public final wk0 k;
    public final dg0 l;
    public final o77 m;
    public final ai0 n;
    public final re0 o;
    public final t17 p;
    public final Object q;
    public boolean r;
    public w9a s;
    public qk0 t;
    public ph0 u;
    public kf7 v;
    public dz6 w;
    public final ei1 x;
    public cv7 y;
    public m11 z;

    public cf0(gr1 gr1Var, he7 he7Var, h27 h27Var, uh0 uh0Var, gg3 gg3Var, h57 h57Var, kf0 kf0Var, h11 h11Var, kf1 kf1Var, yx5 yx5Var, wk0 wk0Var, dg0 dg0Var, o77 o77Var, ai0 ai0Var, re0 re0Var, t17 t17Var, xl1 xl1Var) {
        gr1Var.getClass();
        he7Var.getClass();
        h27Var.getClass();
        uh0Var.getClass();
        kf0Var.getClass();
        h11Var.getClass();
        yx5Var.getClass();
        wk0Var.getClass();
        dg0Var.getClass();
        o77Var.getClass();
        xl1Var.getClass();
        this.a = gr1Var;
        this.b = he7Var;
        this.c = h27Var;
        this.d = uh0Var;
        this.e = gg3Var;
        this.f = h57Var;
        this.g = kf0Var;
        this.h = h11Var;
        this.i = kf1Var;
        this.j = yx5Var;
        this.k = wk0Var;
        this.l = dg0Var;
        this.m = o77Var;
        this.n = ai0Var;
        this.o = re0Var;
        this.p = t17Var;
        this.q = new Object();
        this.r = true;
        this.s = ih0.g;
        this.t = new ok0(uh0Var.a);
        this.x = new ei1();
        rp1 rp1Var = null;
        this.C = t7a.e(gr1Var, null, null, new af0(this, rp1Var, 0), 3);
        this.D = t7a.e(gr1Var, null, null, new af0(this, rp1Var, 1), 3);
    }

    public static final void a(cf0 cf0Var, qk0 qk0Var) {
        Log.d("CXCP", cf0Var + " (" + ((Object) ii0.b(cf0Var.d.a)) + ") camera status changed: " + qk0Var);
        synchronized (cf0Var.q) {
            try {
                if (cf0Var.e()) {
                    return;
                }
                if ((qk0Var instanceof mk0) || (qk0Var instanceof ok0)) {
                    cf0Var.t = qk0Var;
                } else if (qk0Var instanceof nk0) {
                    cf0Var.m.getClass();
                    cf0Var.v = new kf7(SystemClock.elapsedRealtimeNanos());
                }
                cf0Var.g();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static final void b(cf0 cf0Var) {
        if (cf0Var.e()) {
            Log.w("CXCP", "Ignoring stop(): " + cf0Var + " is already closed");
            return;
        }
        w9a w9aVar = cf0Var.s;
        ih0 ih0Var = ih0.h;
        if (w9aVar.equals(ih0Var) || cf0Var.s.equals(ih0.g)) {
            Log.w("CXCP", "Ignoring stop(): " + cf0Var + " already stopping or stopped");
            return;
        }
        cv7 cv7Var = cf0Var.y;
        m11 m11Var = cf0Var.z;
        cf0Var.y = null;
        cf0Var.z = null;
        cf0Var.s = ih0Var;
        Log.d("CXCP", "Stopping " + cf0Var);
        cf0Var.d(m11Var, cv7Var);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(sp1 sp1Var) {
        bf0 bf0Var;
        if (sp1Var instanceof bf0) {
            bf0Var = (bf0) sp1Var;
            int i = bf0Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                bf0Var.Z = i - Integer.MIN_VALUE;
            } else {
                bf0Var = new bf0(this, sp1Var);
            }
        } else {
            bf0Var = new bf0(this, sp1Var);
        }
        Object obj = bf0Var.X;
        hr1 hr1Var = hr1.U;
        int i2 = bf0Var.Z;
        if (i2 == 0) {
            fy9.e(obj);
            Log.d("CXCP", this + "#awaitClosed");
            synchronized (this.q) {
                if (this.s.equals(ih0.b)) {
                    Log.d("CXCP", this + "#awaitClosed: Controller is already closed.");
                    return Boolean.TRUE;
                }
                if (!this.s.equals(ih0.c)) {
                    Log.w("CXCP", this + "#awaitClosed: Controller isn't closing!");
                    return Boolean.FALSE;
                }
                ei1 ei1Var = this.x;
                bf0Var.Z = 1;
                if (ei1Var.k(bf0Var) == hr1Var) {
                    return hr1Var;
                }
            }
        } else {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fy9.e(obj);
        }
        return Boolean.TRUE;
    }

    public final void d(m11 m11Var, cv7 cv7Var) {
        dz6 dz6VarE = t7a.e(this.a, null, null, new p5(m11Var, cv7Var, null, 24), 3);
        if (this.s.equals(ih0.c)) {
            dz6VarE.b0(new ye0(this, 0));
        }
    }

    public final boolean e() {
        return this.s.equals(ih0.c) || this.s.equals(ih0.b);
    }

    public final void f() {
        if (e()) {
            Log.i("CXCP", "Ignoring start(): " + this + " is already closed");
            return;
        }
        w9a w9aVar = this.s;
        ih0 ih0Var = ih0.f;
        if (w9aVar.equals(ih0Var)) {
            Log.w("CXCP", "Ignoring start(): " + this + " is already started");
            return;
        }
        rp1 rp1Var = null;
        this.u = null;
        uh0 uh0Var = this.d;
        String str = uh0Var.a;
        List listM0 = df1.m0(wm6.c(wm6.g(new ii0(str)), new ii0(str)));
        ye0 ye0Var = new ye0(this, 1);
        yx5 yx5Var = this.j;
        yx5Var.getClass();
        str.getClass();
        gr1 gr1Var = yx5Var.d;
        gg3 gg3Var = this.e;
        cv7 cv7Var = new cv7(str, gg3Var, gr1Var);
        if (((o90) yx5Var.e.e).c(new b56(cv7Var, listM0, gg3Var, ye0Var)) instanceof b91) {
            Log.e("CXCP", "Camera open request failed for " + ((Object) ii0.b(str)) + '!');
            gg3Var.a(new kg3(12, false));
            cv7Var = null;
        }
        if (cv7Var == null) {
            Log.e("CXCP", "Failed to start " + this + ": Open request submission failed");
            return;
        }
        if (this.y != null) {
            ev2.r("Check failed.");
            return;
        }
        if (this.z != null) {
            ev2.r("Check failed.");
            return;
        }
        this.y = cv7Var;
        m11 m11Var = new m11(gg3Var, this.h, this.i, this.k, this.m, uh0Var.o, null, this.p, this.c, this.b, this.a);
        this.z = m11Var;
        Map map = this.A;
        if (map != null) {
            m11Var.e(map);
        }
        this.s = ih0Var;
        Log.d("CXCP", "Started " + this);
        dz6 dz6Var = this.B;
        if (dz6Var != null) {
            dz6Var.m(null);
        }
        this.B = t7a.e(this.a, null, null, new af0(this, rp1Var, 2), 3);
    }

    /* JADX WARN: Code duplicated, block: B:40:0x007a  */
    /* JADX WARN: Code duplicated, block: B:42:0x007e  */
    /* JADX WARN: Code duplicated, block: B:45:0x0086  */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x006f, code lost:
    
        if (r3.a != 8) goto L38;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void g() {
        /*
            Method dump skipped, instruction units count: 226
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cf0.g():void");
    }

    public final String toString() {
        return "Camera2CameraController(" + this.n + ')';
    }
}
