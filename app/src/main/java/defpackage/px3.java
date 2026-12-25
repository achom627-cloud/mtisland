package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class px3 {
    public static final px3 e = new px3(0, 0, 0, 0);
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    public px3(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof px3)) {
            return false;
        }
        px3 px3Var = (px3) obj;
        return this.a == px3Var.a && this.b == px3Var.b && this.c == px3Var.c && this.d == px3Var.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + hi0.x(this.c, hi0.x(this.b, Integer.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sbN = hi0.n(this.a, this.b, "IntRect.fromLTRB(", ", ", ", ");
        sbN.append(this.c);
        sbN.append(", ");
        sbN.append(this.d);
        sbN.append(")");
        return sbN.toString();
    }
}
