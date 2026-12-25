package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class v11 implements g21 {
    public final j21 a;
    public final k21 b;

    static {
        g77 g77Var = k21.h1;
    }

    public v11(j21 j21Var, k21 k21Var) {
        j21Var.getClass();
        k21Var.getClass();
        this.a = j21Var;
        this.b = k21Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v11)) {
            return false;
        }
        v11 v11Var = (v11) obj;
        return this.a == v11Var.a && oz3.d(this.b, v11Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "CALL(gesture=" + this.a + ", card=" + this.b + ")";
    }
}
