package defpackage;

import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class cba {
    public static final /* synthetic */ int a = 0;
    public static int b = 3;

    public static final void a(long j, ij1 ij1Var, ij1 ij1Var2, ra3 ra3Var, int i) {
        ra3Var.c0(1171547278);
        int i2 = (ra3Var.e(j) ? 4 : 2) | i;
        if (ra3Var.R(i2 & 1, (i2 & 147) != 146)) {
            dc2 dc2Var = (dc2) ra3Var.j(ol1.h);
            int iC = (int) dc2Var.C(fh2.b(j));
            int iC2 = (int) dc2Var.C(fh2.a(j));
            boolean zD = ra3Var.d(iC) | ra3Var.d(iC2);
            Object objO = ra3Var.O();
            if (zD || objO == wk1.a) {
                objO = new xe7(iC, iC2);
                ra3Var.k0(objO);
            }
            sn4 sn4Var = (sn4) objO;
            int iHashCode = Long.hashCode(ra3Var.T);
            qk5 qk5VarL = ra3Var.l();
            lu4 lu4VarD = x29.d(ra3Var, iu4.b);
            qk1.h.getClass();
            ra3Var.e0();
            if (ra3Var.S) {
                ra3Var.k(u64.M0);
            } else {
                ra3Var.n0();
            }
            t58.e(m7a.a0, ra3Var, sn4Var);
            t58.e(m7a.Z, ra3Var, qk5VarL);
            t58.e(m7a.b0, ra3Var, Integer.valueOf(iHashCode));
            t58.d(ra3Var);
            t58.e(m7a.Y, ra3Var, lu4VarD);
            ij1Var.k(ra3Var, 6);
            ij1Var2.k(ra3Var, 6);
            ra3Var.p(true);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new qd(j, ij1Var, ij1Var2, i);
        }
    }

    public static void b(String str, String str2) {
        if (f(str, 3)) {
            Log.d(str, str2);
        }
    }

    public static void c(String str, String str2) {
        if (f(str, 6)) {
            Log.e(str, str2);
        }
    }

    public static void d(String str, String str2, Throwable th) {
        if (f(str, 6)) {
            Log.e(str, str2, th);
        }
    }

    public static void e(String str, String str2) {
        if (f(str, 4)) {
            Log.i(str, str2);
        }
    }

    public static boolean f(String str, int i) {
        return b <= i || Log.isLoggable(str, i);
    }

    public static void g(String str, String str2) {
        if (f(str, 5)) {
            Log.w(str, str2);
        }
    }

    public static void h(String str, String str2, Throwable th) {
        if (f(str, 5)) {
            Log.w(str, str2, th);
        }
    }
}
