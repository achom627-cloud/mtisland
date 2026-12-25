package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class bw7 implements Runnable {
    public final /* synthetic */ int U;
    public final /* synthetic */ cw7 V;

    public /* synthetic */ bw7(cw7 cw7Var, int i) {
        this.U = i;
        this.V = cw7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.U;
        cw7 cw7Var = this.V;
        switch (i) {
            case 0:
                cw7Var.d();
                if (!cw7Var.d) {
                    cw7Var.e.postDelayed(new bw7(cw7Var, 1), 500L);
                }
                break;
            default:
                cw7Var.d();
                break;
        }
    }
}
