package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
final class mt6 extends qu4 {
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final boolean f;

    public /* synthetic */ mt6(float f, float f2, float f3, float f4, boolean z, int i) {
        this((i & 1) != 0 ? Float.NaN : f, (i & 2) != 0 ? Float.NaN : f2, (i & 4) != 0 ? Float.NaN : f3, (i & 8) != 0 ? Float.NaN : f4, z);
    }

    @Override // defpackage.qu4
    public final ku4 d() {
        ot6 ot6Var = new ot6();
        ot6Var.i0 = this.b;
        ot6Var.j0 = this.c;
        ot6Var.k0 = this.d;
        ot6Var.l0 = this.e;
        ot6Var.m0 = this.f;
        return ot6Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mt6)) {
            return false;
        }
        mt6 mt6Var = (mt6) obj;
        return ch2.b(this.b, mt6Var.b) && ch2.b(this.c, mt6Var.c) && ch2.b(this.d, mt6Var.d) && ch2.b(this.e, mt6Var.e) && this.f == mt6Var.f;
    }

    @Override // defpackage.qu4
    public final void g(ku4 ku4Var) {
        ot6 ot6Var = (ot6) ku4Var;
        ot6Var.i0 = this.b;
        ot6Var.j0 = this.c;
        ot6Var.k0 = this.d;
        ot6Var.l0 = this.e;
        ot6Var.m0 = this.f;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f) + kq5.d(this.e, kq5.d(this.d, kq5.d(this.c, Float.hashCode(this.b) * 31, 31), 31), 31);
    }

    public mt6(float f, float f2, float f3, float f4, boolean z) {
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = f4;
        this.f = z;
    }
}
