package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
final class t33 extends qu4 {
    public final z83 b;

    public t33(z83 z83Var) {
        this.b = z83Var;
    }

    @Override // defpackage.qu4
    public final ku4 d() {
        u33 u33Var = new u33();
        u33Var.i0 = this.b;
        return u33Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof t33) {
            return this.b == ((t33) obj).b;
        }
        return false;
    }

    @Override // defpackage.qu4
    public final void g(ku4 ku4Var) {
        ((u33) ku4Var).i0 = this.b;
    }

    public final int hashCode() {
        return this.b.hashCode();
    }
}
