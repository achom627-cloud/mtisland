package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
final class vk3 extends qu4 {
    public final float b;

    public vk3(float f) {
        this.b = f;
    }

    @Override // defpackage.qu4
    public final ku4 d() {
        return new wk3(this.b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof vk3) && Float.compare(this.b, ((vk3) obj).b) == 0;
    }

    @Override // defpackage.qu4
    public final void g(ku4 ku4Var) {
        wk3 wk3Var = (wk3) ku4Var;
        wk3Var.getClass();
        float f = wk3Var.i0;
        float f2 = this.b;
        if (f == f2) {
            return;
        }
        wk3Var.i0 = f2;
        wk3Var.k0 = null;
    }

    public final int hashCode() {
        return Float.hashCode(this.b);
    }

    public final String toString() {
        return uq1.j("HologramFallbackElement(progress=", this.b, ")");
    }
}
