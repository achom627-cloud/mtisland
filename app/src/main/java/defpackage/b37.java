package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PointF;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class b37 extends h10 {
    public final a10 q;
    public final String r;
    public final boolean s;
    public final lf1 t;
    public er7 u;

    /* JADX WARN: Illegal instructions before constructor call */
    public b37(ti4 ti4Var, a10 a10Var, np6 np6Var) {
        int iD = uq1.D(np6Var.g);
        Paint.Cap cap = iD != 0 ? iD != 1 ? Paint.Cap.SQUARE : Paint.Cap.ROUND : Paint.Cap.BUTT;
        int iD2 = uq1.D(np6Var.h);
        super(ti4Var, a10Var, cap, iD2 != 0 ? iD2 != 1 ? iD2 != 2 ? null : Paint.Join.BEVEL : Paint.Join.ROUND : Paint.Join.MITER, np6Var.i, np6Var.e, np6Var.f, np6Var.c, np6Var.b);
        this.q = a10Var;
        this.r = np6Var.a;
        this.s = np6Var.j;
        z00 z00VarE = np6Var.d.e();
        this.t = (lf1) z00VarE;
        z00VarE.a(this);
        a10Var.d(z00VarE);
    }

    @Override // defpackage.h10, defpackage.e44
    public final void f(p00 p00Var, Object obj) {
        super.f(p00Var, obj);
        PointF pointF = bj4.a;
        lf1 lf1Var = this.t;
        if (obj == 2) {
            lf1Var.j(p00Var);
            return;
        }
        if (obj == bj4.I) {
            er7 er7Var = this.u;
            a10 a10Var = this.q;
            if (er7Var != null) {
                a10Var.n(er7Var);
            }
            if (p00Var == null) {
                this.u = null;
                return;
            }
            er7 er7Var2 = new er7(p00Var, null);
            this.u = er7Var2;
            er7Var2.a(this);
            a10Var.d(lf1Var);
        }
    }

    @Override // defpackage.h10, defpackage.xj2
    public final void g(Canvas canvas, Matrix matrix, int i, gk2 gk2Var) {
        if (this.s) {
            return;
        }
        lf1 lf1Var = this.t;
        int iL = lf1Var.l(lf1Var.c.d(), lf1Var.c());
        n54 n54Var = this.i;
        n54Var.setColor(iL);
        er7 er7Var = this.u;
        if (er7Var != null) {
            n54Var.setColorFilter((ColorFilter) er7Var.e());
        }
        super.g(canvas, matrix, i, gk2Var);
    }

    @Override // defpackage.wn1
    public final String getName() {
        return this.r;
    }
}
