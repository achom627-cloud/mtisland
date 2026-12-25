package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class dp8 implements Iterator {
    public Map.Entry U;
    public final /* synthetic */ Iterator V;

    public dp8(to8 to8Var, Iterator it) {
        this.V = it;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.V.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        Map.Entry entry = (Map.Entry) this.V.next();
        this.U = entry;
        return entry.getKey();
    }

    @Override // java.util.Iterator
    public final void remove() {
        z69.e("no calls to next() since the last call to remove()", this.U != null);
        Collection collection = (Collection) this.U.getValue();
        this.V.remove();
        collection.size();
        collection.clear();
        this.U = null;
    }
}
