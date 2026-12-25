package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class l79 {
    public static final void a(lu4 lu4Var, boolean z, a01 a01Var, long j, ra3 ra3Var, int i) {
        ra3 ra3Var2 = ra3Var;
        lu4Var.getClass();
        ra3Var2.c0(-664964231);
        int i2 = i | (ra3Var2.f(lu4Var) ? 4 : 2) | (ra3Var2.g(z) ? 32 : 16) | (ra3Var2.f(a01Var) ? 256 : 128) | (ra3Var2.e(j) ? 2048 : 1024);
        if (ra3Var2.R(i2 & 1, (i2 & 1171) != 1170)) {
            long jC = a01Var.c(new ef1(j));
            int i3 = i2 >> 3;
            lu4 lu4VarB = c2a.b(lu4Var, a01Var, new ef1(j), ra3Var2, (i3 & 896) | (i3 & 112) | (i2 & 14), 0);
            sn4 sn4VarD = o70.d(ro3.Z, false);
            int iHashCode = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL = ra3Var2.l();
            lu4 lu4VarD = x29.d(ra3Var2, lu4VarB);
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
            t58.e(m7a.Y, ra3Var2, lu4VarD);
            jt2.a(z, jC, nt6.c, ra3Var, (i3 & 14) | 200112);
            ra3Var2 = ra3Var;
            ra3Var2.p(true);
        } else {
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new ah(lu4Var, z, a01Var, j, i);
        }
    }

    public static final void b(z83 z83Var, Object obj, xq1 xq1Var) {
        ii1 ii1VarC = c(z83Var, obj, null);
        if (ii1VarC != null) {
            j69.b(xq1Var, ii1VarC);
        }
    }

    public static final ii1 c(z83 z83Var, Object obj, ii1 ii1Var) {
        try {
            z83Var.n(obj);
            return ii1Var;
        } catch (Throwable th) {
            if (ii1Var != null && ii1Var.getCause() != th) {
                fv9.a(ii1Var, th);
                return ii1Var;
            }
            return new ii1("Exception in undelivered element handler for " + obj, th);
        }
    }

    public static lu4 d(lu4 lu4Var, final x83 x83Var, final long j, final ch2 ch2Var, final hs1 hs1Var, float f, int i) {
        if ((i & 64) != 0) {
            f = 0.0f;
        }
        final float f2 = f;
        lu4Var.getClass();
        x83Var.getClass();
        hs1Var.getClass();
        return d79.d(j89.b(lu4Var, new ta1(18)), new z83() { // from class: is1
            @Override // defpackage.z83
            public final Object n(Object obj) {
                ch5 ch5Var;
                ch5 ch5Var2;
                long j2;
                w64 w64Var;
                w64 w64Var2 = (w64) obj;
                w64Var2.getClass();
                cm0 cm0Var = w64Var2.U;
                w64Var2.a();
                float fFloatValue = ((Number) x83Var.c()).floatValue();
                Float fValueOf = Float.valueOf(0.0f);
                float fB = xu9.b(fFloatValue, 0.0f, 1.08f);
                mm7 mm7Var = mm7.a;
                if (fB > 0.0f) {
                    float fC = w64Var2.C(f2);
                    float fIntBitsToFloat = Float.intBitsToFloat((int) (cm0Var.d() >> 32)) - (fC * 2.0f);
                    float fIntBitsToFloat2 = Float.intBitsToFloat((int) (cm0Var.d() & 4294967295L));
                    if (fIntBitsToFloat > 0.0f && fIntBitsToFloat2 > 0.0f) {
                        float fMin = Math.min(fIntBitsToFloat, fIntBitsToFloat2) / w64Var2.C(24.0f);
                        float fC2 = w64Var2.C(2.0f) * fMin;
                        float fC3 = w64Var2.C(2.0f) * fMin;
                        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits((fIntBitsToFloat / 2.0f) + fC)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2 / 2.0f)) & 4294967295L);
                        ch2 ch2Var2 = ch2Var;
                        if (ch2Var2 == null) {
                            float f3 = (fC2 / 2.0f) + fC3;
                            ch5Var = new ch5(new p95((((long) Float.floatToRawIntBits(fC + f3)) << 32) | (((long) Float.floatToRawIntBits(f3)) & 4294967295L)), new p95((Float.floatToRawIntBits((fC + fIntBitsToFloat) - f3) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2 - f3)) & 4294967295L)));
                        } else {
                            float fC4 = ((w64Var2.C(ch2Var2.U) * fMin) / 2.0f) / ((float) Math.sqrt(2.0d));
                            int i2 = (int) (jFloatToRawIntBits >> 32);
                            float fIntBitsToFloat3 = Float.intBitsToFloat(i2) - fC4;
                            int i3 = (int) (jFloatToRawIntBits & 4294967295L);
                            ch5Var = new ch5(new p95((((long) Float.floatToRawIntBits(Float.intBitsToFloat(i3) - fC4)) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat3) << 32)), new p95((((long) Float.floatToRawIntBits(Float.intBitsToFloat(i2) + fC4)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat(i3) + fC4)) & 4294967295L)));
                        }
                        long j3 = ((p95) ch5Var.U).a;
                        long j4 = ((p95) ch5Var.V).a;
                        int i4 = (int) (j3 >> 32);
                        int i5 = (int) (j4 >> 32);
                        int i6 = (int) (j3 & 4294967295L);
                        int i7 = (int) (j4 & 4294967295L);
                        long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(((Float.intBitsToFloat(i5) - Float.intBitsToFloat(i4)) * fB) + Float.intBitsToFloat(i4))) << 32) | (((long) Float.floatToRawIntBits(((Float.intBitsToFloat(i7) - Float.intBitsToFloat(i6)) * fB) + Float.intBitsToFloat(i6))) & 4294967295L);
                        float fIntBitsToFloat4 = Float.intBitsToFloat(i5) - Float.intBitsToFloat(i4);
                        float fIntBitsToFloat5 = Float.intBitsToFloat(i7) - Float.intBitsToFloat(i6);
                        float fSqrt = (float) Math.sqrt((fIntBitsToFloat5 * fIntBitsToFloat5) + (fIntBitsToFloat4 * fIntBitsToFloat4));
                        if (fSqrt < 1.0f) {
                            fSqrt = 1.0f;
                        }
                        long jFloatToRawIntBits3 = (((long) Float.floatToRawIntBits(fIntBitsToFloat5 / fSqrt)) << 32) | (((long) Float.floatToRawIntBits((-fIntBitsToFloat4) / fSqrt)) & 4294967295L);
                        int iOrdinal = hs1Var.ordinal();
                        if (iOrdinal == 0) {
                            ch5Var2 = new ch5(fValueOf, fValueOf);
                        } else if (iOrdinal == 1) {
                            ch5Var2 = new ch5(Float.valueOf(fC2 + fC3), Float.valueOf(fC3 / 2.0f));
                        } else if (iOrdinal == 2) {
                            ch5Var2 = new ch5(Float.valueOf(fC2 + fC3), Float.valueOf((-fC3) / 2.0f));
                        } else {
                            if (iOrdinal != 3) {
                                ev2.m();
                                return null;
                            }
                            ch5Var2 = new ch5(Float.valueOf((fC3 * 2.0f) + fC2), fValueOf);
                        }
                        float fFloatValue2 = ((Number) ch5Var2.U).floatValue();
                        float fFloatValue3 = ((Number) ch5Var2.V).floatValue();
                        if (fFloatValue2 > 0.0f) {
                            float fIntBitsToFloat6 = Float.intBitsToFloat((int) (jFloatToRawIntBits3 >> 32)) * fFloatValue3;
                            long jFloatToRawIntBits4 = (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (jFloatToRawIntBits3 & 4294967295L)) * fFloatValue3)) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat6) << 32);
                            long j5 = ef1.b;
                            long jH = p95.h(j3, jFloatToRawIntBits4);
                            long jH2 = p95.h(jFloatToRawIntBits2, jFloatToRawIntBits4);
                            w64Var = w64Var2;
                            j2 = jFloatToRawIntBits2;
                            w64Var.r0(j5, jH, jH2, fFloatValue2, (480 & 16) != 0 ? 0 : 1, (480 & 256) != 0 ? 3 : 0);
                        } else {
                            j2 = jFloatToRawIntBits2;
                            w64Var = w64Var2;
                        }
                        w64Var.r0(j, j3, j2, fC2, (480 & 16) != 0 ? 0 : 1, (480 & 256) != 0 ? 3 : 0);
                    }
                }
                return mm7Var;
            }
        });
    }

    public static lj7 e(int i, float f) {
        if ((i & 1) != 0) {
            f = 1.0f;
        }
        return u2a.f((int) (684.0f / f), 0, new ca1(xu9.b(0.05f, 0.0f, 1.0f)), 2);
    }

    public static final bm f(hs4 hs4Var, Object obj, float f, ra3 ra3Var, int i) {
        Object obj2;
        int i2 = hs4Var.a;
        Object objO = ra3Var.O();
        Object obj3 = wk1.a;
        if (objO == obj3) {
            objO = pk4.a(0.0f);
            ra3Var.k0(objO);
        }
        lj ljVar = (lj) objO;
        Object objO2 = ra3Var.O();
        if (objO2 == obj3) {
            objO2 = Boolean.valueOf(hs4Var.a());
            ra3Var.k0(objO2);
        }
        boolean zBooleanValue = ((Boolean) objO2).booleanValue();
        Object objO3 = ra3Var.O();
        if (objO3 == obj3) {
            objO3 = a5a.k(zBooleanValue ? new ch5(Integer.valueOf(i2), obj) : null);
            ra3Var.k0(objO3);
        }
        oy4 oy4Var = (oy4) objO3;
        Integer numValueOf = Integer.valueOf(i2);
        Float fValueOf = Float.valueOf(f);
        boolean zH = ((((i & 14) ^ 6) > 4 && ra3Var.f(hs4Var)) || (i & 6) == 4) | ra3Var.h(obj) | ((((i & 896) ^ 384) > 256 && ra3Var.c(f)) || (i & 384) == 256) | ra3Var.h(ljVar);
        Object objO4 = ra3Var.O();
        if (zH || objO4 == obj3) {
            obj2 = obj;
            objO4 = new xj(hs4Var, obj2, f, ljVar, oy4Var, null, 5);
            ra3Var.k0(objO4);
        } else {
            obj2 = obj;
        }
        f79.e(numValueOf, obj2, fValueOf, (n93) objO4, ra3Var);
        return ljVar.c;
    }

    public static final bm g(int i, ra3 ra3Var, boolean z) {
        Object objO = ra3Var.O();
        Object obj = wk1.a;
        if (objO == obj) {
            objO = pk4.a(1.0f);
            ra3Var.k0(objO);
        }
        lj ljVar = (lj) objO;
        Object objO2 = ra3Var.O();
        if (objO2 == obj) {
            objO2 = Boolean.valueOf(z);
            ra3Var.k0(objO2);
        }
        boolean zBooleanValue = ((Boolean) objO2).booleanValue();
        Object objO3 = ra3Var.O();
        if (objO3 == obj) {
            objO3 = a5a.k(Boolean.TRUE);
            ra3Var.k0(objO3);
        }
        oy4 oy4Var = (oy4) objO3;
        Boolean boolValueOf = Boolean.valueOf(z);
        boolean zH = ((((i & 14) ^ 6) > 4 && ra3Var.g(z)) || (i & 6) == 4) | ra3Var.h(ljVar);
        Object objO4 = ra3Var.O();
        if (zH || objO4 == obj) {
            objO4 = new js1(z, zBooleanValue, ljVar, oy4Var, (rp1) null);
            ra3Var.k0(objO4);
        }
        f79.c((n93) objO4, ra3Var, boolValueOf);
        return ljVar.c;
    }

    public static int h(int i) {
        return (int) (((long) Integer.rotateLeft((int) (((long) i) * (-862048943)), 15)) * 461845907);
    }
}
