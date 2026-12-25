package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class z20 {
    public final float a;

    public z20(float f) {
        this.a = f;
    }

    public final int a(int i, int i2, d64 d64Var) {
        float f = (i2 - i) / 2.0f;
        d64 d64Var2 = d64.U;
        float f2 = this.a;
        if (d64Var != d64Var2) {
            f2 *= -1.0f;
        }
        return Math.round((1.0f + f2) * f);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof z20) && Float.compare(this.a, ((z20) obj).a) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.a);
    }

    public final String toString() {
        return uq1.j("Horizontal(bias=", this.a, ")");
    }
}
