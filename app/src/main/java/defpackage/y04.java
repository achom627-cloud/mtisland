package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class y04 extends w04 {
    public final f14 b0;
    public final z04 c0;
    public final ra1 d0;
    public final Object e0;

    public y04(f14 f14Var, z04 z04Var, ra1 ra1Var, Object obj) {
        this.b0 = f14Var;
        this.c0 = z04Var;
        this.d0 = ra1Var;
        this.e0 = obj;
    }

    @Override // defpackage.w04
    public final boolean r() {
        return false;
    }

    @Override // defpackage.w04
    public final void s(Throwable th) {
        ra1 ra1Var = this.d0;
        ra1 ra1VarI0 = f14.i0(ra1Var);
        f14 f14Var = this.b0;
        z04 z04Var = this.c0;
        Object obj = this.e0;
        if (ra1VarI0 == null || !f14Var.x0(z04Var, ra1VarI0, obj)) {
            z04Var.U.c(new qd4(2), 2);
            ra1 ra1VarI1 = f14.i0(ra1Var);
            if (ra1VarI1 == null || !f14Var.x0(z04Var, ra1VarI1, obj)) {
                f14Var.d(f14Var.J(z04Var, obj));
            }
        }
    }
}
