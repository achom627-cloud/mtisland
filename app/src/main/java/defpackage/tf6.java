package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class tf6 extends qu4 {
    public final ze6 b;

    public tf6(ze6 ze6Var) {
        this.b = ze6Var;
    }

    @Override // defpackage.qu4
    public final ku4 d() {
        ve6 ve6Var = new ve6();
        ve6Var.i0 = this.b;
        ve6Var.j0 = true;
        return ve6Var;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof tf6) {
            return oz3.d(this.b, ((tf6) obj).b);
        }
        return false;
    }

    @Override // defpackage.qu4
    public final void g(ku4 ku4Var) {
        ve6 ve6Var = (ve6) ku4Var;
        ve6Var.i0 = this.b;
        ve6Var.j0 = true;
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + kq5.g(this.b.hashCode() * 31, 31, false);
    }
}
