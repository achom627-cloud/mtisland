package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
final class ni5 extends qu4 {
    public final gi5 b;

    public ni5(gi5 gi5Var) {
        this.b = gi5Var;
    }

    @Override // defpackage.qu4
    public final ku4 d() {
        oi5 oi5Var = new oi5();
        oi5Var.i0 = 1.0f;
        oi5Var.j0 = this.b;
        return oi5Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ni5) && oz3.d(this.b, ((ni5) obj).b);
    }

    @Override // defpackage.qu4
    public final void g(ku4 ku4Var) {
        oi5 oi5Var = (oi5) ku4Var;
        oi5Var.i0 = 1.0f;
        oi5Var.j0 = this.b;
    }

    public final int hashCode() {
        gi5 gi5Var = this.b;
        return Float.hashCode(1.0f) + ((gi5Var != null ? gi5Var.hashCode() : 0) * 961);
    }
}
