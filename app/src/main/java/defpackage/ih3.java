package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ih3 implements Iterator, h34 {
    public final jv6 U;
    public final int V;
    public int W;
    public final int X;

    public ih3(jv6 jv6Var, int i, int i2) {
        this.U = jv6Var;
        this.V = i2;
        this.W = i;
        this.X = jv6Var.b0;
        if (jv6Var.a0) {
            lv6.f();
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.W < this.V;
    }

    @Override // java.util.Iterator
    public final Object next() {
        jv6 jv6Var = this.U;
        int i = jv6Var.b0;
        int i2 = this.X;
        if (i != i2) {
            lv6.f();
        }
        int i3 = this.W;
        this.W = jv6Var.U[(i3 * 5) + 3] + i3;
        return new kv6(jv6Var, i3, i2);
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
