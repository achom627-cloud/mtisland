package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
final class ft7 extends qu4 {
    public final float b;

    public ft7(float f) {
        this.b = f;
    }

    @Override // defpackage.qu4
    public final ku4 d() {
        return new gt7(this.b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ft7) && Float.compare(this.b, ((ft7) obj).b) == 0;
    }

    @Override // defpackage.qu4
    public final void g(ku4 ku4Var) {
        gt7 gt7Var = (gt7) ku4Var;
        gt7Var.getClass();
        float f = gt7Var.i0;
        float f2 = this.b;
        if (f == f2) {
            return;
        }
        gt7Var.i0 = f2;
        gt7Var.k0 = null;
    }

    public final int hashCode() {
        return Float.hashCode(this.b);
    }

    public final String toString() {
        return uq1.j("ViceFallbackElement(progress=", this.b, ")");
    }
}
