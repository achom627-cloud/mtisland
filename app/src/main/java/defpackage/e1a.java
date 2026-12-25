package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class e1a {
    public static final /* synthetic */ int a = 0;
    public static kt3 b;

    public static final void a(lu4 lu4Var, rv2 rv2Var, boolean z, sq1 sq1Var, z83 z83Var, ra3 ra3Var, int i) {
        ra3 ra3Var2;
        boolean z2;
        z83 z83Var2 = z83Var;
        rv2Var.getClass();
        ra3Var.c0(-507332292);
        int i2 = i | (ra3Var.f(lu4Var) ? 4 : 2) | (ra3Var.d(rv2Var.ordinal()) ? 32 : 16) | (ra3Var.g(z) ? 256 : 128) | (ra3Var.d(sq1Var == null ? -1 : sq1Var.ordinal()) ? 2048 : 1024) | (ra3Var.h(z83Var2) ? 16384 : 8192);
        if (ra3Var.R(i2 & 1, (i2 & 9363) != 9362)) {
            int iC = sv2.c(rv2Var);
            int iD = sv2.d(rv2Var);
            boolean zD = j89.d(ra3Var);
            long jB = sv2.b(rv2Var, false, zD);
            long jB2 = sv2.b(rv2Var, true, zD);
            dt7 dt7Var = (dt7) ra3Var.j(xq7.f);
            lu4 lu4VarE = ln8.e(nt6.f(ze9.k(nt6.c(lu4Var, 1.0f), 16.0f, 0.0f, 2), st6.n, Float.NaN), sq1Var.U);
            boolean zH = ra3Var.h(dt7Var);
            Object objO = ra3Var.O();
            lo8 lo8Var = wk1.a;
            if (zH || objO == lo8Var) {
                objO = new a51(dt7Var, 16);
                ra3Var.k0(objO);
            }
            lu4 lu4VarK = x79.k(lu4VarE, (x83) objO);
            v76 v76VarA = k76.a(0L, null, 255);
            Object objO2 = ra3Var.O();
            if (objO2 == lo8Var) {
                objO2 = hi0.e(ra3Var);
            }
            nx4 nx4Var = (nx4) objO2;
            int i3 = 57344 & i2;
            int i4 = i2 & 896;
            boolean zH2 = ra3Var.h(dt7Var) | (i3 == 16384) | (i4 == 256);
            Object objO3 = ra3Var.O();
            if (zH2 || objO3 == lo8Var) {
                objO3 = new yv2(dt7Var, z83Var2, z, 5);
                ra3Var.k0(objO3);
            }
            lu4 lu4VarA = u58.a(lu4VarK, nx4Var, v76VarA, false, null, (x83) objO3, 28);
            i07 i07Var = jn4.a;
            lu4 lu4VarL = ze9.l(r48.d(lu4VarA, ((hn4) ra3Var.j(i07Var)).a.I, sq1Var.U), 16.0f, 16.0f, 8.0f, 16.0f);
            f96 f96VarA = e96.a(i18.a, ro3.f0, ra3Var, 48);
            int iHashCode = Long.hashCode(ra3Var.T);
            qk5 qk5VarL = ra3Var.l();
            lu4 lu4VarD = x29.d(ra3Var, lu4VarL);
            qk1.h.getClass();
            ra3Var.e0();
            boolean z3 = ra3Var.S;
            e04 e04Var = u64.M0;
            if (z3) {
                ra3Var.k(e04Var);
            } else {
                ra3Var.n0();
            }
            xj1 xj1Var = m7a.a0;
            t58.e(xj1Var, ra3Var, f96VarA);
            xj1 xj1Var2 = m7a.Z;
            t58.e(xj1Var2, ra3Var, qk5VarL);
            Integer numValueOf = Integer.valueOf(iHashCode);
            xj1 xj1Var3 = m7a.b0;
            t58.e(xj1Var3, ra3Var, numValueOf);
            t58.d(ra3Var);
            xj1 xj1Var4 = m7a.Y;
            t58.e(xj1Var4, ra3Var, lu4VarD);
            iu4 iu4Var = iu4.b;
            s4a.b(iu4Var, jB, jB2, iC, ra3Var, 6);
            lu4 lu4VarK2 = ze9.k(new k74(1.0f, true), 16.0f, 0.0f, 2);
            hh1 hh1VarA = gh1.a(i18.c, ro3.h0, ra3Var, 0);
            int iHashCode2 = Long.hashCode(ra3Var.T);
            qk5 qk5VarL2 = ra3Var.l();
            lu4 lu4VarD2 = x29.d(ra3Var, lu4VarK2);
            ra3Var.e0();
            if (ra3Var.S) {
                ra3Var.k(e04Var);
            } else {
                ra3Var.n0();
            }
            t58.e(xj1Var, ra3Var, hh1VarA);
            t58.e(xj1Var2, ra3Var, qk5VarL2);
            hi0.r(iHashCode2, ra3Var, xj1Var3, ra3Var);
            t58.e(xj1Var4, ra3Var, lu4VarD2);
            nc7.b(p6a.c(iD, ra3Var), nt6.p(iu4Var, 3), ((hn4) ra3Var.j(i07Var)).a.q, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((hn4) ra3Var.j(i07Var)).b.k, ra3Var, 48, 0, 131064);
            ra3Var2 = ra3Var;
            ra3Var2.p(true);
            boolean zH3 = ra3Var2.h(dt7Var) | (i3 == 16384) | (i4 == 256);
            Object objO4 = ra3Var2.O();
            if (zH3 || objO4 == lo8Var) {
                z2 = z;
                z83Var2 = z83Var;
                objO4 = new wi3(dt7Var, z83Var2, z2, 1);
                ra3Var2.k0(objO4);
            } else {
                z2 = z;
                z83Var2 = z83Var;
            }
            z83 z83Var3 = (z83) objO4;
            boolean zH4 = ra3Var2.h(dt7Var);
            Object objO5 = ra3Var2.O();
            if (zH4 || objO5 == lo8Var) {
                objO5 = new a51(dt7Var, 15);
                ra3Var2.k0(objO5);
            }
            f68.a(z2, z83Var3, x79.k(iu4Var, (x83) objO5), false, null, ra3Var2, (i2 >> 6) & 14, 56);
            ra3Var2.p(true);
        } else {
            ra3Var2 = ra3Var;
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new g6(lu4Var, rv2Var, z, sq1Var, z83Var2, i, 8);
        }
    }

    public static final void b(x83 x83Var, List list, z83 z83Var, ra3 ra3Var, int i) {
        ra3 ra3Var2;
        list.getClass();
        z83Var.getClass();
        ra3Var.c0(624789526);
        int i2 = (ra3Var.f(list) ? 32 : 16) | i | (ra3Var.h(z83Var) ? 256 : 128);
        if (ra3Var.R(i2 & 1, (i2 & 147) != 146)) {
            Object objO = ra3Var.O();
            if (objO == wk1.a) {
                objO = new f55(18, x83Var);
                ra3Var.k0(objO);
            }
            ra3Var2 = ra3Var;
            gb9.a((x83) objO, 0.0f, false, i29.c(-2079244629, new b55(list, z83Var), ra3Var), ra3Var2, 3072, 6);
        } else {
            ra3Var2 = ra3Var;
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new n55(x83Var, list, z83Var, i);
        }
    }

    public static final kt3 c() {
        kt3 kt3Var = b;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.FullscreenExit", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5Var = new bj5(0);
        bj5Var.j(6.0f, 16.0f);
        bj5Var.g(2.0f);
        bj5Var.o(2.0f);
        bj5Var.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        bj5Var.m(1.0f, -0.45f, 1.0f, -1.0f);
        bj5Var.o(-3.0f);
        bj5Var.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        bj5Var.h(6.0f, 14.0f);
        bj5Var.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        bj5Var.m(0.45f, 1.0f, 1.0f, 1.0f);
        hi0.y(bj5Var, 8.0f, 8.0f, 6.0f, 8.0f);
        bj5Var.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        bj5Var.m(0.45f, 1.0f, 1.0f, 1.0f);
        bj5Var.g(3.0f);
        bj5Var.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        bj5Var.h(10.0f, 6.0f);
        bj5Var.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        bj5Var.m(-1.0f, 0.45f, -1.0f, 1.0f);
        bj5Var.o(2.0f);
        bj5Var.c();
        bj5Var.j(15.0f, 19.0f);
        bj5Var.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        bj5Var.o(-2.0f);
        bj5Var.g(2.0f);
        bj5Var.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        bj5Var.m(-0.45f, -1.0f, -1.0f, -1.0f);
        bj5Var.g(-3.0f);
        bj5Var.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        bj5Var.o(3.0f);
        bj5Var.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        hi0.y(bj5Var, 16.0f, 8.0f, 16.0f, 6.0f);
        bj5Var.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        bj5Var.m(-1.0f, 0.45f, -1.0f, 1.0f);
        bj5Var.o(3.0f);
        bj5Var.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        bj5Var.g(3.0f);
        bj5Var.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        bj5Var.m(-0.45f, -1.0f, -1.0f, -1.0f);
        bj5Var.g(-2.0f);
        bj5Var.c();
        jt3.a(jt3Var, bj5Var.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        b = kt3VarB;
        return kt3VarB;
    }
}
