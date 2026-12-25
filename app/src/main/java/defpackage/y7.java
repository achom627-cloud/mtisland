package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
final class y7 extends qu4 {
    public final ds6 b;

    public y7(ds6 ds6Var) {
        this.b = ds6Var;
    }

    @Override // defpackage.qu4
    public final ku4 d() {
        z7 z7Var = new z7();
        z7Var.k0 = this.b;
        x xVar = new x(3, z7Var);
        x7 x7Var = new x7();
        x7Var.i0 = xVar;
        z7Var.X0(x7Var);
        return z7Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof y7) {
            return this.b == ((y7) obj).b;
        }
        return false;
    }

    @Override // defpackage.qu4
    public final void g(ku4 ku4Var) {
        ((z7) ku4Var).k0 = this.b;
    }

    public final int hashCode() {
        return this.b.hashCode();
    }
}
