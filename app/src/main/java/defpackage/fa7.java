package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class fa7 extends qb2 implements kl1, q97 {
    public e26 k0;
    public of0 l0;
    public mb7 m0;
    public gq1 n0;
    public dz6 o0;
    public final mc2 p0 = a5a.e(new fa5(28, this));
    public x16 q0 = x16.e;

    public fa7(e26 e26Var, of0 of0Var, mb7 mb7Var, gq1 gq1Var) {
        this.k0 = e26Var;
        this.l0 = of0Var;
        this.m0 = mb7Var;
        this.n0 = gq1Var;
    }

    @Override // defpackage.q97
    public final p97 B0() {
        return (p97) this.p0.getValue();
    }

    @Override // defpackage.ku4
    public final void P0() {
        e26 e26Var = this.k0;
        e26Var.W = lg7.W;
        e26Var.V = this;
    }

    @Override // defpackage.ku4
    public final void Q0() {
        e26 e26Var = this.k0;
        e26Var.W = lg7.V;
        e26Var.V = null;
    }

    @Override // defpackage.q97
    public final long i(c64 c64Var) {
        return p(c64Var).e();
    }

    @Override // defpackage.q97
    public final x16 p(c64 c64Var) {
        if (!this.h0) {
            return this.q0;
        }
        x16 x16Var = (x16) this.n0.n(c64Var);
        if (x16Var == null) {
            return this.q0;
        }
        this.q0 = x16Var;
        return x16Var;
    }
}
