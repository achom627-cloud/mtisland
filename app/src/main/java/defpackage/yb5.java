package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class yb5 {
    public final gf1 a;
    public final boolean b;
    public final boolean c;
    public final boolean d;

    public yb5(gf1 gf1Var, boolean z, boolean z2, boolean z3) {
        this.a = gf1Var;
        this.b = z;
        this.c = z2;
        this.d = z3;
    }

    public static yb5 a(yb5 yb5Var, gf1 gf1Var, boolean z, boolean z2, int i) {
        if ((i & 1) != 0) {
            gf1Var = yb5Var.a;
        }
        if ((i & 2) != 0) {
            z = yb5Var.b;
        }
        boolean z3 = yb5Var.c;
        if ((i & 8) != 0) {
            z2 = yb5Var.d;
        }
        yb5Var.getClass();
        gf1Var.getClass();
        return new yb5(gf1Var, z, z3, z2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yb5)) {
            return false;
        }
        yb5 yb5Var = (yb5) obj;
        return this.a.equals(yb5Var.a) && this.b == yb5Var.b && this.c == yb5Var.c && this.d == yb5Var.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + kq5.g(kq5.g(this.a.hashCode() * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        return "OneDayNightColorState(color=" + this.a + ", isNightPreview=" + this.b + ", isEditing=" + this.c + ", isResetVisible=" + this.d + ")";
    }
}
