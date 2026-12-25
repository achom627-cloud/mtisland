package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
final class ah5 extends qu4 {
    public final zg5 b;
    public final o9 c;
    public final zo1 d;
    public final float e;
    public final o40 f;

    public ah5(zg5 zg5Var, o9 o9Var, zo1 zo1Var, float f, o40 o40Var) {
        this.b = zg5Var;
        this.c = o9Var;
        this.d = zo1Var;
        this.e = f;
        this.f = o40Var;
    }

    @Override // defpackage.qu4
    public final ku4 d() {
        bh5 bh5Var = new bh5();
        bh5Var.i0 = this.b;
        bh5Var.j0 = true;
        bh5Var.k0 = this.c;
        bh5Var.l0 = this.d;
        bh5Var.m0 = this.e;
        bh5Var.n0 = this.f;
        return bh5Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ah5)) {
            return false;
        }
        ah5 ah5Var = (ah5) obj;
        return oz3.d(this.b, ah5Var.b) && oz3.d(this.c, ah5Var.c) && oz3.d(this.d, ah5Var.d) && Float.compare(this.e, ah5Var.e) == 0 && oz3.d(this.f, ah5Var.f);
    }

    @Override // defpackage.qu4
    public final void g(ku4 ku4Var) {
        bh5 bh5Var = (bh5) ku4Var;
        boolean z = bh5Var.j0;
        zg5 zg5Var = this.b;
        boolean z2 = (z && ht6.a(bh5Var.i0.i(), zg5Var.i())) ? false : true;
        bh5Var.i0 = zg5Var;
        bh5Var.j0 = true;
        bh5Var.k0 = this.c;
        bh5Var.l0 = this.d;
        bh5Var.m0 = this.e;
        bh5Var.n0 = this.f;
        if (z2) {
            k8a.b(bh5Var);
        }
        df9.h(bh5Var);
    }

    public final int hashCode() {
        int iD = kq5.d(this.e, (this.d.hashCode() + ((this.c.hashCode() + kq5.g(this.b.hashCode() * 31, 31, true)) * 31)) * 31, 31);
        o40 o40Var = this.f;
        return iD + (o40Var == null ? 0 : o40Var.hashCode());
    }

    public final String toString() {
        return "PainterElement(painter=" + this.b + ", sizeToIntrinsics=true, alignment=" + this.c + ", contentScale=" + this.d + ", alpha=" + this.e + ", colorFilter=" + this.f + ")";
    }
}
