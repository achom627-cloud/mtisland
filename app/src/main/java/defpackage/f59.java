package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class f59 {
    public final kd8 a;
    public final v2 b;
    public final v2 c;
    public final v2 d;

    public f59(kd8 kd8Var, v2 v2Var, v2 v2Var2, v2 v2Var3) {
        this.a = kd8Var;
        this.b = v2Var;
        this.c = v2Var2;
        this.d = v2Var3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof f59) {
            f59 f59Var = (f59) obj;
            return this.a.equals(f59Var.a) && this.b == f59Var.b && this.c == f59Var.c && this.d == f59Var.d;
        }
        return false;
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        kd8 kd8Var = this.a;
        int length = kd8Var.toString().length();
        v2 v2Var = this.b;
        int length2 = v2Var.b.length();
        v2 v2Var2 = this.c;
        int length3 = v2Var2.b.length();
        v2 v2Var3 = this.d;
        StringBuilder sb = new StringBuilder(length + 52 + length2 + 20 + length3 + 21 + v2Var3.b.length() + 1);
        sb.append("ParcelableOverMetadataKeys(metadataKey=");
        sb.append(kd8Var);
        sb.append(", requestKey=");
        sb.append(v2Var);
        sb.append(", responseHeaderKey=");
        sb.append(v2Var2);
        sb.append(", responseTrailerKey=");
        sb.append(v2Var3);
        sb.append(')');
        return sb.toString();
    }
}
