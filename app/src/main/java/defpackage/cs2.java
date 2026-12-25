package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class cs2 {
    public final lr3 a;
    public final boolean b;
    public final nv1 c;
    public final String d;

    public cs2(lr3 lr3Var, boolean z, nv1 nv1Var, String str) {
        this.a = lr3Var;
        this.b = z;
        this.c = nv1Var;
        this.d = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cs2)) {
            return false;
        }
        cs2 cs2Var = (cs2) obj;
        return oz3.d(this.a, cs2Var.a) && this.b == cs2Var.b && this.c == cs2Var.c && oz3.d(this.d, cs2Var.d);
    }

    public final int hashCode() {
        int iHashCode = (this.c.hashCode() + kq5.g(this.a.hashCode() * 31, 31, this.b)) * 31;
        String str = this.d;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return "ExecuteResult(image=" + this.a + ", isSampled=" + this.b + ", dataSource=" + this.c + ", diskCacheKey=" + this.d + ")";
    }
}
