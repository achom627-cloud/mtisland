package defpackage;

import android.graphics.Color;
import android.graphics.Matrix;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class jk2 implements w00 {
    public final a10 a;
    public final a10 b;
    public final lf1 c;
    public final g13 d;
    public final g13 e;
    public final g13 f;
    public final g13 g;
    public Matrix h;

    public jk2(a10 a10Var, a10 a10Var2, kf1 kf1Var) {
        this.b = a10Var;
        this.a = a10Var2;
        z00 z00VarE = ((mj) kf1Var.V).e();
        this.c = (lf1) z00VarE;
        z00VarE.a(this);
        a10Var2.d(z00VarE);
        g13 g13VarE = ((nj) kf1Var.W).e();
        this.d = g13VarE;
        g13VarE.a(this);
        a10Var2.d(g13VarE);
        g13 g13VarE2 = ((nj) kf1Var.X).e();
        this.e = g13VarE2;
        g13VarE2.a(this);
        a10Var2.d(g13VarE2);
        g13 g13VarE3 = ((nj) kf1Var.Y).e();
        this.f = g13VarE3;
        g13VarE3.a(this);
        a10Var2.d(g13VarE3);
        g13 g13VarE4 = ((nj) kf1Var.Z).e();
        this.g = g13VarE4;
        g13VarE4.a(this);
        a10Var2.d(g13VarE4);
    }

    public final gk2 a(Matrix matrix, int i) {
        float fL = this.e.l() * 0.017453292f;
        float fFloatValue = ((Float) this.f.e()).floatValue();
        double d = fL;
        float fSin = ((float) Math.sin(d)) * fFloatValue;
        float fCos = ((float) Math.cos(d + 3.141592653589793d)) * fFloatValue;
        float fFloatValue2 = ((Float) this.g.e()).floatValue();
        int iIntValue = ((Integer) this.c.e()).intValue();
        int iArgb = Color.argb(Math.round((((Float) this.d.e()).floatValue() * i) / 255.0f), Color.red(iIntValue), Color.green(iIntValue), Color.blue(iIntValue));
        gk2 gk2Var = new gk2();
        gk2Var.a = fFloatValue2 * 0.33f;
        gk2Var.b = fSin;
        gk2Var.c = fCos;
        gk2Var.d = iArgb;
        gk2Var.e = null;
        gk2Var.c(matrix);
        if (this.h == null) {
            this.h = new Matrix();
        }
        this.a.w.e().invert(this.h);
        gk2Var.c(this.h);
        return gk2Var;
    }

    @Override // defpackage.w00
    public final void b() {
        this.b.b();
    }

    public final void c(p00 p00Var) {
        g13 g13Var = this.d;
        if (p00Var == null) {
            g13Var.j(null);
        } else {
            g13Var.j(new ik2(0, p00Var));
        }
    }
}
