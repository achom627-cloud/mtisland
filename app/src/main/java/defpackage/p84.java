package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class p84 implements qz6 {
    public final int U;
    public final int V;
    public final ji5 W;
    public int X;

    public p84(int i, int i2, int i3) {
        this.U = i2;
        this.V = i3;
        int i4 = (i / i2) * i2;
        this.W = new ji5(xu9.i(Math.max(i4 - i3, 0), i4 + i2 + i3), z09.b0);
        this.X = i;
    }

    public final void b(int i) {
        if (i != this.X) {
            this.X = i;
            int i2 = this.U;
            int i3 = (i / i2) * i2;
            int i4 = this.V;
            this.W.setValue(xu9.i(Math.max(i3 - i4, 0), i3 + i2 + i4));
        }
    }

    @Override // defpackage.qz6
    public final Object getValue() {
        return (ox3) this.W.getValue();
    }
}
