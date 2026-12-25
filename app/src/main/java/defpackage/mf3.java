package defpackage;

import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class mf3 implements xj2, w00, f44 {
    public final String a;
    public final boolean b;
    public final a10 c;
    public final wg4 d = new wg4((Object) null);
    public final wg4 e = new wg4((Object) null);
    public final Path f;
    public final n54 g;
    public final RectF h;
    public final ArrayList i;
    public final int j;
    public final jf3 k;
    public final lf1 l;
    public final jf3 m;
    public final jf3 n;
    public er7 o;
    public er7 p;
    public final ti4 q;
    public final int r;
    public z00 s;
    public float t;

    public mf3(ti4 ti4Var, ji4 ji4Var, a10 a10Var, lf3 lf3Var) {
        Path path = new Path();
        this.f = path;
        this.g = new n54(1, 0);
        this.h = new RectF();
        this.i = new ArrayList();
        this.t = 0.0f;
        this.c = a10Var;
        this.a = lf3Var.g;
        this.b = lf3Var.h;
        this.q = ti4Var;
        this.j = lf3Var.a;
        path.setFillType(lf3Var.b);
        this.r = (int) (ji4Var.b() / 32.0f);
        z00 z00VarE = lf3Var.c.e();
        this.k = (jf3) z00VarE;
        z00VarE.a(this);
        a10Var.d(z00VarE);
        z00 z00VarE2 = lf3Var.d.e();
        this.l = (lf1) z00VarE2;
        z00VarE2.a(this);
        a10Var.d(z00VarE2);
        z00 z00VarE3 = lf3Var.e.e();
        this.m = (jf3) z00VarE3;
        z00VarE3.a(this);
        a10Var.d(z00VarE3);
        z00 z00VarE4 = lf3Var.f.e();
        this.n = (jf3) z00VarE4;
        z00VarE4.a(this);
        a10Var.d(z00VarE4);
        if (a10Var.k() != null) {
            g13 g13VarE = ((nj) a10Var.k().V).e();
            this.s = g13VarE;
            g13VarE.a(this);
            a10Var.d(this.s);
        }
    }

    @Override // defpackage.xj2
    public final void a(RectF rectF, Matrix matrix, boolean z) {
        Path path = this.f;
        path.reset();
        int i = 0;
        while (true) {
            ArrayList arrayList = this.i;
            if (i >= arrayList.size()) {
                path.computeBounds(rectF, false);
                rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
                return;
            } else {
                path.addPath(((dj5) arrayList.get(i)).e(), matrix);
                i++;
            }
        }
    }

    @Override // defpackage.w00
    public final void b() {
        this.q.invalidateSelf();
    }

    @Override // defpackage.wn1
    public final void c(List list, List list2) {
        for (int i = 0; i < list2.size(); i++) {
            wn1 wn1Var = (wn1) list2.get(i);
            if (wn1Var instanceof dj5) {
                this.i.add((dj5) wn1Var);
            }
        }
    }

    public final int[] d(int[] iArr) {
        er7 er7Var = this.p;
        if (er7Var != null) {
            Integer[] numArr = (Integer[]) er7Var.e();
            int i = 0;
            if (iArr.length == numArr.length) {
                while (i < iArr.length) {
                    iArr[i] = numArr[i].intValue();
                    i++;
                }
            } else {
                iArr = new int[numArr.length];
                while (i < numArr.length) {
                    iArr[i] = numArr[i].intValue();
                    i++;
                }
            }
        }
        return iArr;
    }

    @Override // defpackage.e44
    public final void f(p00 p00Var, Object obj) {
        PointF pointF = bj4.a;
        if (obj == 4) {
            this.l.j(p00Var);
            return;
        }
        ColorFilter colorFilter = bj4.I;
        a10 a10Var = this.c;
        if (obj == colorFilter) {
            er7 er7Var = this.o;
            if (er7Var != null) {
                a10Var.n(er7Var);
            }
            if (p00Var == null) {
                this.o = null;
                return;
            }
            er7 er7Var2 = new er7(p00Var, null);
            this.o = er7Var2;
            er7Var2.a(this);
            a10Var.d(this.o);
            return;
        }
        if (obj != bj4.J) {
            if (obj == bj4.e) {
                z00 z00Var = this.s;
                if (z00Var != null) {
                    z00Var.j(p00Var);
                    return;
                }
                er7 er7Var3 = new er7(p00Var, null);
                this.s = er7Var3;
                er7Var3.a(this);
                a10Var.d(this.s);
                return;
            }
            return;
        }
        er7 er7Var4 = this.p;
        if (er7Var4 != null) {
            a10Var.n(er7Var4);
        }
        if (p00Var == null) {
            this.p = null;
            return;
        }
        this.d.a();
        this.e.a();
        er7 er7Var5 = new er7(p00Var, null);
        this.p = er7Var5;
        er7Var5.a(this);
        a10Var.d(this.p);
    }

    @Override // defpackage.xj2
    public final void g(Canvas canvas, Matrix matrix, int i, gk2 gk2Var) {
        float[] fArr;
        int[] iArr;
        Shader linearGradient;
        int[] iArr2;
        if (this.b) {
            return;
        }
        Path path = this.f;
        path.reset();
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.i;
            if (i2 >= arrayList.size()) {
                break;
            }
            path.addPath(((dj5) arrayList.get(i2)).e(), matrix);
            i2++;
        }
        path.computeBounds(this.h, false);
        int i3 = this.j;
        jf3 jf3Var = this.k;
        jf3 jf3Var2 = this.n;
        jf3 jf3Var3 = this.m;
        if (i3 == 1) {
            long jI = i();
            wg4 wg4Var = this.d;
            linearGradient = (LinearGradient) wg4Var.c(jI);
            if (linearGradient == null) {
                PointF pointF = (PointF) jf3Var3.e();
                PointF pointF2 = (PointF) jf3Var2.e();
                if3 if3Var = (if3) jf3Var.e();
                int[] iArrD = d(if3Var.b);
                float[] fArr2 = if3Var.a;
                if (iArrD.length < 2) {
                    fArr2 = new float[]{0.0f, 1.0f};
                    iArr2 = new int[]{iArrD[0], iArrD[0]};
                } else {
                    iArr2 = iArrD;
                }
                linearGradient = new LinearGradient(pointF.x, pointF.y, pointF2.x, pointF2.y, iArr2, fArr2, Shader.TileMode.CLAMP);
                wg4Var.e(jI, linearGradient);
            }
        } else {
            long jI2 = i();
            wg4 wg4Var2 = this.e;
            RadialGradient radialGradient = (RadialGradient) wg4Var2.c(jI2);
            if (radialGradient != null) {
                linearGradient = radialGradient;
            } else {
                PointF pointF3 = (PointF) jf3Var3.e();
                PointF pointF4 = (PointF) jf3Var2.e();
                if3 if3Var2 = (if3) jf3Var.e();
                int[] iArrD2 = d(if3Var2.b);
                float[] fArr3 = if3Var2.a;
                if (iArrD2.length < 2) {
                    iArr = new int[]{iArrD2[0], iArrD2[0]};
                    fArr = new float[]{0.0f, 1.0f};
                } else {
                    fArr = fArr3;
                    iArr = iArrD2;
                }
                float f = pointF3.x;
                float f2 = pointF3.y;
                float fHypot = (float) Math.hypot(pointF4.x - f, pointF4.y - f2);
                if (fHypot <= 0.0f) {
                    fHypot = 0.001f;
                }
                RadialGradient radialGradient2 = new RadialGradient(f, f2, fHypot, iArr, fArr, Shader.TileMode.CLAMP);
                wg4Var2.e(jI2, radialGradient2);
                linearGradient = radialGradient2;
            }
        }
        linearGradient.setLocalMatrix(matrix);
        n54 n54Var = this.g;
        n54Var.setShader(linearGradient);
        er7 er7Var = this.o;
        if (er7Var != null) {
            n54Var.setColorFilter((ColorFilter) er7Var.e());
        }
        z00 z00Var = this.s;
        if (z00Var != null) {
            float fFloatValue = ((Float) z00Var.e()).floatValue();
            if (fFloatValue == 0.0f) {
                n54Var.setMaskFilter(null);
            } else if (fFloatValue != this.t) {
                n54Var.setMaskFilter(new BlurMaskFilter(fFloatValue, BlurMaskFilter.Blur.NORMAL));
            }
            this.t = fFloatValue;
        }
        float fIntValue = ((Integer) this.l.e()).intValue() / 100.0f;
        n54Var.setAlpha(et4.c((int) (i * fIntValue)));
        if (gk2Var != null) {
            gk2Var.a((int) (fIntValue * 255.0f), n54Var);
        }
        canvas.drawPath(path, n54Var);
    }

    @Override // defpackage.wn1
    public final String getName() {
        return this.a;
    }

    @Override // defpackage.e44
    public final void h(d44 d44Var, int i, ArrayList arrayList, d44 d44Var2) {
        et4.g(d44Var, i, arrayList, d44Var2, this);
    }

    public final int i() {
        float f = this.m.d;
        float f2 = this.r;
        int iRound = Math.round(f * f2);
        int iRound2 = Math.round(this.n.d * f2);
        int iRound3 = Math.round(this.k.d * f2);
        int i = iRound != 0 ? 527 * iRound : 17;
        if (iRound2 != 0) {
            i = i * 31 * iRound2;
        }
        return iRound3 != 0 ? i * 31 * iRound3 : i;
    }
}
