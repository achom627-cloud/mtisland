package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class h44 {
    public static final h44 b = new h44(63, null);
    public final z83 a;

    public h44(int i, z83 z83Var) {
        this.a = (i & 1) != 0 ? null : z83Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof h44) {
            return this.a == ((h44) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        z83 z83Var = this.a;
        return (z83Var != null ? z83Var.hashCode() : 0) * 28629151;
    }
}
