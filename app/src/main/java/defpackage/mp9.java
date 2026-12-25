package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class mp9 extends sr9 {
    public final transient int W;
    public final transient int X;
    public final /* synthetic */ sr9 Y;

    public mp9(sr9 sr9Var, int i, int i2) {
        this.Y = sr9Var;
        this.W = i;
        this.X = i2;
    }

    @Override // defpackage.fh9
    public final int c() {
        return this.Y.e() + this.W + this.X;
    }

    @Override // defpackage.fh9
    public final int e() {
        return this.Y.e() + this.W;
    }

    @Override // java.util.List
    public final Object get(int i) {
        o89.c(i, this.X);
        return this.Y.get(i + this.W);
    }

    @Override // defpackage.fh9
    public final Object[] h() {
        return this.Y.h();
    }

    @Override // defpackage.sr9, java.util.List
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public final sr9 subList(int i, int i2) {
        o89.d(i, i2, this.X);
        int i3 = this.W;
        return this.Y.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.X;
    }
}
