package defpackage;

import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class kr8 extends AbstractCollection {
    public final /* synthetic */ int U = 0;
    public final AbstractMap V;

    public kr8(zo8 zo8Var) {
        this.V = zo8Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        int i = this.U;
        AbstractMap abstractMap = this.V;
        switch (i) {
            case 0:
                ((or8) abstractMap).clear();
                break;
            default:
                ((zo8) abstractMap).clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean contains(Object obj) {
        switch (this.U) {
            case 1:
                return ((zo8) this.V).containsValue(obj);
            default:
                return super.contains(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
        switch (this.U) {
            case 1:
                return ((zo8) this.V).isEmpty();
            default:
                return super.isEmpty();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        int i = this.U;
        AbstractMap abstractMap = this.V;
        switch (i) {
            case 0:
                or8 or8Var = (or8) abstractMap;
                Map mapD = or8Var.d();
                return mapD != null ? mapD.values().iterator() : new mq8(or8Var, 2);
            default:
                return new zt8(((zo8) abstractMap).entrySet().iterator());
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean remove(Object obj) {
        switch (this.U) {
            case 1:
                zo8 zo8Var = (zo8) this.V;
                try {
                    return super.remove(obj);
                } catch (UnsupportedOperationException unused) {
                    for (Map.Entry entry : zo8Var.entrySet()) {
                        if (u69.d(obj, entry.getValue())) {
                            zo8Var.remove(entry.getKey());
                            return true;
                        }
                    }
                    return false;
                }
            default:
                return super.remove(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean removeAll(Collection collection) {
        switch (this.U) {
            case 1:
                zo8 zo8Var = (zo8) this.V;
                try {
                    if (collection != null) {
                        return super.removeAll(collection);
                    }
                    throw null;
                } catch (UnsupportedOperationException unused) {
                    HashSet hashSet = new HashSet();
                    for (Map.Entry entry : zo8Var.entrySet()) {
                        if (collection.contains(entry.getValue())) {
                            hashSet.add(entry.getKey());
                        }
                    }
                    return zo8Var.X.b().removeAll(hashSet);
                }
            default:
                return super.removeAll(collection);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean retainAll(Collection collection) {
        switch (this.U) {
            case 1:
                zo8 zo8Var = (zo8) this.V;
                try {
                    if (collection != null) {
                        return super.retainAll(collection);
                    }
                    throw null;
                } catch (UnsupportedOperationException unused) {
                    HashSet hashSet = new HashSet();
                    for (Map.Entry entry : zo8Var.entrySet()) {
                        if (collection.contains(entry.getValue())) {
                            hashSet.add(entry.getKey());
                        }
                    }
                    return zo8Var.X.b().retainAll(hashSet);
                }
            default:
                return super.retainAll(collection);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        int i = this.U;
        AbstractMap abstractMap = this.V;
        switch (i) {
            case 0:
                return ((or8) abstractMap).size();
            default:
                return ((zo8) abstractMap).W.size();
        }
    }

    public kr8(or8 or8Var) {
        this.V = or8Var;
    }
}
