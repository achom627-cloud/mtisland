package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class pv6 implements Map.Entry, Comparable {
    public final Comparable U;
    public Object V;
    public final /* synthetic */ ov6 W;

    public pv6(ov6 ov6Var, Comparable comparable, Object obj) {
        this.W = ov6Var;
        this.U = comparable;
        this.V = obj;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.U.compareTo(((pv6) obj).U);
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        boolean zEquals;
        boolean zEquals2;
        if (obj != this) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                Comparable comparable = this.U;
                if (comparable == null) {
                    zEquals = key == null;
                } else {
                    zEquals = comparable.equals(key);
                }
                if (zEquals) {
                    Object obj2 = this.V;
                    Object value = entry.getValue();
                    if (obj2 == null) {
                        zEquals2 = value == null;
                    } else {
                        zEquals2 = obj2.equals(value);
                    }
                    if (zEquals2) {
                    }
                }
            }
            return false;
        }
        return true;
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
        Comparable comparable = this.U;
        int iHashCode = comparable == null ? 0 : comparable.hashCode();
        Object obj = this.V;
        return iHashCode ^ (obj != null ? obj.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        this.W.b();
        Object obj2 = this.V;
        this.V = obj;
        return obj2;
    }

    public final String toString() {
        return this.U + "=" + this.V;
    }
}
