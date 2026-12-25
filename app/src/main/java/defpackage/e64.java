package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
final class e64 extends qu4 {
    public final o93 b;

    public e64(o93 o93Var) {
        this.b = o93Var;
    }

    @Override // defpackage.qu4
    public final ku4 d() {
        l64 l64Var = new l64();
        l64Var.i0 = this.b;
        return l64Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof e64) {
            return this.b == ((e64) obj).b;
        }
        return false;
    }

    @Override // defpackage.qu4
    public final void g(ku4 ku4Var) {
        ((l64) ku4Var).i0 = this.b;
    }

    public final int hashCode() {
        return this.b.hashCode();
    }
}
