package defpackage;

import com.pryshedko.mtisland.utils.shizuku.ShadeBlockUserService;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class xw7 {
    public static final long a = ee9.a(4.0f, 44.0f);
    public static final zf b = bg.a();

    public static final void a(final bv6 bv6Var, lu4 lu4Var, final xt6 xt6Var, final boolean z, float f, float f2, n93 n93Var, final float f3, final float f4, final ch5 ch5Var, final float f5, final float f6, final hw7 hw7Var, ra3 ra3Var, final int i, final int i2, final int i3) {
        int i4;
        float f7;
        int i5;
        ra3 ra3Var2;
        final lu4 lu4Var2;
        final float f8;
        final n93 n93Var2;
        final float f9;
        boolean z2;
        lu4 lu4Var3;
        int i6;
        n93 n93Var3;
        float f10;
        float f11;
        final float f12;
        final float f13;
        hu6 hu6Var = hu6.a;
        bv6Var.getClass();
        ra3Var.c0(-1460209524);
        if ((i & 6) == 0) {
            i4 = (ra3Var.f(hu6Var) ? 4 : 2) | i;
        } else {
            i4 = i;
        }
        if ((i & 48) == 0) {
            i4 |= (i & 64) == 0 ? ra3Var.f(bv6Var) : ra3Var.h(bv6Var) ? 32 : 16;
        }
        int i7 = i4 | 384;
        if ((i & 3072) == 0) {
            i7 |= ra3Var.f(xt6Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i7 |= ra3Var.g(z) ? 16384 : 8192;
        }
        int i8 = i3 & 16;
        if (i8 != 0) {
            i7 |= 196608;
            f7 = f;
        } else {
            f7 = f;
            if ((i & 196608) == 0) {
                i7 |= ra3Var.c(f7) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND;
            }
        }
        int i9 = i7 | 1572864;
        if ((i & 12582912) == 0) {
            i9 = i7 | 5767168;
        }
        if ((i & 100663296) == 0) {
            i9 |= ra3Var.c(f3) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i9 |= ra3Var.c(f4) ? 536870912 : 268435456;
        }
        int i10 = i9;
        if ((i2 & 6) == 0) {
            i5 = i2 | (ra3Var.f(ch5Var) ? 4 : 2);
        } else {
            i5 = i2;
        }
        if ((i2 & 48) == 0) {
            i5 |= ra3Var.c(f5) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i5 |= ra3Var.c(f6) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i5 |= ra3Var.g(false) ? 2048 : 1024;
        }
        int i11 = i5 | (ra3Var.h(hw7Var) ? 16384 : 8192);
        if (ra3Var.R(i10 & 1, ((i10 & 306783379) == 306783378 && (i11 & 9363) == 9362) ? false : true)) {
            ra3Var.W();
            int i12 = i & 1;
            lo8 lo8Var = wk1.a;
            if (i12 == 0 || ra3Var.A()) {
                float f14 = i8 != 0 ? 6.0f : f7;
                boolean z3 = ((57344 & i10) == 16384) | ((((i10 & 7168) ^ 3072) > 2048 && ra3Var.f(xt6Var)) || (i10 & 3072) == 2048) | ((i10 & 14) == 4);
                Object objO = ra3Var.O();
                if (z3 || objO == lo8Var) {
                    z2 = true;
                    objO = new au6(xt6Var, z, 1);
                    ra3Var.k0(objO);
                } else {
                    z2 = true;
                }
                f7 = f14;
                lu4Var3 = iu4.b;
                i6 = i10 & (-29360129);
                n93Var3 = (n93) objO;
                f10 = 2.0f;
            } else {
                ra3Var.U();
                int i13 = i10 & (-29360129);
                f10 = f2;
                n93Var3 = n93Var;
                i6 = i13;
                z2 = true;
                lu4Var3 = lu4Var;
            }
            ra3Var.q();
            float f15 = f10;
            n93 n93Var4 = n93Var3;
            float f16 = f7;
            final long jA = xt6Var.a(z, false);
            final long jA2 = xt6Var.a(z, z2);
            sk2 sk2Var = hw7Var.c;
            Object objO2 = ra3Var.O();
            if (objO2 == lo8Var) {
                objO2 = j33.g(0.0f, ra3Var);
            }
            fi5 fi5Var = (fi5) objO2;
            zf zfVar = xp1.a;
            final qz6 qz6VarB = wj.b(fi5Var.i(), sk2Var, null, ra3Var, 0, 28);
            Object objO3 = ra3Var.O();
            if (objO3 == lo8Var) {
                objO3 = new i7(fi5Var, (rp1) null, 7);
                ra3Var.k0(objO3);
            }
            f79.c((n93) objO3, ra3Var, mm7.a);
            final qz6 qz6VarA = wj.a(f4, hw7Var.a, null, ra3Var, (i6 >> 27) & 14, 12);
            sk2 sk2Var2 = hw7Var.b;
            Object objO4 = ra3Var.O();
            if (objO4 == lo8Var) {
                f11 = 0.0f;
                objO4 = a5a.k(new ch2(0.0f));
                ra3Var.k0(objO4);
            } else {
                f11 = 0.0f;
            }
            final oy4 oy4Var = (oy4) objO4;
            float f17 = f11;
            float f18 = ((ch2) ch5Var.U).U;
            if (f18 < f17) {
                f18 = f17;
            }
            z83 z83Var = ((iw7) ch5Var.V).U;
            i07 i07Var = ol1.n;
            qz6 qz6VarA2 = wj.a(((Number) z83Var.n(ra3Var.j(i07Var))).floatValue() * f18, sk2Var2, null, ra3Var, 0, 12);
            ra3Var2 = ra3Var;
            Object objJ = ra3Var2.j(i07Var);
            boolean zF = ra3Var2.f(qz6VarA2);
            Object objO5 = ra3Var2.O();
            if (zF || objO5 == lo8Var) {
                objO5 = new js0(oy4Var, qz6VarA2, null);
                ra3Var2.k0(objO5);
            }
            f79.d(ch5Var, objJ, (n93) objO5, ra3Var2);
            lu4 lu4VarD = ny9.d(nt6.e(nt6.c(lu4Var3, 1.0f), Math.max(Math.abs(f4) + f5, fh2.a(a))), ra3Var2.j(i07Var) == d64.V ? 180.0f : f17);
            final n93 n93Var5 = n93Var4;
            boolean zF2 = ((i6 & 458752) == 131072) | ra3Var2.f(qz6VarA) | ((i6 & 112) == 32 || ((i6 & 64) != 0 && ra3Var2.h(bv6Var))) | ra3Var2.f(qz6VarB) | ra3Var2.f(oy4Var) | ((((i6 & 234881024) ^ 100663296) > 67108864 && ra3Var2.c(f3)) || (i6 & 100663296) == 67108864) | ((((i11 & 112) ^ 48) > 32 && ra3Var2.c(f5)) || (i11 & 48) == 32) | ((((i11 & 896) ^ 384) > 256 && ra3Var2.c(f6)) || (i11 & 384) == 256) | ((((i11 & 7168) ^ 3072) > 2048 && ra3Var2.g(false)) || (i11 & 3072) == 2048) | ra3Var2.e(jA) | ra3Var2.e(jA2) | ((i6 & 3670016) == 1048576) | ra3Var2.f(n93Var5);
            Object objO6 = ra3Var2.O();
            if (zF2 || objO6 == lo8Var) {
                f12 = f15;
                f13 = f16;
                z83 z83Var2 = new z83() { // from class: qw7
                    @Override // defpackage.z83
                    public final Object n(Object obj) {
                        long j;
                        float f19;
                        int i14;
                        float f20;
                        float fC;
                        float f21;
                        float fC2;
                        lj2 lj2Var = (lj2) obj;
                        lj2Var.getClass();
                        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (lj2Var.d0() & 4294967295L)))) & 4294967295L);
                        float fIntBitsToFloat = Float.intBitsToFloat((int) (lj2Var.d() >> 32));
                        long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (lj2Var.d0() & 4294967295L)))) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32);
                        bv6 bv6Var2 = bv6Var;
                        int i15 = (int) (jFloatToRawIntBits >> 32);
                        int i16 = (int) (jFloatToRawIntBits2 >> 32);
                        long jFloatToRawIntBits3 = (((long) Float.floatToRawIntBits(((Float.intBitsToFloat(i16) - Float.intBitsToFloat(i15)) * bv6Var2.c()) + Float.intBitsToFloat(i15))) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (lj2Var.d0() & 4294967295L)))) & 4294967295L);
                        float f22 = ((ch2) qz6VarA.getValue()).U;
                        float fFloatValue = ((Number) qz6VarB.getValue()).floatValue();
                        float f23 = ((ch2) oy4Var.getValue()).U;
                        float fA0 = lj2Var.A0(bv6Var2.g0.a());
                        float f24 = f5;
                        int iA = ch2.a(f24, 0.0f);
                        float f25 = f13;
                        float f26 = f12;
                        if (iA > 0) {
                            float fC3 = lj2Var.C(f24) / 2.0f;
                            if (ch2.a(f25, 0.0f) > 0) {
                                fC2 = lj2Var.C(f25) + (lj2Var.C(fA0) / 2.0f);
                                f21 = 0.0f;
                            } else {
                                f21 = 0.0f;
                                fC2 = 0.0f;
                            }
                            f19 = f25;
                            j = jFloatToRawIntBits3;
                            long jFloatToRawIntBits4 = (((long) Float.floatToRawIntBits(f21)) & 4294967295L) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (jFloatToRawIntBits3 >> 32)) - fC2) << 32);
                            int i17 = (int) (jFloatToRawIntBits4 >> 32);
                            if (Float.intBitsToFloat(i17) - Float.intBitsToFloat(i15) > fC3) {
                                float f27 = f3;
                                float f28 = f21;
                                int iA2 = ch2.a(f27, f28);
                                i14 = i16;
                                long j2 = jA2;
                                if (iA2 <= 0 || ch2.b(f22, f28)) {
                                    f20 = f26;
                                    float fC4 = lj2Var.C(f24);
                                    float fC5 = lj2Var.C(f20);
                                    zf zfVarA = bg.a();
                                    long jFloatToRawIntBits5 = (((long) Float.floatToRawIntBits(fC5)) << 32) | (((long) Float.floatToRawIntBits(fC5)) & 4294967295L);
                                    long jFloatToRawIntBits6 = (((long) Float.floatToRawIntBits(fC3)) << 32) | (((long) Float.floatToRawIntBits(fC3)) & 4294967295L);
                                    float f29 = fC4 / 2.0f;
                                    zf.c(zfVarA, new p86(Float.intBitsToFloat(i15), Float.intBitsToFloat((int) (lj2Var.d0() & 4294967295L)) - f29, Float.intBitsToFloat(i17), Float.intBitsToFloat((int) (lj2Var.d0() & 4294967295L)) + f29, jFloatToRawIntBits6, jFloatToRawIntBits5, jFloatToRawIntBits5, jFloatToRawIntBits6));
                                    lj2.G0(lj2Var, zfVarA, j2, 0.0f, null, 60);
                                } else {
                                    long jA3 = p95.a(jFloatToRawIntBits, ln4.i((lj2Var.C(f24) / 2.0f) + Float.intBitsToFloat(i15)), f28, 2);
                                    long jA4 = p95.a(jFloatToRawIntBits4, Float.intBitsToFloat(i17) - (lj2Var.C(f24) / 2.0f), f28, 2);
                                    zf zfVar2 = xp1.a;
                                    zfVar2.l();
                                    float fC6 = lj2Var.C(f23);
                                    float fC7 = lj2Var.C(f27);
                                    double dAbs = Math.abs(lj2Var.C(f22));
                                    double dSin = (Math.sin(((double) ((fFloatValue * fC6) / fC7)) * 6.283185307179586d) * 1.0d * dAbs) + ((double) Float.intBitsToFloat((int) (lj2Var.d() & 4294967295L)));
                                    double d = 2.0d;
                                    int i18 = (int) (jA3 >> 32);
                                    zfVar2.i(Float.intBitsToFloat(i18), (float) (dSin / 2.0d));
                                    int iIntBitsToFloat = (int) Float.intBitsToFloat(i18);
                                    int i19 = new ox3(iIntBitsToFloat, (int) Float.intBitsToFloat((int) (jA4 >> 32)), 1).V;
                                    if (iIntBitsToFloat <= i19) {
                                        int i20 = iIntBitsToFloat;
                                        while (true) {
                                            double d2 = d;
                                            zfVar2.h(i20, (float) ((((Math.sin(((double) ((((i20 - iIntBitsToFloat) + fC6) * fFloatValue) / fC7)) * 6.283185307179586d) * 1.0d) * dAbs) + ((double) Float.intBitsToFloat((int) (lj2Var.d() & 4294967295L)))) / d2));
                                            if (i20 == i19) {
                                                break;
                                            }
                                            i20++;
                                            d = d2;
                                        }
                                    }
                                    f20 = f26;
                                    lj2.G0(lj2Var, zfVar2, j2, 0.0f, new a37(lj2Var.C(f24), 0.0f, 1, 1, 18), 52);
                                }
                            } else {
                                i14 = i16;
                                f20 = f26;
                            }
                        } else {
                            j = jFloatToRawIntBits3;
                            f19 = f25;
                            i14 = i16;
                            f20 = f26;
                        }
                        float f30 = f6;
                        if (ch2.a(f30, 0.0f) > 0) {
                            float fC8 = lj2Var.C(f30) / 2.0f;
                            float fC9 = lj2Var.C(f20);
                            float f31 = f19;
                            if (ch2.a(f31, 0.0f) > 0) {
                                fC = lj2Var.C(f31) + (lj2Var.C(fA0) / 2.0f);
                            } else {
                                fC = 0.0f;
                            }
                            float fIntBitsToFloat2 = Float.intBitsToFloat(i14) - fC;
                            int i21 = (int) (j >> 32);
                            if (Float.intBitsToFloat(i21) < fIntBitsToFloat2 - fC8) {
                                float fIntBitsToFloat3 = Float.intBitsToFloat(i21) + fC;
                                long jFloatToRawIntBits7 = (((long) Float.floatToRawIntBits(fC9)) << 32) | (((long) Float.floatToRawIntBits(fC9)) & 4294967295L);
                                long jFloatToRawIntBits8 = (((long) Float.floatToRawIntBits(fC8)) << 32) | (((long) Float.floatToRawIntBits(fC8)) & 4294967295L);
                                p86 p86VarB = py9.b(nv9.c((((long) Float.floatToRawIntBits(fIntBitsToFloat3)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (lj2Var.d0() & 4294967295L)) - (lj2Var.C(f30) / 2.0f))) & 4294967295L), (((long) Float.floatToRawIntBits(fIntBitsToFloat2 - Float.intBitsToFloat(i21))) << 32) | (((long) Float.floatToRawIntBits(lj2Var.C(f30))) & 4294967295L)), jFloatToRawIntBits7, jFloatToRawIntBits8, jFloatToRawIntBits8, jFloatToRawIntBits7);
                                zf zfVar3 = xw7.b;
                                zf.c(zfVar3, p86VarB);
                                lj2.G0(lj2Var, zfVar3, jA, 0.0f, null, 60);
                                zfVar3.l();
                                n93 n93Var6 = n93Var5;
                                if (n93Var6 != null) {
                                    float fIntBitsToFloat4 = Float.intBitsToFloat(i14) - fC8;
                                    n93Var6.k(lj2Var, new p95((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (lj2Var.d0() & 4294967295L)))) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat4) << 32)));
                                }
                            }
                        }
                        return mm7.a;
                    }
                };
                n93Var5 = n93Var5;
                ra3Var2.k0(z83Var2);
                objO6 = z83Var2;
            } else {
                f12 = f15;
                f13 = f16;
            }
            naa.a(lu4VarD, (z83) objO6, ra3Var2, 0);
            n93Var2 = n93Var5;
            f9 = f13;
            f8 = f12;
            lu4Var2 = lu4Var3;
        } else {
            ra3Var2 = ra3Var;
            ra3Var2.U();
            lu4Var2 = lu4Var;
            f8 = f2;
            n93Var2 = n93Var;
            f9 = f7;
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new n93() { // from class: rw7
                {
                    hu6 hu6Var2 = hu6.a;
                }

                @Override // defpackage.n93
                public final Object k(Object obj, Object obj2) {
                    hu6 hu6Var2 = hu6.a;
                    ((Integer) obj2).getClass();
                    int iJ = hv9.j(i | 1);
                    int iJ2 = hv9.j(i2);
                    xw7.a(bv6Var, lu4Var2, xt6Var, z, f9, f8, n93Var2, f3, f4, ch5Var, f5, f6, hw7Var, (ra3) obj, iJ, iJ2, i3);
                    return mm7.a;
                }
            };
        }
    }

    public static final void b(final float f, final z83 z83Var, final lu4 lu4Var, boolean z, final be1 be1Var, final x83 x83Var, xt6 xt6Var, nx4 nx4Var, float f2, float f3, ch5 ch5Var, float f4, float f5, hw7 hw7Var, final ij1 ij1Var, final ij1 ij1Var2, ra3 ra3Var, final int i) {
        final boolean z2;
        final xt6 xt6Var2;
        final nx4 nx4Var2;
        final float f6;
        final float f7;
        final ch5 ch5Var2;
        final float f8;
        final float f9;
        final hw7 hw7Var2;
        xt6 xt6VarF;
        ch5 ch5Var3;
        float f10;
        int i2;
        boolean z3;
        boolean z4;
        nx4 nx4Var3;
        float f11;
        float f12;
        hw7 hw7Var3;
        float f13;
        z83Var.getClass();
        ra3Var.c0(-856659635);
        int i3 = i | (ra3Var.c(f) ? 4 : 2) | (ra3Var.h(z83Var) ? 32 : 16) | (ra3Var.f(lu4Var) ? 256 : 128) | 3072 | (ra3Var.f(be1Var) ? 16384 : 8192) | (ra3Var.h(x83Var) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND) | 315097088;
        if (ra3Var.R(i3 & 1, (306783379 & i3) != 306783378)) {
            ra3Var.W();
            int i4 = i & 1;
            lo8 lo8Var = wk1.a;
            if (i4 == 0 || ra3Var.A()) {
                hu6 hu6Var = hu6.a;
                xt6VarF = hu6.f(ra3Var);
                Object objO = ra3Var.O();
                if (objO == lo8Var) {
                    objO = hi0.e(ra3Var);
                }
                float f14 = xp1.b;
                float f15 = xp1.c;
                ch5Var3 = xp1.d;
                f10 = f14;
                i2 = i3 & (-2117599233);
                z3 = true;
                z4 = true;
                nx4Var3 = (nx4) objO;
                f11 = f15;
                f12 = 4.0f;
                hw7Var3 = xp1.e;
                f13 = 16.0f;
            } else {
                ra3Var.U();
                xt6VarF = xt6Var;
                f10 = f2;
                f11 = f3;
                ch5Var3 = ch5Var;
                f12 = f4;
                f13 = f5;
                hw7Var3 = hw7Var;
                i2 = i3 & (-2117599233);
                z4 = true;
                z3 = z;
                nx4Var3 = nx4Var;
            }
            ra3Var.q();
            boolean z5 = z3;
            if ((((i2 & 57344) ^ 24576) <= 16384 || !ra3Var.f(be1Var)) && (i2 & 24576) != 16384) {
                z4 = false;
            }
            Object objO2 = ra3Var.O();
            if (z4 || objO2 == lo8Var) {
                objO2 = new bv6(f, 0, x83Var, be1Var);
                ra3Var.k0(objO2);
            }
            bv6 bv6Var = (bv6) objO2;
            bv6Var.V = x83Var;
            bv6Var.Z = z83Var;
            bv6Var.g(f);
            c(bv6Var, lu4Var, z5, null, nx4Var3, f10, f11, ch5Var3, f12, f13, hw7Var3, ij1Var, ij1Var2, ra3Var, ((i2 >> 3) & 112) | 24968, 3462);
            xt6Var2 = xt6VarF;
            z2 = z5;
            nx4Var2 = nx4Var3;
            f6 = f10;
            f7 = f11;
            ch5Var2 = ch5Var3;
            f8 = f12;
            f9 = f13;
            hw7Var2 = hw7Var3;
        } else {
            ra3Var.U();
            z2 = z;
            xt6Var2 = xt6Var;
            nx4Var2 = nx4Var;
            f6 = f2;
            f7 = f3;
            ch5Var2 = ch5Var;
            f8 = f4;
            f9 = f5;
            hw7Var2 = hw7Var;
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new n93(f, z83Var, lu4Var, z2, be1Var, x83Var, xt6Var2, nx4Var2, f6, f7, ch5Var2, f8, f9, hw7Var2, ij1Var, ij1Var2, i) { // from class: sw7
                public final /* synthetic */ float U;
                public final /* synthetic */ z83 V;
                public final /* synthetic */ lu4 W;
                public final /* synthetic */ boolean X;
                public final /* synthetic */ be1 Y;
                public final /* synthetic */ x83 Z;
                public final /* synthetic */ xt6 a0;
                public final /* synthetic */ nx4 b0;
                public final /* synthetic */ float c0;
                public final /* synthetic */ float d0;
                public final /* synthetic */ ch5 e0;
                public final /* synthetic */ float f0;
                public final /* synthetic */ float g0;
                public final /* synthetic */ hw7 h0;
                public final /* synthetic */ ij1 i0;
                public final /* synthetic */ ij1 j0;

                @Override // defpackage.n93
                public final Object k(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iJ = hv9.j(1);
                    xw7.b(this.U, this.V, this.W, this.X, this.Y, this.Z, this.a0, this.b0, this.c0, this.d0, this.e0, this.f0, this.g0, this.h0, this.i0, this.j0, (ra3) obj, iJ);
                    return mm7.a;
                }
            };
        }
    }

    public static final void c(final bv6 bv6Var, final lu4 lu4Var, final boolean z, xt6 xt6Var, final nx4 nx4Var, float f, float f2, final ch5 ch5Var, final float f3, final float f4, final hw7 hw7Var, final ij1 ij1Var, final ij1 ij1Var2, ra3 ra3Var, final int i, final int i2) {
        int i3;
        lu4 lu4Var2;
        nx4 nx4Var2;
        float f5;
        float f6;
        int i4;
        ij1 ij1Var3;
        ij1 ij1Var4;
        final xt6 xt6Var2;
        int i5;
        xt6 xt6VarF;
        ra3Var.c0(-1616567725);
        if ((i & 6) == 0) {
            i3 = ((i & 8) == 0 ? ra3Var.f(bv6Var) : ra3Var.h(bv6Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            lu4Var2 = lu4Var;
            i3 |= ra3Var.f(lu4Var2) ? 32 : 16;
        } else {
            lu4Var2 = lu4Var;
        }
        if ((i & 384) == 0) {
            i3 |= ra3Var.g(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= 1024;
        }
        if ((i & 24576) == 0) {
            nx4Var2 = nx4Var;
            i3 |= ra3Var.f(nx4Var2) ? 16384 : 8192;
        } else {
            nx4Var2 = nx4Var;
        }
        if ((196608 & i) == 0) {
            f5 = f;
            i3 |= ra3Var.c(f5) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND;
        } else {
            f5 = f;
        }
        if ((1572864 & i) == 0) {
            f6 = f2;
            i3 |= ra3Var.c(f6) ? 1048576 : 524288;
        } else {
            f6 = f2;
        }
        if ((i & 12582912) == 0) {
            i3 |= ra3Var.f(ch5Var) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i3 |= ra3Var.c(f3) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i3 |= ra3Var.c(f4) ? 536870912 : 268435456;
        }
        if ((i2 & 6) == 0) {
            i4 = i2 | (ra3Var.g(false) ? 4 : 2);
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= ra3Var.h(hw7Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            ij1Var3 = ij1Var;
            i4 |= ra3Var.h(ij1Var3) ? 256 : 128;
        } else {
            ij1Var3 = ij1Var;
        }
        if ((i2 & 3072) == 0) {
            ij1Var4 = ij1Var2;
            i4 |= ra3Var.h(ij1Var4) ? 2048 : 1024;
        } else {
            ij1Var4 = ij1Var2;
        }
        if (ra3Var.R(i3 & 1, ((i3 & 306783379) == 306783378 && (i4 & 1171) == 1170) ? false : true)) {
            ra3Var.W();
            if ((i & 1) == 0 || ra3Var.A()) {
                hu6 hu6Var = hu6.a;
                i5 = i3 & (-7169);
                xt6VarF = hu6.f(ra3Var);
            } else {
                ra3Var.U();
                i5 = i3 & (-7169);
                xt6VarF = xt6Var;
            }
            ra3Var.q();
            int i6 = i5 >> 3;
            int i7 = i4 << 6;
            d(((i5 << 3) & 896) | (i5 & 14) | 8 | (i6 & 112) | (i6 & 7168) | (57344 & i7) | (i7 & 458752), ij1Var3, ij1Var4, ra3Var, lu4Var2, nx4Var2, bv6Var, z);
            xt6Var2 = xt6VarF;
        } else {
            ra3Var.U();
            xt6Var2 = xt6Var;
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            final float f7 = f5;
            final float f8 = f6;
            m16VarT.d = new n93() { // from class: tw7
                @Override // defpackage.n93
                public final Object k(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iJ = hv9.j(i | 1);
                    int iJ2 = hv9.j(i2);
                    xw7.c(bv6Var, lu4Var, z, xt6Var2, nx4Var, f7, f8, ch5Var, f3, f4, hw7Var, ij1Var, ij1Var2, (ra3) obj, iJ, iJ2);
                    return mm7.a;
                }
            };
        }
    }

    public static final void d(int i, ij1 ij1Var, ij1 ij1Var2, ra3 ra3Var, lu4 lu4Var, nx4 nx4Var, bv6 bv6Var, boolean z) {
        int i2;
        bv6 bv6Var2;
        lu4 f67Var;
        ij1 ij1Var3 = ij1Var2;
        be1 be1Var = bv6Var.W;
        fi5 fi5Var = bv6Var.X;
        ra3Var.c0(-1129256261);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? ra3Var.f(bv6Var) : ra3Var.h(bv6Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ra3Var.g(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= ra3Var.f(lu4Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= ra3Var.f(nx4Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= ra3Var.h(ij1Var) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= ra3Var.h(ij1Var3) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND;
        }
        if (ra3Var.R(i2 & 1, (74899 & i2) != 74898)) {
            boolean z2 = ra3Var.j(ol1.n) == d64.V;
            bv6Var.e0 = z2;
            iu4 iu4Var = iu4.b;
            if (z) {
                he heVar = new he(11, bv6Var);
                dq5 dq5Var = h67.a;
                f67Var = new f67(bv6Var, nx4Var, null, heVar, 4);
            } else {
                f67Var = iu4Var;
            }
            vd5 vd5Var = bv6Var.i0;
            boolean zD = bv6Var.d();
            int i3 = i2 & 14;
            boolean z3 = i3 == 4 || ((i2 & 8) != 0 && ra3Var.h(bv6Var));
            Object objO = ra3Var.O();
            Object obj = wk1.a;
            if (z3 || objO == obj) {
                objO = new ou6(bv6Var, null, 1);
                ra3Var.k0(objO);
            }
            lu4 lu4VarA = dj2.a(iu4Var, bv6Var, vd5Var, z, nx4Var, zD, (o93) objO, z2);
            boolean z4 = z2;
            lu4 lu4VarR = nt6.r(z99.c(iu4Var, yt6.U));
            dl3 dl3Var = ty3.a;
            int i4 = i2;
            lu4 lu4VarC = c89.c(pk6.b(pk6.b(nt6.h(lu4Var.c(ct4.b), 4.0f, 16.0f, 0.0f, 0.0f, 12), false, new ku6(z, bv6Var, 1)).c(l2.a), true, new nw5(fi5Var.i(), new be1(be1Var.a, be1Var.b), bv6Var.U)), z, nx4Var);
            int i5 = bv6Var.U;
            float fI = fi5Var.i();
            bv6Var2 = bv6Var;
            lu4 lu4VarC2 = r99.c(lu4VarC, new vw7(z, bv6Var.Z, be1Var, i5, z4, fI, bv6Var.V)).c(f67Var).c(lu4VarA);
            boolean z5 = i3 == 4 || ((i4 & 8) != 0 && ra3Var.h(bv6Var2));
            Object objO2 = ra3Var.O();
            if (z5 || objO2 == obj) {
                objO2 = new nu6(1, bv6Var2);
                ra3Var.k0(objO2);
            }
            sn4 sn4Var = (sn4) objO2;
            int iHashCode = Long.hashCode(ra3Var.T);
            qk5 qk5VarL = ra3Var.l();
            lu4 lu4VarD = x29.d(ra3Var, lu4VarC2);
            qk1.h.getClass();
            ra3Var.e0();
            boolean z6 = ra3Var.S;
            x83 x83Var = u64.M0;
            if (z6) {
                ra3Var.k(x83Var);
            } else {
                ra3Var.n0();
            }
            xj1 xj1Var = m7a.a0;
            t58.e(xj1Var, ra3Var, sn4Var);
            xj1 xj1Var2 = m7a.Z;
            t58.e(xj1Var2, ra3Var, qk5VarL);
            n93 n93Var = m7a.b0;
            if (ra3Var.S || !oz3.d(ra3Var.O(), Integer.valueOf(iHashCode))) {
                ra3Var.k0(Integer.valueOf(iHashCode));
                ra3Var.b(n93Var, Integer.valueOf(iHashCode));
            }
            xj1 xj1Var3 = m7a.Y;
            t58.e(xj1Var3, ra3Var, lu4VarD);
            boolean z7 = i3 == 4 || ((i4 & 8) != 0 && ra3Var.h(bv6Var2));
            Object objO3 = ra3Var.O();
            if (z7 || objO3 == obj) {
                objO3 = new iu6(bv6Var2, 4);
                ra3Var.k0(objO3);
            }
            lu4 lu4VarC3 = ld9.c(lu4VarR, (z83) objO3);
            b30 b30Var = ro3.V;
            sn4 sn4VarD = o70.d(b30Var, false);
            int iHashCode2 = Long.hashCode(ra3Var.T);
            qk5 qk5VarL2 = ra3Var.l();
            lu4 lu4VarD2 = x29.d(ra3Var, lu4VarC3);
            ra3Var.e0();
            if (ra3Var.S) {
                ra3Var.k(x83Var);
            } else {
                ra3Var.n0();
            }
            t58.e(xj1Var, ra3Var, sn4VarD);
            t58.e(xj1Var2, ra3Var, qk5VarL2);
            if (ra3Var.S || !oz3.d(ra3Var.O(), Integer.valueOf(iHashCode2))) {
                ra3Var.k0(Integer.valueOf(iHashCode2));
                ra3Var.b(n93Var, Integer.valueOf(iHashCode2));
            }
            t58.e(xj1Var3, ra3Var, lu4VarD2);
            int i6 = 8 | i3;
            ij1Var.h(bv6Var2, ra3Var, Integer.valueOf(((i4 >> 9) & 112) | i6));
            ra3Var.p(true);
            lu4 lu4VarC4 = z99.c(iu4Var, yt6.V);
            sn4 sn4VarD2 = o70.d(b30Var, false);
            int iHashCode3 = Long.hashCode(ra3Var.T);
            qk5 qk5VarL3 = ra3Var.l();
            lu4 lu4VarD3 = x29.d(ra3Var, lu4VarC4);
            ra3Var.e0();
            if (ra3Var.S) {
                ra3Var.k(x83Var);
            } else {
                ra3Var.n0();
            }
            t58.e(xj1Var, ra3Var, sn4VarD2);
            t58.e(xj1Var2, ra3Var, qk5VarL3);
            if (ra3Var.S || !oz3.d(ra3Var.O(), Integer.valueOf(iHashCode3))) {
                ra3Var.k0(Integer.valueOf(iHashCode3));
                ra3Var.b(n93Var, Integer.valueOf(iHashCode3));
            }
            t58.e(xj1Var3, ra3Var, lu4VarD3);
            ij1Var3 = ij1Var2;
            ij1Var3.h(bv6Var2, ra3Var, Integer.valueOf(i6 | ((i4 >> 12) & 112)));
            ra3Var.p(true);
            ra3Var.p(true);
        } else {
            bv6Var2 = bv6Var;
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new ju6(bv6Var2, z, lu4Var, nx4Var, ij1Var, ij1Var3, i);
        }
    }
}
