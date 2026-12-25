package defpackage;

import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.function.BiFunction;
import java.util.function.Function;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class wl4 implements Map, h34 {
    public final hy4 U;
    public at2 V;
    public at2 W;
    public o37 X;

    public wl4(hy4 hy4Var) {
        hy4Var.getClass();
        this.U = hy4Var;
    }

    @Override // java.util.Map
    public final void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final Object compute(Object obj, BiFunction biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final Object computeIfAbsent(Object obj, Function function) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final Object computeIfPresent(Object obj, BiFunction biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return this.U.c(obj);
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return this.U.d(obj);
    }

    @Override // java.util.Map
    public final Set entrySet() {
        at2 at2Var = this.V;
        if (at2Var != null) {
            return at2Var;
        }
        at2 at2Var2 = new at2(this.U, 0);
        this.V = at2Var2;
        return at2Var2;
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || wl4.class != obj.getClass()) {
            return false;
        }
        return oz3.d(this.U, ((wl4) obj).U);
    }

    @Override // java.util.Map
    public final Object get(Object obj) {
        return this.U.g(obj);
    }

    @Override // java.util.Map
    public final int hashCode() {
        return this.U.hashCode();
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return this.U.i();
    }

    @Override // java.util.Map
    public final Set keySet() {
        at2 at2Var = this.W;
        if (at2Var != null) {
            return at2Var;
        }
        at2 at2Var2 = new at2(this.U, 1);
        this.W = at2Var2;
        return at2Var2;
    }

    @Override // java.util.Map
    public final Object merge(Object obj, Object obj2, BiFunction biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final Object putIfAbsent(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final Object replace(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final void replaceAll(BiFunction biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final int size() {
        return this.U.e;
    }

    public final String toString() {
        return this.U.toString();
    }

    @Override // java.util.Map
    public final Collection values() {
        o37 o37Var = this.X;
        if (o37Var != null) {
            return o37Var;
        }
        o37 o37Var2 = new o37(this.U);
        this.X = o37Var2;
        return o37Var2;
    }

    @Override // java.util.Map
    public final boolean remove(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final boolean replace(Object obj, Object obj2, Object obj3) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
