package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class es4 {
    public final er3 a;
    public final er3 b;
    public final gr3 c;
    public final gr3 d;
    public final pq3 e;
    public final pq3 f;
    public final long g;
    public final long h;

    public es4(long j, long j2, pq3 pq3Var, pq3 pq3Var2, er3 er3Var, er3 er3Var2, gr3 gr3Var, gr3 gr3Var2) {
        er3Var.getClass();
        er3Var2.getClass();
        gr3Var.getClass();
        gr3Var2.getClass();
        pq3Var.getClass();
        pq3Var2.getClass();
        this.a = er3Var;
        this.b = er3Var2;
        this.c = gr3Var;
        this.d = gr3Var2;
        this.e = pq3Var;
        this.f = pq3Var2;
        this.g = j;
        this.h = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof es4)) {
            return false;
        }
        es4 es4Var = (es4) obj;
        return this.a == es4Var.a && this.b == es4Var.b && this.c == es4Var.c && this.d == es4Var.d && this.e == es4Var.e && this.f == es4Var.f && this.g == es4Var.g && this.h == es4Var.h;
    }

    public final int hashCode() {
        return Long.hashCode(this.h) + uq1.c(hi0.b(this.f, hi0.b(this.e, (this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31, 31), 31), 31, this.g);
    }

    public final String toString() {
        return "MiniCapsuleStyle(leftShape=" + this.a + ", rightShape=" + this.b + ", leftStyle=" + this.c + ", rightStyle=" + this.d + ", leftEffect=" + this.e + ", rightEffect=" + this.f + ", leftColor=" + this.g + ", rightColor=" + this.h + ")";
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ es4(er3 er3Var, er3 er3Var2, gr3 gr3Var, gr3 gr3Var2, long j, long j2) {
        pq3 pq3Var = pq3.U;
        this(j, j2, pq3Var, pq3Var, er3Var, er3Var2, gr3Var, gr3Var2);
    }
}
