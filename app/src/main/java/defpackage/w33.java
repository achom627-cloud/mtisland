package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
final class w33 extends qu4 {
    public final s61 b;

    public w33(s61 s61Var) {
        this.b = s61Var;
    }

    @Override // defpackage.qu4
    public final ku4 d() {
        y33 y33Var = new y33();
        y33Var.i0 = this.b;
        return y33Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof w33) {
            return this.b == ((w33) obj).b;
        }
        return false;
    }

    @Override // defpackage.qu4
    public final void g(ku4 ku4Var) {
        ((y33) ku4Var).i0 = this.b;
    }

    public final int hashCode() {
        return this.b.hashCode();
    }
}
