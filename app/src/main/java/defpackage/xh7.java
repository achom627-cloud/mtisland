package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class xh7 implements Iterator, h34 {
    public final Iterator U;
    public final /* synthetic */ y77 V;

    public xh7(y77 y77Var) {
        this.V = y77Var;
        this.U = y77Var.b.iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.U.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        return this.V.c.n(this.U.next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
