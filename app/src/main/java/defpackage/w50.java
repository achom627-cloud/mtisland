package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class w50 {
    public final float a;
    public final ex6 b;

    public w50(float f, ex6 ex6Var) {
        this.a = f;
        this.b = ex6Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w50)) {
            return false;
        }
        w50 w50Var = (w50) obj;
        return ch2.b(this.a, w50Var.a) && this.b.equals(w50Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Float.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "BorderStroke(width=" + ch2.c(this.a) + ", brush=" + this.b + ")";
    }
}
