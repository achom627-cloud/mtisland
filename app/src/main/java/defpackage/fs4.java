package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class fs4 {
    public final boolean a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final boolean f;

    public fs4(boolean z, String str, String str2, String str3, String str4, boolean z2, int i) {
        z = (i & 1) != 0 ? false : z;
        str = (i & 2) != 0 ? "" : str;
        str2 = (i & 4) != 0 ? "" : str2;
        str3 = (i & 8) != 0 ? "" : str3;
        str4 = (i & 16) != 0 ? "" : str4;
        z2 = (i & 32) != 0 ? false : z2;
        str.getClass();
        str3.getClass();
        str4.getClass();
        this.a = z;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fs4)) {
            return false;
        }
        fs4 fs4Var = (fs4) obj;
        return this.a == fs4Var.a && this.b.equals(fs4Var.b) && this.c.equals(fs4Var.c) && this.d.equals(fs4Var.d) && this.e.equals(fs4Var.e) && this.f == fs4Var.f;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f) + kq5.f(kq5.f(kq5.f(kq5.f(Boolean.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MiniCardTexts(timeHasHours=");
        sb.append(this.a);
        sb.append(", appName=");
        sb.append(this.b);
        sb.append(", personName=");
        hi0.w(sb, this.c, ", chipTemplate=", this.d, ", percentTemplate=");
        sb.append(this.e);
        sb.append(", noTime=");
        sb.append(this.f);
        sb.append(")");
        return sb.toString();
    }
}
