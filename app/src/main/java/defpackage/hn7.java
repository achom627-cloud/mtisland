package defpackage;

import android.text.PrecomputedText;
import android.text.Spannable;
import android.text.SpannableString;
import java.util.stream.IntStream;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class hn7 implements Spannable {
    public boolean U = false;
    public Spannable V;

    public hn7(Spannable spannable) {
        this.V = spannable;
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i) {
        return this.V.charAt(i);
    }

    @Override // java.lang.CharSequence
    public final IntStream chars() {
        return this.V.chars();
    }

    @Override // java.lang.CharSequence
    public final IntStream codePoints() {
        return this.V.codePoints();
    }

    @Override // android.text.Spanned
    public final int getSpanEnd(Object obj) {
        return this.V.getSpanEnd(obj);
    }

    @Override // android.text.Spanned
    public final int getSpanFlags(Object obj) {
        return this.V.getSpanFlags(obj);
    }

    @Override // android.text.Spanned
    public final int getSpanStart(Object obj) {
        return this.V.getSpanStart(obj);
    }

    @Override // android.text.Spanned
    public final Object[] getSpans(int i, int i2, Class cls) {
        return this.V.getSpans(i, i2, cls);
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.V.length();
    }

    @Override // android.text.Spanned
    public final int nextSpanTransition(int i, int i2, Class cls) {
        return this.V.nextSpanTransition(i, i2, cls);
    }

    @Override // android.text.Spannable
    public final void removeSpan(Object obj) {
        Spannable spannable = this.V;
        if (!this.U && (spannable instanceof PrecomputedText)) {
            this.V = new SpannableString(spannable);
        }
        this.U = true;
        this.V.removeSpan(obj);
    }

    @Override // android.text.Spannable
    public final void setSpan(Object obj, int i, int i2, int i3) {
        Spannable spannable = this.V;
        if (!this.U && (spannable instanceof PrecomputedText)) {
            this.V = new SpannableString(spannable);
        }
        this.U = true;
        this.V.setSpan(obj, i, i2, i3);
    }

    @Override // java.lang.CharSequence
    public final CharSequence subSequence(int i, int i2) {
        return this.V.subSequence(i, i2);
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        return this.V.toString();
    }
}
