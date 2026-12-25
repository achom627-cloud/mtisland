package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class gn8 extends ce8 {
    public final ce8 b;
    public final dh8 c;

    public gn8(ce8 ce8Var, dh8 dh8Var) {
        this.b = ce8Var;
        this.c = dh8Var;
    }

    @Override // defpackage.ce8
    public final String a() {
        return this.b.a();
    }

    @Override // defpackage.ce8
    public final void b(yd8 yd8Var) {
        this.b.b(new fn8(this, yd8Var));
    }

    @Override // defpackage.ce8
    public final void c() {
        this.b.c();
        dh8 dh8Var = this.c;
        we8 we8Var = dh8Var.b;
        we8Var.c();
        we8Var.b(new rc(20, dh8Var));
        we8Var.a();
    }

    @Override // defpackage.ce8
    public final void d() {
        this.b.d();
    }

    public final String toString() {
        j30 j30VarC = wd5.c(this);
        j30VarC.i(this.b, "delegate");
        return j30VarC.toString();
    }
}
