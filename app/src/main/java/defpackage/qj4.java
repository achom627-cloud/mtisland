package defpackage;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class qj4 extends qu4 {
    public final cq0 b;
    public final ub7 c;
    public final tm9 d;

    public qj4(cq0 cq0Var, ub7 ub7Var, tm9 tm9Var) {
        this.b = cq0Var;
        this.c = ub7Var;
        this.d = tm9Var;
    }

    @Override // defpackage.qu4
    public final ku4 d() {
        return new sj4(this.b, this.c, this.d);
    }

    public final boolean equals(Object obj) {
        return this == obj;
    }

    @Override // defpackage.qu4
    public final void g(ku4 ku4Var) {
        sj4 sj4Var = (sj4) ku4Var;
        sj4Var.getClass();
        tm9 tm9Var = sj4Var.k0;
        View view = sj4Var.l0;
        dc2 dc2Var = sj4Var.m0;
        sj4Var.i0 = this.b;
        sj4Var.j0 = this.c;
        tm9 tm9Var2 = this.d;
        sj4Var.k0 = tm9Var2;
        View viewD = z99.d(sj4Var);
        dc2 dc2Var2 = x99.h(sj4Var).s0;
        if (sj4Var.n0 != null) {
            yk6 yk6Var = tj4.a;
            if (Float.isNaN(Float.NaN)) {
                Float.isNaN(Float.NaN);
            }
            if (!ch2.b(Float.NaN, Float.NaN) || !ch2.b(Float.NaN, Float.NaN) || !tm9Var2.equals(tm9Var) || !viewD.equals(view) || !oz3.d(dc2Var2, dc2Var)) {
                sj4Var.Y0();
            }
        }
        sj4Var.Z0();
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + kq5.g(kq5.d(Float.NaN, kq5.d(Float.NaN, uq1.c(kq5.g(kq5.d(Float.NaN, this.b.hashCode() * 961, 31), 31, true), 31, 9205357640488583168L), 31), 31), 31, true)) * 31);
    }
}
