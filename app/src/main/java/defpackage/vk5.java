package defpackage;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class vk5 extends q0 {
    public final /* synthetic */ int U;
    public final tk5 V;

    public /* synthetic */ vk5(int i, tk5 tk5Var) {
        this.U = i;
        this.V = tk5Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        switch (this.U) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // defpackage.q0
    public final int b() {
        switch (this.U) {
            case 0:
                break;
        }
        return this.V.Z;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        switch (this.U) {
            case 0:
                this.V.clear();
                break;
            default:
                this.V.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        switch (this.U) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                tk5 tk5Var = this.V;
                Object obj2 = tk5Var.get(key);
                if (obj2 != null) {
                    return obj2.equals(entry.getValue());
                }
                return entry.getValue() == null && tk5Var.containsKey(entry.getKey());
            default:
                return this.V.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        switch (this.U) {
            case 0:
                return new wk5(this.V);
            default:
                vi7[] vi7VarArr = new vi7[8];
                for (int i = 0; i < 8; i++) {
                    vi7VarArr[i] = new wi7(1);
                }
                return new xk5(this.V, vi7VarArr);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        switch (this.U) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                return this.V.remove(entry.getKey(), entry.getValue());
            default:
                tk5 tk5Var = this.V;
                if (!tk5Var.containsKey(obj)) {
                    return false;
                }
                tk5Var.remove(obj);
                return true;
        }
    }
}
