package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
final class yf7 extends qu4 {
    public final boolean b;
    public final nx4 c;
    public final boolean d;
    public final y76 e;
    public final z83 f;

    public yf7(boolean z, nx4 nx4Var, boolean z2, y76 y76Var, z83 z83Var) {
        this.b = z;
        this.c = nx4Var;
        this.d = z2;
        this.e = y76Var;
        this.f = z83Var;
    }

    @Override // defpackage.qu4
    public final ku4 d() {
        return new ag7(this.b, this.c, this.d, this.e, this.f);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || yf7.class != obj.getClass()) {
            return false;
        }
        yf7 yf7Var = (yf7) obj;
        return this.b == yf7Var.b && oz3.d(this.c, yf7Var.c) && this.d == yf7Var.d && this.e.equals(yf7Var.e) && this.f == yf7Var.f;
    }

    @Override // defpackage.qu4
    public final void g(ku4 ku4Var) {
        ag7 ag7Var = (ag7) ku4Var;
        boolean z = ag7Var.G0;
        boolean z2 = this.b;
        if (z != z2) {
            ag7Var.G0 = z2;
            o1a.c(ag7Var);
        }
        ag7Var.H0 = this.f;
        ag7Var.n1(this.c, null, false, this.d, null, this.e, ag7Var.I0);
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.b) * 31;
        nx4 nx4Var = this.c;
        return this.f.hashCode() + hi0.x(this.e.a, kq5.g(kq5.g((iHashCode + (nx4Var != null ? nx4Var.hashCode() : 0)) * 961, 31, false), 31, this.d), 31);
    }
}
