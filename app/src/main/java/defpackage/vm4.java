package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class vm4 extends wm4 {
    public final kt3 a;
    public final kt3 b;

    public vm4(kt3 kt3Var, kt3 kt3Var2) {
        this.a = kt3Var;
        this.b = kt3Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vm4)) {
            return false;
        }
        vm4 vm4Var = (vm4) obj;
        return this.a.equals(vm4Var.a) && this.b.equals(vm4Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Material(outlined=" + this.a + ", rounded=" + this.b + ")";
    }
}
