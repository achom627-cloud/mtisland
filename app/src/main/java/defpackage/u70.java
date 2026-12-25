package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class u70 implements s70 {
    public final dc2 a;
    public final long b;

    public u70(n37 n37Var, long j) {
        this.a = n37Var;
        this.b = j;
    }

    @Override // defpackage.s70
    public final lu4 a(lu4 lu4Var, b30 b30Var) {
        return lu4Var.c(new m70(b30Var, false));
    }

    @Override // defpackage.s70
    public final lu4 b(lu4 lu4Var) {
        return new m70(ro3.Z, true);
    }

    public final float c() {
        long j = this.b;
        if (!in1.c(j)) {
            return Float.POSITIVE_INFINITY;
        }
        return this.a.A0(in1.g(j));
    }

    public final float d() {
        long j = this.b;
        if (!in1.d(j)) {
            return Float.POSITIVE_INFINITY;
        }
        return this.a.A0(in1.h(j));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u70)) {
            return false;
        }
        u70 u70Var = (u70) obj;
        return oz3.d(this.a, u70Var.a) && in1.b(this.b, u70Var.b);
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "BoxWithConstraintsScopeImpl(density=" + this.a + ", constraints=" + in1.l(this.b) + ")";
    }
}
