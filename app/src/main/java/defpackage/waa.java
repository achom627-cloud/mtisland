package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class waa {
    public static kt3 a;

    /* JADX WARN: Code duplicated, block: B:120:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:123:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:125:0x0306  */
    /* JADX WARN: Code duplicated, block: B:128:0x0322  */
    /* JADX WARN: Code duplicated, block: B:133:0x0337  */
    /* JADX WARN: Code duplicated, block: B:135:0x033d  */
    /* JADX WARN: Code duplicated, block: B:143:0x035c  */
    /* JADX WARN: Code duplicated, block: B:149:0x037f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:150:0x0381  */
    /* JADX WARN: Code duplicated, block: B:151:0x0385  */
    /* JADX WARN: Code duplicated, block: B:155:0x039b  */
    /* JADX WARN: Code duplicated, block: B:161:0x03c1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:162:0x03c3  */
    /* JADX WARN: Code duplicated, block: B:163:0x03c7  */
    /* JADX WARN: Code duplicated, block: B:167:0x03dd  */
    /* JADX WARN: Code duplicated, block: B:170:0x0408  */
    /* JADX WARN: Code duplicated, block: B:174:0x0441  */
    /* JADX WARN: Code duplicated, block: B:180:0x0461  */
    public static final void a(boolean z, lu4 lu4Var, long j, boolean z2, float f, ra3 ra3Var, int i) {
        lu4 lu4Var2;
        ra3 ra3Var2;
        float f2;
        Object objU;
        lo8 lo8Var;
        Object objU2;
        float f3;
        boolean z3;
        float f4;
        boolean zF;
        Object objO;
        bi7 bi7Var;
        int i2;
        di7 di7VarL;
        Object objU3;
        boolean zBooleanValue;
        float f5;
        boolean zF2;
        Object objO2;
        boolean zBooleanValue2;
        float f6;
        boolean zF3;
        Object objO3;
        di7 di7VarL2;
        boolean zF4;
        Object objO4;
        boolean zF5;
        dw6 dw6VarD;
        z83 z83VarE;
        dw6 dw6VarE;
        dw6 dw6VarD2;
        z83 z83VarE2;
        dw6 dw6VarE2;
        ra3Var.c0(-1581920491);
        int i3 = i | (ra3Var.g(z) ? 4 : 2) | (ra3Var.e(j) ? 256 : 128) | (ra3Var.g(z2) ? 2048 : 1024) | 24576;
        if (ra3Var.R(i3 & 1, (i3 & 9363) != 9362)) {
            float fB = xu9.b(0.4f, 0.0f, 1.0f);
            lv3 lv3VarD = q5a.d("gradient_visualizer", ra3Var, 0);
            int i4 = z2 ? 5000 : 3200;
            ns1 ns1Var = nm2.a;
            lj7 lj7VarF = u2a.f(i4, 0, ns1Var, 2);
            c46 c46Var = c46.V;
            jv3 jv3VarA = q5a.a(lv3VarD, 0.0f, 1.0f, u2a.b(lj7VarF, c46Var, 0L, 4), "fastShift1", ra3Var, 29112, 0);
            jv3 jv3VarA2 = q5a.a(lv3VarD, 1.0f, 0.0f, u2a.b(u2a.f(z2 ? 6500 : 4200, 0, ns1Var, 2), c46Var, 0L, 4), "fastShift2", ra3Var, 29112, 0);
            jv3 jv3VarA3 = q5a.a(lv3VarD, 0.0f, 1.0f, u2a.b(u2a.f(z2 ? 7000 : 4800, 0, ns1Var, 2), c46Var, 0L, 4), "fastShift3", ra3Var, 29112, 0);
            int i5 = z2 ? 1800 : 850;
            lm2 lm2Var = nm2.d;
            jv3 jv3VarA4 = q5a.a(lv3VarD, 0.88f, 1.15f, u2a.b(u2a.f(i5, 0, lm2Var, 2), c46Var, 0L, 4), "shimmerBase", ra3Var, 29112, 0);
            fi7 fi7VarN = lu9.n(Boolean.valueOf(z), "play_transition", ra3Var, (i3 & 14) | 48, 0);
            p00 p00Var = fi7VarN.a;
            boolean zH = fi7VarN.h();
            lo8 lo8Var2 = wk1.a;
            if (zH) {
                ra3Var.a0(1666827533);
                ra3Var.p(false);
                objU = p00Var.u();
            } else {
                ra3Var.a0(1666573488);
                boolean zF6 = ra3Var.f(fi7VarN);
                objU = ra3Var.O();
                if (zF6 || objU == lo8Var2) {
                    dw6 dw6VarD3 = x4a.d();
                    z83 z83VarE3 = dw6VarD3 != null ? dw6VarD3.e() : null;
                    dw6 dw6VarE3 = x4a.e(dw6VarD3);
                    try {
                        Object objU4 = p00Var.u();
                        x4a.g(dw6VarD3, dw6VarE3, z83VarE3);
                        ra3Var.k0(objU4);
                        objU = objU4;
                    } catch (Throwable th) {
                        x4a.g(dw6VarD3, dw6VarE3, z83VarE3);
                        throw th;
                    }
                }
                ra3Var.p(false);
            }
            boolean zBooleanValue3 = ((Boolean) objU).booleanValue();
            ra3Var.a0(1227905161);
            float f7 = zBooleanValue3 ? 1.0f : 0.0f;
            ra3Var.p(false);
            Float fValueOf = Float.valueOf(f7);
            boolean zF7 = ra3Var.f(fi7VarN);
            Object objO5 = ra3Var.O();
            if (zF7 || objO5 == lo8Var2) {
                objO5 = a5a.e(new ma1(fi7VarN, 22));
                ra3Var.k0(objO5);
            }
            boolean zBooleanValue4 = ((Boolean) ((qz6) objO5).getValue()).booleanValue();
            ra3Var.a0(1227905161);
            float f8 = zBooleanValue4 ? 1.0f : 0.0f;
            ra3Var.p(false);
            Float fValueOf2 = Float.valueOf(f8);
            boolean zF8 = ra3Var.f(fi7VarN);
            Object objO6 = ra3Var.O();
            if (zF8 || objO6 == lo8Var2) {
                objO6 = a5a.e(new ma1(fi7VarN, 23));
                ra3Var.k0(objO6);
            }
            bi7 bi7Var2 = (bi7) ((qz6) objO6).getValue();
            bi7Var2.getClass();
            ra3Var.a0(711334884);
            lj7 lj7VarF2 = u2a.f(((Boolean) bi7Var2.d()).booleanValue() ? 450 : 900, 0, lm2Var, 2);
            ra3Var.p(false);
            oj7 oj7Var = hv9.a;
            di7 di7VarL3 = lu9.l(fi7VarN, fValueOf, fValueOf2, lj7VarF2, oj7Var, ra3Var, 196608);
            if (fi7VarN.h()) {
                lo8Var = lo8Var2;
                ra3Var.a0(1666827533);
                ra3Var.p(false);
                objU2 = p00Var.u();
            } else {
                ra3Var.a0(1666573488);
                boolean zF9 = ra3Var.f(fi7VarN);
                objU2 = ra3Var.O();
                try {
                    if (zF9) {
                        lo8Var = lo8Var2;
                    } else {
                        lo8Var = lo8Var2;
                        if (objU2 == lo8Var) {
                        }
                        ra3Var.p(false);
                    }
                    Object objU5 = p00Var.u();
                    x4a.g(dw6VarD2, dw6VarE2, z83VarE2);
                    ra3Var.k0(objU5);
                    objU2 = objU5;
                    ra3Var.p(false);
                } catch (Throwable th2) {
                    x4a.g(dw6VarD2, dw6VarE2, z83VarE2);
                    throw th2;
                }
                dw6VarD2 = x4a.d();
                z83VarE2 = dw6VarD2 != null ? dw6VarD2.e() : null;
                dw6VarE2 = x4a.e(dw6VarD2);
            }
            boolean zBooleanValue5 = ((Boolean) objU2).booleanValue();
            ra3Var.a0(784902598);
            if (zBooleanValue5 && z2) {
                f3 = 0.85f;
            } else {
                f3 = zBooleanValue5 ? 1.35f : 0.12f;
            }
            ra3Var.p(false);
            Float fValueOf3 = Float.valueOf(f3);
            boolean zF10 = ra3Var.f(fi7VarN);
            Object objO7 = ra3Var.O();
            if (zF10 || objO7 == lo8Var) {
                objO7 = a5a.e(new ma1(fi7VarN, 24));
                ra3Var.k0(objO7);
            }
            boolean zBooleanValue6 = ((Boolean) ((qz6) objO7).getValue()).booleanValue();
            ra3Var.a0(784902598);
            if (zBooleanValue6 && z2) {
                f4 = 0.85f;
            } else {
                if (zBooleanValue6) {
                    f4 = 1.35f;
                } else {
                    z3 = false;
                    f4 = 0.12f;
                }
                ra3Var.p(z3);
                Float fValueOf4 = Float.valueOf(f4);
                zF = ra3Var.f(fi7VarN);
                objO = ra3Var.O();
                if (zF || objO == lo8Var) {
                    objO = a5a.e(new ma1(fi7VarN, 25));
                    ra3Var.k0(objO);
                }
                bi7Var = (bi7) ((qz6) objO).getValue();
                bi7Var.getClass();
                ra3Var.a0(587056971);
                if (((Boolean) bi7Var.d()).booleanValue()) {
                    i2 = 350;
                } else {
                    i2 = 1000;
                }
                lj7 lj7VarF3 = u2a.f(i2, 0, lm2Var, 2);
                ra3Var.p(false);
                lo8 lo8Var3 = lo8Var;
                di7VarL = lu9.l(fi7VarN, fValueOf3, fValueOf4, lj7VarF3, oj7Var, ra3Var, 196608);
                if (fi7VarN.h()) {
                    ra3Var.a0(1666827533);
                    ra3Var.p(false);
                    objU3 = p00Var.u();
                } else {
                    ra3Var.a0(1666573488);
                    zF5 = ra3Var.f(fi7VarN);
                    objU3 = ra3Var.O();
                    if (zF5 || objU3 == lo8Var3) {
                        dw6VarD = x4a.d();
                        z83VarE = dw6VarD != null ? dw6VarD.e() : null;
                        dw6VarE = x4a.e(dw6VarD);
                        try {
                            Object objU6 = p00Var.u();
                            x4a.g(dw6VarD, dw6VarE, z83VarE);
                            ra3Var.k0(objU6);
                            objU3 = objU6;
                        } catch (Throwable th3) {
                            x4a.g(dw6VarD, dw6VarE, z83VarE);
                            throw th3;
                        }
                    }
                    ra3Var.p(false);
                }
                zBooleanValue = ((Boolean) objU3).booleanValue();
                ra3Var.a0(1428504441);
                if (!zBooleanValue && z2) {
                    f5 = 1.08f;
                } else if (zBooleanValue) {
                    f5 = 1.22f;
                } else {
                    f5 = 1.0f;
                }
                ra3Var.p(false);
                Float fValueOf5 = Float.valueOf(f5);
                zF2 = ra3Var.f(fi7VarN);
                objO2 = ra3Var.O();
                if (zF2 || objO2 == lo8Var3) {
                    objO2 = a5a.e(new ma1(fi7VarN, 26));
                    ra3Var.k0(objO2);
                }
                zBooleanValue2 = ((Boolean) ((qz6) objO2).getValue()).booleanValue();
                ra3Var.a0(1428504441);
                if (!zBooleanValue2 && z2) {
                    f6 = 1.08f;
                } else if (zBooleanValue2) {
                    f6 = 1.22f;
                } else {
                    f6 = 1.0f;
                }
                ra3Var.p(false);
                Float fValueOf6 = Float.valueOf(f6);
                zF3 = ra3Var.f(fi7VarN);
                objO3 = ra3Var.O();
                if (zF3 || objO3 == lo8Var3) {
                    objO3 = a5a.e(new ma1(fi7VarN, 27));
                    ra3Var.k0(objO3);
                }
                bi7 bi7Var3 = (bi7) ((qz6) objO3).getValue();
                bi7Var3.getClass();
                ra3Var.a0(-1074292716);
                lj7 lj7VarF4 = u2a.f(((Boolean) bi7Var3.d()).booleanValue() ? 300 : 900, 0, lm2Var, 2);
                ra3Var.p(false);
                di7VarL2 = lu9.l(fi7VarN, fValueOf5, fValueOf6, lj7VarF4, oj7Var, ra3Var, 196608);
                zF4 = ra3Var.f(di7VarL3) | ra3Var.c(fB) | ra3Var.f(jv3VarA4) | ra3Var.f(di7VarL2) | ra3Var.f(di7VarL) | ((i3 & 896) == 256) | ra3Var.f(jv3VarA) | ra3Var.f(jv3VarA2) | ra3Var.f(jv3VarA3);
                objO4 = ra3Var.O();
                if (!zF4 || objO4 == lo8Var3) {
                    ra3Var2 = ra3Var;
                    we4 we4Var = new we4(fB, j, di7VarL3, jv3VarA4, di7VarL2, di7VarL, jv3VarA, jv3VarA2, jv3VarA3);
                    ra3Var2.k0(we4Var);
                    objO4 = we4Var;
                } else {
                    ra3Var2 = ra3Var;
                }
                lu4Var2 = lu4Var;
                naa.a(lu4Var2, (z83) objO4, ra3Var2, 6);
                f2 = 0.4f;
            }
            z3 = false;
            ra3Var.p(z3);
            Float fValueOf7 = Float.valueOf(f4);
            zF = ra3Var.f(fi7VarN);
            objO = ra3Var.O();
            if (zF) {
                objO = a5a.e(new ma1(fi7VarN, 25));
                ra3Var.k0(objO);
            } else {
                objO = a5a.e(new ma1(fi7VarN, 25));
                ra3Var.k0(objO);
            }
            bi7Var = (bi7) ((qz6) objO).getValue();
            bi7Var.getClass();
            ra3Var.a0(587056971);
            if (((Boolean) bi7Var.d()).booleanValue()) {
                i2 = 350;
            } else {
                i2 = 1000;
            }
            lj7 lj7VarF5 = u2a.f(i2, 0, lm2Var, 2);
            ra3Var.p(false);
            lo8 lo8Var4 = lo8Var;
            di7VarL = lu9.l(fi7VarN, fValueOf3, fValueOf7, lj7VarF5, oj7Var, ra3Var, 196608);
            if (fi7VarN.h()) {
                ra3Var.a0(1666573488);
                zF5 = ra3Var.f(fi7VarN);
                objU3 = ra3Var.O();
                if (zF5) {
                    dw6VarD = x4a.d();
                    z83VarE = dw6VarD != null ? dw6VarD.e() : null;
                    dw6VarE = x4a.e(dw6VarD);
                    Object objU7 = p00Var.u();
                    x4a.g(dw6VarD, dw6VarE, z83VarE);
                    ra3Var.k0(objU7);
                    objU3 = objU7;
                } else {
                    dw6VarD = x4a.d();
                    z83VarE = dw6VarD != null ? dw6VarD.e() : null;
                    dw6VarE = x4a.e(dw6VarD);
                    Object objU8 = p00Var.u();
                    x4a.g(dw6VarD, dw6VarE, z83VarE);
                    ra3Var.k0(objU8);
                    objU3 = objU8;
                }
                ra3Var.p(false);
            } else {
                ra3Var.a0(1666827533);
                ra3Var.p(false);
                objU3 = p00Var.u();
            }
            zBooleanValue = ((Boolean) objU3).booleanValue();
            ra3Var.a0(1428504441);
            if (!zBooleanValue) {
                if (zBooleanValue) {
                    f5 = 1.22f;
                } else {
                    f5 = 1.0f;
                }
            } else if (zBooleanValue) {
                f5 = 1.22f;
            } else {
                f5 = 1.0f;
            }
            ra3Var.p(false);
            Float fValueOf8 = Float.valueOf(f5);
            zF2 = ra3Var.f(fi7VarN);
            objO2 = ra3Var.O();
            if (zF2) {
                objO2 = a5a.e(new ma1(fi7VarN, 26));
                ra3Var.k0(objO2);
            } else {
                objO2 = a5a.e(new ma1(fi7VarN, 26));
                ra3Var.k0(objO2);
            }
            zBooleanValue2 = ((Boolean) ((qz6) objO2).getValue()).booleanValue();
            ra3Var.a0(1428504441);
            if (!zBooleanValue2) {
                if (zBooleanValue2) {
                    f6 = 1.22f;
                } else {
                    f6 = 1.0f;
                }
            } else if (zBooleanValue2) {
                f6 = 1.22f;
            } else {
                f6 = 1.0f;
            }
            ra3Var.p(false);
            Float fValueOf9 = Float.valueOf(f6);
            zF3 = ra3Var.f(fi7VarN);
            objO3 = ra3Var.O();
            if (zF3) {
                objO3 = a5a.e(new ma1(fi7VarN, 27));
                ra3Var.k0(objO3);
            } else {
                objO3 = a5a.e(new ma1(fi7VarN, 27));
                ra3Var.k0(objO3);
            }
            bi7 bi7Var4 = (bi7) ((qz6) objO3).getValue();
            bi7Var4.getClass();
            ra3Var.a0(-1074292716);
            lj7 lj7VarF6 = u2a.f(((Boolean) bi7Var4.d()).booleanValue() ? 300 : 900, 0, lm2Var, 2);
            ra3Var.p(false);
            di7VarL2 = lu9.l(fi7VarN, fValueOf8, fValueOf9, lj7VarF6, oj7Var, ra3Var, 196608);
            zF4 = ra3Var.f(di7VarL3) | ra3Var.c(fB) | ra3Var.f(jv3VarA4) | ra3Var.f(di7VarL2) | ra3Var.f(di7VarL) | ((i3 & 896) == 256) | ra3Var.f(jv3VarA) | ra3Var.f(jv3VarA2) | ra3Var.f(jv3VarA3);
            objO4 = ra3Var.O();
            if (zF4) {
                ra3Var2 = ra3Var;
                we4 we4Var2 = new we4(fB, j, di7VarL3, jv3VarA4, di7VarL2, di7VarL, jv3VarA, jv3VarA2, jv3VarA3);
                ra3Var2.k0(we4Var2);
                objO4 = we4Var2;
            } else {
                ra3Var2 = ra3Var;
                we4 we4Var3 = new we4(fB, j, di7VarL3, jv3VarA4, di7VarL2, di7VarL, jv3VarA, jv3VarA2, jv3VarA3);
                ra3Var2.k0(we4Var3);
                objO4 = we4Var3;
            }
            lu4Var2 = lu4Var;
            naa.a(lu4Var2, (z83) objO4, ra3Var2, 6);
            f2 = 0.4f;
        } else {
            lu4Var2 = lu4Var;
            ra3Var2 = ra3Var;
            ra3Var2.U();
            f2 = f;
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new oe7(z, lu4Var2, j, z2, f2, i, 0);
        }
    }

    public static final float b(float f, qz6 qz6Var, float f2, boolean z) {
        float fFloatValue = ((Number) qz6Var.getValue()).floatValue() * f2 * 1.2f;
        if (!z) {
            f = 1.0f;
        }
        return xu9.b(fFloatValue * f, 0.0f, 1.0f);
    }

    public static final void c(oy4 oy4Var, rz5 rz5Var, float[] fArr, float f, rl5 rl5Var, int i, float f2, float f3, float f4, float f5, float f6) {
        rs1 rs1Var = (rs1) ((x83) oy4Var.getValue()).c();
        if (pt0.e(rs1Var)) {
            rq1 rq1VarB = ay0.b(rs1Var);
            for (int i2 = 0; i2 < i; i2++) {
                f(fArr, f, rl5Var, rz5Var, rz5Var.c(), rq1VarB, rs1Var, uq1.b(f3, f2, rz5Var.c(), f2), uq1.b(f5, f4, rz5Var.c(), f4), rz5Var.c() < f6 ? 3 : 2);
            }
        }
    }

    public static final kt3 d() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.LocationOn", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarI = j33.i(12.0f, 2.0f);
        bj5VarI.e(-4.2f, 0.0f, -8.0f, 3.22f, -8.0f, 8.2f);
        bj5VarI.e(0.0f, 3.18f, 2.45f, 6.92f, 7.34f, 11.23f);
        bj5VarI.e(0.38f, 0.33f, 0.95f, 0.33f, 1.33f, 0.0f);
        bj5VarI.d(17.55f, 17.12f, 20.0f, 13.38f, 20.0f, 10.2f);
        bj5VarI.d(20.0f, 5.22f, 16.2f, 2.0f, 12.0f, 2.0f);
        bj5VarI.c();
        bj5VarI.j(12.0f, 12.0f);
        bj5VarI.e(-1.1f, 0.0f, -2.0f, -0.9f, -2.0f, -2.0f);
        bj5VarI.e(0.0f, -1.1f, 0.9f, -2.0f, 2.0f, -2.0f);
        bj5VarI.e(1.1f, 0.0f, 2.0f, 0.9f, 2.0f, 2.0f);
        bj5VarI.d(14.0f, 11.1f, 13.1f, 12.0f, 12.0f, 12.0f);
        bj5VarI.c();
        jt3.a(jt3Var, bj5VarI.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x022b  */
    /* JADX WARN: Code duplicated, block: B:105:0x024b  */
    /* JADX WARN: Code duplicated, block: B:108:0x0261  */
    /* JADX WARN: Code duplicated, block: B:111:0x026a  */
    /* JADX WARN: Code duplicated, block: B:114:0x0270 A[PHI: r8
      0x0270: PHI (r8v13 java.lang.Object) = (r8v10 java.lang.Object), (r8v14 java.lang.Object) binds: [B:113:0x026e, B:109:0x0267] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:115:0x0272  */
    /* JADX WARN: Code duplicated, block: B:118:0x027c  */
    /* JADX WARN: Code duplicated, block: B:120:0x0284  */
    /* JADX WARN: Code duplicated, block: B:125:0x0297 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:126:0x0299  */
    /* JADX WARN: Code duplicated, block: B:44:0x0114 A[PHI: r9
      0x0114: PHI (r9v16 lj) = (r9v11 lj), (r9v17 lj) binds: [B:43:0x0112, B:39:0x010a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:48:0x0125  */
    /* JADX WARN: Code duplicated, block: B:51:0x0130  */
    /* JADX WARN: Code duplicated, block: B:54:0x0138 A[PHI: r5 r25
      0x0138: PHI (r5v20 boolean) = (r5v8 boolean), (r5v21 boolean) binds: [B:53:0x0136, B:49:0x012d] A[DONT_GENERATE, DONT_INLINE]
      0x0138: PHI (r25v7 boolean) = (r25v4 boolean), (r25v8 boolean) binds: [B:53:0x0136, B:49:0x012d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:55:0x013a  */
    /* JADX WARN: Code duplicated, block: B:58:0x0160  */
    /* JADX WARN: Code duplicated, block: B:60:0x0166  */
    /* JADX WARN: Code duplicated, block: B:66:0x017f  */
    /* JADX WARN: Code duplicated, block: B:68:0x0187  */
    /* JADX WARN: Code duplicated, block: B:74:0x0196 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:75:0x0198  */
    /* JADX WARN: Code duplicated, block: B:80:0x01df  */
    /* JADX WARN: Code duplicated, block: B:82:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:88:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:92:0x020a  */
    /* JADX WARN: Code duplicated, block: B:94:0x0210 A[PHI: r4
      0x0210: PHI (r4v28 int) = (r4v25 int), (r4v30 int) binds: [B:93:0x020e, B:91:0x0207] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:95:0x0212  */
    /* JADX WARN: Code duplicated, block: B:98:0x0225  */
    public static final lu4 e(lu4 lu4Var, x83 x83Var, t13 t13Var, boolean z, ra3 ra3Var, int i, int i2) {
        lj ljVar;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        int i3;
        boolean zF;
        Object xt0Var;
        t13 t13Var2;
        int i4;
        rz5 rz5Var;
        float[] fArr;
        oy4 oy4Var;
        int i5;
        boolean z7;
        boolean zC;
        Object objO;
        Object obj;
        Object objO2;
        Object obj2;
        Object obj3;
        boolean z8;
        boolean zH;
        Object objO3;
        lu4Var.getClass();
        x83Var.getClass();
        t13Var.getClass();
        long j = ((hn4) ra3Var.j(jn4.a)).a.a;
        ns1 ns1Var = mn1.a;
        boolean z9 = (i2 & 16) != 0 ? ((ed0) ra3Var.j(xq7.c)).Q : z;
        float fB = ((dc2) ra3Var.j(ol1.h)).b();
        oy4 oy4VarN = a5a.n(x83Var, ra3Var);
        oy4 oy4VarN2 = a5a.n(new ef1(j), ra3Var);
        Object objO4 = ra3Var.O();
        lo8 lo8Var = wk1.a;
        if (objO4 == lo8Var) {
            objO4 = a5a.k(vz0.e(j, true));
            ra3Var.k0(objO4);
        }
        oy4 oy4Var2 = (oy4) objO4;
        Object objO5 = ra3Var.O();
        if (objO5 == lo8Var) {
            objO5 = pk4.a(0.0f);
            ra3Var.k0(objO5);
        }
        lj ljVar2 = (lj) objO5;
        Object objO6 = ra3Var.O();
        if (objO6 == lo8Var) {
            objO6 = new rl5();
            ra3Var.k0(objO6);
        }
        rl5 rl5Var = (rl5) objO6;
        Object objO7 = ra3Var.O();
        if (objO7 == lo8Var) {
            objO7 = new hi5(0L);
            ra3Var.k0(objO7);
        }
        hi5 hi5Var = (hi5) objO7;
        Object objO8 = ra3Var.O();
        if (objO8 == lo8Var) {
            objO8 = a5a.k(Boolean.FALSE);
            ra3Var.k0(objO8);
        }
        oy4 oy4Var3 = (oy4) objO8;
        Object objO9 = ra3Var.O();
        if (objO9 == lo8Var) {
            objO9 = vu9.b(System.nanoTime());
            ra3Var.k0(objO9);
        }
        rz5 rz5Var2 = (rz5) objO9;
        Object objO10 = ra3Var.O();
        if (objO10 == lo8Var) {
            objO10 = new float[4];
            ra3Var.k0(objO10);
        }
        float[] fArr2 = (float[]) objO10;
        Boolean boolValueOf = Boolean.valueOf(z9);
        boolean zH2 = ((((i & 896) ^ 384) > 256 && ra3Var.h(t13Var)) || (i & 384) == 256) | ra3Var.h(ljVar2) | ra3Var.f(oy4VarN2);
        if (((234881024 & i) ^ 100663296) > 67108864) {
            ljVar = ljVar2;
            if (ra3Var.e(700L)) {
                z2 = true;
            }
            z3 = z2 | zH2;
            if (((458752 & i) ^ 196608) > 131072) {
                z4 = z9;
                z5 = z3;
                if (!ra3Var.g(z4)) {
                    z6 = true;
                }
                i3 = (57344 & i) ^ 24576;
                zF = ((i3 <= 16384 && ra3Var.c(40.0f)) || (i & 24576) == 16384) | z5 | z6 | ra3Var.f(oy4VarN) | ra3Var.c(fB) | ra3Var.h(rz5Var2) | ra3Var.h(fArr2) | ra3Var.h(rl5Var) | ((((3670016 & i) ^ 1572864) <= 1048576 && ra3Var.d(50)) || (i & 1572864) == 1048576);
                Object objO11 = ra3Var.O();
                if (!zF || objO11 == lo8Var) {
                    lj ljVar3 = ljVar;
                    t13Var2 = t13Var;
                    i4 = i3;
                    xt0Var = new xt0(t13Var2, ljVar3, oy4Var3, oy4VarN2, oy4Var2, z4, oy4VarN, fB, rz5Var2, fArr2, rl5Var, null);
                    ljVar = ljVar3;
                    rz5Var = rz5Var2;
                    fArr = fArr2;
                    oy4Var3 = oy4Var3;
                    oy4Var = oy4Var2;
                    ra3Var.k0(xt0Var);
                } else {
                    rz5Var = rz5Var2;
                    fArr = fArr2;
                    xt0Var = objO11;
                    i4 = i3;
                    oy4Var = oy4Var2;
                    t13Var2 = t13Var;
                }
                f79.d(t13Var2, boolValueOf, (n93) xt0Var, ra3Var);
                boolean zH3 = ra3Var.h(ljVar) | ra3Var.h(rl5Var) | ((((i & 29360128) ^ 12582912) <= 8388608 && ra3Var.c(18.0f)) || (i & 12582912) == 8388608) | ra3Var.f(oy4VarN) | ra3Var.h(fArr);
                if (i4 > 16384 || !ra3Var.c(40.0f)) {
                    i5 = i;
                    if ((i5 & 24576) != 16384) {
                        z7 = false;
                    }
                    zC = zH3 | z7 | ra3Var.c(fB) | ra3Var.h(rz5Var);
                    objO = ra3Var.O();
                    if (!zC) {
                        obj = lo8Var;
                        if (objO == obj) {
                        }
                        f79.c((n93) objO, ra3Var, mm7.a);
                        objO2 = ra3Var.O();
                        if (objO2 == obj) {
                            objO2 = new ql5();
                            ra3Var.k0(objO2);
                        }
                        obj2 = (ql5) objO2;
                        boolean zH4 = ra3Var.h(ljVar);
                        if (((i5 & 112) ^ 48) > 32) {
                            obj3 = x83Var;
                            if (!ra3Var.f(obj3)) {
                                z8 = true;
                            }
                            zH = zH4 | z8 | ra3Var.h(rl5Var) | ((i4 <= 16384 && ra3Var.c(40.0f)) || (i5 & 24576) == 16384) | ra3Var.h(obj2);
                            objO3 = ra3Var.O();
                            if (zH || objO3 == obj) {
                                Object q70Var = new q70(ljVar, obj3, rl5Var, obj2, hi5Var, oy4Var, 2);
                                ra3Var.k0(q70Var);
                                objO3 = q70Var;
                            }
                            return d79.b(lu4Var, (z83) objO3);
                        }
                        obj3 = x83Var;
                        if ((i5 & 48) == 32) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        zH = zH4 | z8 | ra3Var.h(rl5Var) | ((i4 <= 16384 && ra3Var.c(40.0f)) || (i5 & 24576) == 16384) | ra3Var.h(obj2);
                        objO3 = ra3Var.O();
                        if (zH) {
                            Object q70Var2 = new q70(ljVar, obj3, rl5Var, obj2, hi5Var, oy4Var, 2);
                            ra3Var.k0(q70Var2);
                            objO3 = q70Var2;
                        } else {
                            Object q70Var3 = new q70(ljVar, obj3, rl5Var, obj2, hi5Var, oy4Var, 2);
                            ra3Var.k0(q70Var3);
                            objO3 = q70Var3;
                        }
                        return d79.b(lu4Var, (z83) objO3);
                    }
                    obj = lo8Var;
                    Object bu0Var = new bu0(ljVar, rl5Var, oy4Var3, oy4VarN, rz5Var, fArr, fB, hi5Var, (rp1) null);
                    ra3Var.k0(bu0Var);
                    objO = bu0Var;
                    f79.c((n93) objO, ra3Var, mm7.a);
                    objO2 = ra3Var.O();
                    if (objO2 == obj) {
                        objO2 = new ql5();
                        ra3Var.k0(objO2);
                    }
                    obj2 = (ql5) objO2;
                    boolean zH5 = ra3Var.h(ljVar);
                    if (((i5 & 112) ^ 48) > 32) {
                        obj3 = x83Var;
                        if (!ra3Var.f(obj3)) {
                            z8 = true;
                        }
                        zH = zH5 | z8 | ra3Var.h(rl5Var) | ((i4 <= 16384 && ra3Var.c(40.0f)) || (i5 & 24576) == 16384) | ra3Var.h(obj2);
                        objO3 = ra3Var.O();
                        if (zH) {
                            Object q70Var4 = new q70(ljVar, obj3, rl5Var, obj2, hi5Var, oy4Var, 2);
                            ra3Var.k0(q70Var4);
                            objO3 = q70Var4;
                        } else {
                            Object q70Var5 = new q70(ljVar, obj3, rl5Var, obj2, hi5Var, oy4Var, 2);
                            ra3Var.k0(q70Var5);
                            objO3 = q70Var5;
                        }
                        return d79.b(lu4Var, (z83) objO3);
                    }
                    obj3 = x83Var;
                    if ((i5 & 48) == 32) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    zH = zH5 | z8 | ra3Var.h(rl5Var) | ((i4 <= 16384 && ra3Var.c(40.0f)) || (i5 & 24576) == 16384) | ra3Var.h(obj2);
                    objO3 = ra3Var.O();
                    if (zH) {
                        Object q70Var6 = new q70(ljVar, obj3, rl5Var, obj2, hi5Var, oy4Var, 2);
                        ra3Var.k0(q70Var6);
                        objO3 = q70Var6;
                    } else {
                        Object q70Var7 = new q70(ljVar, obj3, rl5Var, obj2, hi5Var, oy4Var, 2);
                        ra3Var.k0(q70Var7);
                        objO3 = q70Var7;
                    }
                    return d79.b(lu4Var, (z83) objO3);
                }
                i5 = i;
                z7 = true;
                zC = zH3 | z7 | ra3Var.c(fB) | ra3Var.h(rz5Var);
                objO = ra3Var.O();
                if (!zC) {
                    obj = lo8Var;
                    if (objO == obj) {
                    }
                    f79.c((n93) objO, ra3Var, mm7.a);
                    objO2 = ra3Var.O();
                    if (objO2 == obj) {
                        objO2 = new ql5();
                        ra3Var.k0(objO2);
                    }
                    obj2 = (ql5) objO2;
                    boolean zH6 = ra3Var.h(ljVar);
                    if (((i5 & 112) ^ 48) > 32) {
                        obj3 = x83Var;
                        if (!ra3Var.f(obj3)) {
                            z8 = true;
                        }
                        zH = zH6 | z8 | ra3Var.h(rl5Var) | ((i4 <= 16384 && ra3Var.c(40.0f)) || (i5 & 24576) == 16384) | ra3Var.h(obj2);
                        objO3 = ra3Var.O();
                        if (zH) {
                            Object q70Var8 = new q70(ljVar, obj3, rl5Var, obj2, hi5Var, oy4Var, 2);
                            ra3Var.k0(q70Var8);
                            objO3 = q70Var8;
                        } else {
                            Object q70Var9 = new q70(ljVar, obj3, rl5Var, obj2, hi5Var, oy4Var, 2);
                            ra3Var.k0(q70Var9);
                            objO3 = q70Var9;
                        }
                        return d79.b(lu4Var, (z83) objO3);
                    }
                    obj3 = x83Var;
                    if ((i5 & 48) == 32) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    zH = zH6 | z8 | ra3Var.h(rl5Var) | ((i4 <= 16384 && ra3Var.c(40.0f)) || (i5 & 24576) == 16384) | ra3Var.h(obj2);
                    objO3 = ra3Var.O();
                    if (zH) {
                        Object q70Var10 = new q70(ljVar, obj3, rl5Var, obj2, hi5Var, oy4Var, 2);
                        ra3Var.k0(q70Var10);
                        objO3 = q70Var10;
                    } else {
                        Object q70Var11 = new q70(ljVar, obj3, rl5Var, obj2, hi5Var, oy4Var, 2);
                        ra3Var.k0(q70Var11);
                        objO3 = q70Var11;
                    }
                    return d79.b(lu4Var, (z83) objO3);
                }
                obj = lo8Var;
                Object bu0Var2 = new bu0(ljVar, rl5Var, oy4Var3, oy4VarN, rz5Var, fArr, fB, hi5Var, (rp1) null);
                ra3Var.k0(bu0Var2);
                objO = bu0Var2;
                f79.c((n93) objO, ra3Var, mm7.a);
                objO2 = ra3Var.O();
                if (objO2 == obj) {
                    objO2 = new ql5();
                    ra3Var.k0(objO2);
                }
                obj2 = (ql5) objO2;
                boolean zH7 = ra3Var.h(ljVar);
                if (((i5 & 112) ^ 48) > 32) {
                    obj3 = x83Var;
                    if (!ra3Var.f(obj3)) {
                        z8 = true;
                    }
                    zH = zH7 | z8 | ra3Var.h(rl5Var) | ((i4 <= 16384 && ra3Var.c(40.0f)) || (i5 & 24576) == 16384) | ra3Var.h(obj2);
                    objO3 = ra3Var.O();
                    if (zH) {
                        Object q70Var12 = new q70(ljVar, obj3, rl5Var, obj2, hi5Var, oy4Var, 2);
                        ra3Var.k0(q70Var12);
                        objO3 = q70Var12;
                    } else {
                        Object q70Var13 = new q70(ljVar, obj3, rl5Var, obj2, hi5Var, oy4Var, 2);
                        ra3Var.k0(q70Var13);
                        objO3 = q70Var13;
                    }
                    return d79.b(lu4Var, (z83) objO3);
                }
                obj3 = x83Var;
                if ((i5 & 48) == 32) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                zH = zH7 | z8 | ra3Var.h(rl5Var) | ((i4 <= 16384 && ra3Var.c(40.0f)) || (i5 & 24576) == 16384) | ra3Var.h(obj2);
                objO3 = ra3Var.O();
                if (zH) {
                    Object q70Var14 = new q70(ljVar, obj3, rl5Var, obj2, hi5Var, oy4Var, 2);
                    ra3Var.k0(q70Var14);
                    objO3 = q70Var14;
                } else {
                    Object q70Var15 = new q70(ljVar, obj3, rl5Var, obj2, hi5Var, oy4Var, 2);
                    ra3Var.k0(q70Var15);
                    objO3 = q70Var15;
                }
                return d79.b(lu4Var, (z83) objO3);
            }
            z4 = z9;
            z5 = z3;
            if ((i & 196608) == 131072) {
                z6 = true;
            } else {
                z6 = false;
            }
            i3 = (57344 & i) ^ 24576;
            zF = ((i3 <= 16384 && ra3Var.c(40.0f)) || (i & 24576) == 16384) | z5 | z6 | ra3Var.f(oy4VarN) | ra3Var.c(fB) | ra3Var.h(rz5Var2) | ra3Var.h(fArr2) | ra3Var.h(rl5Var) | ((((3670016 & i) ^ 1572864) <= 1048576 && ra3Var.d(50)) || (i & 1572864) == 1048576);
            Object objO12 = ra3Var.O();
            if (zF) {
                lj ljVar4 = ljVar;
                t13Var2 = t13Var;
                i4 = i3;
                xt0Var = new xt0(t13Var2, ljVar4, oy4Var3, oy4VarN2, oy4Var2, z4, oy4VarN, fB, rz5Var2, fArr2, rl5Var, null);
                ljVar = ljVar4;
                rz5Var = rz5Var2;
                fArr = fArr2;
                oy4Var3 = oy4Var3;
                oy4Var = oy4Var2;
                ra3Var.k0(xt0Var);
            } else {
                lj ljVar5 = ljVar;
                t13Var2 = t13Var;
                i4 = i3;
                xt0Var = new xt0(t13Var2, ljVar5, oy4Var3, oy4VarN2, oy4Var2, z4, oy4VarN, fB, rz5Var2, fArr2, rl5Var, null);
                ljVar = ljVar5;
                rz5Var = rz5Var2;
                fArr = fArr2;
                oy4Var3 = oy4Var3;
                oy4Var = oy4Var2;
                ra3Var.k0(xt0Var);
            }
            f79.d(t13Var2, boolValueOf, (n93) xt0Var, ra3Var);
            boolean zH8 = ra3Var.h(ljVar) | ra3Var.h(rl5Var) | ((((i & 29360128) ^ 12582912) <= 8388608 && ra3Var.c(18.0f)) || (i & 12582912) == 8388608) | ra3Var.f(oy4VarN) | ra3Var.h(fArr);
            if (i4 > 16384) {
                i5 = i;
                if ((i5 & 24576) != 16384) {
                    z7 = true;
                } else {
                    z7 = false;
                }
            } else {
                i5 = i;
                if ((i5 & 24576) != 16384) {
                    z7 = true;
                } else {
                    z7 = false;
                }
            }
            zC = zH8 | z7 | ra3Var.c(fB) | ra3Var.h(rz5Var);
            objO = ra3Var.O();
            if (!zC) {
                obj = lo8Var;
                if (objO == obj) {
                }
                f79.c((n93) objO, ra3Var, mm7.a);
                objO2 = ra3Var.O();
                if (objO2 == obj) {
                    objO2 = new ql5();
                    ra3Var.k0(objO2);
                }
                obj2 = (ql5) objO2;
                boolean zH9 = ra3Var.h(ljVar);
                if (((i5 & 112) ^ 48) > 32) {
                    obj3 = x83Var;
                    if (!ra3Var.f(obj3)) {
                        z8 = true;
                    }
                    zH = zH9 | z8 | ra3Var.h(rl5Var) | ((i4 <= 16384 && ra3Var.c(40.0f)) || (i5 & 24576) == 16384) | ra3Var.h(obj2);
                    objO3 = ra3Var.O();
                    if (zH) {
                        Object q70Var16 = new q70(ljVar, obj3, rl5Var, obj2, hi5Var, oy4Var, 2);
                        ra3Var.k0(q70Var16);
                        objO3 = q70Var16;
                    } else {
                        Object q70Var17 = new q70(ljVar, obj3, rl5Var, obj2, hi5Var, oy4Var, 2);
                        ra3Var.k0(q70Var17);
                        objO3 = q70Var17;
                    }
                    return d79.b(lu4Var, (z83) objO3);
                }
                obj3 = x83Var;
                if ((i5 & 48) == 32) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                zH = zH9 | z8 | ra3Var.h(rl5Var) | ((i4 <= 16384 && ra3Var.c(40.0f)) || (i5 & 24576) == 16384) | ra3Var.h(obj2);
                objO3 = ra3Var.O();
                if (zH) {
                    Object q70Var18 = new q70(ljVar, obj3, rl5Var, obj2, hi5Var, oy4Var, 2);
                    ra3Var.k0(q70Var18);
                    objO3 = q70Var18;
                } else {
                    Object q70Var19 = new q70(ljVar, obj3, rl5Var, obj2, hi5Var, oy4Var, 2);
                    ra3Var.k0(q70Var19);
                    objO3 = q70Var19;
                }
                return d79.b(lu4Var, (z83) objO3);
            }
            obj = lo8Var;
            Object bu0Var3 = new bu0(ljVar, rl5Var, oy4Var3, oy4VarN, rz5Var, fArr, fB, hi5Var, (rp1) null);
            ra3Var.k0(bu0Var3);
            objO = bu0Var3;
            f79.c((n93) objO, ra3Var, mm7.a);
            objO2 = ra3Var.O();
            if (objO2 == obj) {
                objO2 = new ql5();
                ra3Var.k0(objO2);
            }
            obj2 = (ql5) objO2;
            boolean zH10 = ra3Var.h(ljVar);
            if (((i5 & 112) ^ 48) > 32) {
                obj3 = x83Var;
                if (!ra3Var.f(obj3)) {
                    z8 = true;
                }
                zH = zH10 | z8 | ra3Var.h(rl5Var) | ((i4 <= 16384 && ra3Var.c(40.0f)) || (i5 & 24576) == 16384) | ra3Var.h(obj2);
                objO3 = ra3Var.O();
                if (zH) {
                    Object q70Var110 = new q70(ljVar, obj3, rl5Var, obj2, hi5Var, oy4Var, 2);
                    ra3Var.k0(q70Var110);
                    objO3 = q70Var110;
                } else {
                    Object q70Var111 = new q70(ljVar, obj3, rl5Var, obj2, hi5Var, oy4Var, 2);
                    ra3Var.k0(q70Var111);
                    objO3 = q70Var111;
                }
                return d79.b(lu4Var, (z83) objO3);
            }
            obj3 = x83Var;
            if ((i5 & 48) == 32) {
                z8 = true;
            } else {
                z8 = false;
            }
            zH = zH10 | z8 | ra3Var.h(rl5Var) | ((i4 <= 16384 && ra3Var.c(40.0f)) || (i5 & 24576) == 16384) | ra3Var.h(obj2);
            objO3 = ra3Var.O();
            if (zH) {
                Object q70Var112 = new q70(ljVar, obj3, rl5Var, obj2, hi5Var, oy4Var, 2);
                ra3Var.k0(q70Var112);
                objO3 = q70Var112;
            } else {
                Object q70Var113 = new q70(ljVar, obj3, rl5Var, obj2, hi5Var, oy4Var, 2);
                ra3Var.k0(q70Var113);
                objO3 = q70Var113;
            }
            return d79.b(lu4Var, (z83) objO3);
        }
        ljVar = ljVar2;
        if ((i & 100663296) == 67108864) {
            z2 = true;
        } else {
            z2 = false;
        }
        z3 = z2 | zH2;
        if (((458752 & i) ^ 196608) > 131072) {
            z4 = z9;
            z5 = z3;
            if (!ra3Var.g(z4)) {
                z6 = true;
            }
            i3 = (57344 & i) ^ 24576;
            zF = ((i3 <= 16384 && ra3Var.c(40.0f)) || (i & 24576) == 16384) | z5 | z6 | ra3Var.f(oy4VarN) | ra3Var.c(fB) | ra3Var.h(rz5Var2) | ra3Var.h(fArr2) | ra3Var.h(rl5Var) | ((((3670016 & i) ^ 1572864) <= 1048576 && ra3Var.d(50)) || (i & 1572864) == 1048576);
            Object objO13 = ra3Var.O();
            if (zF) {
                lj ljVar6 = ljVar;
                t13Var2 = t13Var;
                i4 = i3;
                xt0Var = new xt0(t13Var2, ljVar6, oy4Var3, oy4VarN2, oy4Var2, z4, oy4VarN, fB, rz5Var2, fArr2, rl5Var, null);
                ljVar = ljVar6;
                rz5Var = rz5Var2;
                fArr = fArr2;
                oy4Var3 = oy4Var3;
                oy4Var = oy4Var2;
                ra3Var.k0(xt0Var);
            } else {
                lj ljVar7 = ljVar;
                t13Var2 = t13Var;
                i4 = i3;
                xt0Var = new xt0(t13Var2, ljVar7, oy4Var3, oy4VarN2, oy4Var2, z4, oy4VarN, fB, rz5Var2, fArr2, rl5Var, null);
                ljVar = ljVar7;
                rz5Var = rz5Var2;
                fArr = fArr2;
                oy4Var3 = oy4Var3;
                oy4Var = oy4Var2;
                ra3Var.k0(xt0Var);
            }
            f79.d(t13Var2, boolValueOf, (n93) xt0Var, ra3Var);
            boolean zH11 = ra3Var.h(ljVar) | ra3Var.h(rl5Var) | ((((i & 29360128) ^ 12582912) <= 8388608 && ra3Var.c(18.0f)) || (i & 12582912) == 8388608) | ra3Var.f(oy4VarN) | ra3Var.h(fArr);
            if (i4 > 16384) {
                i5 = i;
                if ((i5 & 24576) != 16384) {
                    z7 = true;
                } else {
                    z7 = false;
                }
            } else {
                i5 = i;
                if ((i5 & 24576) != 16384) {
                    z7 = true;
                } else {
                    z7 = false;
                }
            }
            zC = zH11 | z7 | ra3Var.c(fB) | ra3Var.h(rz5Var);
            objO = ra3Var.O();
            if (!zC) {
                obj = lo8Var;
                if (objO == obj) {
                }
                f79.c((n93) objO, ra3Var, mm7.a);
                objO2 = ra3Var.O();
                if (objO2 == obj) {
                    objO2 = new ql5();
                    ra3Var.k0(objO2);
                }
                obj2 = (ql5) objO2;
                boolean zH12 = ra3Var.h(ljVar);
                if (((i5 & 112) ^ 48) > 32) {
                    obj3 = x83Var;
                    if (!ra3Var.f(obj3)) {
                        z8 = true;
                    }
                    zH = zH12 | z8 | ra3Var.h(rl5Var) | ((i4 <= 16384 && ra3Var.c(40.0f)) || (i5 & 24576) == 16384) | ra3Var.h(obj2);
                    objO3 = ra3Var.O();
                    if (zH) {
                        Object q70Var114 = new q70(ljVar, obj3, rl5Var, obj2, hi5Var, oy4Var, 2);
                        ra3Var.k0(q70Var114);
                        objO3 = q70Var114;
                    } else {
                        Object q70Var115 = new q70(ljVar, obj3, rl5Var, obj2, hi5Var, oy4Var, 2);
                        ra3Var.k0(q70Var115);
                        objO3 = q70Var115;
                    }
                    return d79.b(lu4Var, (z83) objO3);
                }
                obj3 = x83Var;
                if ((i5 & 48) == 32) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                zH = zH12 | z8 | ra3Var.h(rl5Var) | ((i4 <= 16384 && ra3Var.c(40.0f)) || (i5 & 24576) == 16384) | ra3Var.h(obj2);
                objO3 = ra3Var.O();
                if (zH) {
                    Object q70Var116 = new q70(ljVar, obj3, rl5Var, obj2, hi5Var, oy4Var, 2);
                    ra3Var.k0(q70Var116);
                    objO3 = q70Var116;
                } else {
                    Object q70Var117 = new q70(ljVar, obj3, rl5Var, obj2, hi5Var, oy4Var, 2);
                    ra3Var.k0(q70Var117);
                    objO3 = q70Var117;
                }
                return d79.b(lu4Var, (z83) objO3);
            }
            obj = lo8Var;
            Object bu0Var4 = new bu0(ljVar, rl5Var, oy4Var3, oy4VarN, rz5Var, fArr, fB, hi5Var, (rp1) null);
            ra3Var.k0(bu0Var4);
            objO = bu0Var4;
            f79.c((n93) objO, ra3Var, mm7.a);
            objO2 = ra3Var.O();
            if (objO2 == obj) {
                objO2 = new ql5();
                ra3Var.k0(objO2);
            }
            obj2 = (ql5) objO2;
            boolean zH13 = ra3Var.h(ljVar);
            if (((i5 & 112) ^ 48) > 32) {
                obj3 = x83Var;
                if (!ra3Var.f(obj3)) {
                    z8 = true;
                }
                zH = zH13 | z8 | ra3Var.h(rl5Var) | ((i4 <= 16384 && ra3Var.c(40.0f)) || (i5 & 24576) == 16384) | ra3Var.h(obj2);
                objO3 = ra3Var.O();
                if (zH) {
                    Object q70Var118 = new q70(ljVar, obj3, rl5Var, obj2, hi5Var, oy4Var, 2);
                    ra3Var.k0(q70Var118);
                    objO3 = q70Var118;
                } else {
                    Object q70Var119 = new q70(ljVar, obj3, rl5Var, obj2, hi5Var, oy4Var, 2);
                    ra3Var.k0(q70Var119);
                    objO3 = q70Var119;
                }
                return d79.b(lu4Var, (z83) objO3);
            }
            obj3 = x83Var;
            if ((i5 & 48) == 32) {
                z8 = true;
            } else {
                z8 = false;
            }
            zH = zH13 | z8 | ra3Var.h(rl5Var) | ((i4 <= 16384 && ra3Var.c(40.0f)) || (i5 & 24576) == 16384) | ra3Var.h(obj2);
            objO3 = ra3Var.O();
            if (zH) {
                Object q70Var1110 = new q70(ljVar, obj3, rl5Var, obj2, hi5Var, oy4Var, 2);
                ra3Var.k0(q70Var1110);
                objO3 = q70Var1110;
            } else {
                Object q70Var1111 = new q70(ljVar, obj3, rl5Var, obj2, hi5Var, oy4Var, 2);
                ra3Var.k0(q70Var1111);
                objO3 = q70Var1111;
            }
            return d79.b(lu4Var, (z83) objO3);
        }
        z4 = z9;
        z5 = z3;
        if ((i & 196608) == 131072) {
            z6 = true;
        } else {
            z6 = false;
        }
        i3 = (57344 & i) ^ 24576;
        zF = ((i3 <= 16384 && ra3Var.c(40.0f)) || (i & 24576) == 16384) | z5 | z6 | ra3Var.f(oy4VarN) | ra3Var.c(fB) | ra3Var.h(rz5Var2) | ra3Var.h(fArr2) | ra3Var.h(rl5Var) | ((((3670016 & i) ^ 1572864) <= 1048576 && ra3Var.d(50)) || (i & 1572864) == 1048576);
        Object objO14 = ra3Var.O();
        if (zF) {
            lj ljVar8 = ljVar;
            t13Var2 = t13Var;
            i4 = i3;
            xt0Var = new xt0(t13Var2, ljVar8, oy4Var3, oy4VarN2, oy4Var2, z4, oy4VarN, fB, rz5Var2, fArr2, rl5Var, null);
            ljVar = ljVar8;
            rz5Var = rz5Var2;
            fArr = fArr2;
            oy4Var3 = oy4Var3;
            oy4Var = oy4Var2;
            ra3Var.k0(xt0Var);
        } else {
            lj ljVar9 = ljVar;
            t13Var2 = t13Var;
            i4 = i3;
            xt0Var = new xt0(t13Var2, ljVar9, oy4Var3, oy4VarN2, oy4Var2, z4, oy4VarN, fB, rz5Var2, fArr2, rl5Var, null);
            ljVar = ljVar9;
            rz5Var = rz5Var2;
            fArr = fArr2;
            oy4Var3 = oy4Var3;
            oy4Var = oy4Var2;
            ra3Var.k0(xt0Var);
        }
        f79.d(t13Var2, boolValueOf, (n93) xt0Var, ra3Var);
        boolean zH14 = ra3Var.h(ljVar) | ra3Var.h(rl5Var) | ((((i & 29360128) ^ 12582912) <= 8388608 && ra3Var.c(18.0f)) || (i & 12582912) == 8388608) | ra3Var.f(oy4VarN) | ra3Var.h(fArr);
        if (i4 > 16384) {
            i5 = i;
            if ((i5 & 24576) != 16384) {
                z7 = true;
            } else {
                z7 = false;
            }
        } else {
            i5 = i;
            if ((i5 & 24576) != 16384) {
                z7 = true;
            } else {
                z7 = false;
            }
        }
        zC = zH14 | z7 | ra3Var.c(fB) | ra3Var.h(rz5Var);
        objO = ra3Var.O();
        if (!zC) {
            obj = lo8Var;
            if (objO == obj) {
            }
            f79.c((n93) objO, ra3Var, mm7.a);
            objO2 = ra3Var.O();
            if (objO2 == obj) {
                objO2 = new ql5();
                ra3Var.k0(objO2);
            }
            obj2 = (ql5) objO2;
            boolean zH15 = ra3Var.h(ljVar);
            if (((i5 & 112) ^ 48) > 32) {
                obj3 = x83Var;
                if (!ra3Var.f(obj3)) {
                    z8 = true;
                }
                zH = zH15 | z8 | ra3Var.h(rl5Var) | ((i4 <= 16384 && ra3Var.c(40.0f)) || (i5 & 24576) == 16384) | ra3Var.h(obj2);
                objO3 = ra3Var.O();
                if (zH) {
                    Object q70Var1112 = new q70(ljVar, obj3, rl5Var, obj2, hi5Var, oy4Var, 2);
                    ra3Var.k0(q70Var1112);
                    objO3 = q70Var1112;
                } else {
                    Object q70Var1113 = new q70(ljVar, obj3, rl5Var, obj2, hi5Var, oy4Var, 2);
                    ra3Var.k0(q70Var1113);
                    objO3 = q70Var1113;
                }
                return d79.b(lu4Var, (z83) objO3);
            }
            obj3 = x83Var;
            if ((i5 & 48) == 32) {
                z8 = true;
            } else {
                z8 = false;
            }
            zH = zH15 | z8 | ra3Var.h(rl5Var) | ((i4 <= 16384 && ra3Var.c(40.0f)) || (i5 & 24576) == 16384) | ra3Var.h(obj2);
            objO3 = ra3Var.O();
            if (zH) {
                Object q70Var1114 = new q70(ljVar, obj3, rl5Var, obj2, hi5Var, oy4Var, 2);
                ra3Var.k0(q70Var1114);
                objO3 = q70Var1114;
            } else {
                Object q70Var1115 = new q70(ljVar, obj3, rl5Var, obj2, hi5Var, oy4Var, 2);
                ra3Var.k0(q70Var1115);
                objO3 = q70Var1115;
            }
            return d79.b(lu4Var, (z83) objO3);
        }
        obj = lo8Var;
        Object bu0Var5 = new bu0(ljVar, rl5Var, oy4Var3, oy4VarN, rz5Var, fArr, fB, hi5Var, (rp1) null);
        ra3Var.k0(bu0Var5);
        objO = bu0Var5;
        f79.c((n93) objO, ra3Var, mm7.a);
        objO2 = ra3Var.O();
        if (objO2 == obj) {
            objO2 = new ql5();
            ra3Var.k0(objO2);
        }
        obj2 = (ql5) objO2;
        boolean zH16 = ra3Var.h(ljVar);
        if (((i5 & 112) ^ 48) > 32) {
            obj3 = x83Var;
            if (!ra3Var.f(obj3)) {
                z8 = true;
            }
            zH = zH16 | z8 | ra3Var.h(rl5Var) | ((i4 <= 16384 && ra3Var.c(40.0f)) || (i5 & 24576) == 16384) | ra3Var.h(obj2);
            objO3 = ra3Var.O();
            if (zH) {
                Object q70Var1116 = new q70(ljVar, obj3, rl5Var, obj2, hi5Var, oy4Var, 2);
                ra3Var.k0(q70Var1116);
                objO3 = q70Var1116;
            } else {
                Object q70Var1117 = new q70(ljVar, obj3, rl5Var, obj2, hi5Var, oy4Var, 2);
                ra3Var.k0(q70Var1117);
                objO3 = q70Var1117;
            }
            return d79.b(lu4Var, (z83) objO3);
        }
        obj3 = x83Var;
        if ((i5 & 48) == 32) {
            z8 = true;
        } else {
            z8 = false;
        }
        zH = zH16 | z8 | ra3Var.h(rl5Var) | ((i4 <= 16384 && ra3Var.c(40.0f)) || (i5 & 24576) == 16384) | ra3Var.h(obj2);
        objO3 = ra3Var.O();
        if (zH) {
            Object q70Var1118 = new q70(ljVar, obj3, rl5Var, obj2, hi5Var, oy4Var, 2);
            ra3Var.k0(q70Var1118);
            objO3 = q70Var1118;
        } else {
            Object q70Var1119 = new q70(ljVar, obj3, rl5Var, obj2, hi5Var, oy4Var, 2);
            ra3Var.k0(q70Var1119);
            objO3 = q70Var1119;
        }
        return d79.b(lu4Var, (z83) objO3);
    }

    public static final void f(float[] fArr, float f, rl5 rl5Var, rz5 rz5Var, float f2, rq1 rq1Var, rs1 rs1Var, float f3, float f4, int i) {
        float f5;
        float f6;
        x16 x16VarA = pt0.a(rs1Var);
        float f7 = x16VarA.c;
        float f8 = x16VarA.a;
        float f9 = f7 - f8;
        float f10 = x16VarA.d;
        float f11 = x16VarA.b;
        float f12 = f10 - f11;
        float f13 = f9 + f12;
        float f14 = f2 * 2.0f * f13;
        if (f14 < f9) {
            f5 = f8 + f14;
            f6 = f11 - 2.0f;
        } else if (f14 < f13) {
            f5 = f7 + 2.0f;
            f6 = f11 + (f14 - f9);
        } else {
            float f15 = f9 * 2.0f;
            if (f14 < f15 + f12) {
                f5 = f7 - ((f14 - f9) - f12);
                f6 = f10 + 2.0f;
            } else {
                f5 = f8 - 2.0f;
                f6 = f10 - ((f14 - f15) - f12);
            }
        }
        long jA = ay0.a(rs1Var, (((long) Float.floatToRawIntBits(f5)) << 32) | (((long) Float.floatToRawIntBits(f6)) & 4294967295L), 0.0f);
        int i2 = (int) (jA >> 32);
        float fIntBitsToFloat = Float.intBitsToFloat(i2) + 0.5f;
        int i3 = (int) (jA & 4294967295L);
        float f16 = ay0.f(rs1Var, (((long) Float.floatToRawIntBits(Float.intBitsToFloat(i3))) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32), rq1Var);
        float fIntBitsToFloat2 = Float.intBitsToFloat(i2) - 0.5f;
        float f17 = f16 - ay0.f(rs1Var, (((long) Float.floatToRawIntBits(Float.intBitsToFloat(i3))) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat2) << 32), rq1Var);
        float fIntBitsToFloat3 = Float.intBitsToFloat(i2);
        float f18 = ay0.f(rs1Var, (((long) Float.floatToRawIntBits(Float.intBitsToFloat(i3) + 0.5f)) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat3) << 32), rq1Var);
        float fIntBitsToFloat4 = Float.intBitsToFloat(i2);
        float f19 = f18 - ay0.f(rs1Var, (4294967295L & ((long) Float.floatToRawIntBits(Float.intBitsToFloat(i3) - 0.5f))) | (Float.floatToRawIntBits(fIntBitsToFloat4) << 32), rq1Var);
        float fHypot = (float) Math.hypot(f17, f19);
        if (fHypot < 1.0E-5f) {
            fHypot = 1.0E-5f;
        }
        fArr[0] = Float.intBitsToFloat(i2);
        float fIntBitsToFloat5 = Float.intBitsToFloat(i3);
        fArr[1] = fIntBitsToFloat5;
        float f20 = f17 / fHypot;
        fArr[2] = f20;
        float f21 = f19 / fHypot;
        fArr[3] = f21;
        float f22 = 40.0f * f * 2.4f * f3;
        float f23 = 2.0f * f;
        float f24 = (f20 * f23) + fArr[0];
        float f25 = (f23 * f21) + fIntBitsToFloat5;
        float f26 = f20 * f22;
        float f27 = f21 * f22;
        rl5Var.getClass();
        rz5Var.getClass();
        int i4 = rl5Var.l;
        if (i4 >= 300) {
            return;
        }
        rl5Var.l = i4 + 1;
        rl5Var.a[i4] = f24;
        rl5Var.b[i4] = f25;
        rl5Var.c[i4] = f24;
        rl5Var.d[i4] = f25;
        rl5Var.e[i4] = f26;
        rl5Var.f[i4] = f27;
        rl5Var.g[i4] = 0.0f;
        rl5Var.h[i4] = f4;
        rl5Var.i[i4] = i;
        rl5Var.j[i4] = rz5Var.e(3);
        rl5Var.k[i4] = rz5Var.d();
    }
}
