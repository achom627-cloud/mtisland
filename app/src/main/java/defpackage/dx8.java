package defpackage;

import java.util.Iterator;
import java.util.ListIterator;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class dx8 implements ListIterator, Iterator {
    public final Iterator U;
    public final /* synthetic */ fx8 V;

    public dx8(fx8 fx8Var, ListIterator listIterator) {
        this.V = fx8Var;
        listIterator.getClass();
        this.U = listIterator;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.U.hasNext();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return ((ListIterator) this.U).hasPrevious();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        Object next = this.U.next();
        this.V.V.getClass();
        Logger logger = ql8.s;
        return ((pl8) next).U;
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return ((ListIterator) this.U).nextIndex();
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        Object objPrevious = ((ListIterator) this.U).previous();
        this.V.V.getClass();
        Logger logger = ql8.s;
        return ((pl8) objPrevious).U;
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return ((ListIterator) this.U).previousIndex();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        this.U.remove();
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}
