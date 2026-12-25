package defpackage;

import android.graphics.BlurMaskFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class kz5 {
    public final Paint a;
    public final Paint b;
    public final Paint c;
    public final PorterDuffXfermode d;
    public final PorterDuffXfermode e;
    public final HashMap f;

    public kz5() {
        Paint paint = new Paint(1);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        Paint.Join join = Paint.Join.ROUND;
        paint.setStrokeJoin(join);
        this.a = paint;
        Paint paint2 = new Paint(1);
        paint2.setStyle(style);
        paint2.setStrokeJoin(join);
        this.b = paint2;
        Paint paint3 = new Paint(1);
        paint3.setStyle(Paint.Style.FILL_AND_STROKE);
        paint3.setStrokeJoin(join);
        this.c = paint3;
        this.d = new PorterDuffXfermode(PorterDuff.Mode.SRC);
        this.e = new PorterDuffXfermode(PorterDuff.Mode.CLEAR);
        this.f = new HashMap();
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
