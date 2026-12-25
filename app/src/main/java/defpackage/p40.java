package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
final class p40 extends qu4 {
    public final z83 b;

    public p40(z83 z83Var) {
        this.b = z83Var;
    }

    @Override // defpackage.qu4
    public final ku4 d() {
        return new q40(this.b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof p40) {
            return this.b == ((p40) obj).b;
        }
        return false;
    }

    @Override // defpackage.qu4
    public final void g(ku4 ku4Var) {
        q40 q40Var = (q40) ku4Var;
        z83 z83Var = this.b;
        q40Var.i0 = z83Var;
        k8a.d(q40Var, z83Var);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }
}
