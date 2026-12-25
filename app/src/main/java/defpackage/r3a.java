package defpackage;

import com.pryshedko.mtisland.R;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class r3a {
    public static kt3 a;

    public static final void a(lu4 lu4Var, final y31 y31Var, z83 z83Var, x83 x83Var, ra3 ra3Var, int i) {
        int i2;
        e04 e04Var;
        final z83 z83Var2;
        final int i3;
        boolean z;
        k21 k21Var;
        k21 k21Var2;
        final z83 z83Var3 = z83Var;
        ra3 ra3Var2 = ra3Var;
        ra3Var2.c0(-140131838);
        if ((i & 6) == 0) {
            i2 = (ra3Var2.f(lu4Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? ra3Var2.f(y31Var) : ra3Var2.h(y31Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= ra3Var2.h(z83Var3) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= ra3Var2.h(x83Var) ? 2048 : 1024;
        }
        if (ra3Var2.R(i2 & 1, (i2 & 1171) != 1170)) {
            lu4 lu4VarP = nt6.p(nt6.c(lu4Var, 1.0f), 3);
            hh1 hh1VarA = gh1.a(i18.c, ro3.h0, ra3Var2, 0);
            int iHashCode = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL = ra3Var2.l();
            lu4 lu4VarD = x29.d(ra3Var2, lu4VarP);
            qk1.h.getClass();
            ra3Var2.e0();
            boolean z2 = ra3Var2.S;
            e04 e04Var2 = u64.M0;
            if (z2) {
                ra3Var2.k(e04Var2);
            } else {
                ra3Var2.n0();
            }
            xj1 xj1Var = m7a.a0;
            t58.e(xj1Var, ra3Var2, hh1VarA);
            xj1 xj1Var2 = m7a.Z;
            t58.e(xj1Var2, ra3Var2, qk5VarL);
            Integer numValueOf = Integer.valueOf(iHashCode);
            xj1 xj1Var3 = m7a.b0;
            t58.e(xj1Var3, ra3Var2, numValueOf);
            t58.d(ra3Var2);
            xj1 xj1Var4 = m7a.Y;
            t58.e(xj1Var4, ra3Var2, lu4VarD);
            iu4 iu4Var = iu4.b;
            lu4 lu4VarM = ze9.m(iu4Var, 0.0f, 22.0f, 0.0f, 0.0f, 13);
            a30 a30Var = ro3.e0;
            is isVar = i18.a;
            f96 f96VarA = e96.a(isVar, a30Var, ra3Var2, 0);
            int iHashCode2 = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL2 = ra3Var2.l();
            lu4 lu4VarD2 = x29.d(ra3Var2, lu4VarM);
            ra3Var2.e0();
            if (ra3Var2.S) {
                e04Var = e04Var2;
                ra3Var2.k(e04Var);
            } else {
                e04Var = e04Var2;
                ra3Var2.n0();
            }
            t58.e(xj1Var, ra3Var2, f96VarA);
            t58.e(xj1Var2, ra3Var2, qk5VarL2);
            hi0.r(iHashCode2, ra3Var2, xj1Var3, ra3Var2);
            t58.e(xj1Var4, ra3Var2, lu4VarD2);
            lu4 lu4VarM2 = ze9.m(nt6.p(g96.b(iu4Var, 1.0f), 3), 24.0f, 0.0f, 0.0f, 0.0f, 14);
            String strC = p6a.c(R.string.add_shortcut_scale, ra3Var2);
            i07 i07Var = jn4.a;
            int i4 = i2;
            e04 e04Var3 = e04Var;
            nc7.b(strC, lu4VarM2, ((hn4) ra3Var2.j(i07Var)).a.a, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((hn4) ra3Var2.j(i07Var)).b.h, ra3Var, 0, 0, 131064);
            Float fValueOf = (y31Var == null || (k21Var2 = y31Var.a) == null) ? null : Float.valueOf(k21Var2.p);
            float f = 0.0f;
            do4.e(!(fValueOf != null && fValueOf.floatValue() == 0.0f), null, mn1.s, mn1.t, null, i29.c(-1557060044, new kq0(9, x83Var), ra3Var), ra3Var, 1572870, 18);
            ra3Var.p(true);
            lu4 lu4VarM3 = ze9.m(iu4Var, 16.0f, 14.0f, 16.0f, 0.0f, 8);
            f96 f96VarA2 = e96.a(isVar, ro3.f0, ra3Var, 48);
            int iHashCode3 = Long.hashCode(ra3Var.T);
            qk5 qk5VarL3 = ra3Var.l();
            lu4 lu4VarD3 = x29.d(ra3Var, lu4VarM3);
            ra3Var.e0();
            if (ra3Var.S) {
                ra3Var.k(e04Var3);
            } else {
                ra3Var.n0();
            }
            t58.e(xj1Var, ra3Var, f96VarA2);
            t58.e(xj1Var2, ra3Var, qk5VarL3);
            hi0.r(iHashCode3, ra3Var, xj1Var3, ra3Var);
            t58.e(xj1Var4, ra3Var, lu4VarD3);
            int i5 = i4 & 112;
            int i6 = i4 & 896;
            boolean z3 = (i6 == 256) | (i5 == 32 || ((i4 & 64) != 0 && ra3Var.h(y31Var)));
            Object objO = ra3Var.O();
            lo8 lo8Var = wk1.a;
            if (z3 || objO == lo8Var) {
                z83Var2 = z83Var;
                i3 = 0;
                objO = new x83() { // from class: wr6
                    @Override // defpackage.x83
                    public final Object c() {
                        k21 k21Var3;
                        k21 k21Var4;
                        int i7 = i3;
                        mm7 mm7Var = mm7.a;
                        float f2 = 0.0f;
                        z83 z83Var4 = z83Var2;
                        y31 y31Var2 = y31Var;
                        switch (i7) {
                            case 0:
                                if (y31Var2 != null && (k21Var3 = y31Var2.a) != null) {
                                    f2 = k21Var3.p;
                                }
                                float f3 = f2 - 10.0f;
                                if (f3 < -40.0f) {
                                    f3 = -40.0f;
                                }
                                z83Var4.n(Float.valueOf(f3));
                                break;
                            default:
                                if (y31Var2 != null && (k21Var4 = y31Var2.a) != null) {
                                    f2 = k21Var4.p;
                                }
                                float f4 = f2 + 10.0f;
                                if (f4 > 40.0f) {
                                    f4 = 40.0f;
                                }
                                z83Var4.n(Float.valueOf(f4));
                                break;
                        }
                        return mm7Var;
                    }
                };
                ra3Var.k0(objO);
            } else {
                z83Var2 = z83Var;
                i3 = 0;
            }
            s79.a(R.drawable.ic_minus, R.string.accessibility_decrease, (x83) objO, ra3Var, i3);
            lu4 lu4VarB = g96.b(ze9.k(iu4Var, 14.0f, 0.0f, 2), 1.0f);
            if (y31Var != null && (k21Var = y31Var.a) != null) {
                f = k21Var.p;
            }
            be1 be1Var = new be1(-40.0f, 40.0f);
            boolean z4 = i6 == 256;
            Object objO2 = ra3Var.O();
            if (z4 || objO2 == lo8Var) {
                objO2 = new xd4(14, z83Var2);
                ra3Var.k0(objO2);
            }
            ru6.a(f, (z83) objO2, lu4VarB, false, be1Var, 7, null, null, ra3Var, 196608, 456);
            ra3Var2 = ra3Var;
            boolean z5 = (i6 == 256) | (i5 == 32 || ((i4 & 64) != 0 && ra3Var2.h(y31Var)));
            Object objO3 = ra3Var2.O();
            if (z5 || objO3 == lo8Var) {
                z83Var3 = z83Var;
                z = true;
                final char c = 1 == true ? 1 : 0;
                objO3 = new x83() { // from class: wr6
                    @Override // defpackage.x83
                    public final Object c() {
                        k21 k21Var3;
                        k21 k21Var4;
                        int i7 = c;
                        mm7 mm7Var = mm7.a;
                        float f2 = 0.0f;
                        z83 z83Var4 = z83Var3;
                        y31 y31Var2 = y31Var;
                        switch (i7) {
                            case 0:
                                if (y31Var2 != null && (k21Var3 = y31Var2.a) != null) {
                                    f2 = k21Var3.p;
                                }
                                float f3 = f2 - 10.0f;
                                if (f3 < -40.0f) {
                                    f3 = -40.0f;
                                }
                                z83Var4.n(Float.valueOf(f3));
                                break;
                            default:
                                if (y31Var2 != null && (k21Var4 = y31Var2.a) != null) {
                                    f2 = k21Var4.p;
                                }
                                float f4 = f2 + 10.0f;
                                if (f4 > 40.0f) {
                                    f4 = 40.0f;
                                }
                                z83Var4.n(Float.valueOf(f4));
                                break;
                        }
                        return mm7Var;
                    }
                };
                ra3Var2.k0(objO3);
            } else {
                z83Var3 = z83Var;
                z = true;
            }
            s79.a(R.drawable.ic_plus, R.string.accessibility_increase, (x83) objO3, ra3Var2, 0);
            ra3Var2.p(z);
            ra3Var2.p(z);
        } else {
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new k9(lu4Var, y31Var, z83Var3, x83Var, i);
        }
    }

    public static final long b(float f, boolean z, boolean z2) {
        return (((z ? 1L : 0L) | (z2 ? 2L : 0L)) & 4294967295L) | (((long) Float.floatToRawIntBits(f)) << 32);
    }

    public static final kt3 c() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.ArrowDownward", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarW = j33.w(20.0f, 12.0f, -1.41f, -1.41f);
        bj5VarW.h(13.0f, 16.17f);
        bj5VarW.n(4.0f);
        bj5VarW.g(-2.0f);
        bj5VarW.o(12.17f);
        bj5VarW.i(-5.58f, -5.59f);
        bj5VarW.h(4.0f, 12.0f);
        j33.t(bj5VarW, 8.0f, 8.0f, 8.0f, -8.0f);
        jt3.a(jt3Var, bj5VarW.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }
}
