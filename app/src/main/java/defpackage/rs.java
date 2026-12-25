package defpackage;

import java.lang.reflect.Array;
import java.util.AbstractList;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class rs extends p0 {
    public static final Object[] X = new Object[0];
    public int U;
    public Object[] V;
    public int W;

    public rs(int i) {
        Object[] objArr;
        if (i == 0) {
            objArr = X;
        } else {
            if (i <= 0) {
                ev2.o(kq5.n("Illegal Capacity: ", i));
                throw null;
            }
            objArr = new Object[i];
        }
        this.V = objArr;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        int length;
        int i2 = this.W;
        if (i < 0 || i > i2) {
            ev2.j(hi0.i(i, i2, "index: ", ", size: "));
            return;
        }
        if (i == i2) {
            addLast(obj);
            return;
        }
        if (i == 0) {
            addFirst(obj);
            return;
        }
        o();
        h(this.W + 1);
        int iN = n(this.U + i);
        int i3 = this.W;
        if (i < ((i3 + 1) >> 1)) {
            if (iN == 0) {
                Object[] objArr = this.V;
                objArr.getClass();
                length = objArr.length - 1;
            } else {
                length = iN - 1;
            }
            int length2 = this.U;
            if (length2 == 0) {
                Object[] objArr2 = this.V;
                objArr2.getClass();
                length2 = objArr2.length;
            }
            int i4 = length2 - 1;
            int i5 = this.U;
            Object[] objArr3 = this.V;
            if (length >= i5) {
                objArr3[i4] = objArr3[i5];
                bt.k(i5, i5 + 1, length + 1, objArr3, objArr3);
            } else {
                bt.k(i5 - 1, i5, objArr3.length, objArr3, objArr3);
                Object[] objArr4 = this.V;
                objArr4[objArr4.length - 1] = objArr4[0];
                bt.k(0, 1, length + 1, objArr4, objArr4);
            }
            this.V[length] = obj;
            this.U = i4;
        } else {
            int iN2 = n(i3 + this.U);
            Object[] objArr5 = this.V;
            if (iN < iN2) {
                bt.k(iN + 1, iN, iN2, objArr5, objArr5);
            } else {
                bt.k(1, 0, iN2, objArr5, objArr5);
                Object[] objArr6 = this.V;
                objArr6[0] = objArr6[objArr6.length - 1];
                bt.k(iN + 1, iN, objArr6.length - 1, objArr6, objArr6);
            }
            this.V[iN] = obj;
        }
        this.W++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        collection.getClass();
        int i2 = this.W;
        if (i < 0 || i > i2) {
            ev2.j(hi0.i(i, i2, "index: ", ", size: "));
            return false;
        }
        if (collection.isEmpty()) {
            return false;
        }
        if (i == this.W) {
            return addAll(collection);
        }
        o();
        h(collection.size() + this.W);
        int iN = n(this.W + this.U);
        int iN2 = n(this.U + i);
        int size = collection.size();
        if (i >= ((this.W + 1) >> 1)) {
            int i3 = iN2 + size;
            Object[] objArr = this.V;
            if (iN2 < iN) {
                int i4 = size + iN;
                if (i4 <= objArr.length) {
                    bt.k(i3, iN2, iN, objArr, objArr);
                } else if (i3 >= objArr.length) {
                    bt.k(i3 - objArr.length, iN2, iN, objArr, objArr);
                } else {
                    int length = iN - (i4 - objArr.length);
                    bt.k(0, length, iN, objArr, objArr);
                    Object[] objArr2 = this.V;
                    bt.k(i3, iN2, length, objArr2, objArr2);
                }
            } else {
                bt.k(size, 0, iN, objArr, objArr);
                Object[] objArr3 = this.V;
                if (i3 >= objArr3.length) {
                    bt.k(i3 - objArr3.length, iN2, objArr3.length, objArr3, objArr3);
                } else {
                    bt.k(0, objArr3.length - size, objArr3.length, objArr3, objArr3);
                    Object[] objArr4 = this.V;
                    bt.k(i3, iN2, objArr4.length - size, objArr4, objArr4);
                }
            }
            e(iN2, collection);
            return true;
        }
        int i5 = this.U;
        int length2 = i5 - size;
        Object[] objArr5 = this.V;
        if (iN2 < i5) {
            bt.k(length2, i5, objArr5.length, objArr5, objArr5);
            Object[] objArr6 = this.V;
            if (size >= iN2) {
                bt.k(objArr6.length - size, 0, iN2, objArr6, objArr6);
            } else {
                bt.k(objArr6.length - size, 0, size, objArr6, objArr6);
                Object[] objArr7 = this.V;
                bt.k(0, size, iN2, objArr7, objArr7);
            }
        } else if (length2 >= 0) {
            bt.k(length2, i5, iN2, objArr5, objArr5);
        } else {
            length2 += objArr5.length;
            int i6 = iN2 - i5;
            int length3 = objArr5.length - length2;
            if (length3 >= i6) {
                bt.k(length2, i5, iN2, objArr5, objArr5);
            } else {
                bt.k(length2, i5, i5 + length3, objArr5, objArr5);
                Object[] objArr8 = this.V;
                bt.k(0, this.U + length3, iN2, objArr8, objArr8);
            }
        }
        this.U = length2;
        e(l(iN2 - size), collection);
        return true;
    }

    public final void addFirst(Object obj) {
        o();
        h(this.W + 1);
        int length = this.U;
        if (length == 0) {
            Object[] objArr = this.V;
            objArr.getClass();
            length = objArr.length;
        }
        int i = length - 1;
        this.U = i;
        this.V[i] = obj;
        this.W++;
    }

    public final void addLast(Object obj) {
        o();
        h(b() + 1);
        this.V[n(b() + this.U)] = obj;
        this.W = b() + 1;
    }

    @Override // defpackage.p0
    public final int b() {
        return this.W;
    }

    @Override // defpackage.p0
    public final Object c(int i) {
        int i2 = this.W;
        if (i < 0 || i >= i2) {
            ev2.j(hi0.i(i, i2, "index: ", ", size: "));
            return null;
        }
        if (i == b() - 1) {
            return removeLast();
        }
        if (i == 0) {
            return removeFirst();
        }
        o();
        int iN = n(this.U + i);
        Object[] objArr = this.V;
        Object obj = objArr[iN];
        int i3 = this.W >> 1;
        int i4 = this.U;
        if (i < i3) {
            if (iN >= i4) {
                bt.k(i4 + 1, i4, iN, objArr, objArr);
            } else {
                bt.k(1, 0, iN, objArr, objArr);
                Object[] objArr2 = this.V;
                objArr2[0] = objArr2[objArr2.length - 1];
                int i5 = this.U;
                bt.k(i5 + 1, i5, objArr2.length - 1, objArr2, objArr2);
            }
            Object[] objArr3 = this.V;
            int i6 = this.U;
            objArr3[i6] = null;
            this.U = j(i6);
        } else {
            int iN2 = n((b() - 1) + i4);
            Object[] objArr4 = this.V;
            if (iN <= iN2) {
                bt.k(iN, iN + 1, iN2 + 1, objArr4, objArr4);
            } else {
                bt.k(iN, iN + 1, objArr4.length, objArr4, objArr4);
                Object[] objArr5 = this.V;
                objArr5[objArr5.length - 1] = objArr5[0];
                bt.k(0, 1, iN2 + 1, objArr5, objArr5);
            }
            this.V[iN2] = null;
        }
        this.W--;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        if (!isEmpty()) {
            o();
            m(this.U, n(b() + this.U));
        }
        this.U = 0;
        this.W = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public final void e(int i, Collection collection) {
        Iterator it = collection.iterator();
        int length = this.V.length;
        while (i < length && it.hasNext()) {
            this.V[i] = it.next();
            i++;
        }
        int i2 = this.U;
        for (int i3 = 0; i3 < i2 && it.hasNext(); i3++) {
            this.V[i3] = it.next();
        }
        this.W = collection.size() + this.W;
    }

    public final Object first() {
        if (!isEmpty()) {
            return this.V[this.U];
        }
        b66.l("ArrayDeque is empty.");
        return null;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        int iB = b();
        if (i >= 0 && i < iB) {
            return this.V[n(this.U + i)];
        }
        ev2.j(hi0.i(i, iB, "index: ", ", size: "));
        return null;
    }

    public final void h(int i) {
        if (i < 0) {
            ev2.r("Deque is too big.");
            return;
        }
        Object[] objArr = this.V;
        if (i <= objArr.length) {
            return;
        }
        if (objArr == X) {
            if (i < 10) {
                i = 10;
            }
            this.V = new Object[i];
            return;
        }
        int length = objArr.length;
        int i2 = length + (length >> 1);
        if (i2 - i < 0) {
            i2 = i;
        }
        if (i2 - 2147483639 > 0) {
            i2 = i > 2147483639 ? Integer.MAX_VALUE : 2147483639;
        }
        Object[] objArr2 = new Object[i2];
        bt.k(0, this.U, objArr.length, objArr, objArr2);
        Object[] objArr3 = this.V;
        int length2 = objArr3.length;
        int i3 = this.U;
        bt.k(length2 - i3, 0, i3, objArr3, objArr2);
        this.U = 0;
        this.V = objArr2;
    }

    public final Object i() {
        if (isEmpty()) {
            return null;
        }
        return this.V[this.U];
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        int i;
        int iN = n(b() + this.U);
        int length = this.U;
        if (length < iN) {
            while (length < iN) {
                if (oz3.d(obj, this.V[length])) {
                    i = this.U;
                } else {
                    length++;
                }
            }
            return -1;
        }
        if (isEmpty() || (length = this.U) < iN) {
            return -1;
        }
        int length2 = this.V.length;
        while (length < length2) {
            if (oz3.d(obj, this.V[length])) {
                i = this.U;
            } else {
                length++;
            }
        }
        for (int i2 = 0; i2 < iN; i2++) {
            if (oz3.d(obj, this.V[i2])) {
                length = i2 + this.V.length;
                i = this.U;
            }
        }
        return -1;
        return length - i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return b() == 0;
    }

    public final int j(int i) {
        Object[] objArr = this.V;
        objArr.getClass();
        if (i == objArr.length - 1) {
            return 0;
        }
        return i + 1;
    }

    public final Object k() {
        if (isEmpty()) {
            return null;
        }
        return this.V[n((size() - 1) + this.U)];
    }

    public final int l(int i) {
        return i < 0 ? i + this.V.length : i;
    }

    public final Object last() {
        if (isEmpty()) {
            b66.l("ArrayDeque is empty.");
            return null;
        }
        return this.V[n((size() - 1) + this.U)];
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        Object[] objArr;
        int length;
        int i;
        int iN = n(this.W + this.U);
        int i2 = this.U;
        if (i2 < iN) {
            length = iN - 1;
            if (i2 <= length) {
                while (!oz3.d(obj, this.V[length])) {
                    if (length != i2) {
                        length--;
                    }
                }
                i = this.U;
                return length - i;
            }
            return -1;
        }
        if (!isEmpty() && this.U >= iN) {
            do {
                iN--;
                objArr = this.V;
                if (-1 >= iN) {
                    objArr.getClass();
                    length = objArr.length - 1;
                    int i3 = this.U;
                    if (i3 <= length) {
                        while (!oz3.d(obj, this.V[length])) {
                            if (length != i3) {
                                length--;
                            }
                        }
                        i = this.U;
                    }
                }
                return length - i;
            } while (!oz3.d(obj, objArr[iN]));
            length = iN + this.V.length;
            i = this.U;
            return length - i;
        }
        return -1;
    }

    public final void m(int i, int i2) {
        Object[] objArr = this.V;
        if (i < i2) {
            bt.s(i, i2, null, objArr);
        } else {
            bt.s(i, objArr.length, null, objArr);
            bt.s(0, i2, null, this.V);
        }
    }

    public final int n(int i) {
        Object[] objArr = this.V;
        return i >= objArr.length ? i - objArr.length : i;
    }

    public final void o() {
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf == -1) {
            return false;
        }
        c(iIndexOf);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        int iN;
        Object[] objArr;
        collection.getClass();
        boolean z = false;
        z = false;
        z = false;
        if (!isEmpty() && this.V.length != 0) {
            int iN2 = n(b() + this.U);
            int i = this.U;
            if (i < iN2) {
                iN = i;
                while (true) {
                    objArr = this.V;
                    if (i >= iN2) {
                        break;
                    }
                    Object obj = objArr[i];
                    if (collection.contains(obj)) {
                        z = true;
                    } else {
                        this.V[iN] = obj;
                        iN++;
                    }
                    i++;
                }
                bt.s(iN, iN2, null, objArr);
            } else {
                int length = this.V.length;
                boolean z2 = false;
                int i2 = i;
                while (i < length) {
                    Object[] objArr2 = this.V;
                    Object obj2 = objArr2[i];
                    objArr2[i] = null;
                    if (collection.contains(obj2)) {
                        z2 = true;
                    } else {
                        this.V[i2] = obj2;
                        i2++;
                    }
                    i++;
                }
                iN = n(i2);
                for (int i3 = 0; i3 < iN2; i3++) {
                    Object[] objArr3 = this.V;
                    Object obj3 = objArr3[i3];
                    objArr3[i3] = null;
                    if (collection.contains(obj3)) {
                        z2 = true;
                    } else {
                        this.V[iN] = obj3;
                        iN = j(iN);
                    }
                }
                z = z2;
            }
            if (z) {
                o();
                this.W = l(iN - this.U);
            }
        }
        return z;
    }

    public final Object removeFirst() {
        if (isEmpty()) {
            b66.l("ArrayDeque is empty.");
            return null;
        }
        o();
        Object[] objArr = this.V;
        int i = this.U;
        Object obj = objArr[i];
        objArr[i] = null;
        this.U = j(i);
        this.W = b() - 1;
        return obj;
    }

    public final Object removeLast() {
        if (isEmpty()) {
            b66.l("ArrayDeque is empty.");
            return null;
        }
        o();
        int iN = n((size() - 1) + this.U);
        Object[] objArr = this.V;
        Object obj = objArr[iN];
        objArr[iN] = null;
        this.W = b() - 1;
        return obj;
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i, int i2) {
        py9.f(i, i2, this.W);
        int i3 = i2 - i;
        if (i3 == 0) {
            return;
        }
        if (i3 == this.W) {
            clear();
            return;
        }
        if (i3 == 1) {
            c(i);
            return;
        }
        o();
        int i4 = this.W - i2;
        int i5 = this.U;
        if (i < i4) {
            int iN = n((i - 1) + i5);
            int iN2 = n(this.U + (i2 - 1));
            while (i > 0) {
                int i6 = iN + 1;
                int iMin = Math.min(i, Math.min(i6, iN2 + 1));
                Object[] objArr = this.V;
                int i7 = iN2 - iMin;
                int i8 = iN - iMin;
                bt.k(i7 + 1, i8 + 1, i6, objArr, objArr);
                iN = l(i8);
                iN2 = l(i7);
                i -= iMin;
            }
            int iN3 = n(this.U + i3);
            m(this.U, iN3);
            this.U = iN3;
        } else {
            int iN4 = n(i5 + i2);
            int iN5 = n(this.U + i);
            int i9 = this.W;
            while (true) {
                i9 -= i2;
                if (i9 <= 0) {
                    break;
                }
                Object[] objArr2 = this.V;
                i2 = Math.min(i9, Math.min(objArr2.length - iN4, objArr2.length - iN5));
                Object[] objArr3 = this.V;
                int i10 = iN4 + i2;
                bt.k(iN5, iN4, i10, objArr3, objArr3);
                iN4 = n(i10);
                iN5 = n(iN5 + i2);
            }
            int iN6 = n(this.W + this.U);
            m(l(iN6 - i3), iN6);
        }
        this.W -= i3;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        int iN;
        Object[] objArr;
        collection.getClass();
        boolean z = false;
        z = false;
        z = false;
        if (!isEmpty() && this.V.length != 0) {
            int iN2 = n(b() + this.U);
            int i = this.U;
            if (i < iN2) {
                iN = i;
                while (true) {
                    objArr = this.V;
                    if (i >= iN2) {
                        break;
                    }
                    Object obj = objArr[i];
                    if (collection.contains(obj)) {
                        this.V[iN] = obj;
                        iN++;
                    } else {
                        z = true;
                    }
                    i++;
                }
                bt.s(iN, iN2, null, objArr);
            } else {
                int length = this.V.length;
                boolean z2 = false;
                int i2 = i;
                while (i < length) {
                    Object[] objArr2 = this.V;
                    Object obj2 = objArr2[i];
                    objArr2[i] = null;
                    if (collection.contains(obj2)) {
                        this.V[i2] = obj2;
                        i2++;
                    } else {
                        z2 = true;
                    }
                    i++;
                }
                iN = n(i2);
                for (int i3 = 0; i3 < iN2; i3++) {
                    Object[] objArr3 = this.V;
                    Object obj3 = objArr3[i3];
                    objArr3[i3] = null;
                    if (collection.contains(obj3)) {
                        this.V[iN] = obj3;
                        iN = j(iN);
                    } else {
                        z2 = true;
                    }
                }
                z = z2;
            }
            if (z) {
                o();
                this.W = l(iN - this.U);
            }
        }
        return z;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        int iB = b();
        if (i < 0 || i >= iB) {
            ev2.j(hi0.i(i, iB, "index: ", ", size: "));
            return null;
        }
        int iN = n(this.U + i);
        Object[] objArr = this.V;
        Object obj2 = objArr[iN];
        objArr[iN] = obj;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] objArr) {
        objArr.getClass();
        int length = objArr.length;
        int i = this.W;
        if (length < i) {
            Object objNewInstance = Array.newInstance(objArr.getClass().getComponentType(), i);
            objNewInstance.getClass();
            objArr = (Object[]) objNewInstance;
        }
        int iN = n(this.W + this.U);
        int i2 = this.U;
        if (i2 < iN) {
            bt.o(i2, iN, 2, this.V, objArr);
        } else if (!isEmpty()) {
            Object[] objArr2 = this.V;
            bt.k(0, this.U, objArr2.length, objArr2, objArr);
            Object[] objArr3 = this.V;
            bt.k(objArr3.length - this.U, 0, iN, objArr3, objArr);
        }
        int i3 = this.W;
        if (i3 < objArr.length) {
            objArr[i3] = null;
        }
        return objArr;
    }

    public rs() {
        this.V = X;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        return toArray(new Object[b()]);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        addLast(obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        collection.getClass();
        if (collection.isEmpty()) {
            return false;
        }
        o();
        h(collection.size() + b());
        e(n(b() + this.U), collection);
        return true;
    }
}
