package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Region;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class yb implements am0 {
    public Canvas a = zb.a;
    public Rect b;
    public Rect c;

    @Override // defpackage.am0
    public final void a(float f, float f2) {
        this.a.scale(f, f2);
    }

    @Override // defpackage.am0
    public final void b(float f) {
        this.a.rotate(f);
    }

    @Override // defpackage.am0
    public final void c(float f, long j, sf sfVar) {
        this.a.drawCircle(Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L)), f, (Paint) sfVar.c);
    }

    @Override // defpackage.am0
    public final void d(zf zfVar, int i) {
        Canvas canvas = this.a;
        if (zfVar instanceof zf) {
            canvas.clipPath(zfVar.a, i == 0 ? Region.Op.DIFFERENCE : Region.Op.INTERSECT);
        } else {
            b66.o("Unable to obtain android.graphics.Path");
        }
    }

    @Override // defpackage.am0
    public final void e(ye yeVar, long j, long j2, long j3, sf sfVar) {
        if (this.b == null) {
            this.b = new Rect();
            this.c = new Rect();
        }
        Canvas canvas = this.a;
        Bitmap bitmapA = g2a.a(yeVar);
        Rect rect = this.b;
        rect.getClass();
        int i = (int) (j >> 32);
        rect.left = i;
        int i2 = (int) (j & 4294967295L);
        rect.top = i2;
        rect.right = i + ((int) (j2 >> 32));
        rect.bottom = i2 + ((int) (j2 & 4294967295L));
        Rect rect2 = this.c;
        rect2.getClass();
        rect2.left = 0;
        rect2.top = 0;
        rect2.right = (int) (j3 >> 32);
        rect2.bottom = (int) (j3 & 4294967295L);
        canvas.drawBitmap(bitmapA, rect, rect2, (Paint) sfVar.c);
    }

    @Override // defpackage.am0
    public final void f(float f, float f2, float f3, float f4, int i) {
        this.a.clipRect(f, f2, f3, f4, i == 0 ? Region.Op.DIFFERENCE : Region.Op.INTERSECT);
    }

    @Override // defpackage.am0
    public final void g(float f, float f2) {
        this.a.translate(f, f2);
    }

    @Override // defpackage.am0
    public final void h(ye yeVar, long j, sf sfVar) {
        this.a.drawBitmap(g2a.a(yeVar), Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L)), (Paint) sfVar.c);
    }

    @Override // defpackage.am0
    public final void i(zf zfVar, sf sfVar) {
        Canvas canvas = this.a;
        if (zfVar instanceof zf) {
            canvas.drawPath(zfVar.a, j2a.c(sfVar));
        } else {
            b66.o("Unable to obtain android.graphics.Path");
        }
    }

    @Override // defpackage.am0
    public final void j() {
        this.a.restore();
    }

    @Override // defpackage.am0
    public final void k(float f, float f2, float f3, float f4, float f5, float f6, sf sfVar) {
        this.a.drawRoundRect(f, f2, f3, f4, f5, f6, (Paint) sfVar.c);
    }

    @Override // defpackage.am0
    public final void m() {
        this.a.save();
    }

    @Override // defpackage.am0
    public final void n(long j, long j2, sf sfVar) {
        this.a.drawLine(Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L)), Float.intBitsToFloat((int) (j2 >> 32)), Float.intBitsToFloat((int) (j2 & 4294967295L)), (Paint) sfVar.c);
    }

    @Override // defpackage.am0
    public final void o() {
        this.a.disableZ();
    }

    @Override // defpackage.am0
    public final void p(x16 x16Var, sf sfVar) {
        this.a.saveLayer(x16Var.a, x16Var.b, x16Var.c, x16Var.d, j2a.c(sfVar), 31);
    }

    @Override // defpackage.am0
    public final void q(float f, float f2, float f3, float f4, sf sfVar) {
        this.a.drawRect(f, f2, f3, f4, j2a.c(sfVar));
    }

    @Override // defpackage.am0
    public final void r(float[] fArr) {
        if (s58.d(fArr)) {
            return;
        }
        Matrix matrix = new Matrix();
        h2a.c(matrix, fArr);
        this.a.concat(matrix);
    }

    @Override // defpackage.am0
    public final void s() {
        this.a.enableZ();
    }

    @Override // defpackage.am0
    public final void t(float f, float f2, float f3, float f4, float f5, float f6, sf sfVar) {
        this.a.drawArc(f, f2, f3, f4, f5, f6, false, (Paint) sfVar.c);
    }
}
