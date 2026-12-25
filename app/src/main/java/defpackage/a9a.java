package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class a9a extends sr9 {
    public final transient Object[] W;
    public final transient int X;
    public final transient int Y = 1;

    public a9a(int i, Object[] objArr) {
        this.W = objArr;
        this.X = i;
    }

    @Override // java.util.List
    public final Object get(int i) {
        o89.c(i, this.Y);
        Object obj = this.W[i + i + this.X];
        obj.getClass();
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.Y;
    }
}
