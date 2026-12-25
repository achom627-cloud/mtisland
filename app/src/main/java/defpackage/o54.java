package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class o54 extends LinkedHashMap {
    public final p U;
    public final p75 V;
    public final int W;

    public o54(p pVar, p75 p75Var, int i) {
        super(10, 0.75f, true);
        this.U = pVar;
        this.V = p75Var;
        this.W = i;
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        if (this.W == 0) {
            return this.U.n(obj);
        }
        synchronized (this) {
            Object obj2 = super.get(obj);
            if (obj2 != null) {
                return obj2;
            }
            Object objN = this.U.n(obj);
            put(obj, objN);
            return objN;
        }
    }

    @Override // java.util.LinkedHashMap
    public final boolean removeEldestEntry(Map.Entry entry) {
        entry.getClass();
        boolean z = super.size() > this.W;
        if (z) {
            this.V.n(entry.getValue());
        }
        return z;
    }
}
