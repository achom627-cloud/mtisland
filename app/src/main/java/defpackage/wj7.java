package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.MetricAffectingSpan;
import android.text.style.ReplacementSpan;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class wj7 extends ReplacementSpan {
    public final vj7 V;
    public TextPaint Y;
    public final Paint.FontMetricsInt U = new Paint.FontMetricsInt();
    public short W = -1;
    public float X = 1.0f;

    public wj7(vj7 vj7Var) {
        bj9.e(vj7Var, "rasterizer cannot be null");
        this.V = vj7Var;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0046  */
    /* JADX WARN: Code duplicated, block: B:24:0x004a  */
    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        TextPaint textPaint = null;
        if (charSequence instanceof Spanned) {
            CharacterStyle[] characterStyleArr = (CharacterStyle[]) ((Spanned) charSequence).getSpans(i, i2, CharacterStyle.class);
            if (characterStyleArr.length != 0) {
                if (characterStyleArr.length != 1 || characterStyleArr[0] != this) {
                    TextPaint textPaint2 = this.Y;
                    if (textPaint2 == null) {
                        textPaint2 = new TextPaint();
                        this.Y = textPaint2;
                    }
                    textPaint = textPaint2;
                    textPaint.set(paint);
                    for (CharacterStyle characterStyle : characterStyleArr) {
                        if (!(characterStyle instanceof MetricAffectingSpan)) {
                            characterStyle.updateDrawState(textPaint);
                        }
                    }
                } else if (paint instanceof TextPaint) {
                    textPaint = (TextPaint) paint;
                }
            } else if (paint instanceof TextPaint) {
                textPaint = (TextPaint) paint;
            }
        } else if (paint instanceof TextPaint) {
            textPaint = (TextPaint) paint;
        }
        TextPaint textPaint3 = textPaint;
        if (textPaint3 != null && textPaint3.bgColor != 0) {
            int color = textPaint3.getColor();
            Paint.Style style = textPaint3.getStyle();
            textPaint3.setColor(textPaint3.bgColor);
            textPaint3.setStyle(Paint.Style.FILL);
            canvas.drawRect(f, i3, f + this.W, i5, textPaint3);
            textPaint3.setStyle(style);
            textPaint3.setColor(color);
        }
        iq2.a().getClass();
        float f2 = i4;
        Paint paint2 = textPaint3;
        if (textPaint3 == null) {
            paint2 = paint;
        }
        vj7 vj7Var = this.V;
        gh5 gh5Var = vj7Var.b;
        Typeface typeface = (Typeface) gh5Var.Y;
        Typeface typeface2 = paint2.getTypeface();
        paint2.setTypeface(typeface);
        canvas.drawText((char[]) gh5Var.W, vj7Var.a * 2, 2, f, f2, paint2);
        paint2.setTypeface(typeface2);
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        Paint.FontMetricsInt fontMetricsInt2 = this.U;
        paint.getFontMetricsInt(fontMetricsInt2);
        float fAbs = Math.abs(fontMetricsInt2.descent - fontMetricsInt2.ascent) * 1.0f;
        vj7 vj7Var = this.V;
        hr4 hr4VarB = vj7Var.b();
        int iA = hr4VarB.a(14);
        this.X = fAbs / (iA != 0 ? ((ByteBuffer) hr4VarB.X).getShort(iA + hr4VarB.U) : (short) 0);
        hr4 hr4VarB2 = vj7Var.b();
        int iA2 = hr4VarB2.a(14);
        if (iA2 != 0) {
            ((ByteBuffer) hr4VarB2.X).getShort(iA2 + hr4VarB2.U);
        }
        hr4 hr4VarB3 = vj7Var.b();
        int iA3 = hr4VarB3.a(12);
        short s = (short) ((iA3 != 0 ? ((ByteBuffer) hr4VarB3.X).getShort(iA3 + hr4VarB3.U) : (short) 0) * this.X);
        this.W = s;
        if (fontMetricsInt != null) {
            fontMetricsInt.ascent = fontMetricsInt2.ascent;
            fontMetricsInt.descent = fontMetricsInt2.descent;
            fontMetricsInt.top = fontMetricsInt2.top;
            fontMetricsInt.bottom = fontMetricsInt2.bottom;
        }
        return s;
    }
}
