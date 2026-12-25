package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class io6 {
    public static final io6 d = new io6(hw4.c(4278190080L), 0, 0.0f);
    public final long a;
    public final long b;
    public final float c;

    public io6(long j, long j2, float f) {
        this.a = j;
        this.b = j2;
        this.c = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof io6)) {
            return false;
        }
        io6 io6Var = (io6) obj;
        return ef1.d(this.a, io6Var.a) && p95.c(this.b, io6Var.b) && this.c == io6Var.c;
    }

    public final int hashCode() {
        int i = ef1.k;
        return Float.hashCode(this.c) + uq1.c(Long.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sbO = uq1.o("Shadow(color=", ef1.j(this.a), ", offset=", p95.j(this.b), ", blurRadius=");
        sbO.append(this.c);
        sbO.append(")");
        return sbO.toString();
    }
}
