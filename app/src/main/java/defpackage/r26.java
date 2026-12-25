package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class r26 extends zt3 {
    public static final r26 c0 = new r26(0, new Object[0]);
    public final transient Object[] a0;
    public final transient int b0;

    public r26(int i, Object[] objArr) {
        super(0);
        this.a0 = objArr;
        this.b0 = i;
    }

    @Override // defpackage.zt3, defpackage.vt3
    public final int b(Object[] objArr) {
        Object[] objArr2 = this.a0;
        int i = this.b0;
        System.arraycopy(objArr2, 0, objArr, 0, i);
        return i;
    }

    @Override // defpackage.vt3
    public final Object[] c() {
        return this.a0;
    }

    @Override // defpackage.vt3
    public final int e() {
        return this.b0;
    }

    @Override // java.util.List
    public final Object get(int i) {
        qi9.d(i, this.b0);
        Object obj = this.a0[i];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // defpackage.vt3
    public final int h() {
        return 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.b0;
    }
}
