package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
final class rb5 extends qu4 {
    public final z83 b;

    public rb5(z83 z83Var) {
        this.b = z83Var;
    }

    @Override // defpackage.qu4
    public final ku4 d() {
        sb5 sb5Var = new sb5();
        sb5Var.i0 = this.b;
        sb5Var.j0 = -9223372034707292160L;
        return sb5Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof rb5) {
            return this.b == ((rb5) obj).b;
        }
        return false;
    }

    @Override // defpackage.qu4
    public final void g(ku4 ku4Var) {
        sb5 sb5Var = (sb5) ku4Var;
        sb5Var.i0 = this.b;
        sb5Var.j0 = -9223372034707292160L;
    }

    public final int hashCode() {
        return this.b.hashCode();
    }
}
