package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
final class ks2 extends qu4 {
    public final fi7 b;
    public final ai7 c;
    public final ai7 d;
    public final ai7 e;
    public final ys2 f;
    public final zw2 g;
    public final fq6 h;
    public final x83 i;
    public final ls2 j;

    public ks2(fi7 fi7Var, ai7 ai7Var, ai7 ai7Var2, ai7 ai7Var3, ys2 ys2Var, zw2 zw2Var, fq6 fq6Var, x83 x83Var, ls2 ls2Var) {
        this.b = fi7Var;
        this.c = ai7Var;
        this.d = ai7Var2;
        this.e = ai7Var3;
        this.f = ys2Var;
        this.g = zw2Var;
        this.h = fq6Var;
        this.i = x83Var;
        this.j = ls2Var;
    }

    @Override // defpackage.qu4
    public final ku4 d() {
        return new xs2(this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ks2)) {
            return false;
        }
        ks2 ks2Var = (ks2) obj;
        return ks2Var.b == this.b && oz3.d(ks2Var.c, this.c) && oz3.d(ks2Var.d, this.d) && oz3.d(ks2Var.e, this.e) && ks2Var.f.equals(this.f) && oz3.d(ks2Var.g, this.g) && ks2Var.h == this.h && ks2Var.i == this.i && oz3.d(ks2Var.j, this.j);
    }

    @Override // defpackage.qu4
    public final void g(ku4 ku4Var) {
        xs2 xs2Var = (xs2) ku4Var;
        xs2Var.j0 = this.b;
        xs2Var.k0 = this.c;
        xs2Var.l0 = this.d;
        xs2Var.m0 = this.e;
        xs2Var.n0 = this.f;
        xs2Var.o0 = this.g;
        xs2Var.p0 = this.h;
        xs2Var.q0 = this.i;
        xs2Var.r0 = this.j;
    }

    public final int hashCode() {
        int iHashCode = this.b.hashCode() * 31;
        ai7 ai7Var = this.c;
        int iHashCode2 = (iHashCode + (ai7Var != null ? ai7Var.hashCode() : 0)) * 31;
        ai7 ai7Var2 = this.d;
        int iHashCode3 = (iHashCode2 + (ai7Var2 != null ? ai7Var2.hashCode() : 0)) * 31;
        ai7 ai7Var3 = this.e;
        return this.h.hashCode() + (this.j.hashCode() * 31) + ((this.i.hashCode() + ((this.g.hashCode() + ((this.f.hashCode() + ((iHashCode3 + (ai7Var3 != null ? ai7Var3.hashCode() : 0)) * 31)) * 31)) * 31)) * 31);
    }
}
