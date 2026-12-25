package defpackage;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ch5 implements Serializable {
    public final Object U;
    public final Object V;

    public ch5(Object obj, Object obj2) {
        this.U = obj;
        this.V = obj2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ch5)) {
            return false;
        }
        ch5 ch5Var = (ch5) obj;
        return oz3.d(this.U, ch5Var.U) && oz3.d(this.V, ch5Var.V);
    }

    public final int hashCode() {
        Object obj = this.U;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Object obj2 = this.V;
        return iHashCode + (obj2 != null ? obj2.hashCode() : 0);
    }

    public final String toString() {
        return "(" + this.U + ", " + this.V + ')';
    }
}
