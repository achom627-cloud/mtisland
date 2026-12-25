package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class dn4 {
    public final long a;
    public final oq1 b;

    public dn4(long j, oq1 oq1Var) {
        this.a = j;
        this.b = oq1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dn4)) {
            return false;
        }
        dn4 dn4Var = (dn4) obj;
        return p95.c(this.a, dn4Var.a) && oz3.d(this.b, dn4Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "PointNRound(o=" + p95.j(this.a) + ", r=" + this.b + ")";
    }

    public /* synthetic */ dn4(long j) {
        this(j, oq1.c);
    }
}
