package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.style.ReplacementSpan;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class wl5 extends ReplacementSpan {
    public Paint.FontMetricsInt U;
    public int V;
    public int W;
    public boolean X;

    public final Paint.FontMetricsInt a() {
        Paint.FontMetricsInt fontMetricsInt = this.U;
        if (fontMetricsInt != null) {
            return fontMetricsInt;
        }
        oz3.i("fontMetrics");
        throw null;
    }

    public final int b() {
        if (!this.X) {
            wv3.b("PlaceholderSpan is not laid out yet.");
        }
        return this.W;
    }

    public final int c() {
        if (!this.X) {
            wv3.b("PlaceholderSpan is not laid out yet.");
        }
        return this.V;
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        this.X = true;
        paint.getTextSize();
        this.U = paint.getFontMetricsInt();
        if (a().descent <= a().ascent) {
            wv3.a("Invalid fontMetrics: line height can not be negative.");
        }
        this.V = (int) Math.ceil(0.0d);
        this.W = (int) Math.ceil(0.0d);
        if (fontMetricsInt != null) {
            fontMetricsInt.ascent = a().ascent;
            fontMetricsInt.descent = a().descent;
            fontMetricsInt.leading = a().leading;
            if (fontMetricsInt.ascent > (-b())) {
                fontMetricsInt.ascent = -b();
            }
            fontMetricsInt.top = Math.min(a().top, fontMetricsInt.ascent);
            fontMetricsInt.bottom = Math.max(a().bottom, fontMetricsInt.descent);
        }
        return c();
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
    }
}
