package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class t68 {
    public final Object a;
    public final int b;

    public t68(h68 h68Var, int i) {
        this.a = h68Var;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof t68)) {
            return false;
        }
        t68 t68Var = (t68) obj;
        return this.a == t68Var.a && this.b == t68Var.b;
    }

    public final int hashCode() {
        return (System.identityHashCode(this.a) * 65535) + this.b;
    }
}
