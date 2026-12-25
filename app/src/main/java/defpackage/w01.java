package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class w01 implements Runnable {
    public final /* synthetic */ int U;
    public final /* synthetic */ a16 V;

    public /* synthetic */ w01(a16 a16Var, int i) {
        this.U = i;
        this.V = a16Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.U;
        a16 a16Var = this.V;
        switch (i) {
            case 0:
                a16Var.e();
                break;
            case 1:
                if (a16Var != null) {
                    a16Var.e();
                }
                break;
            case 2:
                if (a16Var != null) {
                    a16Var.e();
                }
                break;
            case 3:
                a16Var.e();
                break;
            default:
                a16Var.e();
                break;
        }
    }
}
