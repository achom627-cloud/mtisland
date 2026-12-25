package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class mj8 extends si8 {
    public final /* synthetic */ nh8 U;
    public final /* synthetic */ nj8 V;

    public mj8(nj8 nj8Var, nh8 nh8Var) {
        this.U = nh8Var;
        this.V = nj8Var;
    }

    @Override // defpackage.si8
    public final nh8 b() {
        return this.U;
    }

    @Override // defpackage.si8, defpackage.nh8
    public final void s(ph8 ph8Var) {
        gh5 gh5Var = this.V.b;
        ((xj8) gh5Var.W).zza();
        ((xn8) gh5Var.V).zza();
        this.U.s(new lj8(this, ph8Var));
    }
}
