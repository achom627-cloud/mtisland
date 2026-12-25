package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class fa0 {
    public final long a;
    public final long b;
    public final long c;
    public final long d;

    public fa0(long j, long j2, long j3, long j4) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
    }

    public final fa0 a(long j, long j2, long j3, long j4) {
        return new fa0(j != 16 ? j : this.a, j2 != 16 ? j2 : this.b, j3 != 16 ? j3 : this.c, j4 != 16 ? j4 : this.d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof fa0)) {
            return false;
        }
        fa0 fa0Var = (fa0) obj;
        return ef1.d(this.a, fa0Var.a) && ef1.d(this.b, fa0Var.b) && ef1.d(this.c, fa0Var.c) && ef1.d(this.d, fa0Var.d);
    }

    public final int hashCode() {
        int i = ef1.k;
        return Long.hashCode(this.d) + uq1.c(uq1.c(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c);
    }
}
