package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ii7 extends my4 {
    public final my4 o;
    public final boolean p;
    public final boolean q;
    public z83 r;
    public z83 s;
    public final long t;

    /* JADX WARN: Illegal instructions before constructor call */
    public ii7(my4 my4Var, z83 z83Var, z83 z83Var2, boolean z, boolean z2) {
        z83 z83VarI;
        z83 z83VarE;
        ri6 ri6Var = iw6.a;
        super(0L, hw6.Y, iw6.k(z83Var, (my4Var == null || (z83VarE = my4Var.e()) == null) ? iw6.j.e : z83VarE, z), iw6.l(z83Var2, (my4Var == null || (z83VarI = my4Var.i()) == null) ? iw6.j.f : z83VarI));
        this.o = my4Var;
        this.p = z;
        this.q = z2;
        this.r = this.e;
        this.s = this.f;
        this.t = raa.a();
    }

    @Override // defpackage.my4
    public final void B(iy4 iy4Var) {
        qs9.c();
        throw null;
    }

    @Override // defpackage.my4
    public final my4 C(z83 z83Var, z83 z83Var2) {
        z83 z83VarK = iw6.k(z83Var, this.r, true);
        z83 z83VarL = iw6.l(z83Var2, this.s);
        return !this.p ? new ii7(D().C(null, z83VarL), z83VarK, z83VarL, false, true) : D().C(z83VarK, z83VarL);
    }

    public final my4 D() {
        my4 my4Var = this.o;
        return my4Var == null ? iw6.j : my4Var;
    }

    @Override // defpackage.my4, defpackage.dw6
    public final void c() {
        my4 my4Var;
        this.c = true;
        if (!this.q || (my4Var = this.o) == null) {
            return;
        }
        my4Var.c();
    }

    @Override // defpackage.dw6
    public final hw6 d() {
        return D().d();
    }

    @Override // defpackage.my4, defpackage.dw6
    public final z83 e() {
        return this.r;
    }

    @Override // defpackage.my4, defpackage.dw6
    public final boolean f() {
        return D().f();
    }

    @Override // defpackage.dw6
    public final long g() {
        return D().g();
    }

    @Override // defpackage.my4, defpackage.dw6
    public final int h() {
        return D().h();
    }

    @Override // defpackage.my4, defpackage.dw6
    public final z83 i() {
        return this.s;
    }

    @Override // defpackage.my4, defpackage.dw6
    public final void k() {
        qs9.c();
        throw null;
    }

    @Override // defpackage.my4, defpackage.dw6
    public final void l() {
        qs9.c();
        throw null;
    }

    @Override // defpackage.my4, defpackage.dw6
    public final void m() {
        D().m();
    }

    @Override // defpackage.my4, defpackage.dw6
    public final void n(zz6 zz6Var) {
        D().n(zz6Var);
    }

    @Override // defpackage.dw6
    public final void r(hw6 hw6Var) {
        qs9.c();
        throw null;
    }

    @Override // defpackage.dw6
    public final void s(long j) {
        qs9.c();
        throw null;
    }

    @Override // defpackage.my4, defpackage.dw6
    public final void t(int i) {
        D().t(i);
    }

    @Override // defpackage.my4, defpackage.dw6
    public final dw6 u(z83 z83Var) {
        z83 z83VarK = iw6.k(z83Var, this.r, true);
        return !this.p ? iw6.g(D().u(null), z83VarK, true) : D().u(z83VarK);
    }

    @Override // defpackage.my4
    public final y4a w() {
        return D().w();
    }

    @Override // defpackage.my4
    public final iy4 x() {
        return D().x();
    }

    @Override // defpackage.my4
    /* JADX INFO: renamed from: y */
    public final z83 e() {
        return this.r;
    }
}
