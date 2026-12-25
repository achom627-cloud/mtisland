package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
final class q95 extends qu4 {
    public final float b;
    public final float c;

    public q95(float f, float f2) {
        this.b = f;
        this.c = f2;
    }

    @Override // defpackage.qu4
    public final ku4 d() {
        t95 t95Var = new t95();
        t95Var.i0 = this.b;
        t95Var.j0 = this.c;
        t95Var.k0 = true;
        return t95Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        q95 q95Var = obj instanceof q95 ? (q95) obj : null;
        return q95Var != null && ch2.b(this.b, q95Var.b) && ch2.b(this.c, q95Var.c);
    }

    @Override // defpackage.qu4
    public final void g(ku4 ku4Var) {
        t95 t95Var = (t95) ku4Var;
        float f = t95Var.i0;
        float f2 = this.b;
        boolean zB = ch2.b(f, f2);
        float f3 = this.c;
        if (!zB || !ch2.b(t95Var.j0, f3) || !t95Var.k0) {
            x99.h(t95Var).V(false);
        }
        t95Var.i0 = f2;
        t95Var.j0 = f3;
        t95Var.k0 = true;
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + kq5.d(this.c, Float.hashCode(this.b) * 31, 31);
    }

    public final String toString() {
        return j33.o("OffsetModifierElement(x=", ch2.c(this.b), ", y=", ch2.c(this.c), ", rtlAware=true)");
    }
}
