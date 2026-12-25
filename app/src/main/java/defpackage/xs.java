package defpackage;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class xs implements Collection {
    public final /* synthetic */ ys U;

    public xs(ys ysVar) {
        this.U = ysVar;
    }

    @Override // java.util.Collection
    public final boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public final void clear() {
        this.U.clear();
    }

    @Override // java.util.Collection
    public final boolean contains(Object obj) {
        return this.U.a(obj) >= 0;
    }

    @Override // java.util.Collection
    public final boolean containsAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection
    public final boolean isEmpty() {
        return this.U.isEmpty();
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new us(this.U, 1);
    }

    @Override // java.util.Collection
    public final boolean remove(Object obj) {
        ys ysVar = this.U;
        int iA = ysVar.a(obj);
        if (iA < 0) {
            return false;
        }
        ysVar.f(iA);
        return true;
    }

    @Override // java.util.Collection
    public final boolean removeAll(Collection collection) {
        ys ysVar = this.U;
        int i = ysVar.W;
        int i2 = 0;
        boolean z = false;
        while (i2 < i) {
            if (collection.contains(ysVar.h(i2))) {
                ysVar.f(i2);
                i2--;
                i--;
                z = true;
            }
            i2++;
        }
        return z;
    }

    @Override // java.util.Collection
    public final boolean retainAll(Collection collection) {
        ys ysVar = this.U;
        int i = ysVar.W;
        int i2 = 0;
        boolean z = false;
        while (i2 < i) {
            if (!collection.contains(ysVar.h(i2))) {
                ysVar.f(i2);
                i2--;
                i--;
                z = true;
            }
            i2++;
        }
        return z;
    }

    @Override // java.util.Collection
    public final int size() {
        return this.U.W;
    }

    @Override // java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        ys ysVar = this.U;
        int i = ysVar.W;
        if (objArr.length < i) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), i);
        }
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = ysVar.h(i2);
        }
        if (objArr.length > i) {
            objArr[i] = null;
        }
        return objArr;
    }

    @Override // java.util.Collection
    public final Object[] toArray() {
        ys ysVar = this.U;
        int i = ysVar.W;
        Object[] objArr = new Object[i];
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = ysVar.h(i2);
        }
        return objArr;
    }
}
