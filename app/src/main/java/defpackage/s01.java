package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
final class s01 extends qu4 {
    public final x83 b;

    public s01(x83 x83Var) {
        x83Var.getClass();
        this.b = x83Var;
    }

    @Override // defpackage.qu4
    public final ku4 d() {
        x83 x83Var = this.b;
        x83Var.getClass();
        t01 t01Var = new t01();
        t01Var.i0 = x83Var;
        return t01Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof s01) && oz3.d(this.b, ((s01) obj).b) && ch2.b(0.0f, 0.0f);
    }

    @Override // defpackage.qu4
    public final void g(ku4 ku4Var) {
        t01 t01Var = (t01) ku4Var;
        t01Var.getClass();
        x83 x83Var = this.b;
        x83Var.getClass();
        t01Var.i0 = x83Var;
    }

    public final int hashCode() {
        return Float.hashCode(0.0f) + (this.b.hashCode() * 31);
    }

    public final String toString() {
        return "CaptureInsideShapeElement(shape=" + this.b + ", margin=" + ch2.c(0.0f) + ")";
    }
}
