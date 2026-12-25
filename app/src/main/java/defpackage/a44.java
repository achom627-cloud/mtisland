package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
final class a44 extends qu4 {
    public final z83 b;
    public final z83 c;

    public a44(z83 z83Var, z83 z83Var2) {
        this.b = z83Var;
        this.c = z83Var2;
    }

    @Override // defpackage.qu4
    public final ku4 d() {
        c44 c44Var = new c44();
        c44Var.i0 = this.b;
        c44Var.j0 = this.c;
        return c44Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a44)) {
            return false;
        }
        a44 a44Var = (a44) obj;
        return this.b == a44Var.b && this.c == a44Var.c;
    }

    @Override // defpackage.qu4
    public final void g(ku4 ku4Var) {
        c44 c44Var = (c44) ku4Var;
        c44Var.i0 = this.b;
        c44Var.j0 = this.c;
    }

    public final int hashCode() {
        z83 z83Var = this.b;
        int iHashCode = (z83Var != null ? z83Var.hashCode() : 0) * 31;
        z83 z83Var2 = this.c;
        return iHashCode + (z83Var2 != null ? z83Var2.hashCode() : 0);
    }
}
