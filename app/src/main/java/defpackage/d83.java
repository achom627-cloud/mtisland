package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class d83 implements AutoCloseable {
    public final Object U = new Object();
    public final rs V = new rs();
    public boolean W;

    @Override // java.lang.AutoCloseable
    public final void close() {
        synchronized (this.U) {
            if (this.W) {
                return;
            }
            this.W = true;
            Iterator<E> it = this.V.iterator();
            if (it.hasNext()) {
                throw uq1.h(it);
            }
            this.V.clear();
        }
    }

    public final void g(m46 m46Var) {
        m46Var.getClass();
        synchronized (this.U) {
            try {
                if (this.W) {
                    return;
                }
                Iterator it = this.V.iterator();
                if (it.hasNext()) {
                    if (it.next() != null) {
                        throw new ClassCastException();
                    }
                    throw null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
