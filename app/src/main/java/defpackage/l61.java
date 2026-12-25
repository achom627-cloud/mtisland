package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class l61 {
    public final rg1 a;
    public final boolean b;
    public final boolean c;

    public l61(rg1 rg1Var, boolean z, boolean z2) {
        rg1Var.getClass();
        this.a = rg1Var;
        this.b = z;
        this.c = z2;
    }

    public static l61 a(l61 l61Var, rg1 rg1Var, boolean z, boolean z2, int i) {
        if ((i & 1) != 0) {
            rg1Var = l61Var.a;
        }
        if ((i & 2) != 0) {
            z = l61Var.b;
        }
        if ((i & 4) != 0) {
            z2 = l61Var.c;
        }
        l61Var.getClass();
        rg1Var.getClass();
        return new l61(rg1Var, z, z2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l61)) {
            return false;
        }
        l61 l61Var = (l61) obj;
        return this.a == l61Var.a && this.b == l61Var.b && this.c == l61Var.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + kq5.g(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return "ChangeColorState(editColorType=" + this.a + ", isNightPreview=" + this.b + ", isResetVisible=" + this.c + ")";
    }
}
