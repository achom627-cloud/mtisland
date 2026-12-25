package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class uh1 implements Runnable {
    public final /* synthetic */ int U;
    public final /* synthetic */ k46 V;
    public final /* synthetic */ z46 W;

    public /* synthetic */ uh1(k46 k46Var, z46 z46Var, int i) {
        this.U = i;
        this.V = k46Var;
        this.W = z46Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.U) {
            case 0:
                this.V.E(this.W);
                break;
            case 1:
                this.V.v(this.W);
                break;
            default:
                this.V.z(this.W);
                break;
        }
    }
}
