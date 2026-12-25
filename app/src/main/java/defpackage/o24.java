package defpackage;

import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.function.BiFunction;
import java.util.function.Function;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
@wl6(with = q24.class)
public final class o24 extends z14 implements Map<String, z14>, h34 {
    public static final n24 Companion = new n24();
    public final Map U;

    public o24(Map map) {
        map.getClass();
        this.U = map;
    }

    @Override // java.util.Map
    public final void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ z14 compute(String str, BiFunction<? super String, ? super z14, ? extends z14> biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ z14 computeIfAbsent(String str, Function<? super String, ? extends z14> function) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ z14 computeIfPresent(String str, BiFunction<? super String, ? super z14, ? extends z14> biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        if (!(obj instanceof String)) {
            return false;
        }
        return this.U.containsKey((String) obj);
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        if (!(obj instanceof z14)) {
            return false;
        }
        return this.U.containsValue((z14) obj);
    }

    @Override // java.util.Map
    public final Set<Map.Entry<String, z14>> entrySet() {
        return this.U.entrySet();
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        return oz3.d(this.U, obj);
    }

    @Override // java.util.Map
    public final z14 get(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        return (z14) this.U.get((String) obj);
    }

    @Override // java.util.Map
    public final int hashCode() {
        return this.U.hashCode();
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return this.U.isEmpty();
    }

    @Override // java.util.Map
    public final Set<String> keySet() {
        return this.U.keySet();
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ z14 merge(String str, z14 z14Var, BiFunction<? super z14, ? super z14, ? extends z14> biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ z14 put(String str, z14 z14Var) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final void putAll(Map<? extends String, ? extends z14> map) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ z14 putIfAbsent(String str, z14 z14Var) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final z14 remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ z14 replace(String str, z14 z14Var) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final void replaceAll(BiFunction<? super String, ? super z14, ? extends z14> biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final int size() {
        return this.U.size();
    }

    public final String toString() {
        return df1.O(this.U.entrySet(), ",", "{", "}", new an3(22), 24);
    }

    @Override // java.util.Map
    public final Collection<z14> values() {
        return this.U.values();
    }

    @Override // java.util.Map
    public final boolean remove(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ boolean replace(String str, z14 z14Var, z14 z14Var2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
