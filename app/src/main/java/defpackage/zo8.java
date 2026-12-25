package defpackage;

import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.RandomAccess;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class zo8 extends AbstractMap {
    public transient to8 U;
    public transient kr8 V;
    public final transient Map W;
    public final /* synthetic */ dq8 X;

    public zo8(dq8 dq8Var, Map map) {
        this.X = dq8Var;
        this.W = map;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        Map map = this.W;
        dq8 dq8Var = this.X;
        if (map != dq8Var.W) {
            wo8 wo8Var = new wo8(this);
            while (wo8Var.hasNext()) {
                wo8Var.next();
                wo8Var.remove();
            }
            return;
        }
        or8 or8Var = dq8Var.W;
        Iterator it = or8Var.values().iterator();
        while (it.hasNext()) {
            ((Collection) it.next()).clear();
        }
        or8Var.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Map map = this.W;
        map.getClass();
        try {
            return map.containsKey(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        to8 to8Var = this.U;
        if (to8Var != null) {
            return to8Var;
        }
        to8 to8Var2 = new to8(this);
        this.U = to8Var2;
        return to8Var2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        return this == obj || this.W.equals(obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Object obj2;
        Map map = this.W;
        map.getClass();
        try {
            obj2 = map.get(obj);
        } catch (ClassCastException | NullPointerException unused) {
            obj2 = null;
        }
        Collection collection = (Collection) obj2;
        if (collection == null) {
            return null;
        }
        dq8 dq8Var = this.X;
        dq8Var.getClass();
        List list = (List) collection;
        return list instanceof RandomAccess ? new hp8(dq8Var, obj, list, null) : new up8(dq8Var, obj, list, null);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        return this.W.hashCode();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        return this.X.b();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object remove(Object obj) {
        Collection collection = (Collection) this.W.remove(obj);
        if (collection == null) {
            return null;
        }
        this.X.getClass();
        ArrayList arrayList = new ArrayList(3);
        arrayList.addAll(collection);
        collection.size();
        collection.clear();
        return arrayList;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.W.size();
    }

    @Override // java.util.AbstractMap
    public final String toString() {
        return this.W.toString();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        kr8 kr8Var = this.V;
        if (kr8Var != null) {
            return kr8Var;
        }
        kr8 kr8Var2 = new kr8(this);
        this.V = kr8Var2;
        return kr8Var2;
    }
}
