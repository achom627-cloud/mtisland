package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ka8 extends d78 {
    public final transient ec8 a0;
    public final transient hb8 b0;

    public ka8(ec8 ec8Var, hb8 hb8Var) {
        super(3);
        this.a0 = ec8Var;
        this.b0 = hb8Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.a0.get(obj) != null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return this.b0.listIterator(0);
    }

    @Override // defpackage.vt3
    public final int l(Object[] objArr) {
        return this.b0.l(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.a0.X;
    }
}
