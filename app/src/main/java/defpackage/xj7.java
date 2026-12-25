package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class xj7 {
    public final n53 a;
    public final n63 b;
    public final int c;
    public final int d;
    public final Object e;

    public xj7(n53 n53Var, n63 n63Var, int i, int i2, Object obj) {
        this.a = n53Var;
        this.b = n63Var;
        this.c = i;
        this.d = i2;
        this.e = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xj7)) {
            return false;
        }
        xj7 xj7Var = (xj7) obj;
        return oz3.d(this.a, xj7Var.a) && oz3.d(this.b, xj7Var.b) && this.c == xj7Var.c && this.d == xj7Var.d && oz3.d(this.e, xj7Var.e);
    }

    public final int hashCode() {
        n53 n53Var = this.a;
        int iX = hi0.x(this.d, hi0.x(this.c, (((n53Var == null ? 0 : n53Var.hashCode()) * 31) + this.b.U) * 31, 31), 31);
        Object obj = this.e;
        return iX + (obj != null ? obj.hashCode() : 0);
    }

    public final String toString() {
        String str;
        String str2 = "Invalid";
        int i = this.c;
        if (i == 0) {
            str = "Normal";
        } else {
            str = i == 1 ? "Italic" : "Invalid";
        }
        int i2 = this.d;
        if (i2 == 0) {
            str2 = "None";
        } else if (i2 == 1) {
            str2 = "Weight";
        } else if (i2 == 2) {
            str2 = "Style";
        } else if (i2 == 65535) {
            str2 = "All";
        }
        StringBuilder sb = new StringBuilder("TypefaceRequest(fontFamily=");
        sb.append(this.a);
        sb.append(", fontWeight=");
        sb.append(this.b);
        sb.append(", fontStyle=");
        hi0.w(sb, str, ", fontSynthesis=", str2, ", resourceLoaderCacheKey=");
        sb.append(this.e);
        sb.append(")");
        return sb.toString();
    }
}
