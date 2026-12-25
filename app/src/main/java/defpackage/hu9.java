package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class hu9 {
    public static kt3 a;

    public static final void a(final boolean z, final lu4 lu4Var, final long j, final boolean z2, ra3 ra3Var, final int i) {
        ra3 ra3Var2 = ra3Var;
        ra3Var2.c0(-368143623);
        int i2 = 4;
        int i3 = i | (ra3Var2.g(z) ? 4 : 2) | (ra3Var2.f(lu4Var) ? 32 : 16) | (ra3Var2.e(j) ? 256 : 128) | (ra3Var2.g(z2) ? 2048 : 1024);
        if (ra3Var2.R(i3 & 1, (i3 & 1171) != 1170)) {
            Object objO = ra3Var2.O();
            lo8 lo8Var = wk1.a;
            if (objO == lo8Var) {
                objO = pk4.a(0.0f);
                ra3Var2.k0(objO);
            }
            final lj ljVar = (lj) objO;
            Boolean boolValueOf = Boolean.valueOf(z);
            int i4 = i3 & 14;
            boolean zH = ra3Var2.h(ljVar) | (i4 == 4);
            Object objO2 = ra3Var2.O();
            if (zH || objO2 == lo8Var) {
                objO2 = new ot2(ljVar, z, (rp1) null, i2);
                ra3Var2.k0(objO2);
            }
            f79.c((n93) objO2, ra3Var2, boolValueOf);
            float f = z ? 0.0f : 1.0f;
            int i5 = z ? 1400 : 1100;
            ns1 ns1Var = nm2.a;
            final qz6 qz6VarB = wj.b(f, u2a.f(i5, 0, ns1Var, 2), "dropProgress", ra3Var2, 3072, 20);
            lv3 lv3VarD = q5a.d("waves", ra3Var2, 0);
            final jv3 jv3VarA = q5a.a(lv3VarD, 0.0f, 75.398224f, u2a.b(u2a.f(48000, 0, nm2.d, 2), c46.U, 0L, 4), "phase", ra3Var2, 28728, 0);
            ra3Var2 = ra3Var;
            final jv3 jv3VarA2 = q5a.a(lv3VarD, 0.88f, 1.12f, u2a.b(u2a.f(3200, 0, ns1Var, 2), c46.V, 0L, 4), "breathe", ra3Var2, 29112, 0);
            lu4 lu4VarC = lu4Var.c(nt6.c);
            boolean zF = ra3Var2.f(qz6VarB) | (i4 == 4) | ra3Var2.f(jv3VarA2) | ra3Var2.h(ljVar) | ra3Var2.f(jv3VarA) | ((i3 & 896) == 256) | ((i3 & 7168) == 2048);
            Object objO3 = ra3Var2.O();
            if (zF || objO3 == lo8Var) {
                z83 z83Var = new z83() { // from class: pe7
                    @Override // defpackage.z83
                    public final Object n(Object obj) {
                        lj2 lj2Var = (lj2) obj;
                        lj2Var.getClass();
                        float fIntBitsToFloat = Float.intBitsToFloat((int) (lj2Var.d() >> 32));
                        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (lj2Var.d() & 4294967295L));
                        float f2 = fIntBitsToFloat2 * 0.65f;
                        float fFloatValue = f2 + (((Number) qz6VarB.getValue()).floatValue() * (((0.25f * fIntBitsToFloat2) + fIntBitsToFloat2) - f2));
                        float fFloatValue2 = z ? ((Number) jv3VarA2.getValue()).floatValue() : 1.0f;
                        lj ljVar2 = ljVar;
                        float fFloatValue3 = 0.2f * fIntBitsToFloat2 * ((Number) ljVar2.e()).floatValue() * fFloatValue2;
                        float f3 = fIntBitsToFloat2 + fFloatValue3;
                        mm7 mm7Var = mm7.a;
                        if (fFloatValue <= f3) {
                            qz6 qz6Var = jv3VarA;
                            float fFloatValue4 = 2.0f + (((Number) qz6Var.getValue()).floatValue() * 0.5f);
                            float fFloatValue5 = ((Number) ljVar2.e()).floatValue() * 0.18f;
                            long j2 = j;
                            hu9.c(lj2Var, fIntBitsToFloat, fIntBitsToFloat2, fFloatValue, 0.7f * fFloatValue3, 0.9f, fFloatValue4, ef1.b(fFloatValue5, j2));
                            hu9.c(lj2Var, fIntBitsToFloat, fIntBitsToFloat2, fFloatValue, fFloatValue3 * 0.85f, 1.35f, 1.2f + ((-((Number) qz6Var.getValue()).floatValue()) * 0.65f), ef1.b(((Number) ljVar2.e()).floatValue() * 0.28f, j2));
                            if (!z2) {
                                hu9.c(lj2Var, fIntBitsToFloat, fIntBitsToFloat2, fFloatValue, fFloatValue3 * 1.0f, 1.05f, ((Number) qz6Var.getValue()).floatValue() * 0.85f, ef1.b(((Number) ljVar2.e()).floatValue() * 0.4f, j2));
                            }
                        }
                        return mm7Var;
                    }
                };
                ra3Var2.k0(z83Var);
                objO3 = z83Var;
            }
            naa.a(lu4VarC, (z83) objO3, ra3Var2, 0);
        } else {
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new n93(z, lu4Var, j, z2, i) { // from class: qe7
                public final /* synthetic */ boolean U;
                public final /* synthetic */ lu4 V;
                public final /* synthetic */ long W;
                public final /* synthetic */ boolean X;

                @Override // defpackage.n93
                public final Object k(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iJ = hv9.j(1);
                    hu9.a(this.U, this.V, this.W, this.X, (ra3) obj, iJ);
                    return mm7.a;
                }
            };
        }
    }

    public static final int b(rv2 rv2Var) {
        rv2Var.getClass();
        return rv2Var == rv2.z0 ? 100 : 5;
    }

    public static final void c(lj2 lj2Var, float f, float f2, float f3, float f4, float f5, float f6, long j) {
        if (ef1.e(j) <= 0.005f && f4 <= 0.1f) {
            return;
        }
        float f7 = f / 90.0f;
        zf zfVarA = bg.a();
        float f8 = f5 * 6.2831855f;
        int i = 0;
        while (true) {
            float f9 = i;
            float f10 = f9 * f7;
            float f11 = f9 / 90.0f;
            float fSin = (((float) Math.sin((f11 * f8) + f6)) * f4 * (1.0f - ((float) Math.cos(f11 * 6.2831855f))) * 0.5f) + f3;
            if (i == 0) {
                zfVarA.i(f10, fSin);
            } else {
                zfVarA.h(f10, fSin);
            }
            if (i == 90) {
                zf zfVarA2 = bg.a();
                zf.a(zfVarA2, zfVarA);
                zfVarA2.h(f, f2);
                zfVarA2.h(0.0f, f2);
                zfVarA2.e();
                lj2.G0(lj2Var, zfVarA2, j, 0.0f, vz2.a, 52);
                return;
            }
            i++;
        }
    }

    public static final kt3 d() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.QueuePlayNext", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarK = j33.k(21.0f, 3.0f, 3.0f, 3.0f);
        bj5VarK.e(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        bj5VarK.o(12.0f);
        bj5VarK.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        bj5VarK.g(5.0f);
        bj5VarK.o(1.0f);
        bj5VarK.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        bj5VarK.g(6.0f);
        bj5VarK.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        bj5VarK.o(-1.0f);
        bj5VarK.g(1.0f);
        bj5VarK.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        bj5VarK.m(-0.45f, -1.0f, -1.0f, -1.0f);
        bj5VarK.h(4.0f, 17.0f);
        bj5VarK.e(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        bj5VarK.h(3.0f, 6.0f);
        bj5VarK.e(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        bj5VarK.g(16.0f);
        bj5VarK.e(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        bj5VarK.o(6.0f);
        bj5VarK.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        bj5VarK.m(1.0f, -0.45f, 1.0f, -1.0f);
        bj5VarK.h(23.0f, 5.0f);
        bj5VarK.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        hi0.y(bj5VarK, 13.0f, 10.0f, 13.0f, 8.0f);
        bj5VarK.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        bj5VarK.m(-1.0f, 0.45f, -1.0f, 1.0f);
        bj5VarK.o(2.0f);
        bj5VarK.h(9.0f, 10.0f);
        bj5VarK.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        bj5VarK.m(0.45f, 1.0f, 1.0f, 1.0f);
        bj5VarK.g(2.0f);
        bj5VarK.o(2.0f);
        bj5VarK.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        bj5VarK.m(1.0f, -0.45f, 1.0f, -1.0f);
        bj5VarK.o(-2.0f);
        bj5VarK.g(2.0f);
        bj5VarK.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        bj5VarK.m(-0.45f, -1.0f, -1.0f, -1.0f);
        bj5VarK.g(-2.0f);
        bj5VarK.c();
        bj5VarK.j(23.29f, 18.71f);
        bj5VarK.i(-3.04f, 3.04f);
        bj5VarK.e(-0.41f, 0.41f, -1.09f, 0.41f, -1.5f, 0.0f);
        bj5VarK.e(-0.41f, -0.41f, -0.41f, -1.09f, 0.0f, -1.5f);
        bj5VarK.h(21.0f, 18.0f);
        bj5VarK.i(-2.25f, -2.25f);
        bj5VarK.e(-0.41f, -0.41f, -0.41f, -1.09f, 0.0f, -1.5f);
        bj5VarK.e(0.41f, -0.41f, 1.09f, -0.41f, 1.5f, 0.0f);
        bj5VarK.i(3.04f, 3.04f);
        bj5VarK.e(0.39f, 0.39f, 0.39f, 1.03f, 0.0f, 1.42f);
        bj5VarK.c();
        jt3.a(jt3Var, bj5VarK.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }
}
