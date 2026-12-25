package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class fz6 implements yl {
    public final yl a;
    public final long b;

    public fz6(d03 d03Var, long j) {
        this.a = d03Var;
        this.b = j;
    }

    @Override // defpackage.yl
    public final es7 a(oj7 oj7Var) {
        return new gz6(this.a.a(oj7Var), this.b);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof fz6)) {
            return false;
        }
        fz6 fz6Var = (fz6) obj;
        return fz6Var.b == this.b && oz3.d(fz6Var.a, this.a);
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (this.a.hashCode() * 31);
    }
}
