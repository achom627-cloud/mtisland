package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class lp1 {
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;

    public lp1(long j, long j2, long j3, long j4, long j5) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
        this.e = j5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof lp1)) {
            return false;
        }
        lp1 lp1Var = (lp1) obj;
        return ef1.d(this.a, lp1Var.a) && ef1.d(this.b, lp1Var.b) && ef1.d(this.c, lp1Var.c) && ef1.d(this.d, lp1Var.d) && ef1.d(this.e, lp1Var.e);
    }

    public final int hashCode() {
        int i = ef1.k;
        return Long.hashCode(this.e) + uq1.c(uq1.c(uq1.c(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d);
    }

    public final String toString() {
        String strJ = ef1.j(this.a);
        String strJ2 = ef1.j(this.b);
        String strJ3 = ef1.j(this.c);
        String strJ4 = ef1.j(this.d);
        String strJ5 = ef1.j(this.e);
        StringBuilder sbO = uq1.o("ContextMenuColors(backgroundColor=", strJ, ", textColor=", strJ2, ", iconColor=");
        hi0.w(sbO, strJ3, ", disabledTextColor=", strJ4, ", disabledIconColor=");
        return kq5.q(sbO, strJ5, ")");
    }
}
