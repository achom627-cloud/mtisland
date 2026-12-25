package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class nj4 {
    public final String a;
    public final String b;
    public final boolean c;
    public final String d;
    public final int e;

    public nj4(String str, String str2, boolean z, String str3, int i) {
        this.a = str;
        this.b = str2;
        this.c = z;
        this.d = str3;
        this.e = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nj4)) {
            return false;
        }
        nj4 nj4Var = (nj4) obj;
        return this.a.equals(nj4Var.a) && this.b.equals(nj4Var.b) && this.c == nj4Var.c && oz3.d(this.d, nj4Var.d) && this.e == nj4Var.e;
    }

    public final int hashCode() {
        int iG = kq5.g(kq5.f(this.a.hashCode() * 31, 31, this.b), 31, this.c);
        String str = this.d;
        return Integer.hashCode(this.e) + ((iG + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sbO = uq1.o("Column(name=", this.a, ", type=", this.b, ", notNull=");
        sbO.append(this.c);
        sbO.append(", defaultValue=");
        sbO.append(this.d);
        sbO.append(", primaryKey=");
        return hi0.j(this.e, ")", sbO);
    }
}
