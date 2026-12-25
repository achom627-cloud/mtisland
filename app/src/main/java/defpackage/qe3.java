package defpackage;

import android.graphics.BlurMaskFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.SweepGradient;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class qe3 {
    public final float a;
    public final Paint b;
    public float c;
    public SweepGradient d;
    public float e;
    public float f;
    public int g;
    public wh3 h;
    public final Matrix i;
    public final int[] j;

    public qe3(float f) {
        this.a = f;
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeJoin(Paint.Join.ROUND);
        this.b = paint;
        this.c = -1.0f;
        this.e = Float.NaN;
        this.f = Float.NaN;
        this.i = new Matrix();
        this.j = new int[7];
    }

    public final void a(float f, float f2, float f3, int i, wh3 wh3Var, float f4) {
        float f5 = this.e;
        Paint paint = this.b;
        if (f != f5 || f2 != this.f || i != this.g || wh3Var != this.h || this.d == null) {
            this.e = f;
            this.f = f2;
            this.g = i;
            this.h = wh3Var;
            int[] iArr = this.j;
            int length = iArr.length;
            for (int i2 = 0; i2 < length; i2++) {
                float f6 = this.a;
                iArr[i2] = ng1.j(i, (int) uq1.z(1.0f - f6, wh3Var.b[i2], f6, 255.0f));
            }
            SweepGradient sweepGradient = new SweepGradient(this.e, this.f, iArr, (float[]) null);
            this.d = sweepGradient;
            paint.setShader(sweepGradient);
        }
        float f7 = this.e;
        float f8 = this.f;
        Matrix matrix = this.i;
        matrix.setRotate(f3, f7, f8);
        SweepGradient sweepGradient2 = this.d;
        sweepGradient2.getClass();
        sweepGradient2.setLocalMatrix(matrix);
        if (f4 == this.c) {
            return;
        }
        this.c = f4;
        if (f4 < 0.5f) {
            f4 = 0.5f;
        }
        paint.setMaskFilter(new BlurMaskFilter(f4, BlurMaskFilter.Blur.NORMAL));
    }
}
