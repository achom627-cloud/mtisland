package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class e37 extends qb2 implements oq5, x33, t43 {
    public x83 k0;
    public boolean l0;
    public final l67 m0;

    public e37(x83 x83Var) {
        this.k0 = x83Var;
        he heVar = new he(7, this);
        dq5 dq5Var = h67.a;
        l67 l67Var = new l67(null, null, null, heVar);
        X0(l67Var);
        this.m0 = l67Var;
    }

    @Override // defpackage.oq5
    public final void O(dq5 dq5Var, eq5 eq5Var, long j) {
        this.m0.O(dq5Var, eq5Var, j);
    }

    @Override // defpackage.x33
    public final void c0(x43 x43Var) {
        this.l0 = x43Var.b();
    }

    @Override // defpackage.oq5
    public final void n0() {
        this.m0.n0();
    }

    @Override // defpackage.oq5
    public final long u() {
        dc2 dc2Var = x99.h(this).s0;
        ys9.a.getClass();
        int i = eh7.b;
        return wd1.v(dc2Var.W(10.0f), dc2Var.W(40.0f), dc2Var.W(10.0f), dc2Var.W(40.0f));
    }
}
