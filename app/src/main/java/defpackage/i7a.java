package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class i7a extends sx9 {
    public final transient iv8 W;
    public final transient a9a X;

    public i7a(iv8 iv8Var, a9a a9aVar) {
        this.W = iv8Var;
        this.X = a9aVar;
    }

    @Override // defpackage.fh9
    public final int b(Object[] objArr) {
        return this.X.b(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.W.get(obj) != null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return this.X.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        this.W.getClass();
        return 1;
    }
}
