package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class f2a {
    public static kt3 a;

    public static final void a(x83 x83Var, qd2 qd2Var, ij1 ij1Var, ra3 ra3Var, int i) {
        int i2;
        boolean z;
        ra3Var.c0(826668973);
        if ((i & 6) == 0) {
            i2 = (ra3Var.h(x83Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ra3Var.f(qd2Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= ra3Var.h(ij1Var) ? 256 : 128;
        }
        int i3 = i2;
        int i4 = 0;
        if (ra3Var.R(i3 & 1, (i3 & 147) != 146)) {
            View view = (View) ra3Var.j(id.f);
            dc2 dc2Var = (dc2) ra3Var.j(ol1.h);
            d64 d64Var = (d64) ra3Var.j(ol1.n);
            pa3 pa3VarE = l29.e(ra3Var);
            oy4 oy4VarN = a5a.n(ij1Var, ra3Var);
            Object[] objArr = new Object[0];
            Object objO = ra3Var.O();
            Object obj = wk1.a;
            if (objO == obj) {
                objO = new e4(7);
                ra3Var.k0(objO);
            }
            UUID uuid = (UUID) iw9.c(objArr, (x83) objO, ra3Var, 48);
            boolean zD = ra3Var.d(qd2Var.g) | ra3Var.f(view) | ra3Var.f(dc2Var) | ra3Var.f(null);
            Object objO2 = ra3Var.O();
            if (zD || objO2 == obj) {
                de2 de2Var = new de2(x83Var, qd2Var, view, d64Var, dc2Var, uuid);
                z = true;
                ij1 ij1Var2 = new ij1(-1338939603, true, new vd(oy4VarN, i4));
                md2 md2Var = de2Var.b0;
                md2Var.setParentCompositionContext(pa3VarE);
                md2Var.h0.setValue(ij1Var2);
                md2Var.l0 = true;
                md2Var.d();
                ra3Var.k0(de2Var);
                objO2 = de2Var;
            } else {
                z = true;
            }
            de2 de2Var2 = (de2) objO2;
            boolean zH = ra3Var.h(de2Var2);
            Object objO3 = ra3Var.O();
            if (zH || objO3 == obj) {
                objO3 = new wd(de2Var2, 0);
                ra3Var.k0(objO3);
            }
            f79.a(de2Var2, (z83) objO3, ra3Var);
            boolean zH2 = ra3Var.h(de2Var2) | ((i3 & 14) == 4 ? z : false) | ((i3 & 112) == 32 ? z : false) | ra3Var.d(d64Var.ordinal());
            Object objO4 = ra3Var.O();
            if (zH2 || objO4 == obj) {
                Object xdVar = new xd(de2Var2, x83Var, qd2Var, d64Var, 0);
                ra3Var.k0(xdVar);
                objO4 = xdVar;
            }
            f79.g((x83) objO4, ra3Var);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new yd(i, 0, x83Var, qd2Var, ij1Var);
        }
    }

    public static final void b(lu4 lu4Var, n93 n93Var, ra3 ra3Var, int i) {
        ra3Var.c0(1090521195);
        int i2 = (ra3Var.f(lu4Var) ? 4 : 2) | i | (ra3Var.h(n93Var) ? 32 : 16);
        if (ra3Var.R(i2 & 1, (i2 & 19) != 18)) {
            Object objO = ra3Var.O();
            if (objO == wk1.a) {
                objO = be.b;
                ra3Var.k0(objO);
            }
            sn4 sn4Var = (sn4) objO;
            int iHashCode = Long.hashCode(ra3Var.T);
            qk5 qk5VarL = ra3Var.l();
            lu4 lu4VarD = x29.d(ra3Var, lu4Var);
            qk1.h.getClass();
            int i3 = (((((i2 << 3) & 112) | (((i2 >> 3) & 14) | 384)) << 6) & 896) | 6;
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
            n93Var.k(ra3Var, Integer.valueOf((i3 >> 6) & 14));
            ra3Var.p(true);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new zd(lu4Var, n93Var, i, 0);
        }
    }

    public static final kt3 c() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.GraphicEq", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarI = j33.i(8.0f, 18.0f);
        bj5VarI.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        bj5VarI.h(9.0f, 7.0f);
        bj5VarI.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        bj5VarI.m(-1.0f, 0.45f, -1.0f, 1.0f);
        bj5VarI.o(10.0f);
        bj5VarI.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        bj5VarI.c();
        bj5VarI.j(12.0f, 22.0f);
        bj5VarI.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        bj5VarI.h(13.0f, 3.0f);
        bj5VarI.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        bj5VarI.m(-1.0f, 0.45f, -1.0f, 1.0f);
        bj5VarI.o(18.0f);
        bj5VarI.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        bj5VarI.c();
        bj5VarI.j(4.0f, 14.0f);
        bj5VarI.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        bj5VarI.o(-2.0f);
        bj5VarI.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        bj5VarI.m(-1.0f, 0.45f, -1.0f, 1.0f);
        bj5VarI.o(2.0f);
        bj5VarI.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        bj5VarI.c();
        bj5VarI.j(16.0f, 18.0f);
        bj5VarI.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        bj5VarI.h(17.0f, 7.0f);
        bj5VarI.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        bj5VarI.m(-1.0f, 0.45f, -1.0f, 1.0f);
        bj5VarI.o(10.0f);
        bj5VarI.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        kq5.u(bj5VarI, 19.0f, 11.0f, 2.0f);
        bj5VarI.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        bj5VarI.m(1.0f, -0.45f, 1.0f, -1.0f);
        bj5VarI.o(-2.0f);
        bj5VarI.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        bj5VarI.m(-1.0f, 0.45f, -1.0f, 1.0f);
        bj5VarI.c();
        jt3.a(jt3Var, bj5VarI.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:50:0x00c8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:53:0x00cf A[RETURN] */
    public static final p34 d(sv4 sv4Var, q34 q34Var, boolean z) {
        p34 p34VarG;
        p34 p34VarD;
        wq5 wq5Var;
        pb1 pb1VarD = hg9.d(q34Var);
        boolean zB = q34Var.b();
        List<s34> listA = q34Var.a();
        ArrayList arrayList = new ArrayList(ye1.r(listA, 10));
        for (s34 s34Var : listA) {
            s34Var.getClass();
            q34 q34Var2 = s34Var.b;
            if (q34Var2 == null) {
                e83.v(q34Var2, "Star projections in type arguments are not allowed, but had ");
                return null;
            }
            arrayList.add(q34Var2);
        }
        if (arrayList.isEmpty()) {
            if (a7a.b(pb1VarD).isInterface()) {
                sv4Var.getClass();
            }
            fw3 fw3Var = zl6.a;
            if (zB) {
                p34VarG = zl6.b.g(pb1VarD);
            } else {
                p34VarG = zl6.a.g(pb1VarD);
                if (p34VarG == null) {
                    p34VarG = null;
                }
            }
        } else {
            sv4Var.getClass();
            fw3 fw3Var2 = zl6.a;
            Object objH = !zB ? zl6.c.h(pb1VarD, arrayList) : zl6.d.h(pb1VarD, arrayList);
            if (objH instanceof g66) {
                objH = null;
            }
            p34VarG = (p34) objH;
        }
        if (p34VarG != null) {
            return p34VarG;
        }
        if (arrayList.isEmpty()) {
            p34VarD = e2a.f(pb1VarD);
            if (p34VarD == null) {
                sv4Var.getClass();
                if (a7a.b(pb1VarD).isInterface()) {
                    wq5Var = new wq5(pb1VarD);
                    p34VarD = wq5Var;
                } else {
                    p34VarD = null;
                }
            }
            if (p34VarD != null) {
                if (zB) {
                    return u7a.b(p34VarD);
                }
                return p34VarD;
            }
        } else {
            ArrayList arrayListG = e2a.g(sv4Var, arrayList, z);
            if (arrayListG != null) {
                p34VarD = e2a.d(pb1VarD, arrayListG, new fa5(18, arrayList));
                if (p34VarD == null) {
                    if (a7a.b(pb1VarD).isInterface()) {
                        wq5Var = new wq5(pb1VarD);
                        p34VarD = wq5Var;
                    } else {
                        p34VarD = null;
                    }
                }
                if (p34VarD != null) {
                    if (zB) {
                        return u7a.b(p34VarD);
                    }
                    return p34VarD;
                }
            }
        }
        return null;
    }
}
