package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class a96 {
    public final b96 a;
    public final b96 b;
    public final Throwable c;

    public a96(b96 b96Var, gm1 gm1Var, Throwable th) {
        this.a = b96Var;
        this.b = gm1Var;
        this.c = th;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a96)) {
            return false;
        }
        a96 a96Var = (a96) obj;
        return oz3.d(this.a, a96Var.a) && oz3.d(this.b, a96Var.b) && oz3.d(this.c, a96Var.c);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        b96 b96Var = this.b;
        int iHashCode2 = (iHashCode + (b96Var == null ? 0 : b96Var.hashCode())) * 31;
        Throwable th = this.c;
        return iHashCode2 + (th != null ? th.hashCode() : 0);
    }

    public final String toString() {
        return "ConnectResult(plan=" + this.a + ", nextPlan=" + this.b + ", throwable=" + this.c + ')';
    }

    public /* synthetic */ a96(b96 b96Var, Throwable th, int i) {
        this(b96Var, (gm1) null, (i & 4) != 0 ? null : th);
    }
}
