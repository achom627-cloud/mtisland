package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class nc0 extends ku4 implements l95, w90, kj2 {
    public final oc0 i0;
    public boolean j0;
    public z83 k0;

    public nc0(oc0 oc0Var, z83 z83Var) {
        this.i0 = oc0Var;
        this.k0 = z83Var;
        oc0Var.U = this;
    }

    @Override // defpackage.ob2
    public final void E0() {
        X0();
    }

    @Override // defpackage.l95
    public final void Q() {
        X0();
    }

    @Override // defpackage.ku4
    public final void R0() {
        X0();
    }

    @Override // defpackage.kj2
    public final void T(w64 w64Var) {
        boolean z = this.j0;
        oc0 oc0Var = this.i0;
        if (!z) {
            oc0Var.V = null;
            b79.a(this, new p3(21, this, oc0Var));
            if (oc0Var.V == null) {
                throw uq1.f("DrawResult not defined, did you forget to call onDraw?");
            }
            this.j0 = true;
        }
        i36 i36Var = oc0Var.V;
        i36Var.getClass();
        ((z83) i36Var.V).n(w64Var);
    }

    public final void X0() {
        this.j0 = false;
        this.i0.V = null;
        df9.h(this);
    }

    @Override // defpackage.ob2, defpackage.oq5
    public final void a() {
        X0();
    }

    @Override // defpackage.w90
    public final dc2 b() {
        return x99.h(this).s0;
    }

    @Override // defpackage.w90
    public final long d() {
        return m6a.f(x99.f(this, 4).W);
    }

    @Override // defpackage.w90
    public final d64 getLayoutDirection() {
        return x99.h(this).t0;
    }

    @Override // defpackage.kj2
    public final void w0() {
        X0();
    }

    @Override // defpackage.ku4
    public final void Q0() {
    }
}
