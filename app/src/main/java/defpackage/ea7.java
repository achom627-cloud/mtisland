package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
final class ea7 extends qu4 {
    public final e26 b;
    public final of0 c;
    public final mb7 d;
    public final gq1 e;

    public ea7(e26 e26Var, of0 of0Var, mb7 mb7Var, gq1 gq1Var) {
        this.b = e26Var;
        this.c = of0Var;
        this.d = mb7Var;
        this.e = gq1Var;
    }

    @Override // defpackage.qu4
    public final ku4 d() {
        return new fa7(this.b, this.c, this.d, this.e);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ea7)) {
            return false;
        }
        ea7 ea7Var = (ea7) obj;
        return this.b == ea7Var.b && this.c == ea7Var.c && this.d == ea7Var.d && this.e == ea7Var.e;
    }

    @Override // defpackage.qu4
    public final void g(ku4 ku4Var) {
        fa7 fa7Var = (fa7) ku4Var;
        fa7Var.k0.V = null;
        e26 e26Var = this.b;
        fa7Var.k0 = e26Var;
        e26Var.V = fa7Var;
        e26Var.W = fa7Var.h0 ? lg7.W : lg7.V;
        fa7Var.l0 = this.c;
        fa7Var.m0 = this.d;
        fa7Var.n0 = this.e;
    }

    public final int hashCode() {
        return this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + (this.b.hashCode() * 31)) * 31)) * 31);
    }
}
