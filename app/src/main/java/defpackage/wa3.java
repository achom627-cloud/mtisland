package defpackage;

import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.SweepGradient;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class wa3 {
    public SweepGradient d;
    public SweepGradient e;
    public final Paint a = a();
    public final Paint b = a();
    public final Paint c = a();
    public float f = Float.NaN;
    public float g = Float.NaN;
    public float h = Float.NaN;
    public final Matrix i = new Matrix();
    public final Matrix j = new Matrix();

    public static Paint a() {
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeCap(Paint.Cap.ROUND);
        return paint;
    }
}
