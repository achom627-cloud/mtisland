package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ft5 implements jt5 {
    public final zz0 a;

    public ft5(zz0 zz0Var) {
        zz0Var.getClass();
        this.a = zz0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ft5) && oz3.d(this.a, ((ft5) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "GoTo(state=" + this.a + ")";
    }
}
