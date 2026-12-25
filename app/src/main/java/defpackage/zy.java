package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class zy extends ku4 implements kj2, l95, qk6 {
    public long i0;
    public mo6 j0;
    public long k0;
    public d64 l0;
    public c89 m0;
    public mo6 n0;
    public c89 o0;

    @Override // defpackage.l95
    public final void Q() {
        this.k0 = 9205357640488583168L;
        this.l0 = null;
        this.m0 = null;
        this.n0 = null;
        df9.h(this);
    }

    @Override // defpackage.kj2
    public final void T(w64 w64Var) {
        w64 w64Var2;
        c89 c89Var;
        cm0 cm0Var = w64Var.U;
        if (this.j0 != ej9.a) {
            w64Var2 = w64Var;
            if (ht6.a(cm0Var.d(), this.k0) && w64Var2.getLayoutDirection() == this.l0 && oz3.d(this.n0, this.j0)) {
                c89Var = this.m0;
                c89Var.getClass();
            } else {
                b79.a(this, new p3(13, this, w64Var2));
                c89Var = this.o0;
                this.o0 = null;
            }
            this.m0 = c89Var;
            this.k0 = cm0Var.d();
            this.l0 = w64Var2.getLayoutDirection();
            this.n0 = this.j0;
            c89Var.getClass();
            if (!ef1.d(this.i0, ef1.j)) {
                d89.c(w64Var2, c89Var, this.i0, 60);
            }
        } else if (ef1.d(this.i0, ef1.j)) {
            w64Var2 = w64Var;
        } else {
            w64Var2 = w64Var;
            lj2.x0(w64Var2, this.i0, 0L, 0L, 0.0f, null, 0, 126);
        }
        w64Var2.a();
    }

    @Override // defpackage.qk6
    public final boolean j() {
        return false;
    }

    @Override // defpackage.qk6
    public final void m0(zk6 zk6Var) {
        xk6.l(zk6Var, this.j0);
    }
}
