package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class vu8 extends us8 {
    public static final vu8 Y = new vu8(0, new Object[0]);
    public final transient Object[] W;
    public final transient int X;

    public vu8(int i, Object[] objArr) {
        this.W = objArr;
        this.X = i;
    }

    @Override // defpackage.us8, defpackage.ds8
    public final int b(int i, Object[] objArr) {
        Object[] objArr2 = this.W;
        int i2 = this.X;
        System.arraycopy(objArr2, 0, objArr, i, i2);
        return i + i2;
    }

    @Override // defpackage.ds8
    public final int c() {
        return this.X;
    }

    @Override // defpackage.ds8
    public final int e() {
        return 0;
    }

    @Override // java.util.List
    public final Object get(int i) {
        z69.c(i, this.X);
        Object obj = this.W[i];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // defpackage.ds8
    public final Object[] h() {
        return this.W;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.X;
    }
}
