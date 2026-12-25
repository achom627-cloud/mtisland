package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
final class oj2 extends qu4 {
    public final z83 b;

    public oj2(z83 z83Var) {
        this.b = z83Var;
    }

    @Override // defpackage.qu4
    public final ku4 d() {
        return new nc0(new oc0(), this.b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof oj2) {
            return this.b == ((oj2) obj).b;
        }
        return false;
    }

    @Override // defpackage.qu4
    public final void g(ku4 ku4Var) {
        nc0 nc0Var = (nc0) ku4Var;
        nc0Var.k0 = this.b;
        nc0Var.X0();
    }

    public final int hashCode() {
        return this.b.hashCode();
    }
}
