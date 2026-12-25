package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ji7 extends dw6 {
    public final dw6 e;
    public final boolean f;
    public final boolean g;
    public z83 h;
    public final long i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ji7(dw6 dw6Var, z83 z83Var, boolean z, boolean z2) {
        z83 z83VarE;
        super(0L, hw6.Y);
        ri6 ri6Var = iw6.a;
        this.e = dw6Var;
        this.f = z;
        this.g = z2;
        this.h = iw6.k(z83Var, (dw6Var == null || (z83VarE = dw6Var.e()) == null) ? iw6.j.e : z83VarE, z);
        this.i = raa.a();
    }

    @Override // defpackage.dw6
    public final void c() {
        dw6 dw6Var;
        this.c = true;
        if (!this.g || (dw6Var = this.e) == null) {
            return;
        }
        dw6Var.c();
    }

    @Override // defpackage.dw6
    public final hw6 d() {
        return v().d();
    }

    @Override // defpackage.dw6
    public final z83 e() {
        return this.h;
    }

    @Override // defpackage.dw6
    public final boolean f() {
        return v().f();
    }

    @Override // defpackage.dw6
    public final long g() {
        return v().g();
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
    public final void m() {
        v().m();
    }

    @Override // defpackage.dw6
    public final void n(zz6 zz6Var) {
        v().n(zz6Var);
    }

    @Override // defpackage.dw6
    public final dw6 u(z83 z83Var) {
        z83 z83VarK = iw6.k(z83Var, this.h, true);
        return !this.f ? iw6.g(v().u(null), z83VarK, true) : v().u(z83VarK);
    }

    public final dw6 v() {
        dw6 dw6Var = this.e;
        return dw6Var == null ? iw6.j : dw6Var;
    }
}
