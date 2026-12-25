package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class x15 extends dw6 {
    public final z83 e;
    public final dw6 f;

    public x15(long j, hw6 hw6Var, z83 z83Var, dw6 dw6Var) {
        super(j, hw6Var);
        this.e = z83Var;
        this.f = dw6Var;
        dw6Var.k();
    }

    @Override // defpackage.dw6
    public final void c() {
        dw6 dw6Var = this.f;
        if (this.c) {
            return;
        }
        if (this.b != dw6Var.g()) {
            a();
        }
        dw6Var.l();
        this.c = true;
        synchronized (iw6.c) {
            o();
        }
    }

    @Override // defpackage.dw6
    public final z83 e() {
        return this.e;
    }

    @Override // defpackage.dw6
    public final boolean f() {
        return true;
    }

    @Override // defpackage.dw6
    public final z83 i() {
        return null;
    }

    @Override // defpackage.dw6
    public final void k() {
        qs9.c();
        throw null;
    }

    @Override // defpackage.dw6
    public final void l() {
        qs9.c();
        throw null;
    }

    @Override // defpackage.dw6
    public final void n(zz6 zz6Var) {
        ri6 ri6Var = iw6.a;
        throw new IllegalStateException("Cannot modify a state object in a read-only snapshot");
    }

    @Override // defpackage.dw6
    public final dw6 u(z83 z83Var) {
        return new x15(this.b, this.a, iw6.k(z83Var, this.e, true), this.f);
    }

    @Override // defpackage.dw6
    public final void m() {
    }
}
