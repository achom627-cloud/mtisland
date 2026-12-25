package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class yp5 {
    public final mz4 a;
    public final String b;
    public final String c;
    public final boolean d;
    public final String e;
    public final int f;
    public final String g;
    public final String h;

    public yp5(mz4 mz4Var, String str, String str2, boolean z, String str3, int i, String str4, String str5) {
        str.getClass();
        str3.getClass();
        this.a = mz4Var;
        this.b = str;
        this.c = str2;
        this.d = z;
        this.e = str3;
        this.f = i;
        this.g = str4;
        this.h = str5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yp5)) {
            return false;
        }
        yp5 yp5Var = (yp5) obj;
        return this.a == yp5Var.a && oz3.d(this.b, yp5Var.b) && oz3.d(this.c, yp5Var.c) && this.d == yp5Var.d && oz3.d(this.e, yp5Var.e) && this.f == yp5Var.f && oz3.d(this.g, yp5Var.g) && oz3.d(this.h, yp5Var.h);
    }

    public final int hashCode() {
        int iF = kq5.f(this.a.hashCode() * 31, 31, this.b);
        String str = this.c;
        int iX = hi0.x(this.f, kq5.f(kq5.g((iF + (str == null ? 0 : str.hashCode())) * 31, 31, this.d), 31, this.e), 31);
        String str2 = this.g;
        int iHashCode = (iX + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.h;
        return iHashCode + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PlayerUiState(status=");
        sb.append(this.a);
        sb.append(", packageName=");
        sb.append(this.b);
        sb.append(", mediaId=");
        sb.append(this.c);
        sb.append(", isPlaying=");
        sb.append(this.d);
        sb.append(", appName=");
        sb.append(this.e);
        sb.append(", appMiniIcon=");
        sb.append(this.f);
        sb.append(", songName=");
        return hi0.m(sb, this.g, ", albumName=", this.h, ")");
    }
}
