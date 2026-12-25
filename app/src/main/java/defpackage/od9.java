package defpackage;

import com.pryshedko.mtisland.R;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class od9 {
    public static kt3 a;

    public static final void a(q05 q05Var, zb5 zb5Var, ra3 ra3Var, int i) {
        zb5 zb5Var2;
        int i2;
        q05Var.getClass();
        ra3Var.c0(992335813);
        int i3 = (ra3Var.h(q05Var) ? 4 : 2) | i | 16;
        if (ra3Var.R(i3 & 1, (i3 & 19) != 18)) {
            ra3Var.W();
            if ((i & 1) == 0 || ra3Var.A()) {
                ju7 ju7VarA = if4.a(ra3Var);
                if (ju7VarA == null) {
                    ev2.r("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return;
                } else {
                    i2 = i3 & (-113);
                    zb5Var2 = (zb5) fz8.c(m26.a(zb5.class), ju7VarA, o3a.c(iz8.d(ju7VarA), ra3Var), iz8.c(ju7VarA), ra3Var);
                }
            } else {
                ra3Var.U();
                i2 = i3 & (-113);
                zb5Var2 = zb5Var;
            }
            ra3Var.q();
            oy4 oy4VarC = a5a.c(zb5Var2.i, ra3Var);
            boolean z = ((yb5) oy4VarC.getValue()).b;
            boolean z2 = ((yb5) oy4VarC.getValue()).a.c != null;
            qz6 qz6VarB = at6.b(((yb5) oy4VarC.getValue()).a.b(z), null, "oneDayNightColor", ra3Var, 384, 10);
            boolean zH = ra3Var.h(q05Var) | ra3Var.h(zb5Var2);
            Object objO = ra3Var.O();
            if (zH || objO == wk1.a) {
                objO = new wb5(q05Var, zb5Var2);
                ra3Var.k0(objO);
            }
            xq7.c((x83) objO, ra3Var, 0);
            xl4.b(zb5Var2.e, q05Var, ra3Var, (i2 << 3) & 112);
            y6a.a(i29.c(-629595185, new zs4(z, zb5Var2, z2, qz6VarB, oy4VarC, q05Var), ra3Var), ra3Var, 6);
        } else {
            ra3Var.U();
            zb5Var2 = zb5Var;
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new ow4(i, q05Var, zb5Var2, 13);
        }
    }

    public static final void b(long j, ra3 ra3Var, int i) {
        long j2 = j;
        ra3 ra3Var2 = ra3Var;
        ra3Var2.c0(1431068665);
        int i2 = i | (ra3Var2.e(j2) ? 4 : 2);
        if (ra3Var2.R(i2 & 1, (i2 & 3) != 2)) {
            lu4 lu4VarJ = ze9.j(nt6.c, 16.0f, 19.0f);
            sn4 sn4VarD = o70.d(ro3.Y, false);
            int iHashCode = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL = ra3Var2.l();
            lu4 lu4VarD = x29.d(ra3Var2, lu4VarJ);
            qk1.h.getClass();
            ra3Var2.e0();
            boolean z = ra3Var2.S;
            e04 e04Var = u64.M0;
            if (z) {
                ra3Var2.k(e04Var);
            } else {
                ra3Var2.n0();
            }
            xj1 xj1Var = m7a.a0;
            t58.e(xj1Var, ra3Var2, sn4VarD);
            xj1 xj1Var2 = m7a.Z;
            t58.e(xj1Var2, ra3Var2, qk5VarL);
            Integer numValueOf = Integer.valueOf(iHashCode);
            xj1 xj1Var3 = m7a.b0;
            t58.e(xj1Var3, ra3Var2, numValueOf);
            t58.d(ra3Var2);
            xj1 xj1Var4 = m7a.Y;
            t58.e(xj1Var4, ra3Var2, lu4VarD);
            iu4 iu4Var = iu4.b;
            lu4 lu4VarC = nt6.c(iu4Var, 1.0f);
            int i3 = st6.a;
            lu4 lu4VarK = ze9.k(r48.d(ln8.e(nt6.e(lu4VarC, 48.0f), t86.a(100)), ef1.b(0.14f, j2), ej9.a), 6.0f, 0.0f, 2);
            f96 f96VarA = e96.a(i18.a, ro3.f0, ra3Var2, 48);
            int iHashCode2 = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL2 = ra3Var2.l();
            lu4 lu4VarD2 = x29.d(ra3Var2, lu4VarK);
            ra3Var2.e0();
            if (ra3Var2.S) {
                ra3Var2.k(e04Var);
            } else {
                ra3Var2.n0();
            }
            t58.e(xj1Var, ra3Var2, f96VarA);
            t58.e(xj1Var2, ra3Var2, qk5VarL2);
            hi0.r(iHashCode2, ra3Var2, xj1Var3, ra3Var2);
            t58.e(xj1Var4, ra3Var2, lu4VarD2);
            z09 z09Var = en4.a;
            lu4 lu4VarD3 = r48.d(nt6.i(iu4Var, 38.0f), ef1.b(0.22f, j2), n58.g(z09.l(), ra3Var2));
            sn4 sn4VarD2 = o70.d(ro3.Z, false);
            int iHashCode3 = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL3 = ra3Var2.l();
            lu4 lu4VarD4 = x29.d(ra3Var2, lu4VarD3);
            ra3Var2.e0();
            if (ra3Var2.S) {
                ra3Var2.k(e04Var);
            } else {
                ra3Var2.n0();
            }
            t58.e(xj1Var, ra3Var2, sn4VarD2);
            t58.e(xj1Var2, ra3Var2, qk5VarL3);
            hi0.r(iHashCode3, ra3Var2, xj1Var3, ra3Var2);
            t58.e(xj1Var4, ra3Var2, lu4VarD4);
            uq3.b(r89.b(R.drawable.ic_timer_hourglass_full, ra3Var2, 0), null, nt6.i(iu4Var, 20.0f), j, ra3Var2, 440 | ((i2 << 9) & 7168), 0);
            ra3Var2.p(true);
            j2 = j;
            nc7.b("02:16", ze9.m(iu4Var, 12.0f, 0.0f, 0.0f, 0.0f, 14), j2, null, jaa.f(30), n63.b0, null, 0L, null, 0L, 0, false, 1, 0, ((hn4) ra3Var2.j(jn4.a)).b.e, ra3Var, ((i2 << 6) & 896) | 1597494, 24576, 114600);
            ra3Var2 = ra3Var;
            ra3Var2.p(true);
            ra3Var2.p(true);
        } else {
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new xb5(i, 0, j2);
        }
    }

    public static final void c(k21 k21Var, lu4 lu4Var, ra3 ra3Var, int i) {
        lu4 lu4Var2;
        gi5 gi5Var;
        oy4 oy4Var;
        oy4 oy4Var2;
        oy4 oy4Var3;
        float f;
        float f2;
        qx0 qx0Var;
        k21 k21Var2 = k21Var;
        k21Var2.getClass();
        lu4Var.getClass();
        ra3Var.c0(33585118);
        int i2 = i | (ra3Var.h(k21Var2) ? 4 : 2) | (ra3Var.f(lu4Var) ? 32 : 16);
        if (ra3Var.R(i2 & 1, (i2 & 19) != 18)) {
            qx0 qx0Var2 = (qx0) ra3Var.j(xq7.b);
            ed0 ed0Var = (ed0) ra3Var.j(xq7.c);
            pg1 pg1Var = (pg1) ra3Var.j(xq7.a);
            dc2 dc2Var = (dc2) ra3Var.j(ol1.h);
            boolean z = ed0Var.Q;
            float f3 = ed0Var.r;
            float f4 = ed0Var.s;
            Object objO = ra3Var.O();
            Object obj = wk1.a;
            if (objO == obj) {
                objO = Integer.valueOf(ed0Var.p());
                ra3Var.k0(objO);
            }
            int iIntValue = ((Number) objO).intValue();
            Object objO2 = ra3Var.O();
            if (objO2 == obj) {
                objO2 = j33.h(0, ra3Var);
            }
            gi5 gi5Var2 = (gi5) objO2;
            float fF0 = dc2Var.F0(ed0Var.k.g);
            boolean zD = j89.d(ra3Var);
            boolean zE = ra3Var.e(k21Var2.u) | ra3Var.f(pg1Var);
            Object objO3 = ra3Var.O();
            if (zE || objO3 == obj) {
                objO3 = pg1Var.d(Long.valueOf(k21Var2.u));
                ra3Var.k0(objO3);
            }
            hf1 hf1Var = (hf1) objO3;
            boolean zF = ra3Var.f(hf1Var) | ra3Var.g(zD);
            Object objO4 = ra3Var.O();
            if (zF || objO4 == obj) {
                objO4 = a5a.k(new zn5(hf1Var.c(zD), hf1Var.d(zD), hf1Var.b(zD)));
                ra3Var.k0(objO4);
            }
            oy4 oy4Var4 = (oy4) objO4;
            Object objO5 = ra3Var.O();
            if (objO5 == obj) {
                objO5 = a5a.k(null);
                ra3Var.k0(objO5);
            }
            oy4 oy4Var5 = (oy4) objO5;
            Object objO6 = ra3Var.O();
            if (objO6 == obj) {
                objO6 = a5a.k(null);
                ra3Var.k0(objO6);
            }
            oy4 oy4Var6 = (oy4) objO6;
            Object objO7 = ra3Var.O();
            if (objO7 == obj) {
                objO7 = a5a.k(null);
                ra3Var.k0(objO7);
            }
            oy4 oy4Var7 = (oy4) objO7;
            Object objO8 = ra3Var.O();
            if (objO8 == obj) {
                objO8 = a5a.k(new zn5(((zn5) oy4Var4.getValue()).a, ((zn5) oy4Var4.getValue()).b, ((zn5) oy4Var4.getValue()).c));
                ra3Var.k0(objO8);
            }
            oy4 oy4Var8 = (oy4) objO8;
            boolean zH = ra3Var.h(qx0Var2) | ((i2 & 14) == 4 || ra3Var.h(k21Var2)) | ra3Var.f(oy4Var4);
            Object objO9 = ra3Var.O();
            if (zH || objO9 == obj) {
                gi5Var = gi5Var2;
                oy4Var = oy4Var7;
                oy4Var2 = oy4Var6;
                oy4Var3 = oy4Var8;
                f = f4;
                f2 = f3;
                qx0Var = qx0Var2;
                Object kn5Var = new kn5(qx0Var, k21Var2, oy4Var5, oy4Var2, oy4Var4, oy4Var3, oy4Var, gi5Var, null, 0);
                ra3Var.k0(kn5Var);
                objO9 = kn5Var;
            } else {
                oy4Var = oy4Var7;
                oy4Var2 = oy4Var6;
                oy4Var3 = oy4Var8;
                f2 = f3;
                f = f4;
                gi5Var = gi5Var2;
                qx0Var = qx0Var2;
            }
            f79.c((n93) objO9, ra3Var, qx0Var);
            tm5 tm5Var = (tm5) oy4Var5.getValue();
            yp5 yp5Var = (yp5) oy4Var2.getValue();
            ao5 ao5Var = (ao5) oy4Var.getValue();
            zn5 zn5Var = (zn5) oy4Var3.getValue();
            int iA = gi5Var.a();
            boolean zH2 = ra3Var.h(qx0Var);
            Object objO10 = ra3Var.O();
            int i3 = 7;
            if (zH2 || objO10 == obj) {
                objO10 = new zq(qx0Var, i3);
                ra3Var.k0(objO10);
            }
            z83 z83Var = (z83) objO10;
            boolean zH3 = ra3Var.h(qx0Var);
            Object objO11 = ra3Var.O();
            if (zH3 || objO11 == obj) {
                objO11 = new oz(qx0Var, i3);
                ra3Var.k0(objO11);
            }
            g77 g77Var = k21.h1;
            k21Var2 = k21Var;
            lu4Var2 = lu4Var;
            pg9.a(lu4Var2, k21Var2, tm5Var, yp5Var, ao5Var, zn5Var, fF0, z, f2, f, f, iIntValue, iA, z83Var, (x83) objO11, ra3Var, ((i2 >> 3) & 14) | 64 | ((i2 << 3) & 112) | 33280, 48);
        } else {
            lu4Var2 = lu4Var;
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new t91(k21Var2, lu4Var2, i, 2);
        }
    }

    public static final kt3 d() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.DoneAll", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarW = j33.w(18.0f, 7.0f, -1.41f, -1.41f);
        bj5VarW.i(-6.34f, 6.34f);
        j33.x(bj5VarW, 1.41f, 1.41f, 18.0f, 7.0f);
        bj5VarW.j(22.24f, 5.59f);
        bj5VarW.h(11.66f, 16.17f);
        bj5VarW.h(7.48f, 12.0f);
        bj5VarW.i(-1.41f, 1.41f);
        bj5VarW.h(11.66f, 19.0f);
        j33.t(bj5VarW, 12.0f, -12.0f, -1.42f, -1.41f);
        bj5VarW.j(0.41f, 13.41f);
        bj5VarW.h(6.0f, 19.0f);
        bj5VarW.i(1.41f, -1.41f);
        hi0.A(bj5VarW, 1.83f, 12.0f, 0.41f, 13.41f);
        jt3.a(jt3Var, bj5VarW.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }
}
