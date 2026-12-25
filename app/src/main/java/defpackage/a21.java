package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class a21 implements g21 {
    public final j21 a;
    public final k21 b;

    static {
        g77 g77Var = k21.h1;
    }

    public a21(j21 j21Var, k21 k21Var) {
        j21Var.getClass();
        k21Var.getClass();
        this.a = j21Var;
        this.b = k21Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a21)) {
            return false;
        }
        a21 a21Var = (a21) obj;
        return this.a == a21Var.a && oz3.d(this.b, a21Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "PLAYER_FULL(gesture=" + this.a + ", card=" + this.b + ")";
    }
}
