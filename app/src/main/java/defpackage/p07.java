package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
@wl6
public final class p07 {
    public static final o07 Companion = new o07();
    public final boolean a;
    public final boolean b;
    public final boolean c;

    public /* synthetic */ p07(int i, boolean z, boolean z2, boolean z3) {
        if ((i & 1) == 0) {
            this.a = false;
        } else {
            this.a = z;
        }
        if ((i & 2) == 0) {
            this.b = false;
        } else {
            this.b = z2;
        }
        if ((i & 4) == 0) {
            this.c = false;
        } else {
            this.c = z3;
        }
    }

    public static p07 a(p07 p07Var, boolean z, boolean z2, boolean z3, int i) {
        if ((i & 1) != 0) {
            z = p07Var.a;
        }
        if ((i & 2) != 0) {
            z2 = p07Var.b;
        }
        if ((i & 4) != 0) {
            z3 = p07Var.c;
        }
        return new p07(z, z2, z3);
    }

    public final boolean b(m07 m07Var) {
        m07Var.getClass();
        int iOrdinal = m07Var.ordinal();
        if (iOrdinal == 0) {
            return this.a;
        }
        if (iOrdinal == 1) {
            return this.b;
        }
        if (iOrdinal == 2) {
            return this.c;
        }
        ev2.m();
        return false;
    }

    public final p07 c(m07 m07Var, boolean z) {
        int iOrdinal = m07Var.ordinal();
        if (iOrdinal == 0) {
            return a(this, z, false, false, 6);
        }
        if (iOrdinal == 1) {
            return a(this, false, z, false, 5);
        }
        if (iOrdinal == 2) {
            return a(this, false, false, z, 3);
        }
        ev2.m();
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p07)) {
            return false;
        }
        p07 p07Var = (p07) obj;
        return this.a == p07Var.a && this.b == p07Var.b && this.c == p07Var.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + kq5.g(Boolean.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        return "StatusBarHiddenElements(clock=" + this.a + ", notifications=" + this.b + ", systemIcons=" + this.c + ")";
    }

    public p07(boolean z, boolean z2, boolean z3) {
        this.a = z;
        this.b = z2;
        this.c = z3;
    }
}
