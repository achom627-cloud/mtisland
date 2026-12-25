package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class rc0 {
    public final k35 a;

    public rc0(k35 k35Var) {
        this.a = k35Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof rc0) && oz3.d(this.a, ((rc0) obj).a);
    }

    public final int hashCode() {
        k35 k35Var = this.a;
        if (k35Var != null) {
            return k35Var.hashCode();
        }
        return 0;
    }

    public final String toString() {
        return "ReadResult(request=null, response=" + this.a + ")";
    }
}
