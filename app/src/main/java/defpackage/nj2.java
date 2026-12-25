package defpackage;

import android.graphics.Paint;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class nj2 extends CharacterStyle implements UpdateAppearance {
    public final mj2 U;

    public nj2(mj2 mj2Var) {
        this.U = mj2Var;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        Paint.Join join;
        Paint.Cap cap;
        if (textPaint != null) {
            vz2 vz2Var = vz2.a;
            mj2 mj2Var = this.U;
            if (oz3.d(mj2Var, vz2Var)) {
                textPaint.setStyle(Paint.Style.FILL);
                return;
            }
            if (!(mj2Var instanceof a37)) {
                ev2.m();
                return;
            }
            textPaint.setStyle(Paint.Style.STROKE);
            a37 a37Var = (a37) mj2Var;
            textPaint.setStrokeWidth(a37Var.a);
            textPaint.setStrokeMiter(a37Var.b);
            int i = a37Var.d;
            if (i == 0) {
                join = Paint.Join.MITER;
            } else if (i == 1) {
                join = Paint.Join.ROUND;
            } else {
                join = i == 2 ? Paint.Join.BEVEL : Paint.Join.MITER;
            }
            textPaint.setStrokeJoin(join);
            int i2 = a37Var.c;
            if (i2 == 0) {
                cap = Paint.Cap.BUTT;
            } else if (i2 == 1) {
                cap = Paint.Cap.ROUND;
            } else {
                cap = i2 == 2 ? Paint.Cap.SQUARE : Paint.Cap.BUTT;
            }
            textPaint.setStrokeCap(cap);
            textPaint.setPathEffect(null);
        }
    }
}
