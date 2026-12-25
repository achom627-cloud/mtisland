package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class zx0 extends ku4 implements kj2 {
    public x83 i0;
    public long j0;
    public final Paint k0;
    public final Paint l0;
    public final RectF m0;
    public float n0;
    public float o0;
    public int p0;

    public zx0(long j, x83 x83Var) {
        x83Var.getClass();
        this.i0 = x83Var;
        this.j0 = j;
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
        this.k0 = paint;
        Paint paint2 = new Paint();
        paint2.setAntiAlias(true);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        this.l0 = paint2;
        this.m0 = new RectF();
        this.n0 = -1.0f;
        this.o0 = Float.NaN;
    }

    @Override // defpackage.kj2
    public final void T(w64 w64Var) {
        rs1 rs1Var = (rs1) this.i0.c();
        float fC = w64Var.C(rs1Var.g);
        float fE = ef1.e(this.j0) * 1.0f;
        if (pt0.e(rs1Var) && fC > 0.5f && fE > 0.005f) {
            float fC2 = w64Var.C(0.0f);
            int iJ = hw4.j(ef1.b(fE, this.j0));
            float f = this.n0;
            Paint paint = this.k0;
            if (fC != f || fC2 != this.o0 || iJ != this.p0) {
                this.n0 = fC;
                this.o0 = fC2;
                this.p0 = iJ;
                paint.setColor(iJ);
                paint.setShadowLayer(fC, 0.0f, fC2, iJ);
            }
            zf zfVarA = rs1Var.a();
            if (!(zfVarA instanceof zf)) {
                b66.o("Unable to obtain android.graphics.Path");
                return;
            }
            Path path = zfVarA.a;
            Canvas canvasA = zb.a(w64Var.U.V.q());
            x16 x16VarA = pt0.a(rs1Var);
            float fAbs = Math.abs(fC2) + (fC * 2.0f);
            float f2 = x16VarA.a - fAbs;
            float f3 = x16VarA.b - fAbs;
            float f4 = x16VarA.c + fAbs;
            float f5 = x16VarA.d + fAbs;
            RectF rectF = this.m0;
            rectF.set(f2, f3, f4, f5);
            int iSaveLayer = canvasA.saveLayer(rectF, null);
            canvasA.drawPath(path, paint);
            canvasA.drawPath(path, this.l0);
            canvasA.restoreToCount(iSaveLayer);
        }
        w64Var.a();
    }
}
