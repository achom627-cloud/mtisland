package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class it5 implements jt5 {
    public final zz0 a;
    public final zz0 b;

    public it5(zz0 zz0Var, zz0 zz0Var2) {
        zz0Var.getClass();
        zz0Var2.getClass();
        this.a = zz0Var;
        this.b = zz0Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof it5)) {
            return false;
        }
        it5 it5Var = (it5) obj;
        return oz3.d(this.a, it5Var.a) && oz3.d(this.b, it5Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "RoundTrip(to=" + this.a + ", back=" + this.b + ")";
    }
}
