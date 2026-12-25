package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class u26 extends bu3 {
    public final transient w26 b0;
    public final transient v26 c0;

    public u26(w26 w26Var, v26 v26Var) {
        super(0);
        this.b0 = w26Var;
        this.c0 = v26Var;
    }

    @Override // defpackage.vt3
    public final int b(Object[] objArr) {
        return this.c0.b(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.b0.get(obj) != null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return this.c0.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.b0.X;
    }
}
