package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class k35 {
    public final int a;
    public final long b;
    public final long c;
    public final h35 d;
    public final ox6 e;
    public final Object f;

    public k35(int i, long j, long j2, h35 h35Var, ox6 ox6Var, Object obj) {
        this.a = i;
        this.b = j;
        this.c = j2;
        this.d = h35Var;
        this.e = ox6Var;
        this.f = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k35)) {
            return false;
        }
        k35 k35Var = (k35) obj;
        return this.a == k35Var.a && this.b == k35Var.b && this.c == k35Var.c && oz3.d(this.d, k35Var.d) && oz3.d(this.e, k35Var.e) && oz3.d(this.f, k35Var.f);
    }

    public final int hashCode() {
        int iHashCode = (this.d.a.hashCode() + uq1.c(uq1.c(this.a * 31, 31, this.b), 31, this.c)) * 31;
        ox6 ox6Var = this.e;
        int iHashCode2 = (iHashCode + (ox6Var == null ? 0 : ox6Var.U.hashCode())) * 31;
        Object obj = this.f;
        return iHashCode2 + (obj != null ? obj.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("NetworkResponse(code=");
        sb.append(this.a);
        sb.append(", requestMillis=");
        sb.append(this.b);
        kq5.A(sb, ", responseMillis=", this.c, ", headers=");
        sb.append(this.d);
        sb.append(", body=");
        sb.append(this.e);
        sb.append(", delegate=");
        sb.append(this.f);
        sb.append(")");
        return sb.toString();
    }
}
