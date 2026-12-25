package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ik6 {
    public final ai3 a;
    public final long b;
    public final hk6 c;
    public final boolean d;

    public ik6(ai3 ai3Var, long j, hk6 hk6Var, boolean z) {
        this.a = ai3Var;
        this.b = j;
        this.c = hk6Var;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ik6)) {
            return false;
        }
        ik6 ik6Var = (ik6) obj;
        return this.a == ik6Var.a && p95.c(this.b, ik6Var.b) && this.c == ik6Var.c && this.d == ik6Var.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + ((this.c.hashCode() + uq1.c(this.a.hashCode() * 31, 31, this.b)) * 31);
    }

    public final String toString() {
        return "SelectionHandleInfo(handle=" + this.a + ", position=" + p95.j(this.b) + ", anchor=" + this.c + ", visible=" + this.d + ")";
    }
}
