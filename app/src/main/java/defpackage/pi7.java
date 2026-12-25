package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
final class pi7 extends qu4 {
    public final w84 b;

    public pi7(w84 w84Var) {
        this.b = w84Var;
    }

    @Override // defpackage.qu4
    public final ku4 d() {
        qi7 qi7Var = new qi7();
        qi7Var.i0 = this.b;
        return qi7Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof pi7) && oz3.d(this.b, ((pi7) obj).b);
    }

    @Override // defpackage.qu4
    public final void g(ku4 ku4Var) {
        ((qi7) ku4Var).i0 = this.b;
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return "TraversablePrefetchStateModifierElement(prefetchState=" + this.b + ")";
    }
}
