package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ha1 {
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final long f;
    public final long g;
    public final long h;
    public final long i;
    public final long j;
    public final long k;
    public final long l;
    public final long m;

    public ha1(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
        this.e = j5;
        this.f = j6;
        this.g = j7;
        this.h = j8;
        this.i = j9;
        this.j = j10;
        this.k = j11;
        this.l = j12;
        this.m = j13;
    }

    public static d03 a(bg7 bg7Var, ra3 ra3Var) {
        if (bg7Var == bg7.V) {
            ra3Var.a0(1539238463);
            d03 d03VarD = ox8.d(4, ra3Var);
            ra3Var.p(false);
            return d03VarD;
        }
        ra3Var.a0(1539331773);
        d03 d03VarD2 = ox8.d(3, ra3Var);
        ra3Var.p(false);
        return d03VarD2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof ha1)) {
            return false;
        }
        ha1 ha1Var = (ha1) obj;
        return ef1.d(this.a, ha1Var.a) && ef1.d(this.b, ha1Var.b) && ef1.d(this.m, ha1Var.m) && ef1.d(this.c, ha1Var.c) && ef1.d(this.d, ha1Var.d) && ef1.d(this.e, ha1Var.e) && ef1.d(this.f, ha1Var.f) && ef1.d(this.g, ha1Var.g) && ef1.d(this.h, ha1Var.h) && ef1.d(this.i, ha1Var.i) && ef1.d(this.j, ha1Var.j) && ef1.d(this.k, ha1Var.k) && ef1.d(this.l, ha1Var.l);
    }

    public final int hashCode() {
        int i = ef1.k;
        return Long.hashCode(this.l) + uq1.c(uq1.c(uq1.c(uq1.c(uq1.c(uq1.c(uq1.c(uq1.c(uq1.c(uq1.c(uq1.c(Long.hashCode(this.a) * 31, 31, this.b), 31, this.m), 31, this.c), 31, this.d), 31, this.e), 31, this.f), 31, this.g), 31, this.h), 31, this.i), 31, this.j), 31, this.k);
    }
}
