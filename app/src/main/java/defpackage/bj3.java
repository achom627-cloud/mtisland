package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class bj3 {
    public static final ic0 d;
    public static final ic0 e;
    public static final ic0 f;
    public static final ic0 g;
    public static final ic0 h;
    public static final ic0 i;
    public final ic0 a;
    public final ic0 b;
    public final int c;

    static {
        ic0 ic0Var = ic0.X;
        d = cn2.u(":");
        e = cn2.u(":status");
        f = cn2.u(":method");
        g = cn2.u(":path");
        h = cn2.u(":scheme");
        i = cn2.u(":authority");
    }

    public bj3(ic0 ic0Var, ic0 ic0Var2) {
        ic0Var.getClass();
        ic0Var2.getClass();
        this.a = ic0Var;
        this.b = ic0Var2;
        this.c = ic0Var2.d() + ic0Var.d() + 32;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bj3)) {
            return false;
        }
        bj3 bj3Var = (bj3) obj;
        return oz3.d(this.a, bj3Var.a) && oz3.d(this.b, bj3Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return this.a.s() + ": " + this.b.s();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public bj3(String str, String str2) {
        this(cn2.u(str), cn2.u(str2));
        ic0 ic0Var = ic0.X;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public bj3(ic0 ic0Var, String str) {
        this(ic0Var, cn2.u(str));
        ic0Var.getClass();
        str.getClass();
        ic0 ic0Var2 = ic0.X;
    }
}
