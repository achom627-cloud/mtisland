package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class yv7 implements Runnable {
    public final /* synthetic */ int U;
    public final /* synthetic */ aw7 V;

    public /* synthetic */ yv7(aw7 aw7Var, int i) {
        this.U = i;
        this.V = aw7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.U;
        aw7 aw7Var = this.V;
        switch (i) {
            case 0:
                aw7Var.d();
                if (!aw7Var.d) {
                    aw7Var.e.postDelayed(new yv7(aw7Var, 1), 500L);
                }
                break;
            default:
                aw7Var.d();
                break;
        }
    }
}
