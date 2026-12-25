package defpackage;

import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class j0 extends i0 implements ListIterator {
    public final /* synthetic */ l0 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(l0 l0Var, int i) {
        super(0, l0Var);
        this.X = l0Var;
        int iB = l0Var.b();
        if (i < 0 || i > iB) {
            ev2.j(hi0.i(i, iB, "index: ", ", size: "));
            throw null;
        }
        this.V = i;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.V > 0;
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.V;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            e83.b();
            return null;
        }
        int i = this.V - 1;
        this.V = i;
        return this.X.get(i);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.V - 1;
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
