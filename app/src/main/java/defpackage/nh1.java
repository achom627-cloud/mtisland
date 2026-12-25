package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
final class nh1 extends qu4 {
    public final nx4 b;
    public final ru3 c;
    public final boolean d;
    public final x83 e;
    public final x83 f;

    public nh1(nx4 nx4Var, v76 v76Var, boolean z, x83 x83Var, x83 x83Var2) {
        this.b = nx4Var;
        this.c = v76Var;
        this.d = z;
        this.e = x83Var;
        this.f = x83Var2;
    }

    @Override // defpackage.qu4
    public final ku4 d() {
        return new qh1(this.e, this.f, this.b, this.c, this.d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || nh1.class != obj.getClass()) {
            return false;
        }
        nh1 nh1Var = (nh1) obj;
        return oz3.d(this.b, nh1Var.b) && oz3.d(this.c, nh1Var.c) && this.d == nh1Var.d && this.e == nh1Var.e && this.f == nh1Var.f;
    }

    @Override // defpackage.qu4
    public final void g(ku4 ku4Var) {
        boolean z;
        qh1 qh1Var = (qh1) ku4Var;
        qh1Var.F0 = true;
        boolean z2 = qh1Var.E0 == null;
        x83 x83Var = this.f;
        if (z2 != (x83Var == null)) {
            qh1Var.c1();
            o1a.c(qh1Var);
            z = true;
        } else {
            z = false;
        }
        qh1Var.E0 = x83Var;
        boolean z3 = !qh1Var.p0 ? true : z;
        qh1Var.n1(this.b, this.c, this.d, true, null, null, this.e);
        if (z3) {
            qh1Var.o1(false);
            qh1Var.o1(true);
        }
    }

    public final int hashCode() {
        nx4 nx4Var = this.b;
        int iHashCode = (nx4Var != null ? nx4Var.hashCode() : 0) * 31;
        ru3 ru3Var = this.c;
        int iHashCode2 = (this.e.hashCode() + kq5.g(kq5.g((iHashCode + (ru3Var != null ? ru3Var.hashCode() : 0)) * 31, 31, this.d), 29791, true)) * 961;
        x83 x83Var = this.f;
        return Boolean.hashCode(true) + ((iHashCode2 + (x83Var != null ? x83Var.hashCode() : 0)) * 961);
    }
}
