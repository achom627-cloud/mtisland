package defpackage;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class fx6 extends a10 {
    public final RectF C;
    public final n54 D;
    public final float[] E;
    public final Path F;
    public final w54 G;
    public er7 H;
    public er7 I;

    public fx6(ti4 ti4Var, w54 w54Var) {
        super(ti4Var, w54Var);
        this.C = new RectF();
        n54 n54Var = new n54();
        this.D = n54Var;
        this.E = new float[8];
        this.F = new Path();
        this.G = w54Var;
        n54Var.setAlpha(0);
        n54Var.setStyle(Paint.Style.FILL);
        n54Var.setColor(w54Var.l);
    }

    @Override // defpackage.a10, defpackage.xj2
    public final void a(RectF rectF, Matrix matrix, boolean z) {
        super.a(rectF, matrix, z);
        w54 w54Var = this.G;
        float f = w54Var.j;
        float f2 = w54Var.k;
        RectF rectF2 = this.C;
        rectF2.set(0.0f, 0.0f, f, f2);
        this.n.mapRect(rectF2);
        rectF.set(rectF2);
    }

    @Override // defpackage.a10, defpackage.e44
    public final void f(p00 p00Var, Object obj) {
        super.f(p00Var, obj);
        if (obj == bj4.I) {
            if (p00Var == null) {
                this.H = null;
                return;
            } else {
                this.H = new er7(p00Var, null);
                return;
            }
        }
        if (obj == 1) {
            if (p00Var != null) {
                this.I = new er7(p00Var, null);
                return;
            }
            this.I = null;
            this.D.setColor(this.G.l);
        }
    }

    @Override // defpackage.a10
    public final void j(Canvas canvas, Matrix matrix, int i, gk2 gk2Var) {
        w54 w54Var = this.G;
        int iAlpha = Color.alpha(w54Var.l);
        if (iAlpha == 0) {
            return;
        }
        er7 er7Var = this.I;
        Integer num = er7Var == null ? null : (Integer) er7Var.e();
        n54 n54Var = this.D;
        if (num != null) {
            n54Var.setColor(num.intValue());
        } else {
            n54Var.setColor(w54Var.l);
        }
        z00 z00Var = this.w.p;
        int iIntValue = (int) ((((iAlpha / 255.0f) * (z00Var == null ? 100 : ((Integer) z00Var.e()).intValue())) / 100.0f) * (i / 255.0f) * 255.0f);
        n54Var.setAlpha(iIntValue);
        if (gk2Var == null || Color.alpha(gk2Var.d) <= 0) {
            n54Var.clearShadowLayer();
        } else {
            n54Var.setShadowLayer(Math.max(gk2Var.a, Float.MIN_VALUE), gk2Var.b, gk2Var.c, gk2Var.d);
        }
        er7 er7Var2 = this.H;
        if (er7Var2 != null) {
            n54Var.setColorFilter((ColorFilter) er7Var2.e());
        }
        if (iIntValue > 0) {
            float[] fArr = this.E;
            fArr[0] = 0.0f;
            fArr[1] = 0.0f;
            float f = w54Var.j;
            fArr[2] = f;
            fArr[3] = 0.0f;
            fArr[4] = f;
            float f2 = w54Var.k;
            fArr[5] = f2;
            fArr[6] = 0.0f;
            fArr[7] = f2;
            matrix.mapPoints(fArr);
            Path path = this.F;
            path.reset();
            path.moveTo(fArr[0], fArr[1]);
            path.lineTo(fArr[2], fArr[3]);
            path.lineTo(fArr[4], fArr[5]);
            path.lineTo(fArr[6], fArr[7]);
            path.lineTo(fArr[0], fArr[1]);
            path.close();
            canvas.drawPath(path, n54Var);
        }
    }
}
