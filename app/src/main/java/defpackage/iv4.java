package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class iv4 {
    public final long a;
    public final long b;
    public final boolean c;

    public iv4(long j, long j2, boolean z) {
        this.a = j;
        this.b = j2;
        this.c = z;
    }

    public final iv4 a(iv4 iv4Var) {
        return new iv4(p95.h(this.a, iv4Var.a), Math.max(this.b, iv4Var.b), this.c);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof iv4)) {
            return false;
        }
        iv4 iv4Var = (iv4) obj;
        return p95.c(this.a, iv4Var.a) && this.b == iv4Var.b && this.c == iv4Var.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + uq1.c(Long.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        return "MouseWheelScrollDelta(value=" + p95.j(this.a) + ", timeMillis=" + this.b + ", shouldApplyImmediately=" + this.c + ")";
    }
}
