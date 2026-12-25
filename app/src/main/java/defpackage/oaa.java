package defpackage;

import com.pryshedko.mtisland.R;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class oaa {
    public static kt3 a;

    public static final void a(lu4 lu4Var, int i, int i2, int i3, n04 n04Var, ra3 ra3Var, int i4) {
        int i5;
        int i6;
        int i7;
        ra3 ra3Var2 = ra3Var;
        lu4Var.getClass();
        n04Var.getClass();
        ra3Var2.c0(-1128149176);
        if ((i4 & 6) == 0) {
            i5 = (ra3Var2.f(lu4Var) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= ra3Var2.d(i) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i5 |= ra3Var2.d(i2) ? 256 : 128;
        }
        if ((i4 & 3072) == 0) {
            i5 |= ra3Var2.d(i3) ? 2048 : 1024;
        }
        if ((i4 & 24576) == 0) {
            i5 |= (32768 & i4) == 0 ? ra3Var2.f(n04Var) : ra3Var2.h(n04Var) ? 16384 : 8192;
        }
        if (ra3Var2.R(i5 & 1, (i5 & 9363) != 9362)) {
            Object objO = ra3Var2.O();
            lo8 lo8Var = wk1.a;
            if (objO == lo8Var) {
                objO = a5a.k(Boolean.FALSE);
                ra3Var2.k0(objO);
            }
            oy4 oy4Var = (oy4) objO;
            if (((Boolean) oy4Var.getValue()).booleanValue()) {
                ra3Var2.a0(-1819591215);
                Object objO2 = ra3Var2.O();
                if (objO2 == lo8Var) {
                    objO2 = new l84(oy4Var, 3);
                    ra3Var2.k0(objO2);
                }
                s6a.b(n04Var, (x83) objO2, ra3Var2, ((i5 >> 12) & 14) | 48);
                ra3Var2.p(false);
            } else {
                ra3Var2.a0(-572682662);
                ra3Var2.p(false);
            }
            Object objO3 = ra3Var2.O();
            if (objO3 == lo8Var) {
                objO3 = new l84(oy4Var, 4);
                ra3Var2.k0(objO3);
            }
            lu4 lu4VarF = nt6.f(nt6.p(nt6.c(u58.b(lu4Var, false, null, null, (x83) objO3, 15), 1.0f), 3), st6.f, Float.NaN);
            i07 i07Var = jn4.a;
            lu4 lu4VarK = ze9.k(r48.d(lu4VarF, ((hn4) ra3Var2.j(i07Var)).a.D, ej9.a), 16.0f, 0.0f, 2);
            f96 f96VarA = e96.a(i18.a, ro3.f0, ra3Var2, 48);
            int iHashCode = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL = ra3Var2.l();
            lu4 lu4VarD = x29.d(ra3Var2, lu4VarK);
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
            t58.e(xj1Var, ra3Var2, f96VarA);
            xj1 xj1Var2 = m7a.Z;
            t58.e(xj1Var2, ra3Var2, qk5VarL);
            Integer numValueOf = Integer.valueOf(iHashCode);
            xj1 xj1Var3 = m7a.b0;
            t58.e(xj1Var3, ra3Var2, numValueOf);
            t58.d(ra3Var2);
            xj1 xj1Var4 = m7a.Y;
            t58.e(xj1Var4, ra3Var2, lu4VarD);
            lu4 lu4VarP = nt6.p(ze9.m(new k74(1.0f, true), 0.0f, 16.0f, 16.0f, 16.0f, 1), 3);
            hh1 hh1VarA = gh1.a(i18.c, ro3.h0, ra3Var2, 0);
            int iHashCode2 = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL2 = ra3Var2.l();
            lu4 lu4VarD2 = x29.d(ra3Var2, lu4VarP);
            ra3Var2.e0();
            if (ra3Var2.S) {
                ra3Var2.k(e04Var);
            } else {
                ra3Var2.n0();
            }
            t58.e(xj1Var, ra3Var2, hh1VarA);
            t58.e(xj1Var2, ra3Var2, qk5VarL2);
            hi0.r(iHashCode2, ra3Var2, xj1Var3, ra3Var2);
            t58.e(xj1Var4, ra3Var2, lu4VarD2);
            iu4 iu4Var = iu4.b;
            nc7.b(p6a.c(i, ra3Var2), nt6.p(iu4Var, 3), ((hn4) ra3Var2.j(i07Var)).a.q, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((hn4) ra3Var2.j(i07Var)).b.k, ra3Var2, 48, 0, 131064);
            if (i2 != -1) {
                ra3Var2.a0(742790077);
                lu4 lu4VarP2 = nt6.p(ze9.m(iu4Var, 0.0f, 4.0f, 0.0f, 0.0f, 13), 3);
                nc7.b(p6a.c(i2, ra3Var2), lu4VarP2, ((hn4) ra3Var2.j(i07Var)).a.s, null, 0L, n63.a0, null, 0L, null, 0L, 0, false, 0, 0, hd7.a(((hn4) ra3Var2.j(i07Var)).b.k, 0L, jaa.f(14), null, null, 0L, 0L, null, null, 0, 16777213), ra3Var2, 1572864, 0, 131000);
                ra3Var2 = ra3Var2;
                i7 = 0;
                ra3Var2.p(false);
            } else {
                ra3Var2 = ra3Var2;
                i7 = 0;
                ra3Var2.a0(743223488);
                ra3Var2.p(false);
            }
            ra3Var2.p(true);
            i6 = i3;
            b(p6a.c(i6, ra3Var2), ra3Var2, i7);
            ra3Var2.p(true);
        } else {
            i6 = i3;
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new wd4(lu4Var, i, i2, i6, n04Var, i4);
        }
    }

    public static final void b(String str, ra3 ra3Var, int i) {
        ra3 ra3Var2 = ra3Var;
        ra3Var2.c0(-1813370103);
        int i2 = i | (ra3Var2.f(str) ? 4 : 2);
        if (ra3Var2.R(i2 & 1, (i2 & 3) != 2)) {
            iu4 iu4Var = iu4.b;
            lu4 lu4VarE = ln8.e(nt6.f(nt6.o(iu4Var, 0.0f, 168.0f, 1), 34.0f, Float.NaN), t86.a);
            i07 i07Var = jn4.a;
            lu4 lu4VarM = ze9.m(r48.d(lu4VarE, ((hn4) ra3Var2.j(i07Var)).a.h, ej9.a), 12.0f, 0.0f, 6.0f, 0.0f, 10);
            f96 f96VarA = e96.a(i18.a, ro3.f0, ra3Var2, 48);
            int iHashCode = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL = ra3Var2.l();
            lu4 lu4VarD = x29.d(ra3Var2, lu4VarM);
            qk1.h.getClass();
            ra3Var2.e0();
            if (ra3Var2.S) {
                ra3Var2.k(u64.M0);
            } else {
                ra3Var2.n0();
            }
            t58.e(m7a.a0, ra3Var2, f96VarA);
            t58.e(m7a.Z, ra3Var2, qk5VarL);
            t58.e(m7a.b0, ra3Var2, Integer.valueOf(iHashCode));
            t58.d(ra3Var2);
            nc7.b(str, j33.e(ra3Var2, lu4VarD, m7a.Y, 1.0f, false), ((hn4) ra3Var2.j(i07Var)).a.i, null, 0L, null, null, 0L, null, 0L, 2, false, 1, 0, ((hn4) ra3Var2.j(i07Var)).b.m, ra3Var, i2 & 14, 24960, 110584);
            ra3Var2 = ra3Var;
            uq3.a(no8.e(R.drawable.ic_move_down, ra3Var2, 6), null, nt6.i(iu4Var, 20.0f), ((hn4) ra3Var2.j(i07Var)).a.i, ra3Var2, 432, 0);
            ra3Var2.p(true);
        } else {
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new ah3(str, i);
        }
    }

    public static final rs1 c(an0 an0Var, boolean z) {
        an0Var.getClass();
        float fFloatValue = ((Number) an0Var.b.e()).floatValue();
        float fFloatValue2 = ((Number) an0Var.d.e()).floatValue();
        wm0 wm0Var = (wm0) an0Var.l.getValue();
        if (wm0Var != null) {
            float f = fFloatValue + fFloatValue2;
            float f2 = wm0Var.a;
            if (f < f2) {
                fFloatValue2 = f2 - fFloatValue;
            }
        }
        float f3 = fFloatValue2;
        float fFloatValue3 = ((Number) an0Var.c.e()).floatValue();
        float fFloatValue4 = ((Number) an0Var.a.e()).floatValue();
        ym0 ym0Var = (ym0) an0Var.n.getValue();
        if (ym0Var != null) {
            boolean z2 = ym0Var.b;
            float f4 = ym0Var.a;
            if (z2) {
                if (fFloatValue4 < f4 && fFloatValue4 + fFloatValue3 < f4) {
                    fFloatValue3 = f4 - fFloatValue4;
                }
            } else if (fFloatValue4 > f4 && fFloatValue4 + fFloatValue3 > f4) {
                fFloatValue3 += fFloatValue4 - f4;
                fFloatValue4 = f4;
            }
        }
        float f5 = fFloatValue3;
        xm0 xm0Var = (xm0) an0Var.m.getValue();
        if (xm0Var != null) {
            boolean z3 = xm0Var.b;
            float f6 = xm0Var.a;
            if (z3) {
                if (fFloatValue4 > f6) {
                    fFloatValue4 = f6;
                }
            } else if (fFloatValue4 + f5 < f6) {
                fFloatValue4 = f6 - f5;
            }
        }
        return new rs1(fFloatValue4, fFloatValue, f5, f3, ((Number) an0Var.h.e()).floatValue(), ((Number) an0Var.i.e()).floatValue(), ((Number) an0Var.g.e()).floatValue(), z);
    }

    public static final kt3 d() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.Thermostat", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarK = j33.k(15.0f, 13.0f, 15.0f, 5.0f);
        bj5VarK.e(0.0f, -1.66f, -1.34f, -3.0f, -3.0f, -3.0f);
        bj5VarK.l(9.0f, 3.34f, 9.0f, 5.0f);
        bj5VarK.o(8.0f);
        bj5VarK.e(-1.21f, 0.91f, -2.0f, 2.37f, -2.0f, 4.0f);
        bj5VarK.e(0.0f, 2.76f, 2.24f, 5.0f, 5.0f, 5.0f);
        bj5VarK.m(5.0f, -2.24f, 5.0f, -5.0f);
        bj5VarK.e(0.0f, -1.63f, -0.79f, -3.09f, -2.0f, -4.0f);
        bj5VarK.c();
        bj5VarK.j(11.0f, 5.0f);
        bj5VarK.e(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        bj5VarK.m(1.0f, 0.45f, 1.0f, 1.0f);
        bj5VarK.g(-1.0f);
        bj5VarK.o(1.0f);
        bj5VarK.g(1.0f);
        bj5VarK.o(2.0f);
        bj5VarK.g(-1.0f);
        bj5VarK.o(1.0f);
        bj5VarK.g(1.0f);
        bj5VarK.o(2.0f);
        bj5VarK.g(-2.0f);
        bj5VarK.h(11.0f, 5.0f);
        bj5VarK.c();
        jt3.a(jt3Var, bj5VarK.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }

    public static final an0 e(bn0 bn0Var, ra3 ra3Var) {
        bn0Var.getClass();
        Object objO = ra3Var.O();
        if (objO == wk1.a) {
            objO = new an0(bn0Var);
            ra3Var.k0(objO);
        }
        return (an0) objO;
    }
}
