package defpackage;

import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class c78 extends fn7 implements ListIterator {
    public final int V;
    public int W;
    public final a98 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c78(a98 a98Var, int i) {
        super(2);
        int size = a98Var.size();
        if (i < 0 || i > size) {
            ev2.j(u99.i(i, size, "index"));
            throw null;
        }
        this.V = size;
        this.W = i;
        this.X = a98Var;
    }

    public final Object a(int i) {
        return this.X.get(i);
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.W < this.V;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.W > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            e83.b();
            return null;
        }
        int i = this.W;
        this.W = i + 1;
        return a(i);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.W;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            e83.b();
            return null;
        }
        int i = this.W - 1;
        this.W = i;
        return a(i);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.W - 1;
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}
