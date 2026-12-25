package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class vf7 {
    public final boolean a;
    public final int b;
    public final x83 c;
    public final boolean d;

    public vf7(boolean z, int i, x83 x83Var, boolean z2) {
        x83Var.getClass();
        this.a = z;
        this.b = i;
        this.c = x83Var;
        this.d = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vf7)) {
            return false;
        }
        vf7 vf7Var = (vf7) obj;
        return this.a == vf7Var.a && this.b == vf7Var.b && oz3.d(this.c, vf7Var.c) && this.d == vf7Var.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + ((this.c.hashCode() + hi0.x(this.b, Boolean.hashCode(this.a) * 31, 31)) * 31);
    }

    public final String toString() {
        return "TitleColumnButton(isVisible=" + this.a + ", titleTextResource=" + this.b + ", onClick=" + this.c + ", isQuiet=" + this.d + ")";
    }
}
