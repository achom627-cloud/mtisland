package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class me7 {
    public final hf1 a;
    public final boolean b;
    public final boolean c;
    public final boolean d;

    public me7(hf1 hf1Var, boolean z, boolean z2, boolean z3) {
        this.a = hf1Var;
        this.b = z;
        this.c = z2;
        this.d = z3;
    }

    public static me7 a(me7 me7Var, hf1 hf1Var, boolean z, boolean z2, int i) {
        if ((i & 1) != 0) {
            hf1Var = me7Var.a;
        }
        if ((i & 2) != 0) {
            z = me7Var.b;
        }
        boolean z3 = me7Var.c;
        if ((i & 8) != 0) {
            z2 = me7Var.d;
        }
        me7Var.getClass();
        hf1Var.getClass();
        return new me7(hf1Var, z, z3, z2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof me7)) {
            return false;
        }
        me7 me7Var = (me7) obj;
        return this.a.equals(me7Var.a) && this.b == me7Var.b && this.c == me7Var.c && this.d == me7Var.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + kq5.g(kq5.g(this.a.hashCode() * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        return "ThreeColorsState(color=" + this.a + ", isNightPreview=" + this.b + ", isEditing=" + this.c + ", isResetVisible=" + this.d + ")";
    }
}
