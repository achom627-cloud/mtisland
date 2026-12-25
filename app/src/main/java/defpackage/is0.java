package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.SweepGradient;
import com.pryshedko.mtisland.widget.WidgetPickerActivity;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class is0 implements z83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ qz6 Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object a0;
    public final /* synthetic */ Object b0;

    public /* synthetic */ is0(lj ljVar, x83 x83Var, ri5 ri5Var, se3 se3Var, lj ljVar2, hi5 hi5Var, oy4 oy4Var) {
        this.U = 1;
        this.V = ljVar;
        this.W = x83Var;
        this.Z = ri5Var;
        this.a0 = se3Var;
        this.X = ljVar2;
        this.b0 = hi5Var;
        this.Y = oy4Var;
    }

    /* JADX WARN: Code duplicated, block: B:104:0x0533  */
    /* JADX WARN: Code duplicated, block: B:217:0x07e4  */
    /* JADX WARN: Code duplicated, block: B:63:0x03af  */
    @Override // defpackage.z83
    public final Object n(Object obj) {
        int i;
        oy4 oy4Var;
        float f;
        float fMax;
        float fMax2;
        lj2 lj2Var;
        float f2;
        rs1 rs1Var;
        tx6 tx6Var;
        long j;
        long j2;
        Path path;
        SweepGradient sweepGradient;
        Path path2;
        int i2 = this.U;
        int i3 = 8;
        int i4 = 9;
        float f3 = 0.0f;
        byte b = 0;
        mm7 mm7Var = mm7.a;
        qz6 qz6Var = this.Y;
        float f4 = 0.7f;
        Object obj2 = this.b0;
        float f5 = 0.3f;
        Object obj3 = this.a0;
        Object obj4 = this.X;
        float f6 = 0.45f;
        Object obj5 = this.V;
        Object obj6 = this.Z;
        Object obj7 = this.W;
        switch (i2) {
            case 0:
                x83 x83Var = (x83) obj7;
                ye3 ye3Var = (ye3) obj6;
                lj ljVar = (lj) obj5;
                lj ljVar2 = (lj) obj4;
                lj ljVar3 = (lj) obj3;
                oy4 oy4Var2 = (oy4) obj2;
                lj2 lj2Var2 = (lj2) obj;
                lj2Var2.getClass();
                if (((Boolean) ((oy4) qz6Var).getValue()).booleanValue()) {
                    rs1 rs1Var2 = (rs1) x83Var.c();
                    if (pt0.e(rs1Var2)) {
                        float fC = lj2Var2.C(6.0f);
                        float fC2 = lj2Var2.C(7.0f);
                        float[] fArr = ye3Var.i;
                        float[] fArr2 = ye3Var.h;
                        PathMeasure pathMeasure = ye3Var.g;
                        if (rs1Var2.equals(ye3Var.a) && fC == ye3Var.b && fC2 == ye3Var.c) {
                            oy4Var = oy4Var2;
                            i = 0;
                        } else {
                            ye3Var.a = rs1Var2;
                            ye3Var.b = fC;
                            ye3Var.c = fC2;
                            ye3Var.f = 0;
                            if (!pt0.e(rs1Var2) || fC2 <= 0.0f) {
                                oy4Var = oy4Var2;
                                i = 0;
                            } else {
                                zf zfVarA = rs1Var2.a();
                                if (!(zfVarA instanceof zf)) {
                                    b66.o("Unable to obtain android.graphics.Path");
                                    return null;
                                }
                                pathMeasure.setPath(zfVarA.a, true);
                                float length = pathMeasure.getLength();
                                if (length <= 0.0f) {
                                    oy4Var = oy4Var2;
                                    i = 0;
                                } else {
                                    int iC = xu9.c((int) length, 64, 4000);
                                    if (ye3Var.j.length < iC) {
                                        ye3Var.j = new float[iC];
                                        ye3Var.k = new float[iC];
                                        ye3Var.l = new float[iC];
                                        ye3Var.m = new float[iC];
                                    }
                                    int i5 = 0;
                                    float f7 = 0.0f;
                                    while (i5 < iC) {
                                        rs1 rs1Var3 = rs1Var2;
                                        pathMeasure.getPosTan((i5 * length) / iC, fArr2, fArr);
                                        float[] fArr3 = ye3Var.j;
                                        fArr3[i5] = fArr2[0];
                                        float[] fArr4 = ye3Var.k;
                                        fArr4[i5] = fArr2[1];
                                        ye3Var.l[i5] = fArr[0];
                                        ye3Var.m[i5] = fArr[1];
                                        if (i5 > 0) {
                                            int i6 = i5 - 1;
                                            f7 = ((fArr3[i6] * fArr4[i5]) - (fArr3[i5] * fArr4[i6])) + f7;
                                        }
                                        i5++;
                                        rs1Var2 = rs1Var3;
                                    }
                                    rs1 rs1Var4 = rs1Var2;
                                    float[] fArr5 = ye3Var.j;
                                    int i7 = iC - 1;
                                    float f8 = fArr5[i7];
                                    float[] fArr6 = ye3Var.k;
                                    boolean z = ((f8 * fArr6[0]) - (fArr5[0] * fArr6[i7])) + f7 > 0.0f;
                                    for (int i8 = 0; i8 < iC; i8++) {
                                        float[] fArr7 = ye3Var.m;
                                        float f9 = z ? fArr7[i8] : -fArr7[i8];
                                        float[] fArr8 = ye3Var.l;
                                        float f10 = z ? -fArr8[i8] : fArr8[i8];
                                        float[] fArr9 = ye3Var.j;
                                        fArr9[i8] = (f9 * fC) + fArr9[i8];
                                        float[] fArr10 = ye3Var.k;
                                        fArr10[i8] = (f10 * fC) + fArr10[i8];
                                    }
                                    int i9 = 0;
                                    float fHypot = 0.0f;
                                    while (i9 < iC) {
                                        int i10 = i9 + 1;
                                        int i11 = i10 % iC;
                                        float[] fArr11 = ye3Var.j;
                                        double d = fArr11[i11] - fArr11[i9];
                                        float[] fArr12 = ye3Var.k;
                                        fHypot += (float) Math.hypot(d, fArr12[i11] - fArr12[i9]);
                                        i9 = i10;
                                    }
                                    int i12 = ln4.i(fHypot / fC2);
                                    int i13 = i12 < 8 ? 8 : i12;
                                    float f11 = fHypot / i13;
                                    x16 x16VarA = pt0.a(rs1Var4);
                                    float f12 = (x16VarA.a + x16VarA.c) / 2.0f;
                                    float f13 = (x16VarA.b + x16VarA.d) / 2.0f;
                                    float f14 = Float.MAX_VALUE;
                                    int i14 = 0;
                                    for (int i15 = 0; i15 < iC; i15++) {
                                        if (ye3Var.k[i15] < f13) {
                                            float fAbs = Math.abs(ye3Var.j[i15] - f12);
                                            if (fAbs < f14) {
                                                i14 = i15;
                                                f14 = fAbs;
                                            }
                                        }
                                    }
                                    if (ye3Var.d.length < i13) {
                                        ye3Var.d = new float[i13];
                                        ye3Var.e = new float[i13];
                                    }
                                    int i16 = z ? 1 : -1;
                                    i = 0;
                                    ye3Var.d[0] = ye3Var.j[i14];
                                    ye3Var.e[0] = ye3Var.k[i14];
                                    ye3Var.f = 1;
                                    int i17 = 1;
                                    float f15 = f11;
                                    int i18 = i14;
                                    float f16 = 0.0f;
                                    while (i17 <= iC && ye3Var.f < i13) {
                                        int i19 = ((((i16 * i17) + i14) % iC) + iC) % iC;
                                        float f17 = f16;
                                        float[] fArr13 = ye3Var.j;
                                        float f18 = fArr13[i19] - fArr13[i18];
                                        float f19 = f11;
                                        int i20 = iC;
                                        float[] fArr14 = ye3Var.k;
                                        oy4 oy4Var3 = oy4Var2;
                                        float fHypot2 = (float) Math.hypot(f18, fArr14[i19] - fArr14[i18]);
                                        while (true) {
                                            int i21 = ye3Var.f;
                                            if (i21 >= i13 || f17 + fHypot2 < f15 || fHypot2 <= 0.0f) {
                                            }
                                            float f20 = (f15 - f17) / fHypot2;
                                            float[] fArr15 = ye3Var.d;
                                            float f21 = fHypot2;
                                            float[] fArr16 = ye3Var.j;
                                            float f22 = fArr16[i18];
                                            fArr15[i21] = uq1.b(fArr16[i19], f22, f20, f22);
                                            float[] fArr17 = ye3Var.e;
                                            float[] fArr18 = ye3Var.k;
                                            float f23 = fArr18[i18];
                                            fArr17[i21] = uq1.b(fArr18[i19], f23, f20, f23);
                                            ye3Var.f = i21 + 1;
                                            f15 += f19;
                                            fHypot2 = f21;
                                            break;
                                        }
                                        f16 = f17 + fHypot2;
                                        i17++;
                                        i18 = i19;
                                        f11 = f19;
                                        iC = i20;
                                        oy4Var2 = oy4Var3;
                                    }
                                    oy4Var = oy4Var2;
                                }
                            }
                        }
                        int i22 = ye3Var.f;
                        if (i22 != 0) {
                            long j3 = ((ef1) oy4Var.getValue()).a;
                            float fC3 = lj2Var2.C(2.0f);
                            float fFloatValue = ((Number) ljVar.e()).floatValue();
                            float f24 = i22;
                            float f25 = fFloatValue * f24;
                            float fFloatValue2 = ((Number) ljVar2.e()).floatValue();
                            float fFloatValue3 = ((Number) ljVar3.e()).floatValue();
                            float f26 = 1.0f;
                            float f27 = 1.0f - fFloatValue3;
                            float f28 = f24 * f27;
                            float f29 = f27 * 0.1f;
                            int i23 = i;
                            while (i23 < i22) {
                                float f30 = 0.6f;
                                if (fFloatValue < f26) {
                                    float f31 = f25 - i23;
                                    if (f31 < 0.0f) {
                                        f = 0.0f;
                                        f2 = 0.0f;
                                    } else if (f31 < 1.5f) {
                                        f = 0.0f;
                                        f2 = 1.0f;
                                    } else {
                                        f2 = f31 < 4.0f ? 0.6f : f5;
                                        f = 0.0f;
                                    }
                                    fMax = (f31 < f || f31 >= 3.0f) ? f : 1.0f - (f31 / 3.0f);
                                    fMax2 = f2;
                                } else {
                                    f = 0.0f;
                                    if (fFloatValue2 > 0.0f) {
                                        fMax2 = Math.max(0.6f, fFloatValue2 > 0.4f ? 1.0f : 0.6f);
                                        fMax = Math.max(0.0f, fFloatValue2);
                                    } else {
                                        fMax = 0.0f;
                                        fMax2 = 0.6f;
                                    }
                                }
                                if (fFloatValue3 > f) {
                                    float f32 = i23;
                                    if (f32 >= f28) {
                                        fMax2 = 0.0f;
                                        f30 = 1.0f;
                                    } else if (f32 >= f28 - 2.5f) {
                                        f5 = f5;
                                        fMax2 = Math.min(fMax2, f5);
                                    } else {
                                        f30 = 1.0f;
                                    }
                                } else {
                                    f30 = 1.0f;
                                }
                                float fMax3 = Math.max(fMax2, f29);
                                if (fMax3 > 0.01f) {
                                    f26 = 1.0f;
                                    lj2Var = lj2Var2;
                                    lj2.x(lj2Var, ef1.b(ef1.e(j3) * fMax3, j3), ((fMax * 0.45f) + 1.0f) * uq1.z(fMax3, f5, f4, fC3) * f30, (((long) Float.floatToRawIntBits(ye3Var.d[i23])) << 32) | (((long) Float.floatToRawIntBits(ye3Var.e[i23])) & 4294967295L), null, 0, 120);
                                } else {
                                    lj2Var = lj2Var2;
                                    f26 = 1.0f;
                                }
                                i23++;
                                i22 = i22;
                                lj2Var2 = lj2Var;
                                j3 = j3;
                                f4 = 0.7f;
                                f5 = 0.3f;
                            }
                        }
                    }
                }
                return mm7Var;
            case 1:
                ri5 ri5Var = (ri5) obj6;
                se3 se3Var = (se3) obj3;
                lj ljVar4 = (lj) obj4;
                oy4 oy4Var4 = (oy4) qz6Var;
                lj2 lj2Var3 = (lj2) obj;
                lj2Var3.getClass();
                ((hi5) obj2).i();
                float fFloatValue4 = ((Number) ((lj) obj5).e()).floatValue();
                rs1 rs1Var5 = (rs1) ((x83) obj7).c();
                if (pt0.e(rs1Var5) && (fFloatValue4 > 0.001f || ri5Var.m != 0)) {
                    float fC4 = lj2Var3.C(40.0f);
                    x16 x16VarA2 = pt0.a(rs1Var5);
                    tx6 tx6Var2 = (tx6) oy4Var4.getValue();
                    if (fFloatValue4 <= 0.001f || fC4 <= 0.0f || x16VarA2.c - x16VarA2.a <= 0.0f || x16VarA2.d - x16VarA2.b <= 0.0f) {
                        tx6Var2 = tx6Var2;
                    } else {
                        float fFloatValue5 = ((Number) ljVar4.e()).floatValue();
                        Canvas canvasA = zb.a(lj2Var3.J().q());
                        zf zfVarA2 = rs1Var5.a();
                        if (!(zfVarA2 instanceof zf)) {
                            b66.o("Unable to obtain android.graphics.Path");
                            return null;
                        }
                        Path path3 = zfVarA2.a;
                        x16 x16VarA3 = pt0.a(rs1Var5);
                        float f33 = (x16VarA3.a + x16VarA3.c) / 2.0f;
                        float f34 = (x16VarA3.b + x16VarA3.d) / 2.0f;
                        long j4 = tx6Var2.a;
                        long j5 = tx6Var2.b;
                        long j6 = (((((long) hw4.j(j4)) << 32) ^ ((long) hw4.j(j5))) ^ (((long) ((int) f33)) << 16)) ^ ((long) ((int) f34));
                        SweepGradient sweepGradient2 = se3Var.g;
                        Paint paint = se3Var.d;
                        Path path4 = se3Var.e;
                        Paint paint2 = se3Var.b;
                        Paint paint3 = se3Var.a;
                        Paint paint4 = se3Var.c;
                        if (sweepGradient2 != null) {
                            path = path4;
                            if (se3Var.h != j6) {
                            }
                            sweepGradient = se3Var.g;
                            int iSave = canvasA.save();
                            canvasA.clipOutPath(path3);
                            paint3.setShader(sweepGradient);
                            paint3.setStrokeWidth(fC4 * 0.3f);
                            paint3.setMaskFilter(se3Var.a(fC4 * 0.22f));
                            paint3.setAlpha(xu9.c((int) (0.32f * fFloatValue4 * 255.0f), 0, 255));
                            canvasA.drawPath(path3, paint3);
                            paint2.setShader(sweepGradient);
                            paint2.setStrokeWidth(0.06f * fC4);
                            paint2.setMaskFilter(se3Var.a(0.05f * fC4));
                            paint2.setAlpha(xu9.c((int) (fFloatValue4 * 0.45f * 255.0f), 0, 255));
                            canvasA.drawPath(path3, paint2);
                            if (fFloatValue5 > 0.0f && fFloatValue5 < 1.0f) {
                                float fZ = uq1.z(fFloatValue5, 0.22f, 0.1f, fC4);
                                float f35 = 1.0f - fFloatValue5;
                                float fB = xu9.b(fFloatValue5 / 0.08f, 0.0f, 1.0f);
                                paint.setStrokeWidth(fFloatValue5 * fC4 * 0.85f * 2.0f);
                                path.reset();
                                path2 = path;
                                paint.getFillPath(path3, path2);
                                paint4.setShader(sweepGradient);
                                paint4.setStrokeWidth(fZ);
                                paint4.setMaskFilter(se3Var.a(fZ * 0.7f));
                                paint4.setAlpha(xu9.c((int) (fFloatValue4 * fB * f35 * f35 * 0.3f * 255.0f), 0, 255));
                                if (paint4.getAlpha() > 0) {
                                    canvasA.drawPath(path2, paint4);
                                }
                            }
                            canvasA.restoreToCount(iSave);
                        } else {
                            path = path4;
                        }
                        int iJ = hw4.j(tx6Var2.a);
                        int iJ2 = hw4.j(j5);
                        se3Var.g = new SweepGradient(f33, f34, new int[]{iJ, iJ2, iJ, iJ2, iJ}, (float[]) null);
                        se3Var.h = j6;
                        sweepGradient = se3Var.g;
                        int iSave2 = canvasA.save();
                        canvasA.clipOutPath(path3);
                        paint3.setShader(sweepGradient);
                        paint3.setStrokeWidth(fC4 * 0.3f);
                        paint3.setMaskFilter(se3Var.a(fC4 * 0.22f));
                        paint3.setAlpha(xu9.c((int) (0.32f * fFloatValue4 * 255.0f), 0, 255));
                        canvasA.drawPath(path3, paint3);
                        paint2.setShader(sweepGradient);
                        paint2.setStrokeWidth(0.06f * fC4);
                        paint2.setMaskFilter(se3Var.a(0.05f * fC4));
                        paint2.setAlpha(xu9.c((int) (fFloatValue4 * 0.45f * 255.0f), 0, 255));
                        canvasA.drawPath(path3, paint2);
                        if (fFloatValue5 > 0.0f) {
                            float fZ2 = uq1.z(fFloatValue5, 0.22f, 0.1f, fC4);
                            float f36 = 1.0f - fFloatValue5;
                            float fB2 = xu9.b(fFloatValue5 / 0.08f, 0.0f, 1.0f);
                            paint.setStrokeWidth(fFloatValue5 * fC4 * 0.85f * 2.0f);
                            path.reset();
                            path2 = path;
                            paint.getFillPath(path3, path2);
                            paint4.setShader(sweepGradient);
                            paint4.setStrokeWidth(fZ2);
                            paint4.setMaskFilter(se3Var.a(fZ2 * 0.7f));
                            paint4.setAlpha(xu9.c((int) (fFloatValue4 * fB2 * f36 * f36 * 0.3f * 255.0f), 0, 255));
                            if (paint4.getAlpha() > 0) {
                                canvasA.drawPath(path2, paint4);
                            }
                        }
                        canvasA.restoreToCount(iSave2);
                    }
                    rq1 rq1VarB = ay0.b(rs1Var5);
                    int i24 = ri5Var.m;
                    float[] fArr19 = ri5Var.b;
                    float[] fArr20 = ri5Var.a;
                    float[] fArr21 = ri5Var.g;
                    int i25 = 0;
                    while (i25 < i24) {
                        float f37 = fArr21[i25] / ri5Var.h[i25];
                        float fMin = Math.min(1.0f, 5.0f * f37);
                        float f38 = 1.0f - f37;
                        float fSin = fMin * f38 * f38 * ((((float) Math.sin((fArr21[i25] * ri5Var.k[i25]) + ri5Var.j[i25])) * 0.35f) + 0.65f) * (1.0f - xu9.b((((float) Math.hypot(fArr20[i25] - ri5Var.c[i25], fArr19[i25] - ri5Var.d[i25])) - (fC4 * 0.6f)) / (0.4f * fC4), 0.0f, 1.0f));
                        if (fSin > 0.01f) {
                            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fArr19[i25])) & 4294967295L) | (((long) Float.floatToRawIntBits(fArr20[i25])) << 32);
                            rs1Var = rs1Var5;
                            if (ay0.f(rs1Var, jFloatToRawIntBits, rq1VarB) >= 0.0f) {
                                int i26 = ri5Var.l[i25];
                                if (i26 == 0) {
                                    tx6Var = tx6Var2;
                                    j = tx6Var.a;
                                } else if (i26 != 1) {
                                    tx6Var = tx6Var2;
                                    j = tx6Var.c;
                                } else {
                                    tx6Var = tx6Var2;
                                    j = tx6Var.b;
                                }
                                float f39 = ri5Var.i[i25];
                                if (f39 > lj2Var3.b() * 0.6f) {
                                    j2 = jFloatToRawIntBits;
                                    lj2Var3 = lj2Var3;
                                    lj2.x(lj2Var3, ef1.b(fSin * 0.25f, j), 1.8f * f39, j2, null, 0, 120);
                                } else {
                                    j2 = jFloatToRawIntBits;
                                    lj2Var3 = lj2Var3;
                                }
                                lj2.x(lj2Var3, ef1.b(fSin * 0.85f, hw4.h(j, tx6Var.d, f6)), f39, j2, null, 0, 120);
                            }
                            i25++;
                            rq1VarB = rq1VarB;
                            rs1Var5 = rs1Var;
                            tx6Var2 = tx6Var;
                            lj2Var3 = lj2Var3;
                            f6 = 0.45f;
                        } else {
                            rs1Var = rs1Var5;
                        }
                        tx6Var = tx6Var2;
                        i25++;
                        rq1VarB = rq1VarB;
                        rs1Var5 = rs1Var;
                        tx6Var2 = tx6Var;
                        lj2Var3 = lj2Var3;
                        f6 = 0.45f;
                    }
                }
                return mm7Var;
            case 2:
                fi5 fi5Var = (fi5) obj7;
                fi5 fi5Var2 = (fi5) obj6;
                float fFloatValue6 = ((Float) obj).floatValue();
                ((oy4) qz6Var).setValue(null);
                d19.d((dt7) obj5, (cg1) obj4, (fi5) obj3, fi5Var, fi5Var2, (oy4) obj2, fFloatValue6, fi5Var.i(), fi5Var2.i());
                return mm7Var;
            case 3:
                pi3 pi3Var = (pi3) obj7;
                vi3 vi3Var = (vi3) obj6;
                j94 j94Var = (j94) obj;
                j94Var.getClass();
                j94.g(j94Var, "hint", d19.a, 2);
                j94.g(j94Var, "level", new ij1(128890500, true, new v21(i3, pi3Var, vi3Var, (oy4) qz6Var)), 2);
                j94.g(j94Var, "groups", new ij1(-675524765, true, new g7((ih1) obj5, pi3Var, vi3Var, (qz6) obj4, (qz6) obj3, (qz6) obj2)), 2);
                return mm7Var;
            case 4:
                tx4 tx4Var = (tx4) obj7;
                ek1 ek1Var = (ek1) obj6;
                z83 z83Var = (z83) obj5;
                z83 z83Var2 = (z83) obj4;
                z83 z83Var3 = (z83) obj3;
                oy4 oy4Var5 = (oy4) qz6Var;
                mk mkVar = (mk) obj;
                if (!((List) ((qz6) obj2).getValue()).contains(mkVar.c())) {
                    return new bp1(ys2.b, zw2.b);
                }
                String str = ((uz4) mkVar.c()).Z;
                int iB = tx4Var.b(str);
                if (iB >= 0) {
                    f3 = tx4Var.c[iB];
                } else {
                    tx4Var.d(str, 0.0f);
                }
                if (!oz3.d(((uz4) mkVar.d()).Z, ((uz4) mkVar.c()).Z)) {
                    f3 = (((Boolean) ek1Var.c.getValue()).booleanValue() || ((Boolean) oy4Var5.getValue()).booleanValue()) ? f3 - 1.0f : f3 + 1.0f;
                }
                tx4Var.d(((uz4) mkVar.d()).Z, f3);
                return new bp1((ys2) z83Var.n(mkVar), (zw2) z83Var2.n(mkVar), f3, (qt6) z83Var3.n(mkVar));
            case 5:
                m85 m85Var = (m85) obj6;
                qz6 qz6Var2 = (qz6) obj5;
                j94 j94Var2 = (j94) obj;
                j94Var2.getClass();
                j94.g(j94Var2, null, new ij1(1287439466, true, new u21((qz6) obj7, m85Var)), 3);
                j94.g(j94Var2, null, new ij1(651077665, true, new u21(m85Var, qz6Var2, 7)), 3);
                j94.g(j94Var2, null, new ij1(-2090802270, true, new e01(m85Var, qz6Var2, (qz6) obj4, (qz6) obj3, 10)), 3);
                j94.g(j94Var2, null, new ij1(-537714909, true, new v21(i4, m85Var, qz6Var, (qz6) obj2)), 3);
                return mm7Var;
            default:
                qz6 qz6Var3 = (qz6) obj7;
                j94 j94Var3 = (j94) obj;
                int i27 = WidgetPickerActivity.A0;
                j94Var3.getClass();
                List list = (List) qz6Var3.getValue();
                j94Var3.h(list.size(), new ei6(6, new db7(i4, b), list), new j5(26, list), new ij1(2039820996, true, new ag1(list, qz6Var3, (zf) obj6, (dt7) obj5, (WidgetPickerActivity) obj4, (Activity) obj3, (cl4) obj2, (oy4) qz6Var)));
                return mm7Var;
        }
    }

    public /* synthetic */ is0(cg1 cg1Var, oy4 oy4Var, oy4 oy4Var2, fi5 fi5Var, fi5 fi5Var2, fi5 fi5Var3, dt7 dt7Var) {
        this.U = 2;
        this.Y = oy4Var;
        this.W = fi5Var;
        this.Z = fi5Var2;
        this.V = dt7Var;
        this.X = cg1Var;
        this.a0 = fi5Var3;
        this.b0 = oy4Var2;
    }

    public /* synthetic */ is0(ih1 ih1Var, pi3 pi3Var, vi3 vi3Var, oy4 oy4Var, qz6 qz6Var, qz6 qz6Var2, qz6 qz6Var3) {
        this.U = 3;
        this.W = pi3Var;
        this.Z = vi3Var;
        this.Y = oy4Var;
        this.V = ih1Var;
        this.X = qz6Var;
        this.a0 = qz6Var2;
        this.b0 = qz6Var3;
    }

    public /* synthetic */ is0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, oy4 oy4Var, oy4 oy4Var2, int i) {
        this.U = i;
        this.W = obj;
        this.Z = obj2;
        this.V = obj3;
        this.X = obj4;
        this.a0 = obj5;
        this.Y = oy4Var;
        this.b0 = oy4Var2;
    }

    public /* synthetic */ is0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, oy4 oy4Var, int i) {
        this.U = i;
        this.W = obj;
        this.Z = obj2;
        this.V = obj3;
        this.X = obj4;
        this.a0 = obj5;
        this.b0 = obj6;
        this.Y = oy4Var;
    }
}
