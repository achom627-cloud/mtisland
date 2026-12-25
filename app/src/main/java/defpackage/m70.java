package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
final class m70 extends qu4 {
    public final b30 b;
    public final boolean c;

    public m70(b30 b30Var, boolean z) {
        this.b = b30Var;
        this.c = z;
    }

    @Override // defpackage.qu4
    public final ku4 d() {
        n70 n70Var = new n70();
        n70Var.i0 = this.b;
        n70Var.j0 = this.c;
        return n70Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        m70 m70Var = obj instanceof m70 ? (m70) obj : null;
        return m70Var != null && this.b.equals(m70Var.b) && this.c == m70Var.c;
    }

    @Override // defpackage.qu4
    public final void g(ku4 ku4Var) {
        n70 n70Var = (n70) ku4Var;
        n70Var.i0 = this.b;
        n70Var.j0 = this.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + (this.b.hashCode() * 31);
    }
}
