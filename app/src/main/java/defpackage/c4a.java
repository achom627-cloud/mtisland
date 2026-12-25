package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class c4a {
    public static kt3 a;

    public static final void a(lu4 lu4Var, ij1 ij1Var, ra3 ra3Var, int i) {
        ra3Var.c0(-1854833411);
        int i2 = (ra3Var.f(lu4Var) ? 4 : 2) | i;
        if (ra3Var.R(i2 & 1, (i2 & 19) != 18)) {
            Object objO = ra3Var.O();
            if (objO == wk1.a) {
                objO = be.i;
                ra3Var.k0(objO);
            }
            sn4 sn4Var = (sn4) objO;
            int iHashCode = Long.hashCode(ra3Var.T);
            qk5 qk5VarL = ra3Var.l();
            lu4 lu4VarD = x29.d(ra3Var, lu4Var);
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
            j33.r(6, ij1Var, ra3Var, true);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new af5(lu4Var, ij1Var, i, 3);
        }
    }

    public static final kt3 b() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.HowToReg", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        long j = ef1.b;
        ex6 ex6Var = new ex6(j);
        bj5 bj5VarW = j33.w(12.0f, 20.0f, -0.86f, -0.86f);
        bj5VarW.e(-1.18f, -1.18f, -1.17f, -3.1f, 0.02f, -4.26f);
        bj5VarW.i(0.84f, -0.82f);
        bj5VarW.e(-0.39f, -0.04f, -0.68f, -0.06f, -1.0f, -0.06f);
        bj5VarW.e(-2.67f, 0.0f, -8.0f, 1.34f, -8.0f, 4.0f);
        bj5VarW.o(2.0f);
        bj5VarW.g(9.0f);
        bj5VarW.c();
        bj5VarW.j(11.0f, 12.0f);
        bj5VarW.e(2.21f, 0.0f, 4.0f, -1.79f, 4.0f, -4.0f);
        bj5VarW.m(-1.79f, -4.0f, -4.0f, -4.0f);
        bj5VarW.m(-4.0f, 1.79f, -4.0f, 4.0f);
        bj5VarW.m(1.79f, 4.0f, 4.0f, 4.0f);
        jt3.a(jt3Var, bj5VarW.a, 0, ex6Var);
        ex6 ex6Var2 = new ex6(j);
        bj5 bj5VarI = j33.i(16.18f, 19.78f);
        bj5VarI.e(-0.39f, 0.39f, -1.03f, 0.39f, -1.42f, 0.0f);
        bj5VarI.i(-2.07f, -2.09f);
        bj5VarI.e(-0.38f, -0.39f, -0.38f, -1.01f, 0.0f, -1.39f);
        bj5VarI.i(0.01f, -0.01f);
        bj5VarI.e(0.39f, -0.39f, 1.02f, -0.39f, 1.4f, 0.0f);
        bj5VarI.i(1.37f, 1.37f);
        bj5VarI.i(4.43f, -4.46f);
        bj5VarI.e(0.39f, -0.39f, 1.02f, -0.39f, 1.41f, 0.0f);
        bj5VarI.i(0.01f, 0.01f);
        bj5VarI.e(0.38f, 0.39f, 0.38f, 1.01f, 0.0f, 1.39f);
        bj5VarI.i(-5.14f, 5.18f);
        bj5VarI.c();
        jt3.a(jt3Var, bj5VarI.a, 0, ex6Var2);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }

    public static dt c(Iterable iterable) {
        Iterator it = iterable.iterator();
        long j = 0;
        long j2 = 0;
        while (it.hasNext()) {
            char cCharValue = ((Character) it.next()).charValue();
            if (cCharValue >= 128) {
                throw new IllegalArgumentException(("Only ASCII characters are supported, got '" + cCharValue + "' (code " + ((int) cCharValue) + ')').toString());
            }
            if (cCharValue < '@') {
                j |= 1 << cCharValue;
            } else {
                j2 |= 1 << cCharValue;
            }
        }
        return new dt(j, j2);
    }

    public static dt d(String str) {
        return c(str.length() == 0 ? kr2.U : new mu3(3, str));
    }
}
