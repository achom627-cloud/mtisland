package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
final class v95 extends qu4 {
    public final z83 b;

    public v95(z83 z83Var) {
        this.b = z83Var;
    }

    @Override // defpackage.qu4
    public final ku4 d() {
        w95 w95Var = new w95();
        w95Var.i0 = this.b;
        w95Var.j0 = true;
        return w95Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        v95 v95Var = obj instanceof v95 ? (v95) obj : null;
        return v95Var != null && this.b == v95Var.b;
    }

    @Override // defpackage.qu4
    public final void g(ku4 ku4Var) {
        w95 w95Var = (w95) ku4Var;
        z83 z83Var = w95Var.i0;
        z83 z83Var2 = this.b;
        if (z83Var != z83Var2 || !w95Var.j0) {
            x99.h(w95Var).V(false);
        }
        w95Var.i0 = z83Var2;
        w95Var.j0 = true;
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + (this.b.hashCode() * 31);
    }

    public final String toString() {
        return "OffsetPxModifier(offset=" + this.b + ", rtlAware=true)";
    }
}
