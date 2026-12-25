package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class wb1 extends qu4 implements ok6 {
    public final z83 b;

    public wb1(z83 z83Var) {
        this.b = z83Var;
    }

    @Override // defpackage.qu4
    public final ku4 d() {
        return new yp1(false, true, this.b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof wb1) {
            return this.b == ((wb1) obj).b;
        }
        return false;
    }

    @Override // defpackage.ok6
    public final nk6 f() {
        nk6 nk6Var = new nk6();
        nk6Var.W = false;
        nk6Var.X = true;
        this.b.n(nk6Var);
        return nk6Var;
    }

    @Override // defpackage.qu4
    public final void g(ku4 ku4Var) {
        ((yp1) ku4Var).k0 = this.b;
    }

    public final int hashCode() {
        return this.b.hashCode();
    }
}
