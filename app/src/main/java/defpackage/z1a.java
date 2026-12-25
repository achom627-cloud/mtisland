package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class z1a extends sr9 {
    public static final z1a Y = new z1a(0, new Object[0]);
    public final transient Object[] W;
    public final transient int X;

    public z1a(int i, Object[] objArr) {
        this.W = objArr;
        this.X = i;
    }

    @Override // defpackage.sr9, defpackage.fh9
    public final int b(Object[] objArr) {
        Object[] objArr2 = this.W;
        int i = this.X;
        System.arraycopy(objArr2, 0, objArr, 0, i);
        return i;
    }

    @Override // defpackage.fh9
    public final int c() {
        return this.X;
    }

    @Override // defpackage.fh9
    public final int e() {
        return 0;
    }

    @Override // java.util.List
    public final Object get(int i) {
        o89.c(i, this.X);
        Object obj = this.W[i];
        obj.getClass();
        return obj;
    }

    @Override // defpackage.fh9
    public final Object[] h() {
        return this.W;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.X;
    }
}
