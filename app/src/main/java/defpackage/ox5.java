package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ox5 implements qx5 {
    public final ph0 a;

    public ox5(ph0 ph0Var) {
        this.a = ph0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ox5) && oz3.d(this.a, ((ox5) obj).a);
    }

    public final int hashCode() {
        ph0 ph0Var = this.a;
        if (ph0Var == null) {
            return 0;
        }
        return Integer.hashCode(ph0Var.a);
    }

    public final String toString() {
        return "Error(lastCameraError=" + this.a + ')';
    }
}
