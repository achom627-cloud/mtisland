package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
final class bf6 extends qu4 {
    public final lf6 b;
    public final vd5 c;
    public final boolean d;
    public final v03 e;
    public final nx4 f;
    public final m80 g;
    public final boolean h;
    public final ie i;

    public bf6(ie ieVar, m80 m80Var, v03 v03Var, nx4 nx4Var, vd5 vd5Var, lf6 lf6Var, boolean z, boolean z2) {
        this.b = lf6Var;
        this.c = vd5Var;
        this.d = z;
        this.e = v03Var;
        this.f = nx4Var;
        this.g = m80Var;
        this.h = z2;
        this.i = ieVar;
    }

    @Override // defpackage.qu4
    public final ku4 d() {
        cf6 cf6Var = new cf6();
        cf6Var.k0 = this.b;
        cf6Var.l0 = this.c;
        cf6Var.m0 = this.d;
        cf6Var.n0 = this.e;
        cf6Var.o0 = this.f;
        cf6Var.p0 = this.g;
        cf6Var.q0 = this.h;
        cf6Var.r0 = this.i;
        return cf6Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || bf6.class != obj.getClass()) {
            return false;
        }
        bf6 bf6Var = (bf6) obj;
        return oz3.d(this.b, bf6Var.b) && this.c == bf6Var.c && this.d == bf6Var.d && oz3.d(this.e, bf6Var.e) && oz3.d(this.f, bf6Var.f) && oz3.d(this.g, bf6Var.g) && this.h == bf6Var.h && oz3.d(this.i, bf6Var.i);
    }

    @Override // defpackage.qu4
    public final void g(ku4 ku4Var) {
        nx4 nx4Var = this.f;
        ((cf6) ku4Var).c1(this.i, this.g, this.e, nx4Var, this.c, this.b, this.h, this.d);
    }

    public final int hashCode() {
        int iG = kq5.g(kq5.g((this.c.hashCode() + (this.b.hashCode() * 31)) * 31, 31, this.d), 31, false);
        v03 v03Var = this.e;
        int iHashCode = (iG + (v03Var != null ? v03Var.hashCode() : 0)) * 31;
        nx4 nx4Var = this.f;
        int iHashCode2 = (iHashCode + (nx4Var != null ? nx4Var.hashCode() : 0)) * 31;
        m80 m80Var = this.g;
        int iG2 = kq5.g((iHashCode2 + (m80Var != null ? m80Var.hashCode() : 0)) * 31, 31, this.h);
        ie ieVar = this.i;
        return iG2 + (ieVar != null ? ieVar.hashCode() : 0);
    }
}
