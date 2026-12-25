package defpackage;

import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.SweepGradient;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class bs0 implements z83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ x83 V;
    public final /* synthetic */ lj W;
    public final /* synthetic */ lj X;
    public final /* synthetic */ lj Y;
    public final /* synthetic */ boolean Z;
    public final /* synthetic */ oy4 a0;
    public final /* synthetic */ oy4 b0;
    public final /* synthetic */ Object c0;

    public /* synthetic */ bs0(x83 x83Var, Object obj, lj ljVar, lj ljVar2, lj ljVar3, boolean z, oy4 oy4Var, oy4 oy4Var2, int i) {
        this.U = i;
        this.V = x83Var;
        this.c0 = obj;
        this.W = ljVar;
        this.X = ljVar2;
        this.Y = ljVar3;
        this.Z = z;
        this.a0 = oy4Var;
        this.b0 = oy4Var2;
    }

    /* JADX WARN: Code duplicated, block: B:6:0x003b  */
    @Override // defpackage.z83
    public final Object n(Object obj) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        oy4 oy4Var = this.b0;
        oy4 oy4Var2 = this.a0;
        boolean z = this.Z;
        lj ljVar = this.Y;
        lj ljVar2 = this.X;
        lj ljVar3 = this.W;
        Object obj2 = this.c0;
        x83 x83Var = this.V;
        switch (i) {
            case 0:
                wa3 wa3Var = (wa3) obj2;
                lj2 lj2Var = (lj2) obj;
                lj2Var.getClass();
                if (((Boolean) oy4Var2.getValue()).booleanValue()) {
                    rs1 rs1Var = (rs1) x83Var.c();
                    if (pt0.e(rs1Var)) {
                        float fFloatValue = ((Number) ljVar3.e()).floatValue();
                        float fFloatValue2 = ((Number) ljVar2.e()).floatValue();
                        float fFloatValue3 = ((Number) ljVar.e()).floatValue();
                        boolean zBooleanValue = ((Boolean) oy4Var.getValue()).booleanValue();
                        float f = 1.0f - fFloatValue2;
                        float fPow = (float) Math.pow(fFloatValue, 1.7999999523162842d);
                        if (fPow * f > 0.003f) {
                            float fC = kq5.c(fPow, 0.1f, 0.9f, 0.0f, 1.0f);
                            float fC2 = kq5.c(fPow, 0.25f, 0.75f, 0.0f, 1.0f);
                            float fA = z ? 1.0f : j33.a(fFloatValue2, 0.1f, 1.0f, (fFloatValue * 0.39999998f) + 0.6f);
                            x16 x16VarA = pt0.a(rs1Var);
                            float f2 = (x16VarA.a + x16VarA.c) / 2.0f;
                            float f3 = (x16VarA.b + x16VarA.d) / 2.0f;
                            float f4 = (140.0f * fFloatValue3) - 90.0f;
                            float f5 = (fFloatValue3 * (-100.0f)) + 40.0f;
                            float fC3 = lj2Var.C(16.0f);
                            float fC4 = lj2Var.C(6.0f);
                            float fC5 = lj2Var.C(1.0f);
                            Paint paint = wa3Var.c;
                            float f6 = fA;
                            Paint paint2 = wa3Var.a;
                            Paint paint3 = wa3Var.b;
                            Matrix matrix = wa3Var.j;
                            Matrix matrix2 = wa3Var.i;
                            if (f2 != wa3Var.f || f3 != wa3Var.g || wa3Var.d == null) {
                                wa3Var.f = f2;
                                wa3Var.g = f3;
                                float f7 = wa3Var.f;
                                float f8 = wa3Var.g;
                                int[] iArr = hs0.a;
                                float[] fArr = hs0.b;
                                wa3Var.d = new SweepGradient(f7, f8, iArr, fArr);
                                wa3Var.e = new SweepGradient(wa3Var.f, wa3Var.g, iArr, fArr);
                            }
                            matrix2.setRotate(f4, wa3Var.f, wa3Var.g);
                            SweepGradient sweepGradient = wa3Var.d;
                            sweepGradient.getClass();
                            sweepGradient.setLocalMatrix(matrix2);
                            matrix.setRotate(f5, wa3Var.f, wa3Var.g);
                            SweepGradient sweepGradient2 = wa3Var.e;
                            sweepGradient2.getClass();
                            sweepGradient2.setLocalMatrix(matrix);
                            paint2.setShader(wa3Var.d);
                            paint3.setShader(wa3Var.e);
                            paint.setShader(wa3Var.d);
                            if (wa3Var.h != fC3) {
                                wa3Var.h = fC3;
                                BlurMaskFilter.Blur blur = BlurMaskFilter.Blur.NORMAL;
                                paint2.setMaskFilter(new BlurMaskFilter(fC3, blur));
                                paint3.setMaskFilter(new BlurMaskFilter(fC4, blur));
                                paint.setMaskFilter(new BlurMaskFilter(fC5, blur));
                            }
                            float f9 = zBooleanValue ? 0.32f : 0.4f;
                            float f10 = zBooleanValue ? 0.45f : 0.55f;
                            float f11 = zBooleanValue ? 0.8f : 0.9f;
                            float fC6 = lj2Var.C(34.0f) * f6;
                            if (fC6 < 1.0f) {
                                fC6 = 1.0f;
                            }
                            paint2.setStrokeWidth(fC6);
                            paint2.setAlpha((int) (xu9.b(f9 * fPow * f, 0.0f, 1.0f) * 255.0f));
                            float fC7 = lj2Var.C(14.0f) * f6;
                            if (fC7 < 1.0f) {
                                fC7 = 1.0f;
                            }
                            paint3.setStrokeWidth(fC7);
                            paint3.setAlpha((int) (xu9.b(f10 * fC * f, 0.0f, 1.0f) * 255.0f));
                            paint.setStrokeWidth(lj2Var.C(4.0f));
                            paint.setAlpha((int) (xu9.b(f11 * fC2 * f, 0.0f, 1.0f) * 255.0f));
                            zf zfVarA = rs1Var.a();
                            if (!(zfVarA instanceof zf)) {
                                b66.o("Unable to obtain android.graphics.Path");
                                return null;
                            }
                            Path path = zfVarA.a;
                            Canvas canvasA = zb.a(lj2Var.J().q());
                            canvasA.drawPath(path, paint2);
                            canvasA.drawPath(path, paint3);
                            canvasA.drawPath(path, paint);
                        }
                    }
                }
                return mm7Var;
            default:
                ht7 ht7Var = (ht7) obj2;
                lj2 lj2Var2 = (lj2) obj;
                lj2Var2.getClass();
                if (((Boolean) oy4Var2.getValue()).booleanValue()) {
                    rs1 rs1Var2 = (rs1) x83Var.c();
                    if (pt0.e(rs1Var2)) {
                        float fFloatValue4 = ((Number) ljVar3.e()).floatValue();
                        float fFloatValue5 = ((Number) ljVar2.e()).floatValue();
                        float fFloatValue6 = ((Number) ljVar.e()).floatValue();
                        boolean zBooleanValue2 = ((Boolean) oy4Var.getValue()).booleanValue();
                        float f12 = (1.0f - fFloatValue5) * fFloatValue4;
                        if (f12 <= 0.005f) {
                            mm7Var = mm7Var;
                        } else {
                            float fZ = z ? 1.0f : uq1.z(fFloatValue5, 0.35f, 1.0f, fFloatValue4);
                            x16 x16VarA2 = pt0.a(rs1Var2);
                            float f13 = (x16VarA2.a + x16VarA2.c) / 2.0f;
                            float f14 = (x16VarA2.b + x16VarA2.d) / 2.0f;
                            float f15 = fFloatValue6 - 90.0f;
                            float fC8 = lj2Var2.C(14.0f);
                            float fC9 = lj2Var2.C(5.0f);
                            Paint paint4 = ht7Var.b;
                            Paint paint5 = ht7Var.c;
                            float f16 = fZ;
                            Paint paint6 = ht7Var.a;
                            Matrix matrix3 = ht7Var.i;
                            if (f13 != ht7Var.e || f14 != ht7Var.f || ht7Var.d == null) {
                                ht7Var.e = f13;
                                ht7Var.f = f14;
                                ht7Var.d = new SweepGradient(ht7Var.e, ht7Var.f, d01.a, d01.b);
                            }
                            matrix3.setRotate(f15, ht7Var.e, ht7Var.f);
                            SweepGradient sweepGradient3 = ht7Var.d;
                            sweepGradient3.getClass();
                            sweepGradient3.setLocalMatrix(matrix3);
                            paint6.setShader(ht7Var.d);
                            paint4.setShader(ht7Var.d);
                            paint5.setShader(ht7Var.d);
                            if (fC8 != ht7Var.g) {
                                ht7Var.g = fC8;
                                paint6.setMaskFilter(new BlurMaskFilter(fC8, BlurMaskFilter.Blur.NORMAL));
                            }
                            if (fC9 != ht7Var.h) {
                                ht7Var.h = fC9;
                                paint4.setMaskFilter(new BlurMaskFilter(fC9, BlurMaskFilter.Blur.NORMAL));
                            }
                            float f17 = zBooleanValue2 ? 0.5f : 0.32f;
                            float f18 = zBooleanValue2 ? 0.85f : 0.6f;
                            float fC10 = lj2Var2.C(30.0f) * f16;
                            if (fC10 < 1.0f) {
                                fC10 = 1.0f;
                            }
                            paint6.setStrokeWidth(fC10);
                            paint6.setAlpha((int) (255.0f * f17 * f12));
                            float fC11 = lj2Var2.C(12.0f) * f16;
                            if (fC11 < 1.0f) {
                                fC11 = 1.0f;
                            }
                            paint4.setStrokeWidth(fC11);
                            paint4.setAlpha((int) (255.0f * f18 * f12));
                            float fB = xu9.b(1.0f - (1.4f * fFloatValue5), 0.0f, 1.0f) * xu9.b((fFloatValue4 - 0.4f) / 0.6f, 0.0f, 1.0f);
                            paint5.setStrokeWidth(lj2Var2.C(3.0f));
                            paint5.setAlpha((int) (255.0f * fB));
                            zf zfVarA2 = rs1Var2.a();
                            if (!(zfVarA2 instanceof zf)) {
                                b66.o("Unable to obtain android.graphics.Path");
                                return null;
                            }
                            Path path2 = zfVarA2.a;
                            Canvas canvasA2 = zb.a(lj2Var2.J().q());
                            canvasA2.drawPath(path2, paint6);
                            canvasA2.drawPath(path2, paint4);
                            if (fB > 0.005f) {
                                canvasA2.drawPath(path2, paint5);
                            }
                        }
                    } else {
                        mm7Var = mm7Var;
                    }
                } else {
                    mm7Var = mm7Var;
                }
                return mm7Var;
        }
    }
}
