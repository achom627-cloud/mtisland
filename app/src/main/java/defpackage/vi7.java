package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class vi7 implements Iterator, h34 {
    public Object[] U = ui7.e.d;
    public int V;
    public int W;

    public final void a(Object[] objArr, int i, int i2) {
        this.U = objArr;
        this.V = i;
        this.W = i2;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.W < this.V;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
