package defpackage;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class t26 extends bu3 {
    public final transient w26 b0;
    public final transient Object[] c0;
    public final transient int d0;

    public t26(w26 w26Var, Object[] objArr, int i) {
        super(0);
        this.b0 = w26Var;
        this.c0 = objArr;
        this.d0 = i;
    }

    @Override // defpackage.vt3
    public final int b(Object[] objArr) {
        zt3 s26Var = this.Z;
        if (s26Var == null) {
            s26Var = new s26(this);
            this.Z = s26Var;
        }
        return s26Var.b(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && value.equals(this.b0.get(key))) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        zt3 s26Var = this.Z;
        if (s26Var == null) {
            s26Var = new s26(this);
            this.Z = s26Var;
        }
        return s26Var.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.d0;
    }
}
