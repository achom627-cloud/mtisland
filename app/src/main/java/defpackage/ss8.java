package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ss8 extends fr8 {
    public final transient Object X;

    public ss8(Object obj) {
        this.X = obj;
    }

    @Override // defpackage.hq8
    public final int b(Object[] objArr) {
        objArr[0] = this.X;
        return 1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.X.equals(obj);
    }

    @Override // defpackage.fr8, defpackage.hq8
    public final wq8 h() {
        Object[] objArr = {this.X};
        for (int i = 0; i < 1; i++) {
            kq8 kq8Var = wq8.V;
            if (objArr[i] == null) {
                b66.d(kq5.n("at index ", i));
                return null;
            }
        }
        return wq8.l(1, objArr);
    }

    @Override // defpackage.fr8, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.X.hashCode();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return new mr8(this.X);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return 1;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return kq5.o("[", this.X.toString(), "]");
    }
}
