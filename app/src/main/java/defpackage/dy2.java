package defpackage;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class dy2 {
    public float a;
    public Object b;
    public Object c;
    public Object d;
    public Object e = kr2.U;

    public void a(w64 w64Var, rs1 rs1Var, rs1 rs1Var2, of3 of3Var) {
        float f;
        ey2 ey2Var;
        float f2;
        int[] iArr;
        cm0 cm0Var = w64Var.U;
        rs1Var.getClass();
        rs1Var2.getClass();
        if (!rs1Var2.equals((rs1) this.b) || !of3Var.equals((of3) this.c) || cm0Var.b() != this.a) {
            this.b = rs1Var2;
            this.c = of3Var;
            this.a = cm0Var.b();
            if (pt0.e(rs1Var2)) {
                float fC = w64Var.C(80.0f);
                float fC2 = w64Var.C(320.0f);
                float fC3 = w64Var.C(150.0f);
                float fB = xu9.b(0.35f, 0.0f, 1.0f);
                float f3 = rs1Var2.a;
                float f4 = rs1Var2.c;
                float f5 = (f4 / 2.0f) + f3;
                float f6 = rs1Var2.b;
                f = 2.0f;
                float f7 = rs1Var2.d;
                float f8 = (f7 / 2.0f) + f6;
                float f9 = ((f4 + fC) / 2.2f) / 2.0f;
                float f10 = (f7 / 1.0f) / 2.0f;
                float fMin = Math.min(rs1Var2.e, Math.min(f9, f10));
                if (fMin < 0.0f) {
                    fMin = 0.0f;
                }
                float f11 = fMin + fC2;
                float f12 = f9 - fMin;
                float f13 = f5 - f12;
                float f14 = f10 - fMin;
                float f15 = f8 - f14;
                float f16 = f12 + f5;
                float f17 = f14 + f8;
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                float f18 = 0.0f;
                if (fMin > 0.0f) {
                    arrayList.add(Float.valueOf(0.0f));
                    arrayList2.add(Integer.valueOf(hw4.j(ef1.b)));
                }
                int i = 0;
                float f19 = fMin;
                while (i < 17) {
                    float f20 = (i * fC2) / 16.0f;
                    float f21 = fC2;
                    float f22 = f18;
                    float fB2 = 1.0f - xu9.b(f20 / fC3, f22, 1.0f);
                    float f23 = fB2 * fB2;
                    float fB3 = 1.0f - xu9.b(f20 / f21, f22, 1.0f);
                    arrayList.add(Float.valueOf((f19 + f20) / f11));
                    arrayList2.add(Integer.valueOf(hw4.j(ef1.b(xu9.b(1.0f - ((1.0f - ((fB * fB3) * fB3)) * (1.0f - f23)), 0.0f, 1.0f), ef1.b))));
                    i++;
                    fC3 = fC3;
                    fC2 = f21;
                    arrayList = arrayList;
                    f18 = 0.0f;
                }
                float[] fArrK0 = df1.k0(arrayList);
                int[] iArrL0 = df1.l0(arrayList2);
                pd4 pd4VarG = qz8.g();
                if (f16 > f13 && f17 > f15) {
                    pd4VarG.add(new ch5(new RectF(f13, f15, f16, f17), pt0.d(null)));
                }
                if (f16 > f13) {
                    float f24 = f15 - f11;
                    RectF rectF = new RectF(f13, f24, f16, f15);
                    iArr = iArrL0;
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    LinearGradient linearGradient = new LinearGradient(0.0f, f15, 0.0f, f24, iArr, fArrK0, tileMode);
                    f2 = f15;
                    pd4VarG.add(new ch5(rectF, pt0.d(linearGradient)));
                    float f25 = f17 + f11;
                    pd4VarG.add(new ch5(new RectF(f13, f17, f16, f25), pt0.d(new LinearGradient(0.0f, f17, 0.0f, f25, iArr, fArrK0, tileMode))));
                } else {
                    f2 = f15;
                    iArr = iArrL0;
                }
                if (f17 > f2) {
                    float f26 = f13 - f11;
                    RectF rectF2 = new RectF(f26, f2, f13, f17);
                    Shader.TileMode tileMode2 = Shader.TileMode.CLAMP;
                    pd4VarG.add(new ch5(rectF2, pt0.d(new LinearGradient(f13, 0.0f, f26, 0.0f, iArr, fArrK0, tileMode2))));
                    float f27 = f16 + f11;
                    pd4VarG.add(new ch5(new RectF(f16, f2, f27, f17), pt0.d(new LinearGradient(f16, 0.0f, f27, 0.0f, iArr, fArrK0, tileMode2))));
                }
                float f28 = f13 - f11;
                float f29 = f2 - f11;
                RectF rectF3 = new RectF(f28, f29, f13, f2);
                Shader.TileMode tileMode3 = Shader.TileMode.CLAMP;
                float f30 = f2;
                int[] iArr2 = iArr;
                pd4VarG.add(new ch5(rectF3, pt0.d(new RadialGradient(f13, f30, f11, iArr2, fArrK0, tileMode3))));
                float f31 = f16 + f11;
                pd4VarG.add(new ch5(new RectF(f16, f29, f31, f2), pt0.d(new RadialGradient(f16, f30, f11, iArr2, fArrK0, tileMode3))));
                float f32 = f17 + f11;
                pd4VarG.add(new ch5(new RectF(f28, f17, f13, f32), pt0.d(new RadialGradient(f13, f17, f11, iArr2, fArrK0, tileMode3))));
                pd4VarG.add(new ch5(new RectF(f16, f17, f31, f32), pt0.d(new RadialGradient(f16, f17, f11, iArr2, fArrK0, tileMode3))));
                ey2Var = new ey2(f5, f8, qz8.f(pd4VarG));
            } else {
                f = 2.0f;
                ey2Var = null;
            }
            this.d = ey2Var;
            float fC4 = w64Var.C(32.0f) + (w64Var.C(8.0f) / f);
            float fB4 = xu9.b(0.35f, 0.0f, 1.0f) * 0.75f;
            mx3 mx3Var = new mx3(4, 1, -1);
            ArrayList arrayList3 = new ArrayList(ye1.r(mx3Var, 10));
            Iterator it = mx3Var.iterator();
            float f33 = 1.0f;
            while (((nx3) it).X) {
                float fNextInt = ((m91) it).nextInt();
                float fPow = 1.0f - (((float) Math.pow(1.0f - ((fNextInt - 0.5f) / 4.0f), 3.0d)) * fB4);
                Paint paint = new Paint();
                paint.setAntiAlias(true);
                paint.setStyle(Paint.Style.STROKE);
                paint.setStrokeWidth(((fC4 * f) * fNextInt) / 4.0f);
                paint.setColor(hw4.j(ef1.b(xu9.b(1.0f - (fPow / f33), 0.0f, 1.0f), ef1.b)));
                arrayList3.add(paint);
                f33 = fPow;
            }
            this.e = arrayList3;
        }
        ey2 ey2Var2 = (ey2) this.d;
        if (!pt0.e(rs1Var) || ey2Var2 == null) {
            return;
        }
        zf zfVarA = rs1Var.a();
        if (!(zfVarA instanceof zf)) {
            b66.o("Unable to obtain android.graphics.Path");
            return;
        }
        Path path = zfVarA.a;
        Canvas canvasA = zb.a(cm0Var.V.q());
        canvasA.save();
        canvasA.clipPath(path);
        Iterator it2 = ((List) this.e).iterator();
        while (it2.hasNext()) {
            canvasA.drawPath(path, (Paint) it2.next());
        }
        canvasA.save();
        canvasA.scale(2.2f, 1.0f, ey2Var2.a, ey2Var2.b);
        for (ch5 ch5Var : ey2Var2.c) {
            canvasA.drawRect((RectF) ch5Var.U, (Paint) ch5Var.V);
        }
        canvasA.restore();
        canvasA.restore();
    }

    public hm b(long j, hm hmVar, hm hmVar2) {
        if (((hm) this.d) == null) {
            this.d = hmVar.c();
        }
        hm hmVar3 = (hm) this.d;
        if (hmVar3 == null) {
            oz3.i("velocityVector");
            throw null;
        }
        int iB = hmVar3.b();
        int i = 0;
        while (true) {
            hm hmVar4 = (hm) this.d;
            if (i >= iB) {
                if (hmVar4 != null) {
                    return hmVar4;
                }
                oz3.i("velocityVector");
                throw null;
            }
            if (hmVar4 == null) {
                oz3.i("velocityVector");
                throw null;
            }
            e13 e13Var = (e13) this.b;
            hmVar.getClass();
            hmVar4.e(i, e13Var.t(hmVar2.a(i), j));
            i++;
        }
    }
}
