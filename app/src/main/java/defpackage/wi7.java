package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class wi7 extends vi7 {
    public final /* synthetic */ int X;

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.X) {
            case 0:
                int i = this.W;
                this.W = i + 2;
                Object[] objArr = this.U;
                return new ml4(0, objArr[i], objArr[i + 1]);
            case 1:
                int i2 = this.W;
                this.W = i2 + 2;
                return this.U[i2];
            default:
                int i3 = this.W;
                this.W = i3 + 2;
                return this.U[i3 + 1];
        }
    }
}
