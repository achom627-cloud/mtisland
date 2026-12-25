package defpackage;

import com.pryshedko.mtisland.utils.shizuku.ShadeBlockUserService;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ud9 {
    public static final void a(lu4 lu4Var, long j, long j2, float f, be1 be1Var, z83 z83Var, x83 x83Var, ra3 ra3Var, int i) {
        int i2;
        lj ljVar;
        lu4Var.getClass();
        z83Var.getClass();
        x83Var.getClass();
        ra3Var.c0(-460967508);
        if ((i & 6) == 0) {
            i2 = (ra3Var.f(lu4Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ra3Var.e(j) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= ra3Var.e(j2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= ra3Var.c(f) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= ra3Var.f(be1Var) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= ra3Var.h(z83Var) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND;
        }
        if ((1572864 & i) == 0) {
            i2 |= ra3Var.h(x83Var) ? 1048576 : 524288;
        }
        int i3 = i2;
        if (ra3Var.R(i3 & 1, (i3 & 599187) != 599186)) {
            Object objO = ra3Var.O();
            rp1 rp1Var = null;
            lo8 lo8Var = wk1.a;
            if (objO == lo8Var) {
                objO = a5a.k(null);
                ra3Var.k0(objO);
            }
            oy4 oy4Var = (oy4) objO;
            bv6 bv6Var = (bv6) oy4Var.getValue();
            boolean zD = bv6Var != null ? bv6Var.d() : false;
            qz6 qz6VarB = wj.b(zD ? 1.0f : 0.0f, u2a.e(0.55f, 400.0f, null, 4), null, ra3Var, 48, 28);
            Object objO2 = ra3Var.O();
            if (objO2 == lo8Var) {
                objO2 = pk4.a(1.0f);
                ra3Var.k0(objO2);
            }
            lj ljVar2 = (lj) objO2;
            Object objO3 = ra3Var.O();
            if (objO3 == lo8Var) {
                objO3 = a5a.k(Boolean.FALSE);
                ra3Var.k0(objO3);
            }
            oy4 oy4Var2 = (oy4) objO3;
            Boolean boolValueOf = Boolean.valueOf(zD);
            boolean zG = ra3Var.g(zD) | ra3Var.h(ljVar2);
            Object objO4 = ra3Var.O();
            if (zG || objO4 == lo8Var) {
                ljVar = ljVar2;
                objO4 = new vn1(zD, ljVar, oy4Var2, rp1Var, 1);
                ra3Var.k0(objO4);
            } else {
                ljVar = ljVar2;
            }
            f79.c((n93) objO4, ra3Var, boolValueOf);
            ru6.b(f, z83Var, ze9.k(lu4Var, 8.0f, 0.0f, 2), false, x83Var, null, null, be1Var, 0, fz8.a, i29.c(-1029478323, new te3(oy4Var, j, j2, qz6VarB, ljVar, 2), ra3Var), ra3Var, ((i3 >> 9) & 14) | 805306368 | ((i3 >> 12) & 112) | (57344 & (i3 >> 6)) | (29360128 & (i3 << 9)), 360);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new hg2(lu4Var, j, j2, f, be1Var, z83Var, x83Var, i);
        }
    }

    public static final void b(final bv6 bv6Var, final long j, final long j2, x83 x83Var, x83 x83Var2, ra3 ra3Var, int i) {
        int i2;
        x83 x83Var3;
        x83 x83Var4;
        ra3Var.c0(1848535277);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? ra3Var.f(bv6Var) : ra3Var.h(bv6Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ra3Var.e(j) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= ra3Var.e(j2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            x83Var3 = x83Var;
            i2 |= ra3Var.h(x83Var3) ? 2048 : 1024;
        } else {
            x83Var3 = x83Var;
        }
        if ((i & 24576) == 0) {
            x83Var4 = x83Var2;
            i2 |= ra3Var.h(x83Var4) ? 16384 : 8192;
        } else {
            x83Var4 = x83Var2;
        }
        if (ra3Var.R(i2 & 1, (i2 & 9363) != 9362)) {
            lu4 lu4VarE = nt6.e(nt6.c(iu4.b, 1.0f), 6.0f);
            boolean z = ((i2 & 14) == 4 || ((i2 & 8) != 0 && ra3Var.h(bv6Var))) | ((i2 & 7168) == 2048) | ((57344 & i2) == 16384) | ((i2 & 896) == 256) | ((i2 & 112) == 32);
            Object objO = ra3Var.O();
            if (z || objO == wk1.a) {
                final x83 x83Var5 = x83Var3;
                final x83 x83Var6 = x83Var4;
                z83 z83Var = new z83() { // from class: ig2
                    @Override // defpackage.z83
                    public final Object n(Object obj) {
                        float f;
                        lj2 lj2Var = (lj2) obj;
                        lj2Var.getClass();
                        bv6 bv6Var2 = bv6Var;
                        be1 be1Var = bv6Var2.W;
                        float f2 = be1Var.b;
                        float f3 = be1Var.a;
                        float f4 = f2 - f3;
                        Float fValueOf = Float.valueOf(f4);
                        if (f4 <= 0.0f) {
                            fValueOf = null;
                        }
                        float fB = xu9.b((bv6Var2.X.i() - f3) / (fValueOf != null ? fValueOf.floatValue() : 1.0f), 0.0f, 1.0f);
                        float fC = lj2Var.C(6.0f);
                        float f5 = 2.0f;
                        float f6 = fC / 2.0f;
                        char c = ' ';
                        int iC = (int) ((lj2Var.C(3.0f) + Float.intBitsToFloat((int) (lj2Var.d() >> 32))) / (lj2Var.C(3.0f) + fC));
                        if (iC < 2) {
                            iC = 2;
                        }
                        float fIntBitsToFloat = (Float.intBitsToFloat((int) (lj2Var.d() >> 32)) - fC) / (iC - 1);
                        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (lj2Var.d() & 4294967295L)) / 2.0f;
                        float f7 = iC;
                        float f8 = fB * f7;
                        float fB2 = (xu9.b(f8 - 0.5f, 0.0f, f7 - 1.0f) * fIntBitsToFloat) + f6;
                        float fFloatValue = ((Number) x83Var5.c()).floatValue();
                        float fC2 = lj2Var.C(36.0f);
                        float fC3 = lj2Var.C(3.5f);
                        float fFloatValue2 = ((Number) x83Var6.c()).floatValue();
                        float fMax = Math.max(fB2, Float.intBitsToFloat((int) (lj2Var.d() >> 32)) - fB2) * fFloatValue2;
                        float f9 = fC * 2.5f;
                        int i3 = 0;
                        while (i3 < iC) {
                            float f10 = i3;
                            float fSignum = (fIntBitsToFloat * f10) + f6;
                            float f11 = fSignum - fB2;
                            float fAbs = Math.abs(f11);
                            char c2 = c;
                            if (fFloatValue <= 0.0f || fAbs >= fC2) {
                                f = 1.0f;
                            } else {
                                float fB3 = xu9.b(1.0f - (fAbs / fC2), 0.0f, 1.0f);
                                f = ((3.0f - (fB3 * f5)) * fB3 * fB3 * fFloatValue * 0.55f) + 1.0f;
                                fSignum += Math.signum(f11) * fC3 * fFloatValue * ((float) Math.sin((3.1415927f * fAbs) / fC2));
                            }
                            if (fFloatValue2 < 1.0f) {
                                float fAbs2 = Math.abs(fAbs - fMax) / f9;
                                if (fAbs2 < 1.0f) {
                                    f += (1.0f - (fAbs2 * fAbs2)) * (1.0f - fFloatValue2) * 0.45f;
                                }
                            }
                            float f12 = f6 * f;
                            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fSignum)) << c2) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L);
                            float f13 = fB2;
                            int i4 = i3;
                            int i5 = iC;
                            lj2.x(lj2Var, j2, f12, jFloatToRawIntBits, null, 0, 120);
                            float fB4 = xu9.b(f8 - f10, 0.0f, 1.0f);
                            float fA = j33.a(fB4, 2.0f, 3.0f, fB4 * fB4);
                            if (fA > 0.0f) {
                                long j3 = j;
                                lj2.x(lj2Var, ef1.b(ef1.e(j3) * fA, j3), uq1.z(fA, 0.55f, 0.45f, f12), jFloatToRawIntBits, null, 0, 120);
                            }
                            i3 = i4 + 1;
                            iC = i5;
                            fB2 = f13;
                            f5 = 2.0f;
                            f6 = f6;
                            c = c2;
                        }
                        return mm7.a;
                    }
                };
                ra3Var.k0(z83Var);
                objO = z83Var;
            }
            naa.a(lu4VarE, (z83) objO, ra3Var, 6);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new jg2(bv6Var, j, j2, x83Var, x83Var2, i, 0);
        }
    }

    public static final void c(n6 n6Var, ra3 ra3Var, int i) {
        n6Var.getClass();
        ra3Var.c0(-2064383098);
        int i2 = i | (ra3Var.h(n6Var) ? 4 : 2);
        if (ra3Var.R(i2 & 1, (i2 & 3) != 2)) {
            oy4 oy4VarC = a5a.c(n6Var.p, ra3Var);
            lu4 lu4VarE = x79.e(nt6.c, 22.0f, 0.0f, 0.0f, ra3Var, 14);
            int i3 = st6.a;
            wf5 wf5VarD = ze9.d(0.0f, 0.0f, 0.0f, x79.h(ra3Var) + 98.0f, 7);
            boolean zF = ra3Var.f(oy4VarC) | ((i2 & 14) == 4 || ra3Var.h(n6Var));
            Object objO = ra3Var.O();
            if (zF || objO == wk1.a) {
                objO = new z94(17, n6Var, oy4VarC);
                ra3Var.k0(objO);
            }
            s8a.a(lu4VarE, null, wf5VarD, null, null, null, false, null, (z83) objO, ra3Var, 0, 506);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new k6(n6Var, i, 9);
        }
    }

    public static final void d(k21 k21Var, ra3 ra3Var, int i) {
        Object kn5Var;
        oy4 oy4Var;
        oy4 oy4Var2;
        gi5 gi5Var;
        oy4 oy4Var3;
        oy4 oy4Var4;
        Object obj;
        k21 k21Var2 = k21Var;
        k21Var2.getClass();
        ra3Var.c0(401191644);
        int i2 = (ra3Var.h(k21Var2) ? 4 : 2) | i;
        if (ra3Var.R(i2 & 1, (i2 & 3) != 2)) {
            qx0 qx0Var = (qx0) ra3Var.j(xq7.b);
            ed0 ed0Var = (ed0) ra3Var.j(xq7.c);
            pg1 pg1Var = (pg1) ra3Var.j(xq7.a);
            boolean z = ed0Var.Q;
            float f = ed0Var.r;
            mt0 mt0Var = ed0Var.K;
            mt0 mt0Var2 = mt0.V;
            float f2 = f - (mt0Var == mt0Var2 ? 0.0f : 6.0f);
            if (mt0Var == mt0Var2 && !m69.c(k21Var2)) {
                f2 = 16.0f;
            }
            float f3 = f2;
            float f4 = ed0Var.s;
            Object objO = ra3Var.O();
            Object obj2 = wk1.a;
            if (objO == obj2) {
                objO = Integer.valueOf(ed0Var.p());
                ra3Var.k0(objO);
            }
            int iIntValue = ((Number) objO).intValue();
            Object objO2 = ra3Var.O();
            if (objO2 == obj2) {
                objO2 = j33.h(0, ra3Var);
            }
            gi5 gi5Var2 = (gi5) objO2;
            boolean zD = j89.d(ra3Var);
            boolean zE = ra3Var.e(k21Var2.u) | ra3Var.f(pg1Var);
            Object objO3 = ra3Var.O();
            if (zE || objO3 == obj2) {
                objO3 = pg1Var.d(Long.valueOf(k21Var2.u));
                ra3Var.k0(objO3);
            }
            hf1 hf1Var = (hf1) objO3;
            boolean zF = ra3Var.f(hf1Var) | ra3Var.g(zD);
            Object objO4 = ra3Var.O();
            if (zF || objO4 == obj2) {
                objO4 = a5a.k(new zn5(hf1Var.c(zD), hf1Var.d(zD), hf1Var.b(zD)));
                ra3Var.k0(objO4);
            }
            oy4 oy4Var5 = (oy4) objO4;
            oy4 oy4VarC = a5a.c(qx0Var.q0, ra3Var);
            Object objO5 = ra3Var.O();
            if (objO5 == obj2) {
                objO5 = a5a.k(null);
                ra3Var.k0(objO5);
            }
            oy4 oy4Var6 = (oy4) objO5;
            Object objO6 = ra3Var.O();
            if (objO6 == obj2) {
                objO6 = a5a.k(null);
                ra3Var.k0(objO6);
            }
            oy4 oy4Var7 = (oy4) objO6;
            Object objO7 = ra3Var.O();
            if (objO7 == obj2) {
                objO7 = a5a.k(null);
                ra3Var.k0(objO7);
            }
            oy4 oy4Var8 = (oy4) objO7;
            Object objO8 = ra3Var.O();
            if (objO8 == obj2) {
                objO8 = a5a.k(new zn5(((zn5) oy4Var5.getValue()).a, ((zn5) oy4Var5.getValue()).b, ((zn5) oy4Var5.getValue()).c));
                ra3Var.k0(objO8);
            }
            oy4 oy4Var9 = (oy4) objO8;
            int i3 = i2 & 14;
            boolean zH = ra3Var.h(qx0Var) | (i3 == 4 || ra3Var.h(k21Var2)) | ra3Var.f(oy4Var5);
            Object objO9 = ra3Var.O();
            if (zH || objO9 == obj2) {
                oy4Var = oy4Var6;
                oy4Var2 = oy4Var8;
                gi5Var = gi5Var2;
                oy4Var3 = oy4Var7;
                oy4Var4 = oy4Var9;
                obj = obj2;
                kn5Var = new kn5(qx0Var, k21Var, oy4Var, oy4Var3, oy4Var5, oy4Var4, oy4Var2, gi5Var, null, 1);
                ra3Var.k0(kn5Var);
            } else {
                oy4Var4 = oy4Var9;
                kn5Var = objO9;
                oy4Var = oy4Var6;
                obj = obj2;
                oy4Var2 = oy4Var8;
                gi5Var = gi5Var2;
                oy4Var3 = oy4Var7;
            }
            f79.c((n93) kn5Var, ra3Var, qx0Var);
            cp5 cp5Var = (cp5) oy4VarC.getValue();
            if (cp5Var == null) {
                ra3Var.a0(-1001804650);
                Object objO10 = ra3Var.O();
                if (objO10 == obj) {
                    objO10 = new ib4(5);
                    ra3Var.k0(objO10);
                }
                cp5 cp5Var2 = new cp5(0L, 0L, (z83) objO10);
                ra3Var.p(false);
                cp5Var = cp5Var2;
            } else {
                ra3Var.a0(-1001805394);
                ra3Var.p(false);
            }
            tm5 tm5Var = (tm5) oy4Var.getValue();
            yp5 yp5Var = (yp5) oy4Var3.getValue();
            ao5 ao5Var = (ao5) oy4Var2.getValue();
            zn5 zn5Var = (zn5) oy4Var4.getValue();
            int iA = gi5Var.a();
            boolean zH2 = ra3Var.h(qx0Var);
            Object objO11 = ra3Var.O();
            if (zH2 || objO11 == obj) {
                objO11 = new zq(qx0Var, 8);
                ra3Var.k0(objO11);
            }
            g77 g77Var = k21.h1;
            cp5 cp5Var3 = cp5Var;
            k21Var2 = k21Var;
            yd9.b(k21Var2, cp5Var3, tm5Var, yp5Var, ao5Var, zn5Var, z, f3, f4, iIntValue, iA, (z83) objO11, ra3Var, i3 | 805339720, 0);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new iq0(k21Var2, i, 1);
        }
    }
}
