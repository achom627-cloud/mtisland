package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class i69 {
    public static kt3 a;

    public static final void a(boolean z, int i, ij1 ij1Var, ra3 ra3Var, int i2) {
        int i3;
        Object vn1Var;
        lj ljVar;
        ra3Var.c0(-377688993);
        int i4 = (ra3Var.g(z) ? 4 : 2) | i2 | 48;
        int i5 = 1;
        if (ra3Var.R(i4 & 1, (i4 & 147) != 146)) {
            Object objO = ra3Var.O();
            Object obj = wk1.a;
            if (objO == obj) {
                objO = a5a.k(Boolean.valueOf(z));
                ra3Var.k0(objO);
            }
            oy4 oy4Var = (oy4) objO;
            Object objO2 = ra3Var.O();
            if (objO2 == obj) {
                objO2 = pk4.a(z ? 1.0f : 0.0f);
                ra3Var.k0(objO2);
            }
            lj ljVar2 = (lj) objO2;
            Boolean boolValueOf = Boolean.valueOf(z);
            boolean zH = ((i4 & 14) == 4) | ra3Var.h(ljVar2);
            Object objO3 = ra3Var.O();
            if (zH || objO3 == obj) {
                ljVar = ljVar2;
                vn1Var = new vn1(z, ljVar, oy4Var, null, 0);
                ra3Var.k0(vn1Var);
            } else {
                vn1Var = objO3;
                ljVar = ljVar2;
            }
            f79.c((n93) vn1Var, ra3Var, boolValueOf);
            if (((Boolean) oy4Var.getValue()).booleanValue()) {
                ra3Var.a0(1082374707);
                xz2 xz2Var = nt6.c;
                boolean zH2 = ra3Var.h(ljVar);
                Object objO4 = ra3Var.O();
                if (zH2 || objO4 == obj) {
                    objO4 = new wq(ljVar, i5);
                    ra3Var.k0(objO4);
                }
                lu4 lu4VarB = j89.b(xz2Var, (z83) objO4);
                sn4 sn4VarD = o70.d(ro3.V, false);
                int iHashCode = Long.hashCode(ra3Var.T);
                qk5 qk5VarL = ra3Var.l();
                lu4 lu4VarD = x29.d(ra3Var, lu4VarB);
                qk1.h.getClass();
                ra3Var.e0();
                if (ra3Var.S) {
                    ra3Var.k(u64.M0);
                } else {
                    ra3Var.n0();
                }
                t58.e(m7a.a0, ra3Var, sn4VarD);
                t58.e(m7a.Z, ra3Var, qk5VarL);
                t58.e(m7a.b0, ra3Var, Integer.valueOf(iHashCode));
                t58.d(ra3Var);
                t58.e(m7a.Y, ra3Var, lu4VarD);
                ij1Var.k(ra3Var, 6);
                ra3Var.p(true);
                ra3Var.p(false);
            } else {
                ra3Var.a0(1082543843);
                ra3Var.p(false);
            }
            i3 = 120;
        } else {
            ra3Var.U();
            i3 = i;
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new tq(z, i3, ij1Var, i2, 1);
        }
    }

    public static final kt3 b() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.Notifications", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarI = j33.i(12.0f, 22.0f);
        bj5VarI.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        bj5VarI.g(-4.0f);
        bj5VarI.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        kq5.u(bj5VarI, 18.0f, 16.0f, -5.0f);
        bj5VarI.e(0.0f, -3.07f, -1.63f, -5.64f, -4.5f, -6.32f);
        bj5VarI.h(13.5f, 4.0f);
        bj5VarI.e(0.0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f);
        bj5VarI.m(-1.5f, 0.67f, -1.5f, 1.5f);
        bj5VarI.o(0.68f);
        bj5VarI.d(7.64f, 5.36f, 6.0f, 7.92f, 6.0f, 11.0f);
        bj5VarI.o(5.0f);
        bj5VarI.i(-2.0f, 2.0f);
        bj5VarI.o(1.0f);
        bj5VarI.g(16.0f);
        bj5VarI.o(-1.0f);
        bj5VarI.i(-2.0f, -2.0f);
        bj5VarI.c();
        bj5VarI.j(16.0f, 17.0f);
        bj5VarI.h(8.0f, 17.0f);
        bj5VarI.o(-6.0f);
        bj5VarI.e(0.0f, -2.48f, 1.51f, -4.5f, 4.0f, -4.5f);
        bj5VarI.m(4.0f, 2.02f, 4.0f, 4.5f);
        bj5VarI.o(6.0f);
        bj5VarI.c();
        jt3.a(jt3Var, bj5VarI.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }

    public static final void c(xq1 xq1Var, Throwable th) {
        Throwable runtimeException;
        Iterator it = br1.a.iterator();
        while (it.hasNext()) {
            try {
                ((ar1) it.next()).R(xq1Var, th);
            } catch (Throwable th2) {
                if (th == th2) {
                    runtimeException = th;
                } else {
                    runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                    fv9.a(runtimeException, th);
                }
                Thread threadCurrentThread = Thread.currentThread();
                threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, runtimeException);
            }
        }
        try {
            fv9.a(th, new bd2(xq1Var));
        } catch (Throwable unused) {
        }
        Thread threadCurrentThread2 = Thread.currentThread();
        try {
            threadCurrentThread2.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread2, th);
        } catch (Throwable unused2) {
        }
    }

    public static final o78 d(Object obj, Object obj2) {
        o78 o78VarA = (o78) obj;
        o78 o78Var = (o78) obj2;
        if (!o78Var.isEmpty()) {
            if (!o78VarA.U) {
                o78VarA = o78VarA.a();
            }
            o78VarA.d();
            if (!o78Var.isEmpty()) {
                o78VarA.putAll(o78Var);
            }
        }
        return o78VarA;
    }
}
