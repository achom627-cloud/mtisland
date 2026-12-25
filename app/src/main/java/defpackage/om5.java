package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class om5 {
    public final jm5 a;
    public final cm5 b;

    public om5() {
        this(null, new cm5());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof om5)) {
            return false;
        }
        om5 om5Var = (om5) obj;
        return oz3.d(this.b, om5Var.b) && oz3.d(this.a, om5Var.a);
    }

    public final int hashCode() {
        jm5 jm5Var = this.a;
        int iHashCode = (jm5Var != null ? jm5Var.hashCode() : 0) * 31;
        cm5 cm5Var = this.b;
        return iHashCode + (cm5Var != null ? cm5Var.hashCode() : 0);
    }

    public final String toString() {
        return "PlatformTextStyle(spanStyle=" + this.a + ", paragraphSyle=" + this.b + ")";
    }

    public om5(jm5 jm5Var, cm5 cm5Var) {
        this.a = jm5Var;
        this.b = cm5Var;
    }
}
