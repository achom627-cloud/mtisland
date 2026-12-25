package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class fs8 extends wq8 {
    public final transient Object[] W;
    public final transient int X;
    public final transient int Y;

    public fs8(Object[] objArr, int i, int i2) {
        this.W = objArr;
        this.X = i;
        this.Y = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        f79.l(i, this.Y);
        Object obj = this.W[i + i + this.X];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // defpackage.hq8
    public final boolean i() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.Y;
    }
}
