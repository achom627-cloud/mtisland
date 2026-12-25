package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class pr5 {
    public final int a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final int f;

    public pr5(boolean z, ag6 ag6Var, boolean z2) {
        ql1 ql1Var = pg.a;
        int i = !z ? 262152 : 262144;
        i = ag6Var == ag6.V ? i | 8192 : i;
        i = z2 ? i : i | 512;
        boolean z3 = ag6Var == ag6.U;
        this.a = i;
        this.b = z3;
        this.c = true;
        this.d = true;
        this.e = true;
        this.f = 1002;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pr5)) {
            return false;
        }
        pr5 pr5Var = (pr5) obj;
        return this.a == pr5Var.a && this.b == pr5Var.b && this.c == pr5Var.c && this.d == pr5Var.d && this.e == pr5Var.e && this.f == pr5Var.f;
    }

    public final int hashCode() {
        return (kq5.g(kq5.g(kq5.g(kq5.g(kq5.g(this.a * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31, false) + this.f) * 31;
    }

    public pr5(int i, boolean z) {
        this((i & 1) != 0 ? false : z, ag6.U, (i & 8) != 0);
    }
}
