package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
final class xb1 extends qu4 {
    public final nx4 b;
    public final ru3 c;
    public final boolean d;
    public final boolean e;
    public final String f;
    public final y76 g;
    public final x83 h;

    public xb1(nx4 nx4Var, ru3 ru3Var, boolean z, boolean z2, String str, y76 y76Var, x83 x83Var) {
        this.b = nx4Var;
        this.c = ru3Var;
        this.d = z;
        this.e = z2;
        this.f = str;
        this.g = y76Var;
        this.h = x83Var;
    }

    @Override // defpackage.qu4
    public final ku4 d() {
        return new ac1(this.b, this.c, this.d, this.e, this.f, this.g, this.h);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || xb1.class != obj.getClass()) {
            return false;
        }
        xb1 xb1Var = (xb1) obj;
        return oz3.d(this.b, xb1Var.b) && oz3.d(this.c, xb1Var.c) && this.d == xb1Var.d && this.e == xb1Var.e && oz3.d(this.f, xb1Var.f) && oz3.d(this.g, xb1Var.g) && this.h == xb1Var.h;
    }

    @Override // defpackage.qu4
    public final void g(ku4 ku4Var) {
        ((ac1) ku4Var).n1(this.b, this.c, this.d, this.e, this.f, this.g, this.h);
    }

    public final int hashCode() {
        nx4 nx4Var = this.b;
        int iHashCode = (nx4Var != null ? nx4Var.hashCode() : 0) * 31;
        ru3 ru3Var = this.c;
        int iG = kq5.g(kq5.g((iHashCode + (ru3Var != null ? ru3Var.hashCode() : 0)) * 31, 31, this.d), 31, this.e);
        String str = this.f;
        int iHashCode2 = (iG + (str != null ? str.hashCode() : 0)) * 31;
        y76 y76Var = this.g;
        return this.h.hashCode() + ((iHashCode2 + (y76Var != null ? Integer.hashCode(y76Var.a) : 0)) * 31);
    }
}
