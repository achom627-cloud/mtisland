package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class vi2 extends qu4 {
    public static final sd2 j = new sd2(6);
    public final gj2 b;
    public final vd5 c;
    public final boolean d;
    public final nx4 e;
    public final boolean f;
    public final o93 g;
    public final o93 h;
    public final boolean i;

    public vi2(gj2 gj2Var, vd5 vd5Var, boolean z, nx4 nx4Var, boolean z2, xi2 xi2Var, o93 o93Var, boolean z3) {
        this.b = gj2Var;
        this.c = vd5Var;
        this.d = z;
        this.e = nx4Var;
        this.f = z2;
        this.g = xi2Var;
        this.h = o93Var;
        this.i = z3;
    }

    @Override // defpackage.qu4
    public final ku4 d() {
        ej2 ej2Var = new ej2(j, this.d, this.e, this.c);
        ej2Var.D0 = this.b;
        ej2Var.E0 = this.f;
        ej2Var.F0 = this.g;
        ej2Var.G0 = this.h;
        ej2Var.H0 = this.i;
        return ej2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || vi2.class != obj.getClass()) {
            return false;
        }
        vi2 vi2Var = (vi2) obj;
        return oz3.d(this.b, vi2Var.b) && this.c == vi2Var.c && this.d == vi2Var.d && oz3.d(this.e, vi2Var.e) && this.f == vi2Var.f && oz3.d(this.g, vi2Var.g) && oz3.d(this.h, vi2Var.h) && this.i == vi2Var.i;
    }

    @Override // defpackage.qu4
    public final void g(ku4 ku4Var) {
        boolean z;
        boolean z2;
        ej2 ej2Var = (ej2) ku4Var;
        gj2 gj2Var = ej2Var.D0;
        gj2 gj2Var2 = this.b;
        if (oz3.d(gj2Var, gj2Var2)) {
            z = false;
        } else {
            ej2Var.D0 = gj2Var2;
            z = true;
        }
        boolean z3 = ej2Var.H0;
        boolean z4 = this.i;
        if (z3 != z4) {
            ej2Var.H0 = z4;
            z2 = true;
        } else {
            z2 = z;
        }
        ej2Var.F0 = this.g;
        ej2Var.G0 = this.h;
        ej2Var.E0 = this.f;
        ej2Var.r1(j, this.d, this.e, this.c, z2);
    }

    public final int hashCode() {
        int iG = kq5.g((this.c.hashCode() + (this.b.hashCode() * 31)) * 31, 31, this.d);
        nx4 nx4Var = this.e;
        return Boolean.hashCode(this.i) + ((this.h.hashCode() + ((this.g.hashCode() + kq5.g((iG + (nx4Var != null ? nx4Var.hashCode() : 0)) * 31, 31, this.f)) * 31)) * 31);
    }
}
