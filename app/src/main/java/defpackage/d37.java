package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
final class d37 extends qu4 {
    public final x83 b;

    public d37(x83 x83Var) {
        this.b = x83Var;
    }

    @Override // defpackage.qu4
    public final ku4 d() {
        return new e37(this.b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof d37) {
            return this.b == ((d37) obj).b;
        }
        return false;
    }

    @Override // defpackage.qu4
    public final void g(ku4 ku4Var) {
        ((e37) ku4Var).k0 = this.b;
    }

    public final int hashCode() {
        return this.b.hashCode();
    }
}
