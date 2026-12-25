package defpackage;

import com.pryshedko.mtisland.utils.shizuku.ShadeBlockUserService;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class u7a {
    public static kt3 a;

    public static final void a(final long j, final long j2, final long j3, final float f, final int i, final float f2, final z83 z83Var, final z83 z83Var2, final float f3, ra3 ra3Var, final int i2) {
        int i3;
        float f4;
        ra3 ra3Var2;
        final zg5 zg5Var;
        z83Var.getClass();
        z83Var2.getClass();
        ra3Var.c0(910145565);
        if ((i2 & 6) == 0) {
            i3 = (ra3Var.e(j) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= ra3Var.e(j2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= ra3Var.e(j3) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= ra3Var.c(f) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= ra3Var.d(i) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            f4 = f2;
            i3 |= ra3Var.c(f4) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND;
        } else {
            f4 = f2;
        }
        if ((i2 & 1572864) == 0) {
            i3 |= ra3Var.h(z83Var) ? 1048576 : 524288;
        }
        if ((i2 & 12582912) == 0) {
            i3 |= ra3Var.h(z83Var2) ? 8388608 : 4194304;
        }
        if ((i2 & 100663296) == 0) {
            i3 |= ra3Var.c(f3) ? 67108864 : 33554432;
        }
        if (ra3Var.R(i3 & 1, (i3 & 38347923) != 38347922)) {
            Object objO = ra3Var.O();
            lo8 lo8Var = wk1.a;
            if (objO == lo8Var) {
                objO = j33.h(0, ra3Var);
            }
            gi5 gi5Var = (gi5) objO;
            Object objO2 = ra3Var.O();
            if (objO2 == lo8Var) {
                objO2 = a5a.k(Boolean.FALSE);
                ra3Var.k0(objO2);
            }
            oy4 oy4Var = (oy4) objO2;
            int i4 = i3;
            final qz6 qz6VarB = wj.b(f4, u2a.e(1.0f, ((Boolean) oy4Var.getValue()).booleanValue() ? 10000.0f : 1500.0f, null, 4), "labelSliderValue", ra3Var, ((i4 >> 15) & 14) | 3072, 20);
            if (i != -1) {
                ra3Var.a0(-1523417126);
                zg5 zg5VarB = r89.b(i, ra3Var, (i4 >> 12) & 14);
                ra3Var.p(false);
                zg5Var = zg5VarB;
            } else {
                ra3Var.a0(18743296);
                ra3Var.p(false);
                zg5Var = null;
            }
            int i5 = i4 & 14;
            boolean z = i5 == 4;
            Object objO3 = ra3Var.O();
            if (z || objO3 == lo8Var) {
                objO3 = new o40(5, j);
                ra3Var.k0(objO3);
            }
            final o40 o40Var = (o40) objO3;
            final wc7 wc7VarC = caa.c(ra3Var);
            final hd7 hd7VarA = hd7.a(((hn4) ra3Var.j(jn4.a)).b.h, 0L, jaa.f(15), n63.c0, null, 0L, 0L, null, null, 0, 16777145);
            lu4 lu4VarC = nt6.c(nt6.e(iu4.b, f), 1.0f);
            Object objO4 = ra3Var.O();
            if (objO4 == lo8Var) {
                objO4 = new g31(gi5Var, 3);
                ra3Var.k0(objO4);
            }
            lu4 lu4VarC2 = ld9.c(lu4VarC, (z83) objO4);
            boolean z2 = (29360128 & i4) == 8388608;
            Object objO5 = ra3Var.O();
            if (z2 || objO5 == lo8Var) {
                objO5 = new q54(oy4Var, z83Var2, 0);
                ra3Var.k0(objO5);
            }
            z83 z83Var3 = (z83) objO5;
            boolean z3 = (3670016 & i4) == 1048576;
            Object objO6 = ra3Var.O();
            if (z3 || objO6 == lo8Var) {
                objO6 = new s61(29, gi5Var, z83Var);
                ra3Var.k0(objO6);
            }
            z83 z83Var4 = (z83) objO6;
            lu4VarC2.getClass();
            z83Var4.getClass();
            he heVar = new he(2, z83Var4);
            mm7 mm7Var = mm7.a;
            lu4 lu4VarA = h67.a(h67.a(lu4VarC2, mm7Var, heVar), mm7Var, new yt1(z83Var3, z83Var4, 0));
            boolean zF = ((i4 & 458752) == 131072) | ((i4 & 896) == 256) | ra3Var.f(qz6VarB) | ((i4 & 112) == 32) | ra3Var.h(zg5Var) | ((234881024 & i4) == 67108864) | ra3Var.f(o40Var) | ra3Var.f(wc7VarC) | ra3Var.f(hd7VarA) | (i5 == 4);
            Object objO7 = ra3Var.O();
            if (zF || objO7 == lo8Var) {
                ra3Var2 = ra3Var;
                z83 z83Var5 = new z83() { // from class: r54
                    @Override // defpackage.z83
                    public final Object n(Object obj) throws Throwable {
                        float f5;
                        long j4;
                        long j5;
                        long j6;
                        o40 o40Var2 = o40Var;
                        long j7 = j;
                        lj2 lj2Var = (lj2) obj;
                        lj2Var.getClass();
                        float fIntBitsToFloat = Float.intBitsToFloat((int) (lj2Var.d() & 4294967295L));
                        float f6 = fIntBitsToFloat / 2.0f;
                        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f6)) << 32) | (((long) Float.floatToRawIntBits(f6)) & 4294967295L);
                        lj2.K(lj2Var, j3, 0L, 0L, jFloatToRawIntBits, null, 0.0f, 246);
                        float fB = xu9.b(((Float.intBitsToFloat((int) (lj2Var.d() >> 32)) - fIntBitsToFloat) * ((Number) qz6VarB.getValue()).floatValue()) + fIntBitsToFloat, fIntBitsToFloat, Float.intBitsToFloat((int) (lj2Var.d() >> 32)));
                        long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(fB)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & 4294967295L);
                        long j8 = j2;
                        lj2.K(lj2Var, j8, 0L, jFloatToRawIntBits2, jFloatToRawIntBits, null, 0.0f, 242);
                        float fC = lj2Var.C(14.0f);
                        zg5 zg5Var2 = zg5Var;
                        float f7 = f3;
                        if (zg5Var2 != null) {
                            long jI = zg5Var2.i();
                            int i6 = (int) (jI & 4294967295L);
                            float fIntBitsToFloat2 = (fIntBitsToFloat - Float.intBitsToFloat(i6)) / 2.0f;
                            f5 = 2.0f;
                            long jFloatToRawIntBits3 = (((long) Float.floatToRawIntBits((Float.intBitsToFloat(i6) / 2.0f) + fIntBitsToFloat2)) & 4294967295L) | (((long) Float.floatToRawIntBits((Float.intBitsToFloat((int) (jI >> 32)) / 2.0f) + fC)) << 32);
                            ic1 ic1VarJ = lj2Var.J();
                            long jY = ic1VarJ.y();
                            ic1VarJ.q().m();
                            try {
                                ((i36) ic1VarJ.V).R(f7, jFloatToRawIntBits3);
                                ((i36) lj2Var.J().V).U(fC, fIntBitsToFloat2);
                                j6 = jY;
                                try {
                                    try {
                                        zg5Var2.g(lj2Var, jI, 1.0f, o40Var2);
                                        ((i36) lj2Var.J().V).U(-fC, -fIntBitsToFloat2);
                                        uq1.r(ic1VarJ, j6);
                                    } catch (Throwable th) {
                                        th = th;
                                        uq1.r(ic1VarJ, j6);
                                        throw th;
                                    }
                                } catch (Throwable th2) {
                                    ((i36) lj2Var.J().V).U(-fC, -fIntBitsToFloat2);
                                    throw th2;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                j6 = jY;
                            }
                        } else {
                            f5 = 2.0f;
                        }
                        sc7 sc7VarA = wc7.a(wc7VarC, ln4.i(f2 * 100.0f) + "%", hd7VarA, 0, 0L, 1020);
                        long j9 = sc7VarA.c;
                        long jFloatToRawIntBits4 = (((long) Float.floatToRawIntBits((Float.intBitsToFloat((int) (lj2Var.d() >> 32)) - fC) - (((int) (f7 == 0.0f ? j9 >> 32 : j9 & 4294967295L)) / f5))) << 32) | (((long) Float.floatToRawIntBits(f6)) & 4294967295L);
                        long jFloatToRawIntBits5 = (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (jFloatToRawIntBits4 >> 32)) - (((int) (j9 >> 32)) / f5))) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (jFloatToRawIntBits4 & 4294967295L)) - (((int) (j9 & 4294967295L)) / f5))) & 4294967295L);
                        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (lj2Var.d() & 4294967295L));
                        ic1 ic1VarJ2 = lj2Var.J();
                        long jY2 = ic1VarJ2.y();
                        ic1VarJ2.q().m();
                        try {
                            ((i36) ic1VarJ2.V).F(0.0f, 0.0f, fB, fIntBitsToFloat3, 1);
                            ic1 ic1VarJ3 = lj2Var.J();
                            long jY3 = ic1VarJ3.y();
                            ic1VarJ3.q().m();
                            try {
                                ((i36) ic1VarJ3.V).R(f7, jFloatToRawIntBits4);
                                j4 = jY3;
                                try {
                                    eaa.b(lj2Var, sc7VarA, j7, jFloatToRawIntBits5);
                                    ic1VarJ3.q().j();
                                    ic1VarJ3.H(j4);
                                    ic1VarJ2.q().j();
                                    ic1VarJ2.H(jY2);
                                    float fIntBitsToFloat4 = Float.intBitsToFloat((int) (lj2Var.d() >> 32));
                                    float fIntBitsToFloat5 = Float.intBitsToFloat((int) (lj2Var.d() & 4294967295L));
                                    ic1 ic1VarJ4 = lj2Var.J();
                                    long jY4 = ic1VarJ4.y();
                                    ic1VarJ4.q().m();
                                    try {
                                        ((i36) ic1VarJ4.V).F(fB, 0.0f, fIntBitsToFloat4, fIntBitsToFloat5, 1);
                                        ic1 ic1VarJ5 = lj2Var.J();
                                        long jY5 = ic1VarJ5.y();
                                        ic1VarJ5.q().m();
                                        try {
                                            ((i36) ic1VarJ5.V).R(f7, jFloatToRawIntBits4);
                                            j5 = jY5;
                                            try {
                                                eaa.b(lj2Var, sc7VarA, j8, jFloatToRawIntBits5);
                                                ic1VarJ5.q().j();
                                                ic1VarJ5.H(j5);
                                                uq1.r(ic1VarJ4, jY4);
                                                return mm7.a;
                                            } catch (Throwable th4) {
                                                th = th4;
                                                ic1VarJ5.q().j();
                                                ic1VarJ5.H(j5);
                                                throw th;
                                            }
                                        } catch (Throwable th5) {
                                            th = th5;
                                            j5 = jY5;
                                        }
                                    } catch (Throwable th6) {
                                        uq1.r(ic1VarJ4, jY4);
                                        throw th6;
                                    }
                                } catch (Throwable th7) {
                                    th = th7;
                                    ic1VarJ3.q().j();
                                    ic1VarJ3.H(j4);
                                    throw th;
                                }
                            } catch (Throwable th8) {
                                th = th8;
                                j4 = jY3;
                            }
                        } catch (Throwable th9) {
                            uq1.r(ic1VarJ2, jY2);
                            throw th9;
                        }
                    }
                };
                ra3Var2.k0(z83Var5);
                objO7 = z83Var5;
            } else {
                ra3Var2 = ra3Var;
            }
            naa.a(lu4VarA, (z83) objO7, ra3Var2, 0);
        } else {
            ra3Var2 = ra3Var;
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new n93() { // from class: s54
                @Override // defpackage.n93
                public final Object k(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iJ = hv9.j(i2 | 1);
                    u7a.a(j, j2, j3, f, i, f2, z83Var, z83Var2, f3, (ra3) obj, iJ);
                    return mm7.a;
                }
            };
        }
    }

    public static final p34 b(p34 p34Var) {
        return p34Var.c().h() ? p34Var : new u85(p34Var);
    }

    public static final kt3 c() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.SyncDisabled", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5Var = new bj5(0);
        bj5Var.j(10.0f, 6.35f);
        bj5Var.n(4.26f);
        bj5Var.e(-0.66f, 0.17f, -1.29f, 0.43f, -1.88f, 0.75f);
        bj5Var.i(1.5f, 1.5f);
        bj5Var.e(0.13f, -0.05f, 0.25f, -0.11f, 0.38f, -0.16f);
        bj5Var.c();
        bj5Var.j(20.0f, 12.0f);
        bj5Var.e(0.0f, -2.21f, -0.91f, -4.2f, -2.36f, -5.64f);
        uq1.B(bj5Var, 20.0f, 4.0f, -6.0f, 6.0f);
        bj5Var.i(2.24f, -2.24f);
        bj5Var.d(17.32f, 8.85f, 18.0f, 10.34f, 18.0f, 12.0f);
        bj5Var.e(0.0f, 0.85f, -0.19f, 1.65f, -0.51f, 2.38f);
        bj5Var.i(1.5f, 1.5f);
        bj5Var.d(19.63f, 14.74f, 20.0f, 13.41f, 20.0f, 12.0f);
        hi0.y(bj5Var, 4.27f, 4.0f, 2.86f, 5.41f);
        bj5Var.i(2.36f, 2.36f);
        bj5Var.d(4.45f, 8.99f, 4.0f, 10.44f, 4.0f, 12.0f);
        bj5Var.e(0.0f, 2.21f, 0.91f, 4.2f, 2.36f, 5.64f);
        uq1.B(bj5Var, 4.0f, 20.0f, 6.0f, -6.0f);
        bj5Var.i(-2.24f, 2.24f);
        bj5Var.d(6.68f, 15.15f, 6.0f, 13.66f, 6.0f, 12.0f);
        bj5Var.e(0.0f, -1.0f, 0.25f, -1.94f, 0.68f, -2.77f);
        bj5Var.i(8.08f, 8.08f);
        bj5Var.e(-0.25f, 0.13f, -0.5f, 0.24f, -0.76f, 0.34f);
        bj5Var.o(2.09f);
        bj5Var.e(0.8f, -0.21f, 1.55f, -0.54f, 2.23f, -0.96f);
        bj5Var.i(2.58f, 2.58f);
        j33.x(bj5Var, 1.41f, -1.41f, 4.27f, 4.0f);
        jt3.a(jt3Var, bj5Var.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }
}
