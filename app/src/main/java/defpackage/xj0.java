package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class xj0 {
    public final long a;
    public final long b;
    public final float c;
    public final int d;

    public xj0(float f, int i, long j, long j2) {
        this.a = j;
        this.b = j2;
        this.c = f;
        this.d = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xj0)) {
            return false;
        }
        xj0 xj0Var = (xj0) obj;
        return lx3.b(this.a, xj0Var.a) && ht6.a(this.b, xj0Var.b) && Float.compare(this.c, xj0Var.c) == 0 && this.d == xj0Var.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + kq5.d(this.c, uq1.c(Long.hashCode(this.a) * 31, 31, this.b), 31);
    }

    public final String toString() {
        StringBuilder sbO = uq1.o("CameraSettings(offset=", lx3.e(this.a), ", size=", ht6.g(this.b), ", radius=");
        sbO.append(this.c);
        sbO.append(", alpha=");
        sbO.append(this.d);
        sbO.append(")");
        return sbO.toString();
    }
}
