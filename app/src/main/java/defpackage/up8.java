package defpackage;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public class up8 extends AbstractCollection implements List {
    public final Object U;
    public Collection V;
    public final up8 W;
    public final Collection X;
    public final /* synthetic */ dq8 Y;
    public final /* synthetic */ dq8 Z;

    public up8(dq8 dq8Var, Object obj, List list, up8 up8Var) {
        this.Z = dq8Var;
        this.Y = dq8Var;
        this.U = obj;
        this.V = list;
        this.W = up8Var;
        this.X = up8Var == null ? null : up8Var.V;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        c();
        boolean zIsEmpty = this.V.isEmpty();
        boolean zAdd = this.V.add(obj);
        if (!zAdd || !zIsEmpty) {
            return zAdd;
        }
        b();
        return true;
    }

    @Override // java.util.List
    public final boolean addAll(int i, Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean zAddAll = ((List) this.V).addAll(i, collection);
        if (zAddAll) {
            this.V.size();
            if (size == 0) {
                b();
                return true;
            }
        }
        return zAddAll;
    }

    public final void b() {
        up8 up8Var = this.W;
        if (up8Var != null) {
            up8Var.b();
            return;
        }
        this.Y.W.put(this.U, this.V);
    }

    public final void c() {
        up8 up8Var = this.W;
        if (up8Var != null) {
            up8Var.c();
            if (up8Var.V == this.X) {
                return;
            }
            ev2.b();
            return;
        }
        if (this.V.isEmpty()) {
            Collection collection = (Collection) this.Y.W.get(this.U);
            if (collection != null) {
                this.V = collection;
            }
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        if (size() == 0) {
            return;
        }
        this.V.clear();
        e();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        c();
        return this.V.contains(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean containsAll(Collection collection) {
        c();
        return this.V.containsAll(collection);
    }

    public final void e() {
        up8 up8Var = this.W;
        if (up8Var != null) {
            up8Var.e();
        } else if (this.V.isEmpty()) {
            this.Y.W.remove(this.U);
        }
    }

    @Override // java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        c();
        return this.V.equals(obj);
    }

    @Override // java.util.List
    public final Object get(int i) {
        c();
        return ((List) this.V).get(i);
    }

    @Override // java.util.Collection, java.util.List
    public final int hashCode() {
        c();
        return this.V.hashCode();
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        c();
        return ((List) this.V).indexOf(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        c();
        return new wo8(this);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        c();
        return ((List) this.V).lastIndexOf(obj);
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        c();
        return new rp8(this);
    }

    @Override // java.util.List
    public final Object remove(int i) {
        c();
        Object objRemove = ((List) this.V).remove(i);
        e();
        return objRemove;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        size();
        boolean zRemoveAll = this.V.removeAll(collection);
        if (zRemoveAll) {
            this.V.size();
            e();
        }
        return zRemoveAll;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        collection.getClass();
        size();
        boolean zRetainAll = this.V.retainAll(collection);
        if (zRetainAll) {
            this.V.size();
            e();
        }
        return zRetainAll;
    }

    @Override // java.util.List
    public final Object set(int i, Object obj) {
        c();
        return ((List) this.V).set(i, obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        c();
        return this.V.size();
    }

    @Override // java.util.List
    public final List subList(int i, int i2) {
        c();
        List listSubList = ((List) this.V).subList(i, i2);
        up8 up8Var = this.W;
        if (up8Var == null) {
            up8Var = this;
        }
        boolean z = listSubList instanceof RandomAccess;
        Object obj = this.U;
        dq8 dq8Var = this.Z;
        return z ? new hp8(dq8Var, obj, listSubList, up8Var) : new up8(dq8Var, obj, listSubList, up8Var);
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        c();
        return this.V.toString();
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i) {
        c();
        return new rp8(this, i);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        c();
        boolean zRemove = this.V.remove(obj);
        if (zRemove) {
            e();
        }
        return zRemove;
    }

    @Override // java.util.List
    public final void add(int i, Object obj) {
        c();
        boolean zIsEmpty = this.V.isEmpty();
        ((List) this.V).add(i, obj);
        if (zIsEmpty) {
            b();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean zAddAll = this.V.addAll(collection);
        if (zAddAll) {
            this.V.size();
            if (size == 0) {
                b();
                return true;
            }
        }
        return zAddAll;
    }
}
