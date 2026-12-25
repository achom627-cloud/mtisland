package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class gi8 implements Runnable {
    public final /* synthetic */ int U;
    public final /* synthetic */ int V;
    public final /* synthetic */ ei8 W;

    public /* synthetic */ gi8(ei8 ei8Var, int i, int i2) {
        this.U = i2;
        this.V = i;
        this.W = ei8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.U) {
            case 0:
                this.W.X.l(this.V);
                break;
            case 1:
                this.W.X.k(this.V);
                break;
            default:
                this.W.X.t(this.V);
                break;
        }
    }
}
