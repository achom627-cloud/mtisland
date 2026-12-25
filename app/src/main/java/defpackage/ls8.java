package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ls8 extends fr8 {
    public static final Object[] c0;
    public static final ls8 d0;
    public final transient Object[] X;
    public final transient int Y;
    public final transient Object[] Z;
    public final transient int a0;
    public final transient int b0;

    static {
        Object[] objArr = new Object[0];
        c0 = objArr;
        d0 = new ls8(0, 0, 0, objArr, objArr);
    }

    public ls8(int i, int i2, int i3, Object[] objArr, Object[] objArr2) {
        this.X = objArr;
        this.Y = i;
        this.Z = objArr2;
        this.a0 = i2;
        this.b0 = i3;
    }

    @Override // defpackage.hq8
    public final int b(Object[] objArr) {
        Object[] objArr2 = this.X;
        int i = this.b0;
        System.arraycopy(objArr2, 0, objArr, 0, i);
        return i;
    }

    @Override // defpackage.hq8
    public final int c() {
        return this.b0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj != null) {
            Object[] objArr = this.Z;
            if (objArr.length != 0) {
                int iH = l79.h(obj.hashCode());
                while (true) {
                    int i = iH & this.a0;
                    Object obj2 = objArr[i];
                    if (obj2 == null) {
                        return false;
                    }
                    if (obj2.equals(obj)) {
                        return true;
                    }
                    iH = i + 1;
                }
            }
        }
        return false;
    }

    @Override // defpackage.hq8
    public final int e() {
        return 0;
    }

    @Override // defpackage.fr8, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.Y;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return h().listIterator(0);
    }

    @Override // defpackage.hq8
    public final Object[] j() {
        return this.X;
    }

    @Override // defpackage.fr8
    public final wq8 l() {
        return wq8.l(this.b0, this.X);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.b0;
    }
}
