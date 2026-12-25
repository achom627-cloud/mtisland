package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class oa2 implements Runnable {
    public final /* synthetic */ int U;
    public final /* synthetic */ t57 V;

    public /* synthetic */ oa2(t57 t57Var, int i) {
        this.U = i;
        this.V = t57Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.U;
        t57 t57Var = this.V;
        switch (i) {
            case 0:
                t57Var.c();
                break;
            default:
                t57Var.f.cancel(true);
                break;
        }
    }
}
