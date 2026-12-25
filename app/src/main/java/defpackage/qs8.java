package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class qs8 extends us8 {
    public final transient int W;
    public final transient int X;
    public final /* synthetic */ us8 Y;

    public qs8(us8 us8Var, int i, int i2) {
        this.Y = us8Var;
        this.W = i;
        this.X = i2;
    }

    @Override // defpackage.ds8
    public final int c() {
        return this.Y.e() + this.W + this.X;
    }

    @Override // defpackage.ds8
    public final int e() {
        return this.Y.e() + this.W;
    }

    @Override // java.util.List
    public final Object get(int i) {
        z69.c(i, this.X);
        return this.Y.get(i + this.W);
    }

    @Override // defpackage.ds8
    public final Object[] h() {
        return this.Y.h();
    }

    @Override // defpackage.us8, java.util.List
    /* JADX INFO: renamed from: i */
    public final us8 subList(int i, int i2) {
        z69.d(i, i2, this.X);
        int i3 = this.W;
        return this.Y.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.X;
    }
}
