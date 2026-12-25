package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class sr8 extends wq8 {
    public static final sr8 Y = new sr8(0, new Object[0]);
    public final transient Object[] W;
    public final transient int X;

    public sr8(int i, Object[] objArr) {
        this.W = objArr;
        this.X = i;
    }

    @Override // defpackage.wq8, defpackage.hq8
    public final int b(Object[] objArr) {
        Object[] objArr2 = this.W;
        int i = this.X;
        System.arraycopy(objArr2, 0, objArr, 0, i);
        return i;
    }

    @Override // defpackage.hq8
    public final int c() {
        return this.X;
    }

    @Override // defpackage.hq8
    public final int e() {
        return 0;
    }

    @Override // java.util.List
    public final Object get(int i) {
        f79.l(i, this.X);
        Object obj = this.W[i];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // defpackage.hq8
    public final boolean i() {
        return false;
    }

    @Override // defpackage.hq8
    public final Object[] j() {
        return this.W;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.X;
    }
}
