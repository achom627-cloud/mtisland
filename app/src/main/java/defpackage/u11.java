package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class u11 {
    public final long a;
    public final long b;
    public final long c;
    public final long d;

    public u11(long j, long j2, long j3, long j4) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof u11)) {
            return false;
        }
        u11 u11Var = (u11) obj;
        return ef1.d(this.a, u11Var.a) && ef1.d(this.b, u11Var.b) && ef1.d(this.c, u11Var.c) && ef1.d(this.d, u11Var.d);
    }

    public final int hashCode() {
        int i = ef1.k;
        return Long.hashCode(this.d) + uq1.c(uq1.c(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c);
    }
}
