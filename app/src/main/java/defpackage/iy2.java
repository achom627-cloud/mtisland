package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class iy2 implements Map.Entry, h34 {
    public final Object U;
    public final hc4 V;
    public iy2 W;
    public iy2 X;
    public boolean Y;

    public iy2(ec4 ec4Var, hc4 hc4Var) {
        this.U = ec4Var;
        this.V = hc4Var;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof iy2) {
            iy2 iy2Var = (iy2) obj;
            return oz3.d(this.U, iy2Var.U) && this.V == iy2Var.V;
        }
        return false;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.U;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.V;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Object obj = this.U;
        return this.V.hashCode() + ((obj == null ? 0 : obj.hashCode()) * 31);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final String toString() {
        return "Entry(key=" + this.U + ", value=" + this.V + ")";
    }
}
