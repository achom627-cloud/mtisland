package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class yx8 extends xw8 {
    public static final Object[] g0;
    public static final yx8 h0;
    public final transient Object[] b0;
    public final transient int c0;
    public final transient Object[] d0;
    public final transient int e0;
    public final transient int f0;

    static {
        Object[] objArr = new Object[0];
        g0 = objArr;
        h0 = new yx8(0, 0, 0, objArr, objArr);
    }

    public yx8(int i, int i2, int i3, Object[] objArr, Object[] objArr2) {
        super(2);
        this.b0 = objArr;
        this.c0 = i;
        this.d0 = objArr2;
        this.e0 = i2;
        this.f0 = i3;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj != null) {
            Object[] objArr = this.d0;
            if (objArr.length != 0) {
                int iE = j89.e(obj.hashCode());
                while (true) {
                    int i = iE & this.e0;
                    Object obj2 = objArr[i];
                    if (obj2 == null) {
                        return false;
                    }
                    if (obj2.equals(obj)) {
                        return true;
                    }
                    iE = i + 1;
                }
            }
        }
        return false;
    }

    @Override // defpackage.xw8, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.c0;
    }

    @Override // defpackage.vt3
    public final Object[] i() {
        return this.b0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        nw8 nw8VarR = this.Z;
        if (nw8VarR == null) {
            nw8VarR = nw8.r(this.f0, this.b0);
            this.Z = nw8VarR;
        }
        return nw8VarR.listIterator(0);
    }

    @Override // defpackage.vt3
    public final int j() {
        return 0;
    }

    @Override // defpackage.vt3
    public final int k() {
        return this.f0;
    }

    @Override // defpackage.vt3
    public final boolean m() {
        return false;
    }

    @Override // defpackage.vt3
    public final int n(Object[] objArr) {
        Object[] objArr2 = this.b0;
        int i = this.f0;
        System.arraycopy(objArr2, 0, objArr, 0, i);
        return i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f0;
    }
}
