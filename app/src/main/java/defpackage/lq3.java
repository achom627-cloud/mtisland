package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class lq3 {
    public final long a;
    public final long b;
    public final long c;
    public final long d;

    public lq3(long j, long j2, long j3, long j4) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof lq3)) {
            return false;
        }
        lq3 lq3Var = (lq3) obj;
        return ef1.d(this.a, lq3Var.a) && ef1.d(this.b, lq3Var.b) && ef1.d(this.c, lq3Var.c) && ef1.d(this.d, lq3Var.d);
    }

    public final int hashCode() {
        int i = ef1.k;
        return Long.hashCode(this.d) + uq1.c(uq1.c(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c);
    }
}
