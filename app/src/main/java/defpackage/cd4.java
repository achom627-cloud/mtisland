package defpackage;

import android.graphics.Paint;
import android.text.style.LineHeightSpan;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class cd4 implements LineHeightSpan {
    public final float U;
    public final int V;
    public final boolean W;
    public final boolean X;
    public final float Y;
    public final int Z;
    public int a0 = Integer.MIN_VALUE;
    public int b0 = Integer.MIN_VALUE;
    public int c0 = Integer.MIN_VALUE;
    public int d0 = Integer.MIN_VALUE;
    public int e0;
    public int f0;

    public cd4(float f, int i, boolean z, boolean z2, float f2, int i2) {
        this.U = f;
        this.V = i;
        this.W = z;
        this.X = z2;
        this.Y = f2;
        this.Z = i2;
        if ((0.0f > f2 || f2 > 1.0f) && f2 != -1.0f) {
            wv3.b("topRatio should be in [0..1] range or -1");
        }
    }

    @Override // android.text.style.LineHeightSpan
    public final void chooseHeight(CharSequence charSequence, int i, int i2, int i3, int i4, Paint.FontMetricsInt fontMetricsInt) {
        double dCeil;
        int i5 = fontMetricsInt.descent;
        int i6 = fontMetricsInt.ascent;
        if (i5 - i6 <= 0) {
            return;
        }
        boolean z = i == 0;
        boolean z2 = i2 == this.V;
        int i7 = this.Z;
        boolean z3 = this.X;
        boolean z4 = this.W;
        if (z && z2 && z4 && z3 && i7 != 2) {
            return;
        }
        if (this.a0 == Integer.MIN_VALUE) {
            int i8 = i5 - i6;
            int iCeil = (int) Math.ceil(this.U);
            int i9 = iCeil - i8;
            if (i7 != 1 || i9 > 0) {
                float fAbs = this.Y;
                if (fAbs == -1.0f) {
                    fAbs = Math.abs(fontMetricsInt.ascent) / (fontMetricsInt.descent - fontMetricsInt.ascent);
                }
                if (i9 <= 0) {
                    dCeil = Math.ceil(i9 * fAbs);
                } else {
                    dCeil = Math.ceil((1.0f - fAbs) * i9);
                }
                int i10 = (int) dCeil;
                int i11 = fontMetricsInt.descent;
                int i12 = i10 + i11;
                this.c0 = i12;
                int i13 = i12 - iCeil;
                this.b0 = i13;
                if (i7 == 0 || i9 >= 0) {
                    if (z4) {
                        i13 = fontMetricsInt.ascent;
                    }
                    this.a0 = i13;
                    if (z3) {
                        i12 = i11;
                    }
                    this.d0 = i12;
                    this.e0 = fontMetricsInt.ascent - i13;
                    this.f0 = i12 - i11;
                } else if (i7 == 2) {
                    int i14 = fontMetricsInt.ascent;
                    this.a0 = z4 ? Math.max(i14, i13) : Math.min(i14, i13);
                    int i15 = fontMetricsInt.descent;
                    int i16 = this.c0;
                    this.d0 = z3 ? Math.min(i15, i16) : Math.max(i15, i16);
                    this.e0 = 0;
                    this.f0 = 0;
                }
            } else {
                int i17 = fontMetricsInt.ascent;
                this.b0 = i17;
                int i18 = fontMetricsInt.descent;
                this.c0 = i18;
                this.a0 = i17;
                this.d0 = i18;
                this.e0 = 0;
                this.f0 = 0;
            }
        }
        fontMetricsInt.ascent = z ? this.a0 : this.b0;
        fontMetricsInt.descent = z2 ? this.d0 : this.c0;
    }
}
