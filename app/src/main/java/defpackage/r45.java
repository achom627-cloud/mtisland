package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class r45 {
    public final long a;
    public final String b;
    public final String c;
    public final String d;
    public final long e;
    public final long f;
    public final long g;

    public /* synthetic */ r45(String str, String str2, String str3, long j, long j2, long j3, int i) {
        this(0L, (i & 2) != 0 ? "" : str, (i & 4) != 0 ? "" : str2, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? 0L : j, j2, j3);
    }

    public final boolean a() {
        return this.d != null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r45)) {
            return false;
        }
        r45 r45Var = (r45) obj;
        return this.a == r45Var.a && oz3.d(this.b, r45Var.b) && oz3.d(this.c, r45Var.c) && oz3.d(this.d, r45Var.d) && this.e == r45Var.e && this.f == r45Var.f && this.g == r45Var.g;
    }

    public final int hashCode() {
        int iF = kq5.f(kq5.f(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c);
        String str = this.d;
        return Long.hashCode(this.g) + uq1.c(uq1.c((iF + (str == null ? 0 : str.hashCode())) * 31, 31, this.e), 31, this.f);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Note(id=");
        sb.append(this.a);
        sb.append(", title=");
        sb.append(this.b);
        hi0.w(sb, ", text=", this.c, ", audioPath=", this.d);
        kq5.A(sb, ", durationMs=", this.e, ", createdAt=");
        sb.append(this.f);
        sb.append(", updatedAt=");
        sb.append(this.g);
        sb.append(")");
        return sb.toString();
    }

    public r45(long j, String str, String str2, String str3, long j2, long j3, long j4) {
        str.getClass();
        str2.getClass();
        this.a = j;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = j2;
        this.f = j3;
        this.g = j4;
    }
}
