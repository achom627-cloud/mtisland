package defpackage;

import android.graphics.Paint;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class g08 {
    public static final g08 a = new g08();

    public final long a(Paint paint) {
        int i = ef1.k;
        long colorLong = paint.getColorLong();
        long j = 63 & colorLong;
        return j < 16 ? colorLong : (colorLong & (-64)) | (j + 1);
    }

    public final void b(Paint paint, int i) {
        paint.setBlendMode(w1a.c(i));
    }

    public final void c(Paint paint, long j) {
        paint.setColor(x1a.i(j));
    }
}
