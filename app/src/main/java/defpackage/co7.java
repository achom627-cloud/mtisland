package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class co7 implements vq1 {
    public final co7 U;
    public final nz1 V;

    public co7(co7 co7Var, nz1 nz1Var) {
        this.U = co7Var;
        this.V = nz1Var;
    }

    @Override // defpackage.xq1
    public final /* bridge */ xq1 F(xq1 xq1Var) {
        return e69.h(this, xq1Var);
    }

    @Override // defpackage.xq1
    public final /* bridge */ vq1 Q(wq1 wq1Var) {
        return e69.f(this, wq1Var);
    }

    @Override // defpackage.xq1
    public final Object V(n93 n93Var, Object obj) {
        return n93Var.k(obj, this);
    }

    public final void a(nz1 nz1Var) {
        if (this.V == nz1Var) {
            ev2.r("Calling updateData inside updateData on the same DataStore instance is not supported\nsince updates made in the parent updateData call will not be visible to the nested\nupdateData call. See https://issuetracker.google.com/issues/241760537 for details.");
            return;
        }
        co7 co7Var = this.U;
        if (co7Var != null) {
            co7Var.a(nz1Var);
        }
    }

    @Override // defpackage.xq1
    public final /* bridge */ xq1 d0(wq1 wq1Var) {
        return e69.g(this, wq1Var);
    }

    @Override // defpackage.vq1
    public final wq1 getKey() {
        return lo8.d0;
    }
}
