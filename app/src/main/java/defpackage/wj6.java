package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
final class wj6 extends qu4 {
    public final boolean b;
    public final y76 c;
    public final x83 d;

    public wj6(boolean z, y76 y76Var, x83 x83Var) {
        this.b = z;
        this.c = y76Var;
        this.d = x83Var;
    }

    @Override // defpackage.qu4
    public final ku4 d() {
        xj6 xj6Var = new xj6(null, null, true, true, null, this.c, this.d);
        xj6Var.G0 = this.b;
        return xj6Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || wj6.class != obj.getClass()) {
            return false;
        }
        wj6 wj6Var = (wj6) obj;
        return this.b == wj6Var.b && this.c.equals(wj6Var.c) && this.d == wj6Var.d;
    }

    @Override // defpackage.qu4
    public final void g(ku4 ku4Var) {
        xj6 xj6Var = (xj6) ku4Var;
        boolean z = xj6Var.G0;
        boolean z2 = this.b;
        if (z != z2) {
            xj6Var.G0 = z2;
            o1a.c(xj6Var);
        }
        xj6Var.n1(null, null, true, true, null, this.c, this.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + hi0.x(this.c.a, kq5.g(kq5.g(Boolean.hashCode(this.b) * 29791, 31, true), 31, true), 31);
    }
}
