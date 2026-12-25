package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d10 implements z83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ rc2 V;

    public /* synthetic */ d10(rc2 rc2Var, int i) {
        this.U = i;
        this.V = rc2Var;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:43:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:46:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:49:0x00f3 A[PHI: r27
      0x00f3: PHI (r27v2 float) = (r27v5 float), (r27v6 float) binds: [B:48:0x00f1, B:44:0x00ea] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:50:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:53:0x0112  */
    /* JADX WARN: Code duplicated, block: B:55:0x011b  */
    /* JADX WARN: Code duplicated, block: B:58:0x0130 A[LOOP:3: B:56:0x012c->B:58:0x0130, LOOP_END] */
    @Override // defpackage.z83
    public final Object n(Object obj) {
        dz6 dz6Var;
        float f;
        float fI;
        char c;
        float fIntBitsToFloat;
        float f2;
        float f3;
        float fIntBitsToFloat2;
        int i;
        float f4;
        float f5;
        float fMax;
        float f6;
        float f7;
        float f8;
        float f9;
        cm0 cm0Var;
        float f10;
        boolean z;
        int i2;
        int i3 = this.U;
        mm7 mm7Var = mm7.a;
        rc2 rc2Var = this.V;
        switch (i3) {
            case 0:
                rc2Var.r0.k(((Number) ((lj) obj).e()).floatValue() % 1.0f);
                return mm7Var;
            case 1:
                int i4 = 2;
                oc0 oc0Var = (oc0) obj;
                float fFloatValue = ((Number) rc2Var.w0.c()).floatValue();
                if (fFloatValue < 0.0f) {
                    fFloatValue = 0.0f;
                }
                if (fFloatValue > 1.0f) {
                    fFloatValue = 1.0f;
                }
                float fFloatValue2 = ((Number) rc2Var.x0.n(Float.valueOf(fFloatValue))).floatValue();
                float f11 = fFloatValue2 < 0.0f ? 0.0f : fFloatValue2;
                float f12 = f11 > 1.0f ? 1.0f : f11;
                lj ljVarA = rc2Var.t0;
                if (ljVarA == null) {
                    ljVarA = pk4.a(f12);
                    rc2Var.t0 = ljVarA;
                }
                if (rc2Var.h0 && ((Number) ljVarA.e.getValue()).floatValue() != f12 && ((dz6Var = rc2Var.u0) == null || dz6Var.Z())) {
                    rc2Var.u0 = t7a.e(rc2Var.L0(), null, null, new c10(ljVarA, f12, null, 0), 3);
                }
                return oc0Var.a(new d10(rc2Var, i4));
            default:
                w64 w64Var = (w64) obj;
                lj ljVar = rc2Var.t0;
                hd4 hd4Var = rc2Var.v0;
                float fFloatValue3 = ljVar != null ? ((Number) ljVar.e()).floatValue() : 0.0f;
                long jD = w64Var.U.d();
                float f13 = rc2Var.p0;
                cm0 cm0Var2 = w64Var.U;
                float fC = w64Var.C(f13);
                float[] fArrA1 = rc2Var.a1();
                if (fFloatValue3 > 0.0f) {
                    f = 1.0f;
                    fI = rc2Var.r0.i();
                } else {
                    f = 1.0f;
                    fI = 0.0f;
                }
                float fC2 = w64Var.C(rc2Var.o0);
                a37 a37Var = rc2Var.m0;
                boolean z2 = true;
                a37 a37Var2 = rc2Var.n0;
                ag agVar = hd4Var.k;
                zf zfVar = hd4Var.l;
                if (hd4Var.d == null) {
                    hd4Var.d = new float[fArrA1.length];
                    int length = fArrA1.length / 2;
                    zf[] zfVarArr = new zf[length];
                    for (int i5 = 0; i5 < length; i5++) {
                        zfVarArr[i5] = bg.a();
                    }
                    hd4Var.m = zfVarArr;
                }
                zf zfVar2 = hd4Var.j;
                float f14 = fI;
                if (ht6.a(hd4Var.c, jD) && hd4Var.a == fC && oz3.d(hd4Var.g, a37Var) && oz3.d(hd4Var.h, a37Var2) && hd4Var.e == fC2) {
                    float f15 = hd4Var.b;
                    if (!(f15 == 0.0f || fFloatValue3 == 0.0f) || (f15 == 0.0f && fFloatValue3 == 0.0f)) {
                        cm0Var = cm0Var2;
                        z = false;
                        c = ' ';
                        f2 = 2.0f;
                    } else {
                        c = ' ';
                        fIntBitsToFloat = Float.intBitsToFloat((int) (jD & 4294967295L));
                        f2 = 2.0f;
                        f3 = fC2;
                        fIntBitsToFloat2 = Float.intBitsToFloat((int) (jD >> 32));
                        i = a37Var.c;
                        f4 = a37Var.a;
                        if (i == 0) {
                            f5 = f4;
                            if (a37Var2.c == 0) {
                                fMax = 0.0f;
                            }
                            hd4Var.n = fMax;
                            zfVar2.l();
                            zfVar2.i(0.0f, 0.0f);
                            if (fFloatValue3 == 0.0f) {
                                zfVar2.h(fIntBitsToFloat2, 0.0f);
                                cm0Var = cm0Var2;
                                f10 = 0.0f;
                            } else {
                                float f16 = fC / 2.0f;
                                f6 = (fC * 2.0f) + fIntBitsToFloat2;
                                f7 = f16;
                                f8 = f16 / 2.0f;
                                f9 = fIntBitsToFloat - f5;
                                while (f7 <= f6) {
                                    zfVar2.a.quadTo(f8, f9, f7, 0.0f);
                                    f7 += f7;
                                    f8 += f7;
                                    f9 *= -1.0f;
                                    f3 = f3;
                                    cm0Var2 = cm0Var2;
                                }
                                cm0Var = cm0Var2;
                                f10 = 0.0f;
                            }
                            float f17 = f3;
                            zfVar2.n((((long) Float.floatToRawIntBits(f10)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat / 2.0f)) & 4294967295L));
                            agVar.b(zfVar2, false);
                            float length2 = agVar.a.getLength();
                            x16 x16VarG = zfVar2.g();
                            hd4Var.i = length2 / ((x16VarG.c - x16VarG.a) + 1.0E-8f);
                            hd4Var.c = jD;
                            hd4Var.a = fC;
                            hd4Var.g = a37Var;
                            hd4Var.h = a37Var2;
                            hd4Var.e = f17;
                            z = true;
                        } else {
                            f5 = f4;
                        }
                        if (fIntBitsToFloat > fIntBitsToFloat2) {
                            fMax = 0.0f;
                        } else {
                            fMax = Math.max(f5 / 2.0f, a37Var2.a / 2.0f);
                        }
                        hd4Var.n = fMax;
                        zfVar2.l();
                        zfVar2.i(0.0f, 0.0f);
                        if (fFloatValue3 == 0.0f) {
                            zfVar2.h(fIntBitsToFloat2, 0.0f);
                            cm0Var = cm0Var2;
                            f10 = 0.0f;
                        } else {
                            float f18 = fC / 2.0f;
                            f6 = (fC * 2.0f) + fIntBitsToFloat2;
                            f7 = f18;
                            f8 = f18 / 2.0f;
                            f9 = fIntBitsToFloat - f5;
                            while (f7 <= f6) {
                                zfVar2.a.quadTo(f8, f9, f7, 0.0f);
                                f7 += f7;
                                f8 += f7;
                                f9 *= -1.0f;
                                f3 = f3;
                                cm0Var2 = cm0Var2;
                            }
                            cm0Var = cm0Var2;
                            f10 = 0.0f;
                        }
                        float f19 = f3;
                        zfVar2.n((((long) Float.floatToRawIntBits(f10)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat / 2.0f)) & 4294967295L));
                        agVar.b(zfVar2, false);
                        float length3 = agVar.a.getLength();
                        x16 x16VarG2 = zfVar2.g();
                        hd4Var.i = length3 / ((x16VarG2.c - x16VarG2.a) + 1.0E-8f);
                        hd4Var.c = jD;
                        hd4Var.a = fC;
                        hd4Var.g = a37Var;
                        hd4Var.h = a37Var2;
                        hd4Var.e = f19;
                        z = true;
                    }
                } else {
                    c = ' ';
                    fIntBitsToFloat = Float.intBitsToFloat((int) (jD & 4294967295L));
                    f2 = 2.0f;
                    f3 = fC2;
                    fIntBitsToFloat2 = Float.intBitsToFloat((int) (jD >> 32));
                    i = a37Var.c;
                    f4 = a37Var.a;
                    if (i == 0) {
                        f5 = f4;
                        if (a37Var2.c == 0) {
                            fMax = 0.0f;
                        }
                        hd4Var.n = fMax;
                        zfVar2.l();
                        zfVar2.i(0.0f, 0.0f);
                        if (fFloatValue3 == 0.0f) {
                            zfVar2.h(fIntBitsToFloat2, 0.0f);
                            cm0Var = cm0Var2;
                            f10 = 0.0f;
                        } else {
                            float f110 = fC / 2.0f;
                            f6 = (fC * 2.0f) + fIntBitsToFloat2;
                            f7 = f110;
                            f8 = f110 / 2.0f;
                            f9 = fIntBitsToFloat - f5;
                            while (f7 <= f6) {
                                zfVar2.a.quadTo(f8, f9, f7, 0.0f);
                                f7 += f7;
                                f8 += f7;
                                f9 *= -1.0f;
                                f3 = f3;
                                cm0Var2 = cm0Var2;
                            }
                            cm0Var = cm0Var2;
                            f10 = 0.0f;
                        }
                        float f111 = f3;
                        zfVar2.n((((long) Float.floatToRawIntBits(f10)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat / 2.0f)) & 4294967295L));
                        agVar.b(zfVar2, false);
                        float length4 = agVar.a.getLength();
                        x16 x16VarG3 = zfVar2.g();
                        hd4Var.i = length4 / ((x16VarG3.c - x16VarG3.a) + 1.0E-8f);
                        hd4Var.c = jD;
                        hd4Var.a = fC;
                        hd4Var.g = a37Var;
                        hd4Var.h = a37Var2;
                        hd4Var.e = f111;
                        z = true;
                    } else {
                        f5 = f4;
                    }
                    if (fIntBitsToFloat > fIntBitsToFloat2) {
                        fMax = 0.0f;
                    } else {
                        fMax = Math.max(f5 / 2.0f, a37Var2.a / 2.0f);
                    }
                    hd4Var.n = fMax;
                    zfVar2.l();
                    zfVar2.i(0.0f, 0.0f);
                    if (fFloatValue3 == 0.0f) {
                        zfVar2.h(fIntBitsToFloat2, 0.0f);
                        cm0Var = cm0Var2;
                        f10 = 0.0f;
                    } else {
                        float f112 = fC / 2.0f;
                        f6 = (fC * 2.0f) + fIntBitsToFloat2;
                        f7 = f112;
                        f8 = f112 / 2.0f;
                        f9 = fIntBitsToFloat - f5;
                        while (f7 <= f6) {
                            zfVar2.a.quadTo(f8, f9, f7, 0.0f);
                            f7 += f7;
                            f8 += f7;
                            f9 *= -1.0f;
                            f3 = f3;
                            cm0Var2 = cm0Var2;
                        }
                        cm0Var = cm0Var2;
                        f10 = 0.0f;
                    }
                    float f113 = f3;
                    zfVar2.n((((long) Float.floatToRawIntBits(f10)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat / 2.0f)) & 4294967295L));
                    agVar.b(zfVar2, false);
                    float length5 = agVar.a.getLength();
                    x16 x16VarG4 = zfVar2.g();
                    hd4Var.i = length5 / ((x16VarG4.c - x16VarG4.a) + 1.0E-8f);
                    hd4Var.c = jD;
                    hd4Var.a = fC;
                    hd4Var.g = a37Var;
                    hd4Var.h = a37Var2;
                    hd4Var.e = f113;
                    z = true;
                }
                if (ht6.a(hd4Var.c, 9205357640488583168L)) {
                    ev2.o("updateDrawPaths was called before updateFullPaths");
                } else {
                    zf[] zfVarArr2 = hd4Var.m;
                    zfVarArr2.getClass();
                    if (zfVarArr2.length == fArrA1.length / 2) {
                        if (z || !Arrays.equals(hd4Var.d, fArrA1) || hd4Var.b != fFloatValue3 || hd4Var.f != f14) {
                            float fIntBitsToFloat3 = Float.intBitsToFloat((int) (hd4Var.c >> c));
                            float fIntBitsToFloat4 = Float.intBitsToFloat((int) (hd4Var.c & 4294967295L)) / f2;
                            float f20 = hd4Var.e;
                            float f21 = fIntBitsToFloat3 - hd4Var.n;
                            zfVar.l();
                            zfVar.i(f21, fIntBitsToFloat4);
                            zf[] zfVarArr3 = hd4Var.m;
                            zfVarArr3.getClass();
                            int length6 = zfVarArr3.length;
                            float fMin = f20;
                            float f22 = f21;
                            int i6 = 0;
                            boolean z3 = false;
                            while (i6 < length6) {
                                zf[] zfVarArr4 = hd4Var.m;
                                zfVarArr4.getClass();
                                zfVarArr4[i6].l();
                                int i7 = i6 * 2;
                                float f23 = fArrA1[i7];
                                float f24 = fArrA1[i7 + 1];
                                float f25 = f23 * fIntBitsToFloat3;
                                float f26 = f24 * fIntBitsToFloat3;
                                if (i6 == 0) {
                                    float f27 = hd4Var.n;
                                    fMin = f26 < f27 ? 0.0f : Math.min(f26 - f27, hd4Var.e);
                                    z3 = f26 >= hd4Var.n ? z2 : false;
                                }
                                float f28 = fIntBitsToFloat3;
                                float f29 = hd4Var.n;
                                float f30 = f28 - f29;
                                float f31 = f26 < f29 ? f29 : f26;
                                if (f31 > f30) {
                                    f31 = f30;
                                }
                                if (f25 >= f29) {
                                    f29 = f25;
                                }
                                if (f29 <= f30) {
                                    f30 = f29;
                                }
                                if (Math.abs(f24 - f23) > 0.0f) {
                                    float f32 = fFloatValue3 == 0.0f ? 0.0f : hd4Var.a * f14;
                                    float f33 = hd4Var.i;
                                    i2 = i6;
                                    zf[] zfVarArr5 = hd4Var.m;
                                    zfVarArr5.getClass();
                                    agVar.a((f30 + f32) * f33, f33 * (f31 + f32), zfVarArr5[i2], z2);
                                    zf[] zfVarArr6 = hd4Var.m;
                                    zfVarArr6.getClass();
                                    zf zfVar3 = zfVarArr6[i2];
                                    float[] fArrA = mn4.a();
                                    mn4.i(fArrA, f32 > 0.0f ? -f32 : 0.0f, (f - fFloatValue3) * fIntBitsToFloat4);
                                    if (fFloatValue3 != f) {
                                        mn4.g(fArrA, 0.0f, fFloatValue3, 5);
                                    }
                                    zfVar3.m(fArrA);
                                } else {
                                    i2 = i6;
                                }
                                float f34 = z3 != 0 ? (hd4Var.n * f2) + fMin : fMin;
                                float f35 = f31 + f34;
                                if (f22 > f35) {
                                    zfVar.h(Math.max(hd4Var.n, f35), fIntBitsToFloat4);
                                }
                                if (f26 > f25) {
                                    float fMax2 = Math.max(hd4Var.n, f30 - f34);
                                    zfVar.i(fMax2, fIntBitsToFloat4);
                                    f22 = fMax2;
                                }
                                i6 = i2 + 1;
                                fIntBitsToFloat3 = f28;
                                z3 = z3;
                                z2 = true;
                            }
                            float f36 = hd4Var.n;
                            if (f22 > f36) {
                                zfVar.h(f36, fIntBitsToFloat4);
                            }
                            float[] fArr = hd4Var.d;
                            fArr.getClass();
                            bt.l(fArrA1, fArr, 0, 0, (6 & 8) != 0 ? fArrA1.length : 6);
                            hd4Var.b = fFloatValue3;
                            hd4Var.f = f14;
                        }
                        float f37 = w64Var.getLayoutDirection() == d64.U ? 0.0f : 180.0f;
                        long jD0 = cm0Var.d0();
                        cm0 cm0Var3 = cm0Var;
                        ic1 ic1Var = cm0Var3.V;
                        long jY = ic1Var.y();
                        ic1Var.q().m();
                        try {
                            ((i36) ic1Var.V).R(f37, jD0);
                            lj2.G0(w64Var, zfVar, rc2Var.l0, 0.0f, rc2Var.n0, 52);
                            zf[] zfVarArr7 = hd4Var.m;
                            if (zfVarArr7 != null) {
                                for (zf zfVar4 : zfVarArr7) {
                                    lj2.G0(w64Var, zfVar4, rc2Var.k0, 0.0f, rc2Var.m0, 52);
                                }
                            }
                            ua9.a(w64Var, rc2Var.a1()[1], cm0Var3.d(), rc2Var.y0, hd4Var.n, rc2Var.n0, rc2Var.k0);
                            return mm7Var;
                        } finally {
                            uq1.r(ic1Var, jY);
                        }
                    }
                    int length7 = fArrA1.length / 2;
                    zf[] zfVarArr8 = hd4Var.m;
                    zfVarArr8.getClass();
                    ev2.g(kq5.k(length7, zfVarArr8.length, "the given progress fraction pairs do not match the expected number of progress paths to draw. updateDrawPaths called with ", " pairs, while there are ", " expected progress paths."));
                }
                return null;
        }
    }
}
