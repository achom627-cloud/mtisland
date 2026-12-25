package defpackage;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class zt8 implements Iterator {
    public final Iterator U;

    public zt8(Iterator it) {
        it.getClass();
        this.U = it;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.U.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        return ((Map.Entry) this.U.next()).getValue();
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.U.remove();
    }
}
