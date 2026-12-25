package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
final class e80 extends qu4 {
    public final g80 b;

    public e80(g80 g80Var) {
        this.b = g80Var;
    }

    @Override // defpackage.qu4
    public final ku4 d() {
        h80 h80Var = new h80();
        h80Var.i0 = this.b;
        return h80Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof e80) {
            return oz3.d(this.b, ((e80) obj).b);
        }
        return false;
    }

    @Override // defpackage.qu4
    public final void g(ku4 ku4Var) {
        h80 h80Var = (h80) ku4Var;
        g80 g80Var = h80Var.i0;
        if (g80Var instanceof g80) {
            g80Var.a.m(h80Var);
        }
        g80 g80Var2 = this.b;
        if (g80Var2 instanceof g80) {
            g80Var2.a.c(h80Var);
        }
        h80Var.i0 = g80Var2;
    }

    public final int hashCode() {
        return this.b.hashCode();
    }
}
