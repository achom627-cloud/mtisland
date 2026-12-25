package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class si8 implements nh8 {
    @Override // defpackage.nh8
    public final boolean a() {
        return b().a();
    }

    public abstract nh8 b();

    @Override // defpackage.nh8
    public final void d() {
        b().d();
    }

    @Override // defpackage.nh8
    public final void f(ab8 ab8Var) {
        b().f(ab8Var);
    }

    @Override // defpackage.nh8
    public final void g() {
        b().g();
    }

    @Override // defpackage.nh8
    public final void h(qb8 qb8Var) {
        b().h(qb8Var);
    }

    @Override // defpackage.nh8
    public final void j(ob8 ob8Var) {
        b().j(ob8Var);
    }

    @Override // defpackage.nh8
    public final void k(int i) {
        b().k(i);
    }

    @Override // defpackage.nh8
    public final void l(int i) {
        b().l(i);
    }

    @Override // defpackage.nh8
    public final void o() {
        b().o();
    }

    @Override // defpackage.nh8
    public final void q(gb0 gb0Var) {
        b().q(gb0Var);
    }

    @Override // defpackage.nh8
    public final void r(gj8 gj8Var) {
        b().r(gj8Var);
    }

    @Override // defpackage.nh8
    public void s(ph8 ph8Var) {
        throw null;
    }

    @Override // defpackage.nh8
    public final void t(int i) {
        b().t(i);
    }

    public final String toString() {
        j30 j30VarC = wd5.c(this);
        j30VarC.i(b(), "delegate");
        return j30VarC.toString();
    }

    @Override // defpackage.nh8
    public final void v(pe8 pe8Var) {
        b().v(pe8Var);
    }
}
