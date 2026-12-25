package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class bt3 {
    public final xq1 a;
    public final xq1 b;
    public final xq1 c;
    public final z83 d;
    public final z83 e;
    public final z83 f;
    public final pt6 g;
    public final kb6 h;
    public final rr5 i;

    public bt3(xq1 xq1Var, xq1 xq1Var2, xq1 xq1Var3, z83 z83Var, z83 z83Var2, z83 z83Var3, pt6 pt6Var, kb6 kb6Var, rr5 rr5Var) {
        this.a = xq1Var;
        this.b = xq1Var2;
        this.c = xq1Var3;
        this.d = z83Var;
        this.e = z83Var2;
        this.f = z83Var3;
        this.g = pt6Var;
        this.h = kb6Var;
        this.i = rr5Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bt3)) {
            return false;
        }
        bt3 bt3Var = (bt3) obj;
        return oz3.d(this.a, bt3Var.a) && oz3.d(this.b, bt3Var.b) && oz3.d(this.c, bt3Var.c) && oz3.d(this.d, bt3Var.d) && oz3.d(this.e, bt3Var.e) && oz3.d(this.f, bt3Var.f) && oz3.d(this.g, bt3Var.g) && this.h == bt3Var.h && this.i == bt3Var.i;
    }

    public final int hashCode() {
        xq1 xq1Var = this.a;
        int iHashCode = (xq1Var == null ? 0 : xq1Var.hashCode()) * 31;
        xq1 xq1Var2 = this.b;
        int iHashCode2 = (iHashCode + (xq1Var2 == null ? 0 : xq1Var2.hashCode())) * 31;
        xq1 xq1Var3 = this.c;
        int iHashCode3 = (iHashCode2 + (xq1Var3 == null ? 0 : xq1Var3.hashCode())) * 923521;
        z83 z83Var = this.d;
        int iHashCode4 = (iHashCode3 + (z83Var == null ? 0 : z83Var.hashCode())) * 31;
        z83 z83Var2 = this.e;
        int iHashCode5 = (iHashCode4 + (z83Var2 == null ? 0 : z83Var2.hashCode())) * 31;
        z83 z83Var3 = this.f;
        int iHashCode6 = (iHashCode5 + (z83Var3 == null ? 0 : z83Var3.hashCode())) * 31;
        pt6 pt6Var = this.g;
        int iHashCode7 = (iHashCode6 + (pt6Var == null ? 0 : pt6Var.hashCode())) * 31;
        kb6 kb6Var = this.h;
        int iHashCode8 = (iHashCode7 + (kb6Var == null ? 0 : kb6Var.hashCode())) * 31;
        rr5 rr5Var = this.i;
        return iHashCode8 + (rr5Var != null ? rr5Var.hashCode() : 0);
    }

    public final String toString() {
        return "Defined(fileSystem=null, interceptorCoroutineContext=" + this.a + ", fetcherCoroutineContext=" + this.b + ", decoderCoroutineContext=" + this.c + ", memoryCachePolicy=null, diskCachePolicy=null, networkCachePolicy=null, placeholderFactory=" + this.d + ", errorFactory=" + this.e + ", fallbackFactory=" + this.f + ", sizeResolver=" + this.g + ", scale=" + this.h + ", precision=" + this.i + ")";
    }
}
