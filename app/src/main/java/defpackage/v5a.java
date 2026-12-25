package defpackage;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class v5a extends sx9 {
    public final transient iv8 W;
    public final transient Object[] X;
    public final transient int Y = 1;

    public v5a(iv8 iv8Var, Object[] objArr) {
        this.W = iv8Var;
        this.X = objArr;
    }

    @Override // defpackage.fh9
    public final int b(Object[] objArr) {
        sr9 u3aVar = this.V;
        if (u3aVar == null) {
            u3aVar = new u3a(this);
            this.V = u3aVar;
        }
        return u3aVar.b(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && value.equals(this.W.get(key))) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        sr9 u3aVar = this.V;
        if (u3aVar == null) {
            u3aVar = new u3a(this);
            this.V = u3aVar;
        }
        return u3aVar.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.Y;
    }
}
