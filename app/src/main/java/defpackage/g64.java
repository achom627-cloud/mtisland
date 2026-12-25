package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
final class g64 extends qu4 {
    public final Object b;

    public g64(Object obj) {
        this.b = obj;
    }

    @Override // defpackage.qu4
    public final ku4 d() {
        h64 h64Var = new h64();
        h64Var.i0 = this.b;
        return h64Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof g64) && this.b.equals(((g64) obj).b);
    }

    @Override // defpackage.qu4
    public final void g(ku4 ku4Var) {
        ((h64) ku4Var).i0 = this.b;
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return "LayoutIdElement(layoutId=" + this.b + ")";
    }
}
