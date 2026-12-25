package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class qx8 extends xw8 {
    public final transient ec8 b0;
    public final transient rx8 c0;

    public qx8(ec8 ec8Var, rx8 rx8Var) {
        super(2);
        this.b0 = ec8Var;
        this.c0 = rx8Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.b0.get(obj) != null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return this.c0.listIterator(0);
    }

    @Override // defpackage.vt3
    public final boolean m() {
        return true;
    }

    @Override // defpackage.vt3
    public final int n(Object[] objArr) {
        return this.c0.n(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.b0.X;
    }
}
