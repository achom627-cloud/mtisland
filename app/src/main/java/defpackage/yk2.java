package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class yk2 {
    public final int a;
    public final int b;
    public final dx2 c;

    public yk2(int i, int i2, dx2 dx2Var) {
        dx2Var.getClass();
        this.a = i;
        this.b = i2;
        this.c = dx2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yk2)) {
            return false;
        }
        yk2 yk2Var = (yk2) obj;
        return this.a == yk2Var.a && this.b == yk2Var.b && this.c == yk2Var.c;
    }

    public final int hashCode() {
        return this.c.hashCode() + hi0.x(this.b, Integer.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sbN = hi0.n(this.a, this.b, "DynamicCardVisual(icon=", ", title=", ", color=");
        sbN.append(this.c);
        sbN.append(")");
        return sbN.toString();
    }
}
