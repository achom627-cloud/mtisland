package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
final class oc1 extends qu4 {
    public final x83 b;

    public oc1(x83 x83Var) {
        x83Var.getClass();
        this.b = x83Var;
    }

    @Override // defpackage.qu4
    public final ku4 d() {
        x83 x83Var = this.b;
        x83Var.getClass();
        pc1 pc1Var = new pc1();
        pc1Var.i0 = x83Var;
        return pc1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof oc1) && oz3.d(this.b, ((oc1) obj).b);
    }

    @Override // defpackage.qu4
    public final void g(ku4 ku4Var) {
        pc1 pc1Var = (pc1) ku4Var;
        pc1Var.getClass();
        x83 x83Var = this.b;
        x83Var.getClass();
        pc1Var.i0 = x83Var;
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return "ClipOutShapeElement(shape=" + this.b + ")";
    }
}
