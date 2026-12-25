package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class wr0 {
    public final xr0 a;
    public final long b;
    public final long c;
    public final boolean d;

    public wr0(xr0 xr0Var, long j, long j2, int i) {
        this((i & 1) != 0 ? xr0.U : xr0Var, (i & 2) != 0 ? ef1.j : j, (i & 4) != 0 ? 2500L : j2, true);
    }

    public static wr0 a(wr0 wr0Var, boolean z) {
        xr0 xr0Var = wr0Var.a;
        long j = wr0Var.b;
        long j2 = wr0Var.c;
        wr0Var.getClass();
        xr0Var.getClass();
        return new wr0(xr0Var, j, j2, z);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wr0)) {
            return false;
        }
        wr0 wr0Var = (wr0) obj;
        return this.a == wr0Var.a && ef1.d(this.b, wr0Var.b) && this.c == wr0Var.c && this.d == wr0Var.d;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        int i = ef1.k;
        return Boolean.hashCode(this.d) + uq1.c(uq1.c(iHashCode, 31, this.b), 31, this.c);
    }

    public final String toString() {
        return "CapsuleEffectParams(type=" + this.a + ", color=" + ef1.j(this.b) + ", duration=" + this.c + ", isNight=" + this.d + ")";
    }

    public wr0(xr0 xr0Var, long j, long j2, boolean z) {
        xr0Var.getClass();
        this.a = xr0Var;
        this.b = j;
        this.c = j2;
        this.d = z;
    }
}
