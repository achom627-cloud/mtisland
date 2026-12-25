package defpackage;

import android.graphics.BlurMaskFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.SweepGradient;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class se3 {
    public final Paint a = b();
    public final Paint b = b();
    public final Paint c = b();
    public final Paint d = b();
    public final Path e = new Path();
    public final HashMap f = new HashMap();
    public SweepGradient g;
    public long h;

    public static Paint b() {
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeJoin(Paint.Join.ROUND);
        return paint;
    }

    public final BlurMaskFilter a(float f) {
        if (f < 0.5f) {
            f = 0.5f;
        }
        int i = (int) (f * 2.0f);
        Integer numValueOf = Integer.valueOf(i);
        HashMap map = this.f;
        Object blurMaskFilter = map.get(numValueOf);
        if (blurMaskFilter == null) {
            blurMaskFilter = new BlurMaskFilter(i / 2.0f, BlurMaskFilter.Blur.NORMAL);
            map.put(numValueOf, blurMaskFilter);
        }
        return (BlurMaskFilter) blurMaskFilter;
    }
}
