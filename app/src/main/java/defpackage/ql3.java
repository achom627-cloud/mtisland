package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
final class ql3 extends qu4 {
    public final nx4 b;

    public ql3(nx4 nx4Var) {
        this.b = nx4Var;
    }

    @Override // defpackage.qu4
    public final ku4 d() {
        ul3 ul3Var = new ul3();
        ul3Var.i0 = this.b;
        return ul3Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ql3) && oz3.d(((ql3) obj).b, this.b);
    }

    @Override // defpackage.qu4
    public final void g(ku4 ku4Var) {
        ul3 ul3Var = (ul3) ku4Var;
        nx4 nx4Var = ul3Var.i0;
        nx4 nx4Var2 = this.b;
        if (oz3.d(nx4Var, nx4Var2)) {
            return;
        }
        ul3Var.Z0();
        ul3Var.i0 = nx4Var2;
    }

    public final int hashCode() {
        return this.b.hashCode() * 31;
    }
}
