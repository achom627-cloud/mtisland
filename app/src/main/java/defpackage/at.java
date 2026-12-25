package defpackage;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class at implements Collection, Set, i34, m34 {
    public int[] U = e69.a;
    public Object[] V = e69.c;
    public int W;

    public at(int i) {
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        int i;
        int iC;
        int i2 = this.W;
        if (obj == null) {
            iC = m3a.c(this, null, 0);
            i = 0;
        } else {
            int iHashCode = obj.hashCode();
            i = iHashCode;
            iC = m3a.c(this, obj, iHashCode);
        }
        if (iC >= 0) {
            return false;
        }
        int i3 = ~iC;
        int[] iArr = this.U;
        if (i2 >= iArr.length) {
            int i4 = 8;
            if (i2 >= 8) {
                i4 = (i2 >> 1) + i2;
            } else if (i2 < 4) {
                i4 = 4;
            }
            Object[] objArr = this.V;
            int[] iArr2 = new int[i4];
            this.U = iArr2;
            this.V = new Object[i4];
            if (i2 != this.W) {
                ev2.b();
                return false;
            }
            if (iArr2.length != 0) {
                bt.n(0, iArr.length, 6, iArr, iArr2);
                bt.o(0, objArr.length, 6, objArr, this.V);
            }
        }
        if (i3 < i2) {
            int[] iArr3 = this.U;
            int i5 = i3 + 1;
            bt.j(i5, i3, i2, iArr3, iArr3);
            Object[] objArr2 = this.V;
            bt.k(i5, i3, i2, objArr2, objArr2);
        }
        int i6 = this.W;
        if (i2 == i6) {
            int[] iArr4 = this.U;
            if (i3 < iArr4.length) {
                iArr4[i3] = i;
                this.V[i3] = obj;
                this.W = i6 + 1;
                return true;
            }
        }
        ev2.b();
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean addAll(Collection collection) {
        collection.getClass();
        int size = collection.size() + this.W;
        int i = this.W;
        int[] iArr = this.U;
        boolean zAdd = false;
        if (iArr.length < size) {
            Object[] objArr = this.V;
            int[] iArr2 = new int[size];
            this.U = iArr2;
            this.V = new Object[size];
            if (i > 0) {
                bt.n(0, i, 6, iArr, iArr2);
                bt.o(0, this.W, 6, objArr, this.V);
            }
        }
        if (this.W != i) {
            ev2.b();
            return false;
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            zAdd |= add(it.next());
        }
        return zAdd;
    }

    public final Object b(int i) {
        int i2 = this.W;
        Object[] objArr = this.V;
        Object obj = objArr[i];
        if (i2 <= 1) {
            clear();
            return obj;
        }
        int i3 = i2 - 1;
        int[] iArr = this.U;
        if (iArr.length <= 8 || i2 >= iArr.length / 3) {
            if (i < i3) {
                int i4 = i + 1;
                bt.j(i, i4, i2, iArr, iArr);
                Object[] objArr2 = this.V;
                bt.k(i, i4, i2, objArr2, objArr2);
            }
            this.V[i3] = null;
        } else {
            int i5 = i2 > 8 ? i2 + (i2 >> 1) : 8;
            int[] iArr2 = new int[i5];
            this.U = iArr2;
            this.V = new Object[i5];
            if (i > 0) {
                bt.n(0, i, 6, iArr, iArr2);
                bt.o(0, i, 6, objArr, this.V);
            }
            if (i < i3) {
                int i6 = i + 1;
                bt.j(i, i6, i2, iArr, this.U);
                bt.k(i, i6, i2, objArr, this.V);
            }
        }
        if (i2 == this.W) {
            this.W = i3;
            return obj;
        }
        ev2.b();
        return null;
    }

    @Override // java.util.Collection, java.util.Set
    public final void clear() {
        if (this.W != 0) {
            this.U = e69.a;
            this.V = e69.c;
            this.W = 0;
        }
        if (this.W == 0) {
            return;
        }
        ev2.b();
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return (obj == null ? m3a.c(this, null, 0) : m3a.c(this, obj, obj.hashCode())) >= 0;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean containsAll(Collection collection) {
        collection.getClass();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Set) || this.W != ((Set) obj).size()) {
            return false;
        }
        try {
            int i = this.W;
            for (int i2 = 0; i2 < i; i2++) {
                if (!((Set) obj).contains(this.V[i2])) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        int[] iArr = this.U;
        int i = this.W;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            i2 += iArr[i3];
        }
        return i2;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return this.W <= 0;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new us(this);
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        int iC = obj == null ? m3a.c(this, null, 0) : m3a.c(this, obj, obj.hashCode());
        if (iC < 0) {
            return false;
        }
        b(iC);
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean removeAll(Collection collection) {
        collection.getClass();
        Iterator it = collection.iterator();
        boolean zRemove = false;
        while (it.hasNext()) {
            zRemove |= remove(it.next());
        }
        return zRemove;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean retainAll(Collection collection) {
        collection.getClass();
        boolean z = false;
        for (int i = this.W - 1; -1 < i; i--) {
            if (!df1.y(collection, this.V[i])) {
                b(i);
                z = true;
            }
        }
        return z;
    }

    @Override // java.util.Collection, java.util.Set
    public final int size() {
        return this.W;
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray(Object[] objArr) {
        objArr.getClass();
        int i = this.W;
        if (objArr.length < i) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), i);
        } else if (objArr.length > i) {
            objArr[i] = null;
        }
        bt.k(0, 0, this.W, this.V, objArr);
        return objArr;
    }

    public final String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.W * 14);
        sb.append('{');
        int i = this.W;
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 > 0) {
                sb.append(", ");
            }
            Object obj = this.V[i2];
            if (obj != this) {
                sb.append(obj);
            } else {
                sb.append("(this Set)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray() {
        return bt.r(this.V, 0, this.W);
    }
}
