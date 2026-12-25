package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
final class d94 extends qu4 {
    public final x83 b;
    public final a94 c;
    public final vd5 d;
    public final boolean e;

    public d94(x83 x83Var, a94 a94Var, vd5 vd5Var, boolean z) {
        this.b = x83Var;
        this.c = a94Var;
        this.d = vd5Var;
        this.e = z;
    }

    @Override // defpackage.qu4
    public final ku4 d() {
        return new g94(this.b, this.c, this.d, this.e);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d94)) {
            return false;
        }
        d94 d94Var = (d94) obj;
        return this.b == d94Var.b && oz3.d(this.c, d94Var.c) && this.d == d94Var.d && this.e == d94Var.e;
    }

    @Override // defpackage.qu4
    public final void g(ku4 ku4Var) {
        g94 g94Var = (g94) ku4Var;
        g94Var.i0 = this.b;
        g94Var.j0 = this.c;
        vd5 vd5Var = g94Var.k0;
        vd5 vd5Var2 = this.d;
        if (vd5Var != vd5Var2) {
            g94Var.k0 = vd5Var2;
            o1a.c(g94Var);
        }
        boolean z = g94Var.l0;
        boolean z2 = this.e;
        if (z == z2) {
            return;
        }
        g94Var.l0 = z2;
        g94Var.X0();
        o1a.c(g94Var);
    }

    public final int hashCode() {
        return Boolean.hashCode(false) + kq5.g((this.d.hashCode() + ((this.c.hashCode() + (this.b.hashCode() * 31)) * 31)) * 31, 31, this.e);
    }
}
