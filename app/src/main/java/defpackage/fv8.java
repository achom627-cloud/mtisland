package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class fv8 extends us8 {
    public final transient Object[] W;
    public final transient int X;
    public final transient int Y = 1;

    public fv8(int i, Object[] objArr) {
        this.W = objArr;
        this.X = i;
    }

    @Override // java.util.List
    public final Object get(int i) {
        z69.c(i, this.Y);
        Object obj = this.W[i + i + this.X];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.Y;
    }
}
