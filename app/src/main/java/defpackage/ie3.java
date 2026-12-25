package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ie3 {
    public final vd6 a;
    public final sd6 b;
    public final cp0 c;

    public ie3(vd6 vd6Var, sd6 sd6Var, cp0 cp0Var) {
        vd6Var.getClass();
        sd6Var.getClass();
        cp0Var.getClass();
        this.a = vd6Var;
        this.b = sd6Var;
        this.c = cp0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ie3)) {
            return false;
        }
        ie3 ie3Var = (ie3) obj;
        return oz3.d(this.a, ie3Var.a) && oz3.d(this.b, ie3Var.b) && oz3.d(this.c, ie3Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "GlobalCapsuleSettings(sProfile=" + this.a + ", sParams=" + this.b + ", behaviour=" + this.c + ")";
    }
}
