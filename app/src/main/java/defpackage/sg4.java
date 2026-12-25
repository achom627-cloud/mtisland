package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class sg4 implements Iterator, h34 {
    public final long U;
    public final long V;
    public boolean W;
    public long X;

    public sg4(long j, long j2) {
        this.U = j2;
        this.V = j;
        boolean z = false;
        if (j2 <= 0 ? 1 >= j : 1 <= j) {
            z = true;
        }
        this.W = z;
        this.X = z ? 1L : j;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.W;
    }

    @Override // java.util.Iterator
    public final Object next() {
        long j = this.X;
        if (j != this.V) {
            this.X = this.U + j;
        } else {
            if (!this.W) {
                e83.b();
                return null;
            }
            this.W = false;
        }
        return Long.valueOf(j);
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
