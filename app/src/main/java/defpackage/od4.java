package defpackage;

import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class od4 extends p0 implements RandomAccess, Serializable {
    public Object[] U;
    public final int V;
    public int W;
    public final od4 X;
    public final pd4 Y;

    public od4(Object[] objArr, int i, int i2, od4 od4Var, pd4 pd4Var) {
        objArr.getClass();
        pd4Var.getClass();
        this.U = objArr;
        this.V = i;
        this.W = i2;
        this.X = od4Var;
        this.Y = pd4Var;
        ((AbstractList) this).modCount = ((AbstractList) pd4Var).modCount;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        k();
        j();
        int i2 = this.W;
        if (i < 0 || i > i2) {
            ev2.j(hi0.i(i, i2, "index: ", ", size: "));
        } else {
            i(this.V + i, obj);
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        collection.getClass();
        k();
        j();
        int i2 = this.W;
        if (i < 0 || i > i2) {
            ev2.j(hi0.i(i, i2, "index: ", ", size: "));
            return false;
        }
        int size = collection.size();
        h(this.V + i, collection, size);
        return size > 0;
    }

    @Override // defpackage.p0
    public final int b() {
        j();
        return this.W;
    }

    @Override // defpackage.p0
    public final Object c(int i) {
        k();
        j();
        int i2 = this.W;
        if (i >= 0 && i < i2) {
            return l(this.V + i);
        }
        ev2.j(hi0.i(i, i2, "index: ", ", size: "));
        return null;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        k();
        j();
        m(this.V, this.W);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        j();
        if (obj == this) {
            return true;
        }
        if (obj instanceof List) {
            List list = (List) obj;
            Object[] objArr = this.U;
            int i = this.W;
            if (i == list.size()) {
                for (int i2 = 0; i2 < i; i2++) {
                    if (oz3.d(objArr[this.V + i2], list.get(i2))) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        j();
        int i2 = this.W;
        if (i >= 0 && i < i2) {
            return this.U[this.V + i];
        }
        ev2.j(hi0.i(i, i2, "index: ", ", size: "));
        return null;
    }

    public final void h(int i, Collection collection, int i2) {
        ((AbstractList) this).modCount++;
        pd4 pd4Var = this.Y;
        od4 od4Var = this.X;
        if (od4Var != null) {
            od4Var.h(i, collection, i2);
        } else {
            pd4 pd4Var2 = pd4.X;
            pd4Var.h(i, collection, i2);
        }
        this.U = pd4Var.U;
        this.W += i2;
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        j();
        Object[] objArr = this.U;
        int i = this.W;
        int iHashCode = 1;
        for (int i2 = 0; i2 < i; i2++) {
            Object obj = objArr[this.V + i2];
            iHashCode = (iHashCode * 31) + (obj != null ? obj.hashCode() : 0);
        }
        return iHashCode;
    }

    public final void i(int i, Object obj) {
        ((AbstractList) this).modCount++;
        pd4 pd4Var = this.Y;
        od4 od4Var = this.X;
        if (od4Var != null) {
            od4Var.i(i, obj);
        } else {
            pd4 pd4Var2 = pd4.X;
            pd4Var.i(i, obj);
        }
        this.U = pd4Var.U;
        this.W++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        j();
        for (int i = 0; i < this.W; i++) {
            if (oz3.d(this.U[this.V + i], obj)) {
                return i;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        j();
        return this.W == 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    public final void j() {
        if (((AbstractList) this.Y).modCount == ((AbstractList) this).modCount) {
            return;
        }
        ev2.b();
    }

    public final void k() {
        if (this.Y.W) {
            b66.b();
        }
    }

    public final Object l(int i) {
        Object objL;
        ((AbstractList) this).modCount++;
        od4 od4Var = this.X;
        if (od4Var != null) {
            objL = od4Var.l(i);
        } else {
            pd4 pd4Var = pd4.X;
            objL = this.Y.l(i);
        }
        this.W--;
        return objL;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        j();
        for (int i = this.W - 1; i >= 0; i--) {
            if (oz3.d(this.U[this.V + i], obj)) {
                return i;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        j();
        int i2 = this.W;
        if (i >= 0 && i <= i2) {
            return new hk3(this, i);
        }
        ev2.j(hi0.i(i, i2, "index: ", ", size: "));
        return null;
    }

    public final void m(int i, int i2) {
        if (i2 > 0) {
            ((AbstractList) this).modCount++;
        }
        od4 od4Var = this.X;
        if (od4Var != null) {
            od4Var.m(i, i2);
        } else {
            pd4 pd4Var = pd4.X;
            this.Y.m(i, i2);
        }
        this.W -= i2;
    }

    public final int n(int i, int i2, Collection collection, boolean z) {
        int iN;
        od4 od4Var = this.X;
        if (od4Var != null) {
            iN = od4Var.n(i, i2, collection, z);
        } else {
            pd4 pd4Var = pd4.X;
            iN = this.Y.n(i, i2, collection, z);
        }
        if (iN > 0) {
            ((AbstractList) this).modCount++;
        }
        this.W -= iN;
        return iN;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        k();
        j();
        int iIndexOf = indexOf(obj);
        if (iIndexOf >= 0) {
            c(iIndexOf);
        }
        return iIndexOf >= 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        collection.getClass();
        k();
        j();
        return n(this.V, this.W, collection, false) > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        collection.getClass();
        k();
        j();
        return n(this.V, this.W, collection, true) > 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        k();
        j();
        int i2 = this.W;
        if (i < 0 || i >= i2) {
            ev2.j(hi0.i(i, i2, "index: ", ", size: "));
            return null;
        }
        Object[] objArr = this.U;
        int i3 = this.V;
        Object obj2 = objArr[i3 + i];
        objArr[i3 + i] = obj;
        return obj2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final List subList(int i, int i2) {
        py9.f(i, i2, this.W);
        return new od4(this.U, this.V + i, i2 - i, this, this.Y);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] objArr) {
        objArr.getClass();
        j();
        int length = objArr.length;
        int i = this.W;
        Object[] objArr2 = this.U;
        int i2 = this.V;
        if (length < i) {
            Object[] objArrCopyOfRange = Arrays.copyOfRange(objArr2, i2, i + i2, objArr.getClass());
            objArrCopyOfRange.getClass();
            return objArrCopyOfRange;
        }
        bt.k(0, i2, i + i2, objArr2, objArr);
        int i3 = this.W;
        if (i3 < objArr.length) {
            objArr[i3] = null;
        }
        return objArr;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        j();
        return kaa.a(this.U, this.V, this.W, this);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        k();
        j();
        i(this.V + this.W, obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        j();
        Object[] objArr = this.U;
        int i = this.W;
        int i2 = this.V;
        return bt.r(objArr, i2, i + i2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        collection.getClass();
        k();
        j();
        int size = collection.size();
        h(this.V + this.W, collection, size);
        return size > 0;
    }
}
