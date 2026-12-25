package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ya5 extends i15 {
    public final za5 d;
    public boolean e;

    public ya5(za5 za5Var, ab5 ab5Var) {
        boolean z = za5Var.b;
        this.a = ab5Var;
        this.b = z;
        this.d = za5Var;
        this.e = true;
    }

    @Override // defpackage.i15
    public final void a() {
        this.d.a();
    }

    @Override // defpackage.i15
    public final void b() {
        this.d.b();
    }

    @Override // defpackage.i15
    public final void c(g15 g15Var) {
        this.d.c(new dy(g15Var));
    }

    @Override // defpackage.i15
    public final void d(g15 g15Var) {
        g15Var.getClass();
        this.d.d(new dy(g15Var));
    }

    public final void g(boolean z) {
        this.e = z;
        f(z && this.d.b);
    }
}
