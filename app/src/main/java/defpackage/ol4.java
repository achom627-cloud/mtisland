package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ol4 implements Map.Entry, h34 {
    public final Object U;
    public final Object V;

    public ol4(Object obj, Object obj2) {
        this.U = obj;
        this.V = obj2;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ol4)) {
            return false;
        }
        ol4 ol4Var = (ol4) obj;
        return oz3.d(this.U, ol4Var.U) && oz3.d(this.V, ol4Var.V);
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
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Object obj2 = this.V;
        return iHashCode + (obj2 != null ? obj2.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final String toString() {
        return "MapEntry(key=" + this.U + ", value=" + this.V + ')';
    }
}
