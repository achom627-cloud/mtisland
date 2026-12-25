package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
final class vd3 extends qu4 {
    @Override // defpackage.qu4
    public final ku4 d() {
        return new wd3();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof vd3) && ch2.b(3.0f, 3.0f) && Float.compare(0.4f, 0.4f) == 0;
    }

    @Override // defpackage.qu4
    public final void g(ku4 ku4Var) {
        wd3 wd3Var = (wd3) ku4Var;
        wd3Var.getClass();
        if (ch2.b(3.0f, 3.0f) || wd3Var.i0 == null) {
            return;
        }
        k8a.d(wd3Var, wd3Var.l0);
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + kq5.d(0.4f, Float.hashCode(3.0f) * 31, 31);
    }

    public final String toString() {
        return kq5.o("GlitterElement(sparkleSize=", ch2.c(3.0f), ", density=0.4, animate=true)");
    }
}
