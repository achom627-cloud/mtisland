package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class il8 implements Runnable {
    public final /* synthetic */ int U;
    public final /* synthetic */ ql8 V;

    public /* synthetic */ il8(ql8 ql8Var, int i) {
        this.U = i;
        this.V = ql8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.U;
        ql8 ql8Var = this.V;
        switch (i) {
            case 0:
                ql8Var.p = null;
                ql8Var.i.b = 0;
                ql8Var.e();
                break;
            case 1:
                ql8Var.l = null;
                if (ql8Var.i.i()) {
                    ql8Var.e();
                }
                break;
            default:
                ql8Var.e();
                break;
        }
    }
}
