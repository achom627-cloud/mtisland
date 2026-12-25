package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class t7a {
    public static kt3 a;

    public static final pj7 a(pj7 pj7Var) {
        pj7Var.getClass();
        q34 q34Var = pj7Var.c;
        q34Var.getClass();
        q34 q34Var2 = ((s34) q34Var.a().get(0)).b;
        q34Var2.getClass();
        g34 g34VarC = q34Var2.c();
        g34VarC.getClass();
        return new pj7((pb1) g34VarC, q34Var2.b(), q34Var2);
    }

    public static fb2 b(gr1 gr1Var, xq1 xq1Var, n93 n93Var, int i) {
        if ((i & 1) != 0) {
            xq1Var = gr2.U;
        }
        jr1 jr1Var = (i & 2) != 0 ? jr1.U : jr1.X;
        xq1 xq1VarE = g69.e(gr1Var, xq1Var);
        fb2 p74Var = jr1Var == jr1.V ? new p74(xq1VarE, n93Var) : new fb2(xq1VarE, true);
        p74Var.A0(jr1Var, p74Var, n93Var);
        return p74Var;
    }

    public static final kt3 c() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.SyncDisabled", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarI = kq5.i(10.0f, 5.74f, -0.19f);
        bj5VarI.e(0.0f, -0.68f, -0.71f, -1.11f, -1.32f, -0.82f);
        bj5VarI.e(-0.19f, 0.09f, -0.36f, 0.2f, -0.54f, 0.3f);
        bj5VarI.h(9.6f, 6.49f);
        bj5VarI.e(0.24f, -0.18f, 0.4f, -0.45f, 0.4f, -0.75f);
        bj5VarI.c();
        bj5VarI.j(20.0f, 12.0f);
        bj5VarI.e(0.0f, -2.21f, -0.91f, -4.2f, -2.36f, -5.64f);
        bj5VarI.i(1.51f, -1.51f);
        bj5VarI.e(0.31f, -0.31f, 0.09f, -0.85f, -0.36f, -0.85f);
        bj5VarI.f(14.0f);
        bj5VarI.o(4.79f);
        bj5VarI.e(0.0f, 0.45f, 0.54f, 0.67f, 0.85f, 0.35f);
        bj5VarI.i(1.39f, -1.39f);
        bj5VarI.d(17.32f, 8.85f, 18.0f, 10.34f, 18.0f, 12.0f);
        bj5VarI.e(0.0f, 0.85f, -0.18f, 1.66f, -0.5f, 2.39f);
        bj5VarI.i(1.48f, 1.48f);
        bj5VarI.d(19.62f, 14.72f, 20.0f, 13.41f, 20.0f, 12.0f);
        bj5VarI.c();
        bj5VarI.j(3.57f, 4.7f);
        bj5VarI.e(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        bj5VarI.i(1.65f, 1.65f);
        bj5VarI.d(4.45f, 9.0f, 4.0f, 10.44f, 4.0f, 12.0f);
        bj5VarI.e(0.0f, 2.21f, 0.91f, 4.2f, 2.36f, 5.64f);
        bj5VarI.i(-1.51f, 1.51f);
        bj5VarI.e(-0.31f, 0.31f, -0.09f, 0.85f, 0.36f, 0.85f);
        bj5VarI.f(9.5f);
        bj5VarI.e(0.28f, 0.0f, 0.5f, -0.22f, 0.5f, -0.5f);
        bj5VarI.o(-4.29f);
        bj5VarI.e(0.0f, -0.45f, -0.54f, -0.67f, -0.85f, -0.35f);
        bj5VarI.i(-1.39f, 1.39f);
        bj5VarI.d(6.68f, 15.15f, 6.0f, 13.66f, 6.0f, 12.0f);
        bj5VarI.e(0.0f, -1.0f, 0.26f, -1.93f, 0.69f, -2.76f);
        bj5VarI.i(8.07f, 8.07f);
        bj5VarI.e(-0.01f, 0.02f, -0.01f, 0.02f, -0.01f, 0.04f);
        bj5VarI.e(-0.43f, 0.12f, -0.75f, 0.48f, -0.75f, 0.91f);
        bj5VarI.o(0.18f);
        bj5VarI.e(0.0f, 0.68f, 0.71f, 1.11f, 1.32f, 0.82f);
        bj5VarI.e(0.31f, -0.14f, 0.61f, -0.31f, 0.9f, -0.49f);
        bj5VarI.i(1.87f, 1.87f);
        bj5VarI.e(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        bj5VarI.e(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
        bj5VarI.h(4.98f, 4.7f);
        bj5VarI.e(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
        bj5VarI.c();
        jt3.a(jt3Var, bj5VarI.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }

    public static final dz6 d(gr1 gr1Var, xq1 xq1Var, jr1 jr1Var, n93 n93Var) {
        xq1 xq1VarE = g69.e(gr1Var, xq1Var);
        jr1Var.getClass();
        dz6 wa4Var = jr1Var == jr1.V ? new wa4(xq1VarE, n93Var) : new dz6(xq1VarE, true);
        wa4Var.A0(jr1Var, wa4Var, n93Var);
        return wa4Var;
    }

    public static /* synthetic */ dz6 e(gr1 gr1Var, xq1 xq1Var, jr1 jr1Var, n93 n93Var, int i) {
        if ((i & 1) != 0) {
            xq1Var = gr2.U;
        }
        if ((i & 2) != 0) {
            jr1Var = jr1.U;
        }
        return d(gr1Var, xq1Var, jr1Var, n93Var);
    }

    public static final Object f(xq1 xq1Var, n93 n93Var) throws Throwable {
        gv2 gv2VarA;
        xq1 xq1VarC;
        long jY0;
        wq1 wq1Var = sv4.W;
        zq1 zq1Var = (zq1) xq1Var.Q(wq1Var);
        gr2 gr2Var = gr2.U;
        if (zq1Var == null) {
            gv2VarA = ae7.a();
            xq1VarC = g69.c(gr2Var, xq1Var.F(gv2VarA), true);
            da2 da2Var = af2.a;
            if (xq1VarC != da2Var && xq1VarC.Q(wq1Var) == null) {
                xq1VarC = xq1VarC.F(da2Var);
            }
        } else {
            gv2VarA = (gv2) ae7.a.get();
            xq1VarC = g69.c(gr2Var, xq1Var, true);
            da2 da2Var2 = af2.a;
            if (xq1VarC != da2Var2 && xq1VarC.Q(wq1Var) == null) {
                xq1VarC = xq1VarC.F(da2Var2);
            }
        }
        s40 s40Var = new s40(xq1VarC, Thread.currentThread(), gv2VarA);
        s40Var.A0(jr1.U, s40Var, n93Var);
        gv2 gv2Var = s40Var.a0;
        if (gv2Var != null) {
            int i = gv2.Z;
            gv2Var.x0(false);
        }
        while (true) {
            if (gv2Var != null) {
                try {
                    jY0 = gv2Var.y0();
                } catch (Throwable th) {
                    if (gv2Var != null) {
                        int i2 = gv2.Z;
                        gv2Var.v0(false);
                    }
                    throw th;
                }
            } else {
                jY0 = Long.MAX_VALUE;
            }
            if (s40Var.Z()) {
                break;
            }
            LockSupport.parkNanos(s40Var, jY0);
            if (Thread.interrupted()) {
                s40Var.u(new InterruptedException());
            }
        }
        if (gv2Var != null) {
            int i3 = gv2.Z;
            gv2Var.v0(false);
        }
        Object objB = l99.b(s40Var.S());
        hi1 hi1Var = objB instanceof hi1 ? (hi1) objB : null;
        if (hi1Var == null) {
            return objB;
        }
        throw hi1Var.a;
    }

    public static final Object g(xq1 xq1Var, n93 n93Var, rp1 rp1Var) throws Throwable {
        xq1 xq1VarI = rp1Var.i();
        xq1 xq1VarF = !((Boolean) xq1Var.V(new xj1(10, (byte) 0), Boolean.FALSE)).booleanValue() ? xq1VarI.F(xq1Var) : g69.c(xq1VarI, xq1Var, false);
        u6a.c(xq1VarF);
        if (xq1VarF == xq1VarI) {
            cc6 cc6Var = new cc6(rp1Var, xq1VarF);
            return f58.B(cc6Var, true, cc6Var, n93Var);
        }
        sv4 sv4Var = sv4.W;
        if (oz3.d(xq1VarF.Q(sv4Var), xq1VarI.Q(sv4Var))) {
            cm7 cm7Var = new cm7(rp1Var, xq1VarF);
            xq1 xq1Var2 = cm7Var.Y;
            Object objE = bu9.e(xq1Var2, null);
            try {
                return f58.B(cm7Var, true, cm7Var, n93Var);
            } finally {
                bu9.c(xq1Var2, objE);
            }
        }
        ve2 ve2Var = new ve2(rp1Var, xq1VarF);
        try {
            s69.c(o6a.c(o6a.a(ve2Var, ve2Var, n93Var)), mm7.a);
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = ve2.a0;
            do {
                int i = atomicIntegerFieldUpdater.get(ve2Var);
                if (i != 0) {
                    if (i != 2) {
                        ev2.r("Already suspended");
                        return null;
                    }
                    Object objB = l99.b(ve2Var.S());
                    if (objB instanceof hi1) {
                        throw ((hi1) objB).a;
                    }
                    return objB;
                }
            } while (!atomicIntegerFieldUpdater.compareAndSet(ve2Var, 0, 1));
            return hr1.U;
        } catch (Throwable th) {
            kaa.b(ve2Var, th);
            throw null;
        }
    }
}
