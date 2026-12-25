package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class xt6 {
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

    public xt6(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10) {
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
    }

    public final long a(boolean z, boolean z2) {
        if (z) {
            return z2 ? this.b : this.d;
        }
        return z2 ? this.g : this.i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof xt6)) {
            return false;
        }
        xt6 xt6Var = (xt6) obj;
        return ef1.d(this.a, xt6Var.a) && ef1.d(this.b, xt6Var.b) && ef1.d(this.c, xt6Var.c) && ef1.d(this.d, xt6Var.d) && ef1.d(this.e, xt6Var.e) && ef1.d(this.f, xt6Var.f) && ef1.d(this.g, xt6Var.g) && ef1.d(this.h, xt6Var.h) && ef1.d(this.i, xt6Var.i) && ef1.d(this.j, xt6Var.j);
    }

    public final int hashCode() {
        int i = ef1.k;
        return Long.hashCode(this.j) + uq1.c(uq1.c(uq1.c(uq1.c(uq1.c(uq1.c(uq1.c(uq1.c(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31, this.f), 31, this.g), 31, this.h), 31, this.i);
    }
}
