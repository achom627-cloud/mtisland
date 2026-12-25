package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class sa6 implements cc4, AutoCloseable {
    public final String U;
    public final ra6 V;
    public boolean W;

    public sa6(String str, ra6 ra6Var) {
        this.U = str;
        this.V = ra6Var;
    }

    public final void g(ic4 ic4Var, e26 e26Var) {
        e26Var.getClass();
        ic4Var.getClass();
        if (this.W) {
            ev2.r("Already attached to lifecycleOwner");
            return;
        }
        this.W = true;
        ic4Var.a(this);
        e26Var.s(this.U, (pi1) this.V.b.Z);
    }

    @Override // defpackage.cc4
    public final void r(fc4 fc4Var, rb4 rb4Var) {
        if (rb4Var == rb4.ON_DESTROY) {
            this.W = false;
            fc4Var.i().f(this);
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
    }
}
