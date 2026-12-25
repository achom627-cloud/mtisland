package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class d46 implements d03 {
    public final lj7 a;
    public final c46 b;
    public final long c;

    public d46(lj7 lj7Var, c46 c46Var, long j) {
        this.a = lj7Var;
        this.b = c46Var;
        this.c = j;
    }

    @Override // defpackage.yl
    public final es7 a(oj7 oj7Var) {
        return new js7(this.a.a(oj7Var), this.b, this.c);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof d46) {
            d46 d46Var = (d46) obj;
            if (d46Var.a.equals(this.a) && d46Var.b == this.b && d46Var.c == this.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + ((this.b.hashCode() + ((this.a.hashCode() + 93) * 31)) * 31);
    }
}
