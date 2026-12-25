package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class oq8 extends wq8 {
    public final transient int W;
    public final transient int X;
    public final /* synthetic */ wq8 Y;

    public oq8(wq8 wq8Var, int i, int i2) {
        this.Y = wq8Var;
        this.W = i;
        this.X = i2;
    }

    @Override // defpackage.hq8
    public final int c() {
        return this.Y.e() + this.W + this.X;
    }

    @Override // defpackage.hq8
    public final int e() {
        return this.Y.e() + this.W;
    }

    @Override // java.util.List
    public final Object get(int i) {
        f79.l(i, this.X);
        return this.Y.get(i + this.W);
    }

    @Override // defpackage.hq8
    public final boolean i() {
        return true;
    }

    @Override // defpackage.hq8
    public final Object[] j() {
        return this.Y.j();
    }

    @Override // defpackage.wq8, java.util.List
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public final wq8 subList(int i, int i2) {
        f79.n(i, i2, this.X);
        int i3 = this.W;
        return this.Y.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.X;
    }
}
