package defpackage;

import java.io.Serializable;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.ListIterator;
import java.util.RandomAccess;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class fx8 extends AbstractList implements RandomAccess, Serializable {
    public final ArrayList U;
    public final ll8 V;

    public fx8(ArrayList arrayList, ll8 ll8Var) {
        this.U = arrayList;
        this.V = ll8Var;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        Object obj = this.U.get(i);
        this.V.getClass();
        Logger logger = ql8.s;
        return ((pl8) obj).U;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return this.U.isEmpty();
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator();
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        return new dx8(this, this.U.listIterator(i));
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        Object objRemove = this.U.remove(i);
        this.V.getClass();
        Logger logger = ql8.s;
        return ((pl8) objRemove).U;
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i, int i2) {
        this.U.subList(i, i2).clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.U.size();
    }
}
