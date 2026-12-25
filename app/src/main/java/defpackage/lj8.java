package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class lj8 extends ti8 {
    public final /* synthetic */ ph8 U;
    public final /* synthetic */ mj8 V;

    public lj8(mj8 mj8Var, ph8 ph8Var) {
        this.U = ph8Var;
        this.V = mj8Var;
    }

    @Override // defpackage.ti8
    public final ph8 a() {
        return this.U;
    }

    @Override // defpackage.ti8, defpackage.ph8
    public final void m(pe8 pe8Var, oh8 oh8Var, od8 od8Var) {
        gh5 gh5Var = this.V.V.b;
        if (pe8Var.f()) {
            ((xj8) gh5Var.X).zza();
        } else {
            ((xj8) gh5Var.Y).zza();
        }
        this.U.m(pe8Var, oh8Var, od8Var);
    }
}
