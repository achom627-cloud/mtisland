package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class yw extends a35 {
    public final z25 a;
    public final y25 b;

    public yw(z25 z25Var, y25 y25Var) {
        this.a = z25Var;
        this.b = y25Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof a35) {
            a35 a35Var = (a35) obj;
            z25 z25Var = this.a;
            if (z25Var != null ? z25Var.equals(((yw) a35Var).a) : ((yw) a35Var).a == null) {
                y25 y25Var = this.b;
                if (y25Var != null ? y25Var.equals(((yw) a35Var).b) : ((yw) a35Var).b == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        z25 z25Var = this.a;
        int iHashCode = ((z25Var == null ? 0 : z25Var.hashCode()) ^ 1000003) * 1000003;
        y25 y25Var = this.b;
        return iHashCode ^ (y25Var != null ? y25Var.hashCode() : 0);
    }

    public final String toString() {
        return "NetworkConnectionInfo{networkType=" + this.a + ", mobileSubtype=" + this.b + "}";
    }
}
