package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class z96 implements Map.Entry {
    public final Object U;
    public final oe4 V;
    public z96 W;
    public z96 X;

    public z96(k95 k95Var, oe4 oe4Var) {
        this.U = k95Var;
        this.V = oe4Var;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof z96) {
            z96 z96Var = (z96) obj;
            return this.U.equals(z96Var.U) && this.V == z96Var.V;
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
        return this.V.hashCode() ^ this.U.hashCode();
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        throw new UnsupportedOperationException("An entry modification is not supported");
    }

    public final String toString() {
        return this.U + "=" + this.V;
    }
}
