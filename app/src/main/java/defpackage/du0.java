package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class du0 implements z83 {
    public final /* synthetic */ int U = 0;
    public final /* synthetic */ i26 V;
    public final /* synthetic */ boolean W;
    public final /* synthetic */ float X;
    public final /* synthetic */ float[] Y;
    public final /* synthetic */ float[] Z;
    public final /* synthetic */ float[] a0;
    public final /* synthetic */ zh3 b0;
    public final /* synthetic */ fi5 c0;
    public final /* synthetic */ fi5 d0;
    public final /* synthetic */ oy4 e0;
    public final /* synthetic */ oy4 f0;
    public final /* synthetic */ rz5 g0;
    public final /* synthetic */ float[] h0;
    public final /* synthetic */ hi5 i0;
    public final /* synthetic */ Object j0;

    public /* synthetic */ du0(i26 i26Var, jz5 jz5Var, boolean z, float f, float[] fArr, float[] fArr2, float[] fArr3, zh3 zh3Var, rz5 rz5Var, float[] fArr4, fi5 fi5Var, fi5 fi5Var2, oy4 oy4Var, oy4 oy4Var2, hi5 hi5Var) {
        this.V = i26Var;
        this.j0 = jz5Var;
        this.W = z;
        this.X = f;
        this.Y = fArr;
        this.Z = fArr2;
        this.a0 = fArr3;
        this.b0 = zh3Var;
        this.g0 = rz5Var;
        this.h0 = fArr4;
        this.c0 = fi5Var;
        this.d0 = fi5Var2;
        this.e0 = oy4Var;
        this.f0 = oy4Var2;
        this.i0 = hi5Var;
    }

    /* JADX WARN: Code duplicated, block: B:72:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:75:0x02cf A[LOOP:3: B:74:0x02cd->B:75:0x02cf, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:79:0x0375  */
    @Override // defpackage.z83
    public final Object n(Object obj) {
        fi5 fi5Var;
        long j;
        zh3 zh3Var;
        float[] fArr;
        int i;
        float f;
        float f2;
        float f3;
        float f4;
        rz5 rz5Var;
        int i2;
        long j2;
        zh3 zh3Var2;
        hi5 hi5Var;
        int i3;
        du0 du0Var = this;
        int i4 = du0Var.U;
        hi5 hi5Var2 = du0Var.i0;
        float[] fArr2 = du0Var.h0;
        oy4 oy4Var = du0Var.f0;
        oy4 oy4Var2 = du0Var.e0;
        fi5 fi5Var2 = du0Var.d0;
        fi5 fi5Var3 = du0Var.c0;
        float[] fArr3 = du0Var.a0;
        float[] fArr4 = du0Var.Z;
        float[] fArr5 = du0Var.Y;
        float f5 = du0Var.X;
        boolean z = du0Var.W;
        Object obj2 = du0Var.j0;
        i26 i26Var = du0Var.V;
        switch (i4) {
            case 0:
                float[] fArr6 = fArr3;
                jz5 jz5Var = (jz5) obj2;
                long jLongValue = ((Long) obj).longValue();
                fi5 fi5Var4 = fi5Var3;
                long j3 = i26Var.U;
                float fMin = j3 < 0 ? 0.0f : Math.min((jLongValue - j3) / 1.0E9f, 0.05f);
                i26Var.U = jLongValue;
                if (jz5Var.a < 0) {
                    jz5Var.a = jLongValue;
                }
                float f6 = (jLongValue - jz5Var.a) / 1.0E9f;
                String[] strArr = hu0.a;
                fi5Var2.k(fi5Var4.i() * f6);
                rs1 rs1Var = (rs1) ((x83) oy4Var2.getValue()).c();
                boolean zBooleanValue = ((Boolean) oy4Var.getValue()).booleanValue();
                zh3 zh3Var3 = du0Var.b0;
                if (zBooleanValue && !z && pt0.e(rs1Var) && fMin > 0.0f) {
                    vr vrVarD = gt0.d(rs1Var);
                    float f7 = 40.0f * f5;
                    int i5 = 0;
                    int i6 = 3;
                    while (i5 < i6) {
                        fi5 fi5Var5 = fi5Var4;
                        if (hu0.d(fArr5, i5, fi5Var2.i(), 0.54f, f7)) {
                            float f8 = fArr5[0];
                            float f9 = fArr5[1];
                            if (f8 >= 2.0f) {
                                fi5Var = fi5Var2;
                                j = jLongValue;
                                float fPow = ((fArr5[2] / 0.32f) * ((float) Math.pow(0.699999988079071d, i5)) * 130.0f * fMin) + fArr4[i5];
                                fArr4[i5] = fPow;
                                int i7 = (int) fPow;
                                if (i7 > 0) {
                                    fArr4[i5] = fPow - i7;
                                    fArr = fArr6;
                                    if (hu0.d(fArr, i5, fi5Var.i() - (fi5Var5.i() * fMin), 0.54f, f7)) {
                                        f2 = (f8 - fArr[0]) / fMin;
                                        f = 0.0f;
                                        if (f2 < 0.0f) {
                                        }
                                        f3 = f8 - f9;
                                        if (f3 < f) {
                                            f3 = f;
                                        }
                                        zh3Var3.getClass();
                                        f4 = f2;
                                        rz5Var = du0Var.g0;
                                        rz5Var.getClass();
                                        fArr2.getClass();
                                        i2 = 0;
                                        while (i2 < i7) {
                                            int i8 = i2;
                                            gt0.e(rs1Var, vrVarD, vrVarD.V * rz5Var.c(), fArr2);
                                            int i9 = i7;
                                            float fSqrt = (((float) Math.sqrt(rz5Var.c())) * (f8 - f3)) + f3;
                                            float fC = ((rz5Var.c() * 0.4f) + 0.25f) * f4;
                                            rz5 rz5Var2 = rz5Var;
                                            float fZ = uq1.z(f7, 0.2f, fC, (rz5Var.c() - 0.5f) * 0.3f);
                                            float f10 = fArr2[0];
                                            float f11 = fArr2[2];
                                            float f12 = (f11 * fSqrt) + f10;
                                            float f13 = fArr2[1];
                                            float f14 = fArr2[3];
                                            zh3 zh3Var4 = zh3Var3;
                                            zh3Var4.a(f12, (fSqrt * f14) + f13, (fArr2[4] * fZ) + (f11 * fC), (fArr2[5] * fZ) + (f14 * fC), (rz5Var2.c() * 0.7f) + 0.7f, ((rz5Var2.c() * rz5Var2.c() * rz5Var2.c() * 0.6f) + 0.3f) * f5, rz5Var2);
                                            zh3Var3 = zh3Var4;
                                            i2 = i8 + 1;
                                            rz5Var = rz5Var2;
                                            i7 = i9;
                                        }
                                        zh3Var = zh3Var3;
                                        i = 3;
                                    } else {
                                        f = 0.0f;
                                    }
                                    f2 = f;
                                    f3 = f8 - f9;
                                    if (f3 < f) {
                                        f3 = f;
                                    }
                                    zh3Var3.getClass();
                                    f4 = f2;
                                    rz5Var = du0Var.g0;
                                    rz5Var.getClass();
                                    fArr2.getClass();
                                    i2 = 0;
                                    while (i2 < i7) {
                                        int i10 = i2;
                                        gt0.e(rs1Var, vrVarD, vrVarD.V * rz5Var.c(), fArr2);
                                        int i11 = i7;
                                        float fSqrt2 = (((float) Math.sqrt(rz5Var.c())) * (f8 - f3)) + f3;
                                        float fC2 = ((rz5Var.c() * 0.4f) + 0.25f) * f4;
                                        rz5 rz5Var3 = rz5Var;
                                        float fZ2 = uq1.z(f7, 0.2f, fC2, (rz5Var.c() - 0.5f) * 0.3f);
                                        float f15 = fArr2[0];
                                        float f16 = fArr2[2];
                                        float f17 = (f16 * fSqrt2) + f15;
                                        float f18 = fArr2[1];
                                        float f19 = fArr2[3];
                                        zh3 zh3Var5 = zh3Var3;
                                        zh3Var5.a(f17, (fSqrt2 * f19) + f18, (fArr2[4] * fZ2) + (f16 * fC2), (fArr2[5] * fZ2) + (f19 * fC2), (rz5Var3.c() * 0.7f) + 0.7f, ((rz5Var3.c() * rz5Var3.c() * rz5Var3.c() * 0.6f) + 0.3f) * f5, rz5Var3);
                                        zh3Var3 = zh3Var5;
                                        i2 = i10 + 1;
                                        rz5Var = rz5Var3;
                                        i7 = i11;
                                    }
                                    zh3Var = zh3Var3;
                                    i = 3;
                                }
                            } else {
                                fi5Var = fi5Var2;
                                j = jLongValue;
                            }
                            zh3Var = zh3Var3;
                            fArr = fArr6;
                            i = 3;
                        } else {
                            fi5Var = fi5Var2;
                            j = jLongValue;
                            zh3Var = zh3Var3;
                            fArr = fArr6;
                            i = 3;
                        }
                        i5++;
                        fi5Var4 = fi5Var5;
                        zh3Var3 = zh3Var;
                        fArr6 = fArr;
                        i6 = i;
                        fi5Var2 = fi5Var;
                        jLongValue = j;
                        du0Var = this;
                    }
                }
                zh3Var3.b(fMin, 2.6f);
                hi5Var2.j(jLongValue);
                break;
            default:
                kw7 kw7Var = (kw7) obj2;
                long jLongValue2 = ((Long) obj).longValue();
                long j4 = i26Var.U;
                float fMin2 = j4 < 0 ? 0.0f : Math.min((jLongValue2 - j4) / 1.0E9f, 0.05f);
                i26Var.U = jLongValue2;
                if (kw7Var.a < 0) {
                    kw7Var.a = jLongValue2;
                }
                float f20 = (jLongValue2 - kw7Var.a) / 1.0E9f;
                String[] strArr2 = n01.a;
                fi5Var2.k(fi5Var3.i() * f20);
                rs1 rs1Var2 = (rs1) ((x83) oy4Var2.getValue()).c();
                boolean zBooleanValue2 = ((Boolean) oy4Var.getValue()).booleanValue();
                zh3 zh3Var6 = du0Var.b0;
                if (!zBooleanValue2 || z || !pt0.e(rs1Var2) || fMin2 <= 0.0f) {
                    j2 = jLongValue2;
                    zh3Var2 = zh3Var6;
                    hi5Var = hi5Var2;
                } else {
                    vr vrVarD2 = gt0.d(rs1Var2);
                    float f21 = 34.0f * f5;
                    zh3 zh3Var7 = zh3Var6;
                    n01.b(fArr5, fi5Var2.i(), false, f21, 0.0f);
                    n01.b(fArr4, fi5Var2.i() - (fi5Var3.i() * fMin2), false, f21, 0.0f);
                    int i12 = 0;
                    while (i12 < 3) {
                        int i13 = i12 * 4;
                        float f22 = fArr5[i13];
                        float f23 = fArr5[i13 + 1];
                        if (f22 < 2.0f || f23 <= 0.01f) {
                            i3 = i12;
                        } else {
                            float fPow2 = ((f23 / 0.32f) * 110.0f * fMin2 * ((float) Math.pow(0.6200000047683716d, i12))) + fArr3[i12];
                            fArr3[i12] = fPow2;
                            int i14 = (int) fPow2;
                            if (i14 > 0) {
                                fArr3[i12] = fPow2 - i14;
                                float f24 = (f22 - fArr4[i13]) / fMin2;
                                if (f24 < 0.0f) {
                                    f24 = 0.0f;
                                }
                                int i15 = 0;
                                while (i15 < i14) {
                                    rz5 rz5Var4 = du0Var.g0;
                                    gt0.e(rs1Var2, vrVarD2, rz5Var4.c() * vrVarD2.V, fArr2);
                                    int i16 = i12;
                                    float f25 = f24;
                                    float fZ3 = uq1.z((float) Math.sqrt(rz5Var4.c()), 0.85f, 0.15f, f22);
                                    float fC3 = ((rz5Var4.c() * 0.4f) + 0.25f) * f25;
                                    float fZ4 = uq1.z(f21, 0.2f, fC3, (rz5Var4.c() - 0.5f) * 0.3f);
                                    float f26 = fArr2[0];
                                    float f27 = fArr2[2];
                                    float f28 = (f27 * fZ3) + f26;
                                    float f29 = fArr2[1];
                                    float f30 = fArr2[3];
                                    zh3Var7.a(f28, (fZ3 * f30) + f29, (fArr2[4] * fZ4) + (f27 * fC3), (fArr2[5] * fZ4) + (f30 * fC3), (rz5Var4.c() * 0.7f) + 0.7f, ((rz5Var4.c() * rz5Var4.c() * rz5Var4.c() * 0.6f) + 0.3f) * f5, rz5Var4);
                                    i15++;
                                    f24 = f25;
                                    i12 = i16;
                                }
                            }
                            i3 = i12;
                        }
                        zh3Var7 = zh3Var7;
                        i12 = i3 + 1;
                        jLongValue2 = jLongValue2;
                        hi5Var2 = hi5Var2;
                    }
                    j2 = jLongValue2;
                    hi5Var = hi5Var2;
                    zh3Var2 = zh3Var7;
                }
                zh3Var2.b(fMin2, 2.6f);
                hi5Var.j(j2);
                break;
        }
        return mm7.a;
    }

    public /* synthetic */ du0(i26 i26Var, kw7 kw7Var, boolean z, float f, float[] fArr, float[] fArr2, float[] fArr3, zh3 zh3Var, fi5 fi5Var, fi5 fi5Var2, oy4 oy4Var, oy4 oy4Var2, rz5 rz5Var, float[] fArr4, hi5 hi5Var) {
        this.V = i26Var;
        this.j0 = kw7Var;
        this.W = z;
        this.X = f;
        this.Y = fArr;
        this.Z = fArr2;
        this.a0 = fArr3;
        this.b0 = zh3Var;
        this.c0 = fi5Var;
        this.d0 = fi5Var2;
        this.e0 = oy4Var;
        this.f0 = oy4Var2;
        this.g0 = rz5Var;
        this.h0 = fArr4;
        this.i0 = hi5Var;
    }
}
