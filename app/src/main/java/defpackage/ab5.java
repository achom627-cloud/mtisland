package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ab5 extends x29 {
    public final za5 c;
    public final fc4 d;

    public ab5(fc4 fc4Var, za5 za5Var) {
        za5Var.getClass();
        this.c = za5Var;
        this.d = fc4Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ab5)) {
            return false;
        }
        ab5 ab5Var = (ab5) obj;
        return oz3.d(this.c, ab5Var.c) && oz3.d(this.d, ab5Var.d);
    }

    public final int hashCode() {
        int iHashCode = this.c.hashCode() * 31;
        fc4 fc4Var = this.d;
        return iHashCode + (fc4Var == null ? 0 : fc4Var.hashCode());
    }

    public final String toString() {
        return "OnBackPressedCallbackInfo(callback=" + this.c + ", owner=" + this.d + ')';
    }
}
