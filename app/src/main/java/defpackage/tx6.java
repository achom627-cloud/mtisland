package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class tx6 {
    public final long a;
    public final long b;
    public final long c;
    public final long d;

    public tx6(long j, long j2, long j3, long j4) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tx6)) {
            return false;
        }
        tx6 tx6Var = (tx6) obj;
        return ef1.d(this.a, tx6Var.a) && ef1.d(this.b, tx6Var.b) && ef1.d(this.c, tx6Var.c) && ef1.d(this.d, tx6Var.d);
    }

    public final int hashCode() {
        int i = ef1.k;
        return Long.hashCode(this.d) + uq1.c(uq1.c(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        String strJ = ef1.j(this.a);
        String strJ2 = ef1.j(this.b);
        return hi0.m(uq1.o("SparkColors(base=", strJ, ", light=", strJ2, ", deep="), ef1.j(this.c), ", highlight=", ef1.j(this.d), ")");
    }
}
