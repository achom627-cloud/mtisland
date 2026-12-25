package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class f64 {
    public final int a;
    public final int b;
    public final boolean c;

    public f64(int i, int i2, boolean z) {
        this.a = i;
        this.b = i2;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f64)) {
            return false;
        }
        f64 f64Var = (f64) obj;
        return this.a == f64Var.a && this.b == f64Var.b && this.c == f64Var.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + hi0.x(this.b, Integer.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sbN = hi0.n(this.a, this.b, "BidiRun(start=", ", end=", ", isRtl=");
        sbN.append(this.c);
        sbN.append(")");
        return sbN.toString();
    }
}
