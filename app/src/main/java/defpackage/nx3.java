package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class nx3 extends m91 {
    public final int V;
    public final int W;
    public boolean X;
    public int Y;

    public nx3(int i, int i2, int i3) {
        super(1);
        this.V = i3;
        this.W = i2;
        boolean z = false;
        if (i3 <= 0 ? i >= i2 : i <= i2) {
            z = true;
        }
        this.X = z;
        this.Y = z ? i : i2;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.X;
    }

    @Override // defpackage.m91
    public final int nextInt() {
        int i = this.Y;
        if (i != this.W) {
            this.Y = this.V + i;
            return i;
        }
        if (this.X) {
            this.X = false;
            return i;
        }
        e83.b();
        return 0;
    }
}
