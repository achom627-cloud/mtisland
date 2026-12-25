package defpackage;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ij7 implements Serializable {
    public final Object U;
    public final Object V;
    public final Object W;

    public ij7(Object obj, Object obj2, Object obj3) {
        this.U = obj;
        this.V = obj2;
        this.W = obj3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ij7)) {
            return false;
        }
        ij7 ij7Var = (ij7) obj;
        return oz3.d(this.U, ij7Var.U) && oz3.d(this.V, ij7Var.V) && oz3.d(this.W, ij7Var.W);
    }

    public final int hashCode() {
        Object obj = this.U;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Object obj2 = this.V;
        int iHashCode2 = (iHashCode + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Object obj3 = this.W;
        return iHashCode2 + (obj3 != null ? obj3.hashCode() : 0);
    }

    public final String toString() {
        return "(" + this.U + ", " + this.V + ", " + this.W + ')';
    }
}
