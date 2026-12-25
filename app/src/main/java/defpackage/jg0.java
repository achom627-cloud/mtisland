package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class jg0 implements Runnable {
    public final /* synthetic */ int U;
    public final /* synthetic */ qg0 V;
    public final /* synthetic */ z46 W;

    public /* synthetic */ jg0(qg0 qg0Var, pg0 pg0Var, z46 z46Var, int i) {
        this.U = i;
        this.V = qg0Var;
        this.W = z46Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.U) {
            case 0:
                this.V.e(pg0.c(this.W));
                break;
            default:
                this.V.a(pg0.c(this.W));
                break;
        }
    }
}
