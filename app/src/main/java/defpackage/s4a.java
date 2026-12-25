package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class s4a {
    public static kt3 a;
    public static kt3 b;

    public static final void a(int i, int i2, ra3 ra3Var, lu4 lu4Var) {
        int i3;
        lu4Var.getClass();
        ra3Var.c0(1077447);
        if ((i2 & 6) == 0) {
            i3 = (ra3Var.f(lu4Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= ra3Var.d(i) ? 32 : 16;
        }
        int i4 = 0;
        if (ra3Var.R(i3 & 1, (i3 & 19) != 18)) {
            lu4 lu4VarI = nt6.i(lu4Var, st6.x);
            i07 i07Var = jn4.a;
            lu4 lu4VarD = r48.d(lu4VarI, ((hn4) ra3Var.j(i07Var)).a.c, t86.b(st6.y));
            Object objO = ra3Var.O();
            if (objO == wk1.a) {
                objO = new an3(8);
                ra3Var.k0(objO);
            }
            lu4 lu4VarA = pk6.a(lu4VarD, (z83) objO);
            sn4 sn4VarD = o70.d(ro3.Z, false);
            int iHashCode = Long.hashCode(ra3Var.T);
            qk5 qk5VarL = ra3Var.l();
            lu4 lu4VarD2 = x29.d(ra3Var, lu4VarA);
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
            t58.e(m7a.Y, ra3Var, lu4VarD2);
            uq3.a(no8.e(i, ra3Var, (i3 & 112) | 6), null, null, ((hn4) ra3Var.j(i07Var)).a.d, ra3Var, 48, 4);
            ra3Var.p(true);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new sq3(lu4Var, i, i2, i4);
        }
    }

    public static final void b(final lu4 lu4Var, final long j, final long j2, final int i, ra3 ra3Var, final int i2) {
        int i3;
        lu4Var.getClass();
        ra3Var.c0(-116133837);
        if ((i2 & 6) == 0) {
            i3 = (ra3Var.f(lu4Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= ra3Var.e(j) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= ra3Var.e(j2) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= ra3Var.d(i) ? 2048 : 1024;
        }
        if (ra3Var.R(i3 & 1, (i3 & 1171) != 1170)) {
            lu4 lu4VarD = r48.d(nt6.i(lu4Var, st6.x), j2, sq1.Z.U);
            Object objO = ra3Var.O();
            if (objO == wk1.a) {
                objO = new an3(11);
                ra3Var.k0(objO);
            }
            lu4 lu4VarA = pk6.a(lu4VarD, (z83) objO);
            sn4 sn4VarD = o70.d(ro3.Z, false);
            int iHashCode = Long.hashCode(ra3Var.T);
            qk5 qk5VarL = ra3Var.l();
            lu4 lu4VarD2 = x29.d(ra3Var, lu4VarA);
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
            t58.e(m7a.Y, ra3Var, lu4VarD2);
            uq3.a(no8.e(i, ra3Var, ((i3 >> 6) & 112) | 6), null, null, j, ra3Var, ((i3 << 6) & 7168) | 48, 4);
            ra3Var.p(true);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new n93() { // from class: tq3
                @Override // defpackage.n93
                public final Object k(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    s4a.b(lu4Var, j, j2, i, (ra3) obj, hv9.j(i2 | 1));
                    return mm7.a;
                }
            };
        }
    }

    public static final void c(int i, int i2, ra3 ra3Var, lu4 lu4Var) {
        int i3;
        lu4Var.getClass();
        ra3Var.c0(-1584644726);
        int i4 = 2;
        if ((i2 & 6) == 0) {
            i3 = (ra3Var.f(lu4Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= ra3Var.d(i) ? 32 : 16;
        }
        if (ra3Var.R(i3 & 1, (i3 & 19) != 18)) {
            mo6 mo6Var = sq1.Z.U;
            lu4 lu4VarI = nt6.i(lu4Var, st6.x);
            i07 i07Var = jn4.a;
            lu4 lu4VarD = r48.d(lu4VarI, ((hn4) ra3Var.j(i07Var)).a.F, mo6Var);
            Object objO = ra3Var.O();
            if (objO == wk1.a) {
                objO = new an3(10);
                ra3Var.k0(objO);
            }
            lu4 lu4VarA = pk6.a(lu4VarD, (z83) objO);
            sn4 sn4VarD = o70.d(ro3.Z, false);
            int iHashCode = Long.hashCode(ra3Var.T);
            qk5 qk5VarL = ra3Var.l();
            lu4 lu4VarD2 = x29.d(ra3Var, lu4VarA);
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
            t58.e(m7a.Y, ra3Var, lu4VarD2);
            uq3.a(no8.e(i, ra3Var, (i3 & 112) | 6), null, null, ((hn4) ra3Var.j(i07Var)).a.s, ra3Var, 48, 4);
            ra3Var.p(true);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new sq3(lu4Var, i, i2, i4);
        }
    }

    public static final void d(int i, int i2, ra3 ra3Var, lu4 lu4Var) {
        int i3;
        lu4Var.getClass();
        ra3Var.c0(1555025434);
        if ((i2 & 6) == 0) {
            i3 = (ra3Var.f(lu4Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= ra3Var.d(i) ? 32 : 16;
        }
        int i4 = 1;
        if (ra3Var.R(i3 & 1, (i3 & 19) != 18)) {
            e(lu4Var, p6a.c(i, ra3Var), ra3Var, i3 & 14);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new sq3(lu4Var, i, i2, i4);
        }
    }

    public static final void e(lu4 lu4Var, String str, ra3 ra3Var, int i) {
        int i2;
        ra3 ra3Var2 = ra3Var;
        lu4Var.getClass();
        str.getClass();
        ra3Var2.c0(-219536122);
        if ((i & 6) == 0) {
            i2 = i | (ra3Var2.f(lu4Var) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ra3Var2.f(str) ? 32 : 16;
        }
        if (ra3Var2.R(i2 & 1, (i2 & 19) != 18)) {
            lu4 lu4VarI = nt6.i(lu4Var, st6.x);
            i07 i07Var = jn4.a;
            lu4 lu4VarD = r48.d(lu4VarI, ((hn4) ra3Var2.j(i07Var)).a.c, t86.b(st6.y));
            Object objO = ra3Var2.O();
            if (objO == wk1.a) {
                objO = new an3(9);
                ra3Var2.k0(objO);
            }
            lu4 lu4VarA = pk6.a(lu4VarD, (z83) objO);
            sn4 sn4VarD = o70.d(ro3.Z, false);
            int iHashCode = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL = ra3Var2.l();
            lu4 lu4VarD2 = x29.d(ra3Var2, lu4VarA);
            qk1.h.getClass();
            ra3Var2.e0();
            if (ra3Var2.S) {
                ra3Var2.k(u64.M0);
            } else {
                ra3Var2.n0();
            }
            t58.e(m7a.a0, ra3Var2, sn4VarD);
            t58.e(m7a.Z, ra3Var2, qk5VarL);
            t58.e(m7a.b0, ra3Var2, Integer.valueOf(iHashCode));
            t58.d(ra3Var2);
            t58.e(m7a.Y, ra3Var2, lu4VarD2);
            nc7.b(str, nt6.q(iu4.b, 3), ((hn4) ra3Var2.j(i07Var)).a.d, null, 0L, n63.d0, null, 0L, null, 0L, 0, false, 1, 0, ((hn4) ra3Var2.j(i07Var)).b.k, ra3Var, ((i2 >> 3) & 14) | 1572912, 24576, 114616);
            ra3Var2 = ra3Var;
            ra3Var2.p(true);
        } else {
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new xq(lu4Var, str, i, 7);
        }
    }

    public static final kt3 f() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.AutoDelete", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        long j = ef1.b;
        ex6 ex6Var = new ex6(j);
        bj5 bj5VarW = j33.w(15.0f, 2.0f, -3.5f, 0.0f);
        bj5VarW.i(-1.0f, -1.0f);
        bj5VarW.i(-5.0f, 0.0f);
        bj5VarW.i(-1.0f, 1.0f);
        bj5VarW.i(-3.5f, 0.0f);
        j33.t(bj5VarW, 0.0f, 2.0f, 14.0f, 0.0f);
        jt3.a(jt3Var, bj5VarW.a, 0, ex6Var);
        ex6 ex6Var2 = new ex6(j);
        bj5 bj5VarI = j33.i(16.0f, 9.0f);
        bj5VarI.e(-0.7f, 0.0f, -1.37f, 0.1f, -2.0f, 0.29f);
        bj5VarI.n(5.0f);
        bj5VarI.f(2.0f);
        bj5VarI.o(12.0f);
        bj5VarI.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        bj5VarI.g(5.68f);
        bj5VarI.e(1.12f, 2.36f, 3.53f, 4.0f, 6.32f, 4.0f);
        bj5VarI.e(3.87f, 0.0f, 7.0f, -3.13f, 7.0f, -7.0f);
        bj5VarI.d(23.0f, 12.13f, 19.87f, 9.0f, 16.0f, 9.0f);
        bj5VarI.c();
        bj5VarI.j(9.0f, 16.0f);
        bj5VarI.e(0.0f, 0.34f, 0.03f, 0.67f, 0.08f, 1.0f);
        bj5VarI.f(4.0f);
        bj5VarI.n(7.0f);
        bj5VarI.g(8.0f);
        bj5VarI.o(3.26f);
        bj5VarI.d(10.19f, 11.53f, 9.0f, 13.62f, 9.0f, 16.0f);
        bj5VarI.c();
        bj5VarI.j(16.0f, 21.0f);
        bj5VarI.e(-2.76f, 0.0f, -5.0f, -2.24f, -5.0f, -5.0f);
        bj5VarI.m(2.24f, -5.0f, 5.0f, -5.0f);
        bj5VarI.m(5.0f, 2.24f, 5.0f, 5.0f);
        bj5VarI.l(18.76f, 21.0f, 16.0f, 21.0f);
        bj5VarI.c();
        jt3.a(jt3Var, bj5VarI.a, 0, ex6Var2);
        ex6 ex6Var3 = new ex6(j);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new lj5(16.5f, 12.0f));
        arrayList.add(new sj5(-1.5f, 0.0f));
        arrayList.add(new sj5(0.0f, 5.0f));
        arrayList.add(new sj5(3.6f, 2.1f));
        arrayList.add(new sj5(0.8f, -1.2f));
        arrayList.add(new sj5(-2.9f, -1.7f));
        arrayList.add(hj5.c);
        jt3.a(jt3Var, arrayList, 0, ex6Var3);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }

    public static final kt3 g() {
        kt3 kt3Var = b;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.Slideshow", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5Var = new bj5(0);
        bj5Var.j(10.0f, 8.0f);
        bj5Var.o(8.0f);
        bj5Var.i(5.0f, -4.0f);
        bj5Var.i(-5.0f, -4.0f);
        bj5Var.c();
        bj5Var.j(19.0f, 3.0f);
        bj5Var.h(5.0f, 3.0f);
        bj5Var.e(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        bj5Var.o(14.0f);
        bj5Var.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        bj5Var.g(14.0f);
        bj5Var.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        bj5Var.h(21.0f, 5.0f);
        bj5Var.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        hi0.y(bj5Var, 19.0f, 19.0f, 5.0f, 19.0f);
        uq1.A(bj5Var, 5.0f, 5.0f, 14.0f, 14.0f);
        jt3.a(jt3Var, bj5Var.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        b = kt3VarB;
        return kt3VarB;
    }
}
