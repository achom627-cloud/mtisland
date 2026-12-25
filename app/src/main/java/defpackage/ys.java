package defpackage;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ys extends rs6 implements Map {
    public ts X;
    public vs Y;
    public xs Z;

    @Override // java.util.Map
    public final Set entrySet() {
        ts tsVar = this.X;
        if (tsVar != null) {
            return tsVar;
        }
        ts tsVar2 = new ts(this, 0);
        this.X = tsVar2;
        return tsVar2;
    }

    public final boolean i(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!super.containsKey(it.next())) {
                return false;
            }
        }
        return true;
    }

    public final boolean j(Collection collection) {
        int i = this.W;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            super.remove(it.next());
        }
        return i != this.W;
    }

    @Override // java.util.Map
    public final Set keySet() {
        vs vsVar = this.Y;
        if (vsVar != null) {
            return vsVar;
        }
        vs vsVar2 = new vs(this);
        this.Y = vsVar2;
        return vsVar2;
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        int size = map.size() + this.W;
        int i = this.W;
        int[] iArr = this.U;
        if (iArr.length < size) {
            this.U = Arrays.copyOf(iArr, size);
            this.V = Arrays.copyOf(this.V, size * 2);
        }
        if (this.W != i) {
            ev2.b();
        }
        for (Map.Entry entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map
    public final Collection values() {
        xs xsVar = this.Z;
        if (xsVar != null) {
            return xsVar;
        }
        xs xsVar2 = new xs(this);
        this.Z = xsVar2;
        return xsVar2;
    }
}
