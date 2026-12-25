package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class b21 implements g21 {
    public final j21 a;
    public final k21 b;
    public final mw5 c;

    static {
        g77 g77Var = k21.h1;
    }

    public b21(j21 j21Var, k21 k21Var, mw5 mw5Var) {
        j21Var.getClass();
        k21Var.getClass();
        this.a = j21Var;
        this.b = k21Var;
        this.c = mw5Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b21)) {
            return false;
        }
        b21 b21Var = (b21) obj;
        return this.a == b21Var.a && oz3.d(this.b, b21Var.b) && this.c.equals(b21Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "PROGRESS_NOTIFICATION(gesture=" + this.a + ", card=" + this.b + ", notification=" + this.c + ")";
    }
}
