package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class as8 extends fr8 {
    public final transient w26 X;
    public final transient fs8 Y;

    public as8(w26 w26Var, fs8 fs8Var) {
        this.X = w26Var;
        this.Y = fs8Var;
    }

    @Override // defpackage.hq8
    public final int b(Object[] objArr) {
        return this.Y.b(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.X.get(obj) != null;
    }

    @Override // defpackage.fr8, defpackage.hq8
    public final wq8 h() {
        return this.Y;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return this.Y.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.X.X;
    }
}
