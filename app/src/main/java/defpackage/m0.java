package defpackage;

import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class m0 implements ListIterator, h34 {
    public int U;
    public int V;

    public m0(int i, int i2) {
        this.U = i;
        this.V = i2;
    }

    @Override // java.util.ListIterator
    public void add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.U < this.V;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.U > 0;
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.U;
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.U - 1;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.ListIterator
    public void set(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
