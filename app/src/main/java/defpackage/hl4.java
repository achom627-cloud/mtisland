package defpackage;

import java.util.ConcurrentModificationException;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class hl4 implements Map.Entry, k34 {
    public final jl4 U;
    public final int V;
    public final int W;

    public hl4(jl4 jl4Var, int i) {
        jl4Var.getClass();
        this.U = jl4Var;
        this.V = i;
        this.W = jl4Var.b0;
    }

    public final void a() {
        if (this.U.b0 != this.W) {
            throw new ConcurrentModificationException("The backing map has been modified after this entry was obtained.");
        }
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        return oz3.d(entry.getKey(), getKey()) && oz3.d(entry.getValue(), getValue());
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        a();
        return this.U.U[this.V];
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        a();
        Object[] objArr = this.U.V;
        objArr.getClass();
        return objArr[this.V];
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Object key = getKey();
        int iHashCode = key != null ? key.hashCode() : 0;
        Object value = getValue();
        return iHashCode ^ (value != null ? value.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        a();
        jl4 jl4Var = this.U;
        jl4Var.c();
        Object[] objArr = jl4Var.V;
        if (objArr == null) {
            int length = jl4Var.U.length;
            if (length < 0) {
                ev2.o("capacity must be non-negative.");
                return null;
            }
            objArr = new Object[length];
            jl4Var.V = objArr;
        }
        int i = this.V;
        Object obj2 = objArr[i];
        objArr[i] = obj;
        return obj2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getKey());
        sb.append('=');
        sb.append(getValue());
        return sb.toString();
    }
}
