package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class su6 {
    public final long a;
    public final long b;
    public final er3 c;
    public final gr3 d;
    public final pq3 e;
    public final long f;
    public final er3 g;
    public final gr3 h;
    public final pq3 i;
    public final long j;
    public final long k;

    public su6(long j, long j2, er3 er3Var, gr3 gr3Var, pq3 pq3Var, long j3, er3 er3Var2, gr3 gr3Var2, pq3 pq3Var2, long j4, long j5) {
        this.a = j;
        this.b = j2;
        this.c = er3Var;
        this.d = gr3Var;
        this.e = pq3Var;
        this.f = j3;
        this.g = er3Var2;
        this.h = gr3Var2;
        this.i = pq3Var2;
        this.j = j4;
        this.k = j5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof su6)) {
            return false;
        }
        su6 su6Var = (su6) obj;
        return this.a == su6Var.a && this.b == su6Var.b && this.c == su6Var.c && this.d == su6Var.d && this.e == su6Var.e && this.f == su6Var.f && this.g == su6Var.g && this.h == su6Var.h && this.i == su6Var.i && this.j == su6Var.j && this.k == su6Var.k;
    }

    public final int hashCode() {
        return Long.hashCode(this.k) + uq1.c(hi0.b(this.i, (this.h.hashCode() + ((this.g.hashCode() + uq1.c(hi0.b(this.e, (this.d.hashCode() + ((this.c.hashCode() + uq1.c(Long.hashCode(this.a) * 31, 31, this.b)) * 31)) * 31, 31), 31, this.f)) * 31)) * 31, 31), 31, this.j);
    }

    public final String toString() {
        StringBuilder sbS = kq5.s(this.a, "Template(flashlightContent=", ", volumeContent=");
        sbS.append(this.b);
        sbS.append(", leftShape=");
        sbS.append(this.c);
        sbS.append(", leftStyle=");
        sbS.append(this.d);
        sbS.append(", leftEffect=");
        sbS.append(this.e);
        kq5.A(sbS, ", rightContent=", this.f, ", rightShape=");
        sbS.append(this.g);
        sbS.append(", rightStyle=");
        sbS.append(this.h);
        sbS.append(", rightEffect=");
        sbS.append(this.i);
        sbS.append(", leftColor=");
        sbS.append(this.j);
        sbS.append(", rightColor=");
        sbS.append(this.k);
        sbS.append(")");
        return sbS.toString();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ su6(long j, er3 er3Var, gr3 gr3Var, long j2, er3 er3Var2, gr3 gr3Var2, long j3, long j4) {
        pq3 pq3Var = pq3.U;
        this(j, 0L, er3Var, gr3Var, pq3Var, j2, er3Var2, gr3Var2, pq3Var, j3, j4);
    }
}
