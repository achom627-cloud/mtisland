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
public final class pd4 extends p0 implements RandomAccess, Serializable {
    public static final pd4 X;
    public Object[] U;
    public int V;
    public boolean W;

    static {
        pd4 pd4Var = new pd4(0);
        pd4Var.W = true;
        X = pd4Var;
    }

    public pd4(int i) {
        if (i >= 0) {
            this.U = new Object[i];
        } else {
            ev2.o("capacity must be non-negative.");
            throw null;
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        j();
        int i2 = this.V;
        if (i < 0 || i > i2) {
            ev2.j(hi0.i(i, i2, "index: ", ", size: "));
            return;
        }
        ((AbstractList) this).modCount++;
        k(i, 1);
        this.U[i] = obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        collection.getClass();
        j();
        int i2 = this.V;
        if (i < 0 || i > i2) {
            ev2.j(hi0.i(i, i2, "index: ", ", size: "));
            return false;
        }
        int size = collection.size();
        h(i, collection, size);
        return size > 0;
    }

    @Override // defpackage.p0
    public final int b() {
        return this.V;
    }

    @Override // defpackage.p0
    public final Object c(int i) {
        j();
        int i2 = this.V;
        if (i >= 0 && i < i2) {
            return l(i);
        }
        ev2.j(hi0.i(i, i2, "index: ", ", size: "));
        return null;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        j();
        m(0, this.V);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof List) {
            List list = (List) obj;
            Object[] objArr = this.U;
            int i = this.V;
            if (i == list.size()) {
                for (int i2 = 0; i2 < i; i2++) {
                    if (oz3.d(objArr[i2], list.get(i2))) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        int i2 = this.V;
        if (i >= 0 && i < i2) {
            return this.U[i];
        }
        ev2.j(hi0.i(i, i2, "index: ", ", size: "));
        return null;
    }

    public final void h(int i, Collection collection, int i2) {
        ((AbstractList) this).modCount++;
        k(i, i2);
        Iterator it = collection.iterator();
        for (int i3 = 0; i3 < i2; i3++) {
            this.U[i + i3] = it.next();
        }
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        Object[] objArr = this.U;
        int i = this.V;
        int iHashCode = 1;
        for (int i2 = 0; i2 < i; i2++) {
            Object obj = objArr[i2];
            iHashCode = (iHashCode * 31) + (obj != null ? obj.hashCode() : 0);
        }
        return iHashCode;
    }

    public final void i(int i, Object obj) {
        ((AbstractList) this).modCount++;
        k(i, 1);
        this.U[i] = obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        for (int i = 0; i < this.V; i++) {
            if (oz3.d(this.U[i], obj)) {
                return i;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return this.V == 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    public final void j() {
        if (this.W) {
            b66.b();
        }
    }

    public final void k(int i, int i2) {
        int i3 = this.V + i2;
        if (i3 < 0) {
            throw new OutOfMemoryError();
        }
        Object[] objArr = this.U;
        if (i3 > objArr.length) {
            int length = objArr.length;
            int i4 = length + (length >> 1);
            if (i4 - i3 < 0) {
                i4 = i3;
            }
            if (i4 - 2147483639 > 0) {
                i4 = i3 > 2147483639 ? Integer.MAX_VALUE : 2147483639;
            }
            this.U = Arrays.copyOf(objArr, i4);
        }
        Object[] objArr2 = this.U;
        bt.k(i + i2, i, this.V, objArr2, objArr2);
        this.V += i2;
    }

    public final Object l(int i) {
        ((AbstractList) this).modCount++;
        Object[] objArr = this.U;
        Object obj = objArr[i];
        bt.k(i, i + 1, this.V, objArr, objArr);
        Object[] objArr2 = this.U;
        int i2 = this.V - 1;
        objArr2.getClass();
        objArr2[i2] = null;
        this.V--;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        for (int i = this.V - 1; i >= 0; i--) {
            if (oz3.d(this.U[i], obj)) {
                return i;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        int i2 = this.V;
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
        Object[] objArr = this.U;
        bt.k(i, i + i2, this.V, objArr, objArr);
        Object[] objArr2 = this.U;
        int i3 = this.V;
        kaa.d(objArr2, i3 - i2, i3);
        this.V -= i2;
    }

    public final int n(int i, int i2, Collection collection, boolean z) {
        Object[] objArr;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            objArr = this.U;
            if (i3 >= i2) {
                break;
            }
            int i5 = i + i3;
            if (collection.contains(objArr[i5]) == z) {
                Object[] objArr2 = this.U;
                i3++;
                objArr2[i4 + i] = objArr2[i5];
                i4++;
            } else {
                i3++;
            }
        }
        int i6 = i2 - i4;
        bt.k(i + i4, i2 + i, this.V, objArr, objArr);
        Object[] objArr3 = this.U;
        int i7 = this.V;
        kaa.d(objArr3, i7 - i6, i7);
        if (i6 > 0) {
            ((AbstractList) this).modCount++;
        }
        this.V -= i6;
        return i6;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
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
        j();
        return n(0, this.V, collection, false) > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        collection.getClass();
        j();
        return n(0, this.V, collection, true) > 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        j();
        int i2 = this.V;
        if (i < 0 || i >= i2) {
            ev2.j(hi0.i(i, i2, "index: ", ", size: "));
            return null;
        }
        Object[] objArr = this.U;
        Object obj2 = objArr[i];
        objArr[i] = obj;
        return obj2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final List subList(int i, int i2) {
        py9.f(i, i2, this.V);
        return new od4(this.U, i, i2 - i, null, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] objArr) {
        objArr.getClass();
        int length = objArr.length;
        int i = this.V;
        Object[] objArr2 = this.U;
        if (length < i) {
            Object[] objArrCopyOfRange = Arrays.copyOfRange(objArr2, 0, i, objArr.getClass());
            objArrCopyOfRange.getClass();
            return objArrCopyOfRange;
        }
        bt.k(0, 0, i, objArr2, objArr);
        int i2 = this.V;
        if (i2 < objArr.length) {
            objArr[i2] = null;
        }
        return objArr;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return kaa.a(this.U, 0, this.V, this);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        j();
        int i = this.V;
        ((AbstractList) this).modCount++;
        k(i, 1);
        this.U[i] = obj;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        return bt.r(this.U, 0, this.V);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        collection.getClass();
        j();
        int size = collection.size();
        h(this.V, collection, size);
        return size > 0;
    }
}
