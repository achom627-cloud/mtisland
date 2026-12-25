package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class vt0 extends ku4 implements kj2 {
    public x83 i0;
    public long j0;
    public float k0;
    public x83 l0;
    public final Paint m0;

    public vt0(x83 x83Var, long j, float f, x83 x83Var2) {
        x83Var.getClass();
        this.i0 = x83Var;
        this.j0 = j;
        this.k0 = f;
        this.l0 = x83Var2;
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.STROKE);
        this.m0 = paint;
    }

    @Override // defpackage.kj2
    public final void T(w64 w64Var) {
        rs1 rs1Var = (rs1) this.i0.c();
        float fB = xu9.b(((Number) this.l0.c()).floatValue(), 0.0f, 1.0f);
        if (pt0.e(rs1Var) && ef1.e(this.j0) > 0.0f && fB > 0.0f) {
            float fC = w64Var.C(this.k0) * 2.0f * fB;
            Paint paint = this.m0;
            paint.setStrokeWidth(fC);
            paint.setColor(hw4.j(this.j0));
            zf zfVarA = rs1Var.a();
            if (!(zfVarA instanceof zf)) {
                b66.o("Unable to obtain android.graphics.Path");
                return;
            }
            Path path = zfVarA.a;
            Canvas canvasA = zb.a(w64Var.U.V.q());
            canvasA.save();
            canvasA.clipOutPath(path);
            canvasA.drawPath(path, paint);
            canvasA.restore();
        }
        w64Var.a();
    }
}
