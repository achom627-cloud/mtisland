package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class f11 implements g11 {
    public final Map U;
    public final Map V;

    public f11(Map map, Map map2) {
        this.U = map;
        this.V = map2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f11)) {
            return false;
        }
        f11 f11Var = (f11) obj;
        return this.U.equals(f11Var.U) && this.V.equals(f11Var.V);
    }

    public final int hashCode() {
        return this.V.hashCode() + (this.U.hashCode() * 31);
    }

    public final String toString() {
        return "Success(deferred=" + this.U + ", outputSurfaceMap=" + this.V + ')';
    }
}
