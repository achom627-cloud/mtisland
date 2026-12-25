package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class pf2 {
    public final float a;
    public final qw5 b;
    public final qw5 c;

    public pf2(float f, qw5 qw5Var, qw5 qw5Var2) {
        this.a = f;
        this.b = qw5Var;
        this.c = qw5Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pf2)) {
            return false;
        }
        pf2 pf2Var = (pf2) obj;
        return Float.compare(this.a, pf2Var.a) == 0 && this.b.equals(pf2Var.b) && this.c.equals(pf2Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (Float.hashCode(this.a) * 31)) * 31);
    }

    public final String toString() {
        return "DistanceVertex(distance=" + this.a + ", f1=" + this.b + ", f2=" + this.c + ')';
    }
}
