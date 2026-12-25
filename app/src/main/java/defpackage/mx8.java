package defpackage;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class mx8 extends xw8 {
    public final transient ec8 b0;
    public final transient Object[] c0;
    public final transient int d0;

    public mx8(ec8 ec8Var, Object[] objArr, int i) {
        super(2);
        this.b0 = ec8Var;
        this.c0 = objArr;
        this.d0 = i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        Object key = entry.getKey();
        Object value = entry.getValue();
        return value != null && value.equals(this.b0.get(key));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        nw8 nw8VarR = this.Z;
        if (nw8VarR == null) {
            nw8VarR = r();
            this.Z = nw8VarR;
        }
        return nw8VarR.listIterator(0);
    }

    @Override // defpackage.vt3
    public final boolean m() {
        return true;
    }

    @Override // defpackage.vt3
    public final int n(Object[] objArr) {
        nw8 nw8VarR = this.Z;
        if (nw8VarR == null) {
            nw8VarR = r();
            this.Z = nw8VarR;
        }
        return nw8VarR.n(objArr);
    }

    public final nw8 r() {
        return new lx8(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.d0;
    }
}
