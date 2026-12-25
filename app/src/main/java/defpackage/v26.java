package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class v26 extends zt3 {
    public final transient Object[] a0;
    public final transient int b0;
    public final transient int c0;

    public v26(Object[] objArr, int i, int i2) {
        super(0);
        this.a0 = objArr;
        this.b0 = i;
        this.c0 = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        qi9.d(i, this.c0);
        Object obj = this.a0[(i * 2) + this.b0];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.c0;
    }
}
