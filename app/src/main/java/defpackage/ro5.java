package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ro5 {
    public final long a;
    public final er3 b;
    public final gr3 c;
    public final pq3 d;
    public final long e;
    public final er3 f;
    public final gr3 g;
    public final pq3 h;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ro5(long j, er3 er3Var, long j2, er3 er3Var2, gr3 gr3Var, int i) {
        int i2 = i & 8;
        pq3 pq3Var = pq3.U;
        this(j, j2, i2 != 0 ? pq3Var : pq3.V, (i & 128) == 0 ? pq3.c0 : pq3Var, er3Var, er3Var2, gr3.U, gr3Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ro5)) {
            return false;
        }
        ro5 ro5Var = (ro5) obj;
        return this.a == ro5Var.a && this.b == ro5Var.b && this.c == ro5Var.c && this.d == ro5Var.d && this.e == ro5Var.e && this.f == ro5Var.f && this.g == ro5Var.g && this.h == ro5Var.h;
    }

    public final int hashCode() {
        return this.h.hashCode() + ((this.g.hashCode() + ((this.f.hashCode() + uq1.c(hi0.b(this.d, (this.c.hashCode() + ((this.b.hashCode() + (Long.hashCode(this.a) * 31)) * 31)) * 31, 31), 31, this.e)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Template(leftContent=");
        sb.append(this.a);
        sb.append(", leftShape=");
        sb.append(this.b);
        sb.append(", leftStyle=");
        sb.append(this.c);
        sb.append(", leftEffect=");
        sb.append(this.d);
        kq5.A(sb, ", rightContent=", this.e, ", rightShape=");
        sb.append(this.f);
        sb.append(", rightStyle=");
        sb.append(this.g);
        sb.append(", rightEffect=");
        sb.append(this.h);
        sb.append(")");
        return sb.toString();
    }

    public ro5(long j, long j2, pq3 pq3Var, pq3 pq3Var2, er3 er3Var, er3 er3Var2, gr3 gr3Var, gr3 gr3Var2) {
        pq3Var.getClass();
        pq3Var2.getClass();
        this.a = j;
        this.b = er3Var;
        this.c = gr3Var;
        this.d = pq3Var;
        this.e = j2;
        this.f = er3Var2;
        this.g = gr3Var2;
        this.h = pq3Var2;
    }
}
