package defpackage;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ws implements Iterator, Map.Entry {
    public int U;
    public int V = -1;
    public boolean W;
    public final /* synthetic */ ys X;

    public ws(ys ysVar) {
        this.X = ysVar;
        this.U = ysVar.W - 1;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (!this.W) {
            ev2.r("This container does not support retaining Map.Entry objects");
            return false;
        }
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            int i = this.V;
            ys ysVar = this.X;
            if (oz3.d(key, ysVar.e(i)) && oz3.d(entry.getValue(), ysVar.h(this.V))) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        if (this.W) {
            return this.X.e(this.V);
        }
        ev2.r("This container does not support retaining Map.Entry objects");
        return null;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        if (this.W) {
            return this.X.h(this.V);
        }
        ev2.r("This container does not support retaining Map.Entry objects");
        return null;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.V < this.U;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        if (!this.W) {
            ev2.r("This container does not support retaining Map.Entry objects");
            return 0;
        }
        int i = this.V;
        ys ysVar = this.X;
        Object objE = ysVar.e(i);
        Object objH = ysVar.h(this.V);
        return (objE == null ? 0 : objE.hashCode()) ^ (objH != null ? objH.hashCode() : 0);
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            e83.b();
            return null;
        }
        this.V++;
        this.W = true;
        return this;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.W) {
            throw new IllegalStateException();
        }
        this.X.f(this.V);
        this.V--;
        this.U--;
        this.W = false;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        if (this.W) {
            return this.X.g(this.V, obj);
        }
        ev2.r("This container does not support retaining Map.Entry objects");
        return null;
    }

    public final String toString() {
        return getKey() + "=" + getValue();
    }
}
