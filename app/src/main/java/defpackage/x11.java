package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class x11 implements g21 {
    public final j21 a;
    public final k21 b;

    static {
        g77 g77Var = k21.h1;
    }

    public x11(j21 j21Var, k21 k21Var) {
        j21Var.getClass();
        k21Var.getClass();
        this.a = j21Var;
        this.b = k21Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x11)) {
            return false;
        }
        x11 x11Var = (x11) obj;
        return this.a == x11Var.a && oz3.d(this.b, x11Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "CLOCK(gesture=" + this.a + ", card=" + this.b + ")";
    }
}
