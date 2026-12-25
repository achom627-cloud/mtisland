package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class lb6 {
    public final float a;
    public final long b;
    public final d03 c;

    public lb6(float f, long j, d03 d03Var) {
        this.a = f;
        this.b = j;
        this.c = d03Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lb6)) {
            return false;
        }
        lb6 lb6Var = (lb6) obj;
        return Float.compare(this.a, lb6Var.a) == 0 && qh7.a(this.b, lb6Var.b) && oz3.d(this.c, lb6Var.c);
    }

    public final int hashCode() {
        int iHashCode = Float.hashCode(this.a) * 31;
        int i = qh7.c;
        return this.c.hashCode() + uq1.c(iHashCode, 31, this.b);
    }

    public final String toString() {
        return "Scale(scale=" + this.a + ", transformOrigin=" + qh7.b(this.b) + ", animationSpec=" + this.c + ")";
    }
}
