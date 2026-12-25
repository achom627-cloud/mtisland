package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class p44 {
    public final Float a;
    public km2 b;

    public p44(Float f, km2 km2Var) {
        this.a = f;
        this.b = km2Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof p44)) {
            return false;
        }
        p44 p44Var = (p44) obj;
        return p44Var.a.equals(this.a) && oz3.d(p44Var.b, this.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + hi0.x(0, this.a.hashCode() * 31, 31);
    }
}
