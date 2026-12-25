package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class sc0 {
    public static final sc0 b = new sc0();
    public final k35 a;

    public sc0() {
        this.a = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof sc0) {
            return oz3.d(this.a, ((sc0) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        k35 k35Var = this.a;
        if (k35Var != null) {
            return k35Var.hashCode();
        }
        return 0;
    }

    public final String toString() {
        return "WriteResult(response=" + this.a + ")";
    }

    public sc0(k35 k35Var) {
        this.a = k35Var;
    }
}
