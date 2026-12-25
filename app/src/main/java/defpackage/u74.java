package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
final class u74 extends qu4 {
    public final y74 b;
    public final d80 c;
    public final vd5 d;

    public u74(y74 y74Var, d80 d80Var, vd5 vd5Var) {
        this.b = y74Var;
        this.c = d80Var;
        this.d = vd5Var;
    }

    @Override // defpackage.qu4
    public final ku4 d() {
        x74 x74Var = new x74();
        x74Var.i0 = this.b;
        x74Var.j0 = this.c;
        x74Var.k0 = this.d;
        return x74Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u74)) {
            return false;
        }
        u74 u74Var = (u74) obj;
        return oz3.d(this.b, u74Var.b) && oz3.d(this.c, u74Var.c) && this.d == u74Var.d;
    }

    @Override // defpackage.qu4
    public final void g(ku4 ku4Var) {
        x74 x74Var = (x74) ku4Var;
        x74Var.i0 = this.b;
        x74Var.j0 = this.c;
        x74Var.k0 = this.d;
    }

    public final int hashCode() {
        return this.d.hashCode() + kq5.g((this.c.hashCode() + (this.b.hashCode() * 31)) * 31, 31, false);
    }
}
