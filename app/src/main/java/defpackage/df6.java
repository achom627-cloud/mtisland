package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
final class df6 extends qu4 {
    public final lf6 b;
    public final vd5 c;
    public final boolean d;
    public final boolean e;
    public final nx4 f;

    public df6(lf6 lf6Var, vd5 vd5Var, boolean z, boolean z2, nx4 nx4Var) {
        this.b = lf6Var;
        this.c = vd5Var;
        this.d = z;
        this.e = z2;
        this.f = nx4Var;
    }

    @Override // defpackage.qu4
    public final ku4 d() {
        return new kf6(null, null, null, this.f, this.c, this.b, this.d, this.e);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof df6)) {
            return false;
        }
        df6 df6Var = (df6) obj;
        return oz3.d(this.b, df6Var.b) && this.c == df6Var.c && this.d == df6Var.d && this.e == df6Var.e && oz3.d(this.f, df6Var.f);
    }

    @Override // defpackage.qu4
    public final void g(ku4 ku4Var) {
        ((kf6) ku4Var).s1(null, null, null, this.f, this.c, this.b, this.d, this.e);
    }

    public final int hashCode() {
        int iG = kq5.g(kq5.g((this.c.hashCode() + (this.b.hashCode() * 31)) * 961, 31, this.d), 961, this.e);
        nx4 nx4Var = this.f;
        return (iG + (nx4Var != null ? nx4Var.hashCode() : 0)) * 31;
    }
}
