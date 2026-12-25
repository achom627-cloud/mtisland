package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ik1 extends x1 {
    public final gr1 c;
    public n93 d;
    public o90 e;
    public dz6 f;
    public boolean g;

    public ik1(gr1 gr1Var, zr5 zr5Var) {
        super(zr5Var);
        this.c = gr1Var;
        this.d = new ai(2, 1, null);
    }

    @Override // defpackage.x1
    public final void l() {
        o90 o90Var = this.e;
        if (o90Var != null) {
            o90Var.j(new CancellationException("onBack cancelled"), true);
        }
        dz6 dz6Var = this.f;
        if (dz6Var != null) {
            dz6Var.m(null);
        }
        this.e = null;
        this.f = null;
        this.g = false;
    }

    @Override // defpackage.x1
    public final void m() {
        if (this.e != null && !this.g) {
            l();
        }
        rp1 rp1Var = null;
        if (this.e == null) {
            this.g = false;
            this.e = d58.a(-2, f90.U, null, 4);
            this.f = t7a.e(this.c, null, null, new ou0(this, rp1Var, 13), 3);
        }
        o90 o90Var = this.e;
        if (o90Var != null) {
            o90Var.h(null);
        }
        this.g = false;
    }

    @Override // defpackage.x1
    public final void n(dy dyVar) {
        o90 o90Var = this.e;
        if (o90Var != null) {
            o90Var.c(dyVar);
        }
    }

    @Override // defpackage.x1
    public final void o() {
        l();
        if (super.k()) {
            this.g = true;
            this.e = d58.a(-2, f90.U, null, 4);
            this.f = t7a.e(this.c, null, null, new ou0(this, (rp1) null, 13), 3);
        }
    }

    public final void s(boolean z) {
        dz6 dz6Var;
        if (!z && super.k() && (dz6Var = this.f) != null && !dz6Var.h()) {
            l();
        }
        ((gy) this.a).f(z);
        ((fy) this.b).f(z);
    }
}
