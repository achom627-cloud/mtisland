package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
final class tf5 extends qu4 {
    public final float b;
    public final float c;
    public final float d;
    public final float e;

    public tf5(float f, float f2, float f3, float f4) {
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = f4;
        boolean z = true;
        boolean z2 = (f >= 0.0f || Float.isNaN(f)) & (f2 >= 0.0f || Float.isNaN(f2)) & (f3 >= 0.0f || Float.isNaN(f3));
        if (f4 < 0.0f && !Float.isNaN(f4)) {
            z = false;
        }
        if (!z2 || !z) {
            tv3.a("Padding must be non-negative");
        }
    }

    @Override // defpackage.qu4
    public final ku4 d() {
        uf5 uf5Var = new uf5();
        uf5Var.i0 = this.b;
        uf5Var.j0 = this.c;
        uf5Var.k0 = this.d;
        uf5Var.l0 = this.e;
        uf5Var.m0 = true;
        return uf5Var;
    }

    public final boolean equals(Object obj) {
        tf5 tf5Var = obj instanceof tf5 ? (tf5) obj : null;
        return tf5Var != null && ch2.b(this.b, tf5Var.b) && ch2.b(this.c, tf5Var.c) && ch2.b(this.d, tf5Var.d) && ch2.b(this.e, tf5Var.e);
    }

    @Override // defpackage.qu4
    public final void g(ku4 ku4Var) {
        uf5 uf5Var = (uf5) ku4Var;
        uf5Var.i0 = this.b;
        uf5Var.j0 = this.c;
        uf5Var.k0 = this.d;
        uf5Var.l0 = this.e;
        uf5Var.m0 = true;
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + kq5.d(this.e, kq5.d(this.d, kq5.d(this.c, Float.hashCode(this.b) * 31, 31), 31), 31);
    }
}
