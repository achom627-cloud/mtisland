package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.RuntimeShader;
import android.os.Build;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ss0 implements z83 {
    public final /* synthetic */ int U = 1;
    public final /* synthetic */ lj V;
    public final /* synthetic */ x83 W;
    public final /* synthetic */ boolean X;
    public final /* synthetic */ fi5 Y;
    public final /* synthetic */ oy4 Z;
    public final /* synthetic */ Object a0;
    public final /* synthetic */ Object b0;
    public final /* synthetic */ Object c0;
    public final /* synthetic */ Object d0;
    public final /* synthetic */ Object e0;
    public final /* synthetic */ oy4 f0;
    public final /* synthetic */ Object g0;

    public /* synthetic */ ss0(lj ljVar, x83 x83Var, zh3 zh3Var, float[] fArr, boolean z, RuntimeShader runtimeShader, go6 go6Var, lw7 lw7Var, hi5 hi5Var, fi5 fi5Var, oy4 oy4Var, zf zfVar) {
        this.V = ljVar;
        this.W = x83Var;
        this.a0 = zh3Var;
        this.b0 = fArr;
        this.X = z;
        this.c0 = runtimeShader;
        this.d0 = go6Var;
        this.e0 = lw7Var;
        this.f0 = hi5Var;
        this.Y = fi5Var;
        this.Z = oy4Var;
        this.g0 = zfVar;
    }

    /* JADX WARN: Code duplicated, block: B:108:0x0375  */
    /* JADX WARN: Code duplicated, block: B:83:0x02c5  */
    @Override // defpackage.z83
    public final Object n(Object obj) {
        float f;
        int[] iArr;
        boolean z;
        long j;
        int iJ;
        float f2;
        char c;
        float f3;
        float f4;
        int[] iArr2;
        float f5;
        float fB;
        float f6;
        float fB2;
        float f7;
        float fA;
        lj2 lj2Var;
        float f8;
        lj2 lj2Var2;
        int i = this.U;
        Object obj2 = this.g0;
        oy4 oy4Var = this.Z;
        fi5 fi5Var = this.Y;
        oy4 oy4Var2 = this.f0;
        Object obj3 = this.e0;
        Object obj4 = this.d0;
        Object obj5 = this.c0;
        boolean z2 = this.X;
        float f9 = 1.0f;
        Object obj6 = this.b0;
        Object obj7 = this.a0;
        x83 x83Var = this.W;
        lj ljVar = this.V;
        switch (i) {
            case 0:
                uh3 uh3Var = (uh3) obj7;
                vh3 vh3Var = (vh3) obj6;
                lj ljVar2 = (lj) obj5;
                lj ljVar3 = (lj) obj4;
                oy4 oy4Var3 = (oy4) obj3;
                oy4 oy4Var4 = (oy4) obj2;
                lj2 lj2Var3 = (lj2) obj;
                lj2Var3.getClass();
                if (((Boolean) oy4Var.getValue()).booleanValue()) {
                    rs1 rs1Var = (rs1) x83Var.c();
                    if (pt0.e(rs1Var)) {
                        float fC = lj2Var3.C(40.0f);
                        float fC2 = lj2Var3.C(4.5f);
                        float fC3 = lj2Var3.C(1.5f);
                        float fIntBitsToFloat = Float.intBitsToFloat((int) (lj2Var3.d() >> 32));
                        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (lj2Var3.d() & 4294967295L));
                        uh3Var.getClass();
                        if (rs1Var.equals(uh3Var.f) && fC == uh3Var.g && fIntBitsToFloat == uh3Var.h && fIntBitsToFloat2 == uh3Var.i) {
                            f = 0.5f;
                        } else {
                            uh3Var.f = rs1Var;
                            uh3Var.g = fC;
                            uh3Var.h = fIntBitsToFloat;
                            uh3Var.i = fIntBitsToFloat2;
                            uh3Var.e = 0;
                            if (fC <= 0.0f || fC2 <= 0.0f) {
                                f = 0.5f;
                            } else {
                                x16 x16VarA = pt0.a(rs1Var);
                                f = 0.5f;
                                float f10 = x16VarA.d;
                                float f11 = x16VarA.b;
                                float f12 = x16VarA.c;
                                float f13 = x16VarA.a;
                                rq1 rq1VarB = ay0.b(rs1Var);
                                float f14 = rq1VarB.a;
                                float fMax = Math.max(0.0f, (f13 - fC) - fC3);
                                float fMin = Math.min(fIntBitsToFloat, f12 + fC + fC3);
                                float fMax2 = Math.max(0.0f, (f11 - fC) - fC3);
                                float fMin2 = Math.min(fIntBitsToFloat2, f10 + fC + fC3);
                                float f15 = 0.866f * fC2;
                                int iFloor = (int) Math.floor(fMax2 / f15);
                                while (true) {
                                    float f16 = iFloor * f15;
                                    if (f16 <= fMin2) {
                                        int i2 = iFloor;
                                        float f17 = (iFloor & 1) == 1 ? fC2 / 2.0f : 0.0f;
                                        float f18 = f17;
                                        int iFloor2 = (int) Math.floor((fMax - f17) / fC2);
                                        while (true) {
                                            float f19 = (iFloor2 * fC2) + f18;
                                            if (f19 <= fMin) {
                                                int i3 = iFloor2 + 1;
                                                if (f16 <= f11 || f16 >= f10 || f19 <= f13 + f14 || f19 >= f12 - f14) {
                                                    int i4 = iFloor2;
                                                    float f20 = ay0.f(rs1Var, (((long) Float.floatToRawIntBits(f19)) << 32) | (((long) Float.floatToRawIntBits(f16)) & 4294967295L), rq1VarB) - fC3;
                                                    if (f20 >= 0.0f && f20 <= fC) {
                                                        float f21 = f20 / fC;
                                                        int i5 = (668265263 * i2) + (374761393 * i4);
                                                        int i6 = (i5 ^ (i5 >>> 13)) * 1274126177;
                                                        float f22 = (((i6 ^ (i6 >>> 16)) & 16777215) / 1.6777216E7f) - 0.5f;
                                                        int i7 = uh3Var.e;
                                                        float[] fArr = uh3Var.a;
                                                        if (i7 == fArr.length) {
                                                            uh3Var.a = Arrays.copyOf(fArr, i7 * 2);
                                                            uh3Var.b = Arrays.copyOf(uh3Var.b, uh3Var.e * 2);
                                                            uh3Var.c = Arrays.copyOf(uh3Var.c, uh3Var.e * 2);
                                                            uh3Var.d = Arrays.copyOf(uh3Var.d, uh3Var.e * 2);
                                                        }
                                                        float[] fArr2 = uh3Var.a;
                                                        int i8 = uh3Var.e;
                                                        fArr2[i8] = f19;
                                                        uh3Var.b[i8] = f16;
                                                        uh3Var.c[i8] = f21;
                                                        uh3Var.d[i8] = f22;
                                                        uh3Var.e = i8 + 1;
                                                    }
                                                }
                                                iFloor2 = i3;
                                                rq1VarB = rq1VarB;
                                            }
                                        }
                                        iFloor = i2 + 1;
                                    }
                                }
                            }
                        }
                        tx6 tx6Var = (tx6) oy4Var3.getValue();
                        Boolean bool = (Boolean) oy4Var2.getValue();
                        boolean zBooleanValue = bool.booleanValue();
                        vh3Var.getClass();
                        int[] iArr3 = vh3Var.d;
                        tx6Var.getClass();
                        long j2 = tx6Var.b;
                        long j3 = tx6Var.a;
                        ch5 ch5Var = new ch5(tx6Var, bool);
                        if (ch5Var.equals(vh3Var.g)) {
                            iArr = iArr3;
                            z = z2;
                        } else {
                            vh3Var.g = ch5Var;
                            iArr = iArr3;
                            long j4 = zBooleanValue ? j2 : j3;
                            long j5 = tx6Var.c;
                            z = z2;
                            int i9 = 0;
                            while (i9 < 16) {
                                float f23 = i9 / 15.0f;
                                if (!zBooleanValue || f23 >= f) {
                                    j = j3;
                                    float f24 = f23;
                                    long j6 = zBooleanValue ? j : j4;
                                    if (zBooleanValue) {
                                        f24 = (f24 - f) * 2.0f;
                                    }
                                    iJ = hw4.j(hw4.h(j6, j5, f24));
                                } else {
                                    iJ = hw4.j(hw4.h(j4, j3, f23 * 2.0f));
                                    j = j3;
                                }
                                iArr[i9] = iJ;
                                i9++;
                                j3 = j;
                            }
                            long j7 = j3;
                            vh3Var.e = hw4.j(j7);
                            vh3Var.f = hw4.j(zBooleanValue ? j2 : j7);
                        }
                        wh3 wh3Var = (wh3) oy4Var4.getValue();
                        float fFloatValue = ((Number) ljVar.e()).floatValue();
                        float fFloatValue2 = ((Number) ljVar2.e()).floatValue();
                        float fI = fi5Var.i() * ((Number) ljVar3.e()).floatValue();
                        boolean zBooleanValue2 = ((Boolean) oy4Var2.getValue()).booleanValue();
                        float f25 = 1.0f - fFloatValue2;
                        float f26 = fFloatValue * f25;
                        if (f26 > 0.003f) {
                            Canvas canvasA = zb.a(lj2Var3.J().q());
                            x16 x16VarA2 = pt0.a(r10);
                            float f27 = (x16VarA2.a + x16VarA2.c) / 2.0f;
                            float f28 = (x16VarA2.b + x16VarA2.d) / 2.0f;
                            float f29 = (25.0f * fI) + wh3Var.c;
                            zf zfVarA = rs1Var.a();
                            if (!(zfVarA instanceof zf)) {
                                b66.o("Unable to obtain android.graphics.Path");
                                return null;
                            }
                            Path path = zfVarA.a;
                            float f30 = (fFloatValue * f) + f;
                            int iSave = canvasA.save();
                            canvasA.clipOutPath(path);
                            qe3 qe3Var = vh3Var.b;
                            qe3 qe3Var2 = vh3Var.c;
                            qe3Var.a(f27, f28, f29, vh3Var.e, wh3Var, fC * 0.26f);
                            Paint paint = qe3Var.b;
                            paint.setStrokeWidth(0.7f * fC * f30);
                            char c2 = 255;
                            paint.setAlpha(xu9.c((int) ((zBooleanValue2 ? 0.35f : 0.42f) * 255.0f * fFloatValue * f25), 0, 255));
                            canvasA.drawPath(path, paint);
                            vh3Var.c.a(f27, f28, 180.0f - f29, vh3Var.f, wh3Var, fC * 0.09f);
                            Paint paint2 = qe3Var2.b;
                            paint2.setStrokeWidth(0.22f * fC * f30);
                            paint2.setAlpha(xu9.c((int) ((zBooleanValue2 ? 0.55f : 0.6f) * 255.0f * fFloatValue * f25), 0, 255));
                            canvasA.drawPath(path, paint2);
                            canvasA.restoreToCount(iSave);
                            float fC4 = lj2Var3.C(1.5f);
                            float fC5 = lj2Var3.C(0.6f);
                            float fC6 = (float) (6.283185307179586d / ((double) lj2Var3.C(110.0f)));
                            float fC7 = (float) (6.283185307179586d / ((double) lj2Var3.C(60.0f)));
                            float f31 = fI * 1.0f;
                            float f32 = fI * 1.1f;
                            float[] fArr3 = wh3Var.a;
                            if (!z) {
                                f26 = 1.0f;
                            }
                            Paint paint3 = vh3Var.a;
                            int i10 = uh3Var.e;
                            int i11 = 0;
                            while (i11 < i10) {
                                float f33 = uh3Var.a[i11];
                                float f34 = uh3Var.b[i11];
                                float[] fArr4 = fArr3;
                                float f35 = fC6;
                                float f36 = f31;
                                float fA2 = (ws0.a(f33, f34, f31, f35, fArr4, 0) * f) + f;
                                float f37 = (uh3Var.c[i11] / (f9 - (fA2 * 0.65f))) + (uh3Var.d[i11] * 0.07f);
                                if (f37 < f9) {
                                    if (f37 < 0.0f) {
                                        f37 = 0.0f;
                                    }
                                    if (z) {
                                        f2 = fC4;
                                        fB = 2.0f;
                                        f5 = f9;
                                        f6 = 0.0f;
                                        fB2 = 2.0f;
                                    } else {
                                        float f38 = fC4;
                                        float f39 = f;
                                        f2 = f38;
                                        float fZ = uq1.z(ws0.a(f33, f34, 0.0f, f35, fArr4, 3), f39, f39, 0.45f);
                                        float f40 = f9;
                                        fB = xu9.b((fFloatValue - fZ) / (f9 - fZ), 0.0f, f40) * 1.35f;
                                        float fZ2 = uq1.z(ws0.a(f33, f34, 0.0f, f35, fArr4, 6), 0.5f, 0.5f, 0.45f);
                                        float f41 = (fFloatValue2 - fZ2) / (f40 - fZ2);
                                        f5 = f40;
                                        f6 = 0.0f;
                                        fB2 = (f5 - xu9.b(f41, 0.0f, f5)) * 1.35f;
                                    }
                                    f3 = fC5;
                                    float fC8 = kq5.c(fB, f37, 0.35f, f6, f5);
                                    if (fC8 > f6) {
                                        float fC9 = kq5.c(fB2, f37, 0.35f, f6, f5);
                                        if (fC9 > f6) {
                                            float f42 = (f37 - (fB - 0.21000001f)) / 0.175f;
                                            float fExp = ((float) Math.exp((-f42) * f42)) * 0.35f;
                                            if (z) {
                                                f4 = f32;
                                                f7 = 1.0f;
                                                fA = 1.0f;
                                            } else {
                                                f4 = f32;
                                                f7 = 1.0f;
                                                fA = (ws0.a(f33, f34, f4, fC7, fArr4, 9) * 0.2f) + 1.0f;
                                            }
                                            float f43 = f7;
                                            iArr2 = iArr;
                                            float fB3 = xu9.b(j33.a(fA2, 0.45f, f43, (fExp + f43) * ((float) Math.pow(f7 - f37, 1.399999976158142d)) * fC8 * fC9 * fA), 0.0f, 1.3f);
                                            float fSqrt = ((float) Math.sqrt(fB3)) * f2;
                                            float fMin3 = ((Math.min(fB3, 1.0f) * 0.65f) + 0.35f) * f26;
                                            if (fSqrt < f3) {
                                                float f44 = fSqrt / f3;
                                                fMin3 *= f44 * f44;
                                                fSqrt = f3;
                                            }
                                            float fC10 = kq5.c(f37, 0.02f, 0.29999998f, 0.0f, 1.0f);
                                            float f45 = (3.0f - (fC10 * 2.0f)) * fC10 * fC10 * fMin3;
                                            if (f45 >= 0.03f) {
                                                f5 = 1.0f;
                                                paint3.setColor(iArr2[xu9.c((int) (Math.min(1.0f, (fA2 * 0.3f) + (f37 * 0.8f)) * 15.0f), 0, 15)]);
                                                c = 255;
                                                paint3.setAlpha(xu9.c((int) (f45 * 255.0f), 0, 255));
                                                canvasA.drawCircle(f33, f34, fSqrt, paint3);
                                            } else {
                                                c = 255;
                                                f5 = 1.0f;
                                            }
                                        } else {
                                            f4 = f32;
                                            iArr2 = iArr;
                                            c = 255;
                                            f5 = 1.0f;
                                        }
                                    } else {
                                        f4 = f32;
                                        iArr2 = iArr;
                                        c = 255;
                                    }
                                } else {
                                    f2 = fC4;
                                    c = c2;
                                    f3 = fC5;
                                    f4 = f32;
                                    iArr2 = iArr;
                                    f5 = f9;
                                    f35 = f35;
                                    fC7 = fC7;
                                }
                                i11++;
                                fC4 = f2;
                                c2 = c;
                                f9 = f5;
                                iArr = iArr2;
                                f32 = f4;
                                fC7 = fC7;
                                fArr3 = fArr4;
                                fC5 = f3;
                                f = 0.5f;
                                f31 = f36;
                                fC6 = f35;
                            }
                        }
                    }
                }
                return mm7.a;
            default:
                zh3 zh3Var = (zh3) obj7;
                float[] fArr5 = (float[]) obj6;
                RuntimeShader runtimeShader = (RuntimeShader) obj5;
                go6 go6Var = (go6) obj4;
                lw7 lw7Var = (lw7) obj3;
                zf zfVar = (zf) obj2;
                lj2 lj2Var4 = (lj2) obj;
                lj2Var4.getClass();
                ((hi5) oy4Var2).i();
                float fFloatValue3 = ((Number) ljVar.e()).floatValue();
                rs1 rs1Var2 = (rs1) x83Var.c();
                if (pt0.e(rs1Var2) && (fFloatValue3 > 0.001f || zh3Var.l != 0)) {
                    if (fFloatValue3 <= 0.001f || !n01.b(fArr5, fi5Var.i(), z2, lj2Var4.C(34.0f), lj2Var4.C(6.0f))) {
                        lj2Var = lj2Var4;
                    } else if (Build.VERSION.SDK_INT < 33 || runtimeShader == null || go6Var == null || !z2a.a(lj2Var4)) {
                        float[] fArr6 = lw7Var.d;
                        float[] fArr7 = lw7Var.c;
                        PathMeasure pathMeasure = lw7Var.b;
                        if (rs1Var2.equals(lw7Var.a)) {
                            f8 = fFloatValue3;
                            lj2Var2 = lj2Var4;
                        } else {
                            lw7Var.a = rs1Var2;
                            zf zfVarA2 = rs1Var2.a();
                            if (!(zfVarA2 instanceof zf)) {
                                b66.o("Unable to obtain android.graphics.Path");
                                return null;
                            }
                            pathMeasure.setPath(zfVarA2.a, true);
                            float length = pathMeasure.getLength();
                            if (length <= 0.0f) {
                                lw7Var.e = 0;
                                f8 = fFloatValue3;
                                lj2Var2 = lj2Var4;
                            } else {
                                int iCeil = (int) Math.ceil(length / 3.0f);
                                if (iCeil < 8) {
                                    iCeil = 8;
                                }
                                float f46 = length / iCeil;
                                if (lw7Var.f.length != iCeil) {
                                    lw7Var.f = new float[iCeil];
                                    lw7Var.g = new float[iCeil];
                                    lw7Var.h = new float[iCeil];
                                    lw7Var.i = new float[iCeil];
                                }
                                float f47 = (rs1Var2.c / 2.0f) + rs1Var2.a;
                                float f48 = (rs1Var2.d / 2.0f) + rs1Var2.b;
                                int i12 = 0;
                                while (i12 < iCeil) {
                                    float f49 = fFloatValue3;
                                    pathMeasure.getPosTan(i12 * f46, fArr7, fArr6);
                                    float f50 = fArr6[1];
                                    lj2 lj2Var5 = lj2Var4;
                                    float f51 = -fArr6[0];
                                    float f52 = fArr7[0];
                                    float[] fArr8 = fArr6;
                                    float f53 = f46;
                                    if (uq1.b(fArr7[1], f48, f51, (f52 - f47) * f50) < 0.0f) {
                                        f50 = -f50;
                                        f51 = -f51;
                                    }
                                    lw7Var.f[i12] = f52;
                                    lw7Var.g[i12] = fArr7[1];
                                    lw7Var.h[i12] = f50;
                                    lw7Var.i[i12] = f51;
                                    i12++;
                                    f46 = f53;
                                    lj2Var4 = lj2Var5;
                                    fArr6 = fArr8;
                                    fFloatValue3 = f49;
                                }
                                f8 = fFloatValue3;
                                lj2Var2 = lj2Var4;
                                lw7Var.e = iCeil;
                            }
                        }
                        if (lw7Var.e >= 8) {
                            zf zfVarA3 = rs1Var2.a();
                            ic1 ic1VarJ = lj2Var2.J();
                            long jY = ic1VarJ.y();
                            ic1VarJ.q().m();
                            try {
                                ((i36) ic1VarJ.V).E(zfVarA3, 0);
                                lj2 lj2Var6 = lj2Var2;
                                n01.a(lj2Var6, lw7Var, zfVar, rs1Var2, ((tx6) oy4Var.getValue()).a, f8, fi5Var.i(), fArr5);
                                lj2Var = lj2Var6;
                                rs1Var2 = rs1Var2;
                                uq1.r(ic1VarJ, jY);
                            } catch (Throwable th) {
                                uq1.r(ic1VarJ, jY);
                                throw th;
                            }
                        } else {
                            lj2Var = lj2Var2;
                        }
                    } else {
                        tx6 tx6Var2 = (tx6) oy4Var.getValue();
                        float fI2 = fi5Var.i();
                        float fC11 = lj2Var4.C(6.0f);
                        String[] strArr = n01.a;
                        ay0.c(runtimeShader, rs1Var2);
                        float fI3 = ef1.i(tx6Var2.a);
                        long j8 = tx6Var2.a;
                        runtimeShader.setFloatUniform("in_color", fI3, ef1.h(j8), ef1.f(j8));
                        long j9 = tx6Var2.b;
                        runtimeShader.setFloatUniform("in_light", ef1.i(j9), ef1.h(j9), ef1.f(j9));
                        long j10 = tx6Var2.c;
                        runtimeShader.setFloatUniform("in_deep", ef1.i(j10), ef1.h(j10), ef1.f(j10));
                        runtimeShader.setFloatUniform("in_alpha", fFloatValue3);
                        runtimeShader.setFloatUniform("in_time", fI2 * 0.6f);
                        float f54 = fC11 * 0.12f;
                        if (f54 < 1.0f) {
                            f54 = 1.0f;
                        }
                        runtimeShader.setFloatUniform("in_soft", f54);
                        for (int i13 = 0; i13 < 4; i13++) {
                            if (i13 < 3) {
                                int i14 = i13 * 4;
                                runtimeShader.setFloatUniform(strArr[i13], fArr5[i14], fArr5[i14 + 1], fArr5[i14 + 2], fArr5[i14 + 3]);
                            } else {
                                runtimeShader.setFloatUniform(strArr[i13], 0.0f, 0.0f, 0.0f, 0.0f);
                            }
                        }
                        lj2.h0(lj2Var4, go6Var, 0L, 0L, 0.0f, null, 0, 126);
                        lj2Var = lj2Var4;
                    }
                    gt0.a(lj2Var, zh3Var, rs1Var2, (tx6) oy4Var.getValue(), lj2Var.C(34.0f));
                }
                return mm7.a;
        }
    }

    public /* synthetic */ ss0(x83 x83Var, uh3 uh3Var, vh3 vh3Var, lj ljVar, lj ljVar2, lj ljVar3, boolean z, oy4 oy4Var, oy4 oy4Var2, oy4 oy4Var3, oy4 oy4Var4, fi5 fi5Var) {
        this.W = x83Var;
        this.a0 = uh3Var;
        this.b0 = vh3Var;
        this.V = ljVar;
        this.c0 = ljVar2;
        this.d0 = ljVar3;
        this.X = z;
        this.Z = oy4Var;
        this.e0 = oy4Var2;
        this.f0 = oy4Var3;
        this.g0 = oy4Var4;
        this.Y = fi5Var;
    }
}
