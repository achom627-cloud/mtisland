package defpackage;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ar8 extends AbstractSet {
    public final /* synthetic */ int U;
    public final /* synthetic */ or8 V;

    public /* synthetic */ ar8(or8 or8Var, int i) {
        this.U = i;
        this.V = or8Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        int i = this.U;
        or8 or8Var = this.V;
        switch (i) {
            case 0:
                or8Var.clear();
                break;
            default:
                or8Var.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        int i = this.U;
        or8 or8Var = this.V;
        switch (i) {
            case 0:
                Map mapD = or8Var.d();
                if (mapD != null) {
                    return mapD.entrySet().contains(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int iH = or8Var.h(entry.getKey());
                    if (iH != -1 && u69.d(or8Var.c()[iH], entry.getValue())) {
                        return true;
                    }
                }
                return false;
            default:
                return or8Var.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        int i = this.U;
        or8 or8Var = this.V;
        switch (i) {
            case 0:
                Map mapD = or8Var.d();
                return mapD != null ? mapD.entrySet().iterator() : new mq8(or8Var, 1);
            default:
                Map mapD2 = or8Var.d();
                return mapD2 != null ? mapD2.keySet().iterator() : new mq8(or8Var, 0);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        int i = this.U;
        or8 or8Var = this.V;
        switch (i) {
            case 0:
                Map mapD = or8Var.d();
                if (mapD != null) {
                    return mapD.entrySet().remove(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    if (!or8Var.f()) {
                        int iG = or8Var.g();
                        Object key = entry.getKey();
                        Object value = entry.getValue();
                        Object obj2 = or8Var.U;
                        Objects.requireNonNull(obj2);
                        int iB = p79.b(key, value, iG, obj2, or8Var.a(), or8Var.b(), or8Var.c());
                        if (iB != -1) {
                            or8Var.e(iB, iG);
                            or8Var.Z--;
                            or8Var.Y += 32;
                            return true;
                        }
                    }
                }
                return false;
            default:
                Map mapD2 = or8Var.d();
                if (mapD2 != null) {
                    return mapD2.keySet().remove(obj);
                }
                return or8Var.j(obj) != or8.d0;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        int i = this.U;
        or8 or8Var = this.V;
        switch (i) {
            case 0:
                break;
        }
        return or8Var.size();
    }
}
