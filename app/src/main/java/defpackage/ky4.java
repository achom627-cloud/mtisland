package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ky4 implements m34, Set, h34 {
    public final iy4 U;
    public final iy4 V;

    public ky4(iy4 iy4Var) {
        this.U = iy4Var;
        this.V = iy4Var;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean add(Object obj) {
        return this.V.a(obj);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean addAll(Collection collection) {
        collection.getClass();
        iy4 iy4Var = this.V;
        int i = iy4Var.d;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            iy4Var.k(it.next());
        }
        return i != iy4Var.d;
    }

    @Override // java.util.Set, java.util.Collection
    public final void clear() {
        this.V.b();
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean contains(Object obj) {
        return this.U.c(obj);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean containsAll(Collection collection) {
        collection.getClass();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!this.U.c(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ky4.class != obj.getClass()) {
            return false;
        }
        return this.U.equals(((ky4) obj).U);
    }

    @Override // java.util.Set, java.util.Collection
    public final int hashCode() {
        return this.U.hashCode();
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean isEmpty() {
        return this.U.g();
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new kb3(this);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean remove(Object obj) {
        return this.V.l(obj);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean removeAll(Collection collection) {
        collection.getClass();
        iy4 iy4Var = this.V;
        int i = iy4Var.d;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            iy4Var.i(it.next());
        }
        return i != iy4Var.d;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0051 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x0053 A[LOOP:0: B:5:0x0014->B:17:0x0053, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:24:0x0056 A[EDGE_INSN: B:24:0x0056->B:18:0x0056 BREAK  A[LOOP:0: B:5:0x0014->B:17:0x0053], SYNTHETIC] */
    @Override // java.util.Set, java.util.Collection
    public final boolean retainAll(Collection collection) {
        collection.getClass();
        iy4 iy4Var = this.V;
        Object[] objArr = iy4Var.b;
        int i = iy4Var.d;
        long[] jArr = iy4Var.a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i2 = 0;
            while (true) {
                long j = jArr[i2];
                if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i2 != length) {
                        break;
                        break;
                    }
                    i2++;
                } else {
                    int i3 = 8 - ((~(i2 - length)) >>> 31);
                    for (int i4 = 0; i4 < i3; i4++) {
                        if ((255 & j) < 128) {
                            int i5 = (i2 << 3) + i4;
                            if (!df1.y(collection, objArr[i5])) {
                                iy4Var.m(i5);
                            }
                        }
                        j >>= 8;
                    }
                    if (i3 != 8) {
                        break;
                    }
                    if (i2 != length) {
                        break;
                    }
                    i2++;
                }
            }
        }
        return i != iy4Var.d;
    }

    @Override // java.util.Set, java.util.Collection
    public final int size() {
        return this.U.d;
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        objArr.getClass();
        return x58.e(this, objArr);
    }

    public final String toString() {
        return this.U.toString();
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray() {
        return x58.d(this);
    }
}
