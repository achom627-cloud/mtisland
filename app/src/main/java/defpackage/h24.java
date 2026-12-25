package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class h24 implements Iterator, h34 {
    public final i14 U;
    public final c06 V;
    public final p34 W;

    public h24(i14 i14Var, c06 c06Var, p34 p34Var) {
        this.U = i14Var;
        this.V = c06Var;
        this.W = p34Var;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.V.w() != 10;
    }

    @Override // java.util.Iterator
    public final Object next() {
        p34 p34Var = this.W;
        return new d27(this.U, l08.OBJ, this.V, p34Var.c()).a(p34Var);
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
