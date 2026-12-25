package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ix2 {
    public final long a;
    public final long b;
    public final long c;

    public ix2(long j, long j2, long j3) {
        this.a = j;
        this.b = j2;
        this.c = j3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ix2)) {
            return false;
        }
        ix2 ix2Var = (ix2) obj;
        return ef1.d(this.a, ix2Var.a) && ef1.d(this.b, ix2Var.b) && ef1.d(this.c, ix2Var.c);
    }

    public final int hashCode() {
        int i = ef1.k;
        return Long.hashCode(this.c) + uq1.c(Long.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        String strJ = ef1.j(this.a);
        String strJ2 = ef1.j(this.b);
        return kq5.q(uq1.o("ExpressiveTriple(primary=", strJ, ", secondary=", strJ2, ", onSecondary="), ef1.j(this.c), ")");
    }
}
