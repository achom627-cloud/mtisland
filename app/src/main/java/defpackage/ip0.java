package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
final class ip0 extends qu4 {
    public final x83 b;

    public ip0(x83 x83Var) {
        x83Var.getClass();
        this.b = x83Var;
    }

    @Override // defpackage.qu4
    public final ku4 d() {
        x83 x83Var = this.b;
        x83Var.getClass();
        jp0 jp0Var = new jp0();
        jp0Var.i0 = x83Var;
        return jp0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ip0) && oz3.d(this.b, ((ip0) obj).b);
    }

    @Override // defpackage.qu4
    public final void g(ku4 ku4Var) {
        jp0 jp0Var = (jp0) ku4Var;
        jp0Var.getClass();
        x83 x83Var = this.b;
        x83Var.getClass();
        jp0Var.i0 = x83Var;
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return "CapsuleClipElement(shape=" + this.b + ")";
    }
}
