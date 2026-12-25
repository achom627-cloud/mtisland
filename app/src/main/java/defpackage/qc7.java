package defpackage;

import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Build;
import android.os.Trace;
import android.text.BoringLayout;
import android.text.Layout;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class qc7 {
    public final TextPaint a;
    public final TextUtils.TruncateAt b;
    public final boolean c;
    public final boolean d;
    public vp e;
    public final Layout f;
    public final int g;
    public final int h;
    public final int i;
    public final float j;
    public final float k;
    public final boolean l;
    public final Paint.FontMetricsInt m;
    public final int n;
    public final cd4[] o;
    public final Rect p = new Rect();
    public kf1 q;

    /* JADX WARN: Code duplicated, block: B:57:0x012a  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v12 */
    /* JADX WARN: Type inference failed for: r15v18 */
    /* JADX WARN: Type inference failed for: r25v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v18, types: [android.graphics.Paint$FontMetricsInt] */
    /* JADX WARN: Type inference failed for: r6v24 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v38 */
    /* JADX WARN: Type inference failed for: r8v39 */
    public qc7(CharSequence charSequence, float f, TextPaint textPaint, int i, TextUtils.TruncateAt truncateAt, int i2, boolean z, int i3, int i4, int i5, int i6, int i7, int i8, i64 i64Var) throws Throwable {
        int i9;
        TextDirectionHeuristic textDirectionHeuristic;
        Layout layoutA;
        cd4[] cd4VarArr;
        int i10;
        int i11;
        int i12;
        Throwable th;
        char c;
        long j;
        int i13;
        int i14;
        long jA;
        ?? IsFallbackLineSpacingEnabled;
        long jA2;
        int i15;
        ?? r6;
        cd4 cd4Var;
        cd4 cd4Var2;
        int i16;
        this.a = textPaint;
        this.b = truncateAt;
        this.c = z;
        int length = charSequence.length();
        TextDirectionHeuristic textDirectionHeuristicB = uc7.b(i2);
        Layout.Alignment alignment = a97.a;
        Layout.Alignment alignment2 = i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 4 ? Layout.Alignment.ALIGN_NORMAL : a97.b : a97.a : Layout.Alignment.ALIGN_CENTER : Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL;
        boolean z2 = (charSequence instanceof Spanned) && ((Spanned) charSequence).nextSpanTransition(-1, length, w10.class) < length;
        Trace.beginSection("TextLayout:initLayout");
        try {
            BoringLayout.Metrics metricsA = i64Var.a();
            double d = f;
            int iCeil = (int) Math.ceil(d);
            if (metricsA == null || i64Var.c() > f || z2) {
                this.l = false;
                i9 = i3;
                textDirectionHeuristic = textDirectionHeuristicB;
                layoutA = s5a.a(charSequence, textPaint, iCeil, charSequence.length(), textDirectionHeuristic, alignment2, i9, truncateAt, (int) Math.ceil(d), i8, z, i4, i5, i6, i7);
            } else {
                this.l = true;
                if (iCeil < 0) {
                    wv3.a("negative width");
                }
                if (iCeil < 0) {
                    wv3.a("negative ellipsized width");
                }
                layoutA = Build.VERSION.SDK_INT >= 33 ? d2.g(charSequence, textPaint, iCeil, alignment2, metricsA, z, truncateAt, iCeil) : new BoringLayout(charSequence, textPaint, iCeil, alignment2, 1.0f, 0.0f, metricsA, z, truncateAt, iCeil);
                i9 = i3;
                textDirectionHeuristic = textDirectionHeuristicB;
            }
            this.f = layoutA;
            Trace.endSection();
            int iMin = Math.min(layoutA.getLineCount(), i9);
            this.g = iMin;
            int i17 = iMin - 1;
            this.d = iMin >= i9 && (layoutA.getEllipsisCount(i17) > 0 || layoutA.getLineEnd(i17) != charSequence.length());
            if (layoutA.getText() instanceof Spanned) {
                CharSequence text = layoutA.getText();
                text.getClass();
                if (j5a.f((Spanned) text, cd4.class) || layoutA.getText().length() <= 0) {
                    CharSequence text2 = layoutA.getText();
                    text2.getClass();
                    i10 = 0;
                    cd4VarArr = (cd4[]) ((Spanned) text2).getSpans(0, layoutA.getText().length(), cd4.class);
                } else {
                    cd4VarArr = null;
                    i10 = 0;
                }
            } else {
                cd4VarArr = null;
                i10 = 0;
            }
            this.o = cd4VarArr;
            if (cd4VarArr == null || (cd4Var2 = (cd4) bt.x(cd4VarArr)) == null) {
                i11 = 2;
                i12 = i10;
            } else {
                if (cd4Var2.W) {
                    i11 = 2;
                    i16 = cd4Var2.Z == 2 ? 1 : i16;
                    i12 = i16;
                } else {
                    i11 = 2;
                }
                i16 = i10;
                i12 = i16;
            }
            int i18 = (cd4VarArr == null || (cd4Var = (cd4) bt.x(cd4VarArr)) == null || !cd4Var.X || cd4Var.Z != i11) ? i10 : 1;
            if (i12 == 0 || i18 == 0) {
                long jA3 = uc7.b;
                if (z) {
                    th = null;
                    c = ' ';
                    j = 4294967295L;
                    i13 = 1;
                    i14 = 33;
                } else {
                    if (this.l) {
                        i14 = 33;
                        IsFallbackLineSpacingEnabled = Build.VERSION.SDK_INT >= 33 ? ((BoringLayout) layoutA).isFallbackLineSpacingEnabled() : i10;
                    } else {
                        i14 = 33;
                        IsFallbackLineSpacingEnabled = Build.VERSION.SDK_INT >= 33 ? ((StaticLayout) layoutA).isFallbackLineSpacingEnabled() : 1;
                    }
                    if (IsFallbackLineSpacingEnabled != 0) {
                        th = null;
                        c = ' ';
                        j = 4294967295L;
                        i13 = 1;
                    } else {
                        TextPaint paint = layoutA.getPaint();
                        CharSequence text3 = layoutA.getText();
                        th = null;
                        c = ' ';
                        Rect rectB = o89.b(paint, text3, layoutA.getLineStart(i10), layoutA.getLineEnd(i10));
                        int lineAscent = layoutA.getLineAscent(i10);
                        j = 4294967295L;
                        int i19 = rectB.top;
                        int topPadding = i19 < lineAscent ? lineAscent - i19 : layoutA.getTopPadding();
                        i13 = 1;
                        rectB = iMin != 1 ? o89.b(paint, text3, layoutA.getLineStart(i17), layoutA.getLineEnd(i17)) : rectB;
                        int lineDescent = layoutA.getLineDescent(i17);
                        int i20 = rectB.bottom;
                        int bottomPadding = i20 > lineDescent ? i20 - lineDescent : layoutA.getBottomPadding();
                        if (topPadding != 0 || bottomPadding != 0) {
                            jA3 = uc7.a(topPadding, bottomPadding);
                        }
                    }
                }
                jA = uc7.a(i12 != 0 ? i10 : (int) (jA3 >> c), i18 != 0 ? i10 : (int) (jA3 & j));
            } else {
                jA = uc7.b;
                th = null;
                c = ' ';
                j = 4294967295L;
                i13 = 1;
                i14 = 33;
            }
            if (cd4VarArr != null) {
                int length2 = cd4VarArr.length;
                int iMax = i10;
                int iMax2 = iMax;
                for (int i21 = iMax2; i21 < length2; i21++) {
                    cd4 cd4Var3 = cd4VarArr[i21];
                    int i22 = cd4Var3.e0;
                    iMax = i22 < 0 ? Math.max(iMax, Math.abs(i22)) : iMax;
                    int i23 = cd4Var3.f0;
                    if (i23 < 0) {
                        iMax2 = Math.max(iMax, Math.abs(i23));
                    }
                }
                jA2 = (iMax == 0 && iMax2 == 0) ? uc7.b : uc7.a(iMax, iMax2);
            } else {
                jA2 = uc7.b;
            }
            this.h = Math.max((int) (jA >> c), (int) (jA2 >> c));
            this.i = Math.max((int) (jA & j), (int) (jA2 & j));
            TextPaint textPaint2 = this.a;
            cd4[] cd4VarArr2 = this.o;
            int i24 = this.g - i13;
            Layout layout = this.f;
            if (layout.getLineStart(i24) != layout.getLineEnd(i24) || cd4VarArr2 == null || cd4VarArr2.length == 0) {
                i15 = i10;
                r6 = th;
            } else {
                SpannableString spannableString = new SpannableString("\u200b");
                if (cd4VarArr2.length == 0) {
                    b66.l("Array is empty.");
                    throw th;
                }
                cd4 cd4Var4 = cd4VarArr2[i10];
                spannableString.setSpan(new cd4(cd4Var4.U, spannableString.length(), (i24 == 0 || !cd4Var4.X) ? cd4Var4.X : i10, cd4Var4.X, cd4Var4.Y, cd4Var4.Z), i10, spannableString.length(), i14);
                i15 = i10;
                StaticLayout staticLayoutA = s5a.a(spannableString, textPaint2, Integer.MAX_VALUE, spannableString.length(), textDirectionHeuristic, b64.a, Integer.MAX_VALUE, null, Integer.MAX_VALUE, 0, this.c, 0, 0, 0, 0);
                Paint.FontMetricsInt fontMetricsInt = new Paint.FontMetricsInt();
                fontMetricsInt.ascent = staticLayoutA.getLineAscent(i15);
                fontMetricsInt.descent = staticLayoutA.getLineDescent(i15);
                fontMetricsInt.top = staticLayoutA.getLineTop(i15);
                fontMetricsInt.bottom = staticLayoutA.getLineBottom(i15);
                r6 = fontMetricsInt;
            }
            this.n = r6 != 0 ? ((Paint.FontMetricsInt) r6).bottom - ((int) h(i17)) : i15;
            this.m = r6;
            Layout layout2 = this.f;
            this.j = k5a.c(layout2, i17, layout2.getPaint());
            Layout layout3 = this.f;
            this.k = k5a.d(layout3, i17, layout3.getPaint());
        } catch (Throwable th2) {
            Trace.endSection();
            throw th2;
        }
    }

    public final int a() {
        boolean z = this.d;
        Layout layout = this.f;
        return (z ? layout.getLineBottom(this.g - 1) : layout.getHeight()) + this.h + this.i + this.n;
    }

    public final float b(int i) {
        if (i == this.g - 1) {
            return this.j + this.k;
        }
        return 0.0f;
    }

    public final kf1 c() {
        kf1 kf1Var = this.q;
        if (kf1Var != null) {
            return kf1Var;
        }
        kf1 kf1Var2 = new kf1(this.f);
        this.q = kf1Var2;
        return kf1Var2;
    }

    public final float d(int i) {
        Paint.FontMetricsInt fontMetricsInt;
        return this.h + ((i != this.g + (-1) || (fontMetricsInt = this.m) == null) ? this.f.getLineBaseline(i) : i(i) - fontMetricsInt.ascent);
    }

    public final float e(int i) {
        Paint.FontMetricsInt fontMetricsInt;
        int i2 = this.g;
        int i3 = i2 - 1;
        Layout layout = this.f;
        if (i != i3 || (fontMetricsInt = this.m) == null) {
            return this.h + layout.getLineBottom(i) + (i == i2 + (-1) ? this.i : 0);
        }
        return layout.getLineBottom(i - 1) + fontMetricsInt.bottom;
    }

    public final int f(int i) {
        ThreadLocal threadLocal = uc7.a;
        Layout layout = this.f;
        return (layout.getEllipsisCount(i) <= 0 || this.b != TextUtils.TruncateAt.END) ? layout.getLineEnd(i) : layout.getText().length();
    }

    public final int g(int i) {
        int i2 = this.g;
        if (i2 <= 0) {
            return 0;
        }
        int lineForOffset = this.f.getLineForOffset(i);
        int i3 = i2 - 1;
        return lineForOffset > i3 ? i3 : lineForOffset;
    }

    public final float h(int i) {
        return e(i) - i(i);
    }

    public final float i(int i) {
        return this.f.getLineTop(i) + (i == 0 ? 0 : this.h);
    }

    public final float j(int i, boolean z) {
        return b(g(i)) + c().C(i, true, z);
    }

    public final float k(int i, boolean z) {
        return b(g(i)) + c().C(i, false, z);
    }

    public final vp l() {
        vp vpVar = this.e;
        if (vpVar != null) {
            return vpVar;
        }
        Layout layout = this.f;
        vp vpVar2 = new vp(layout.getText(), layout.getText().length(), this.a.getTextLocale());
        this.e = vpVar2;
        return vpVar2;
    }
}
