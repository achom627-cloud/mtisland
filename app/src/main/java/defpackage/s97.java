package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
final class s97 extends qu4 {
    public final lb7 b;

    public s97(lb7 lb7Var) {
        this.b = lb7Var;
    }

    @Override // defpackage.qu4
    public final ku4 d() {
        return new u97(this.b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof s97) {
            return this.b == ((s97) obj).b;
        }
        return false;
    }

    @Override // defpackage.qu4
    public final void g(ku4 ku4Var) {
        ((u97) ku4Var).k0 = this.b;
    }

    public final int hashCode() {
        return this.b.hashCode();
    }
}
