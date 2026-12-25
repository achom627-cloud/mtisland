package defpackage;

import android.graphics.BlurMaskFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class yh3 {
    public final PathMeasure a = new PathMeasure();
    public final Path b = new Path();
    public final float[] c = new float[2];
    public rs1 d;
    public float e;
    public float f;
    public final Paint g;
    public final Paint h;
    public final HashMap i;

    public yh3() {
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        this.g = paint;
        this.h = new Paint(1);
        this.i = new HashMap();
    }

    public final BlurMaskFilter a(float f) {
        if (f < 0.5f) {
            f = 0.5f;
        }
        int i = (int) (f * 2.0f);
        Integer numValueOf = Integer.valueOf(i);
        HashMap map = this.i;
        Object blurMaskFilter = map.get(numValueOf);
        if (blurMaskFilter == null) {
            blurMaskFilter = new BlurMaskFilter(i / 2.0f, BlurMaskFilter.Blur.NORMAL);
            map.put(numValueOf, blurMaskFilter);
        }
        return (BlurMaskFilter) blurMaskFilter;
    }
}
