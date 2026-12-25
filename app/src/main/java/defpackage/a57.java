package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a57 implements Runnable {
    public final /* synthetic */ int U;
    public final /* synthetic */ g57 V;

    public /* synthetic */ a57(g57 g57Var, int i) {
        this.U = i;
        this.V = g57Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.U;
        g57 g57Var = this.V;
        switch (i) {
            case 0:
                faa.g().execute(new a57(g57Var, 1));
                break;
            default:
                if (!g57Var.n) {
                    g57Var.d();
                }
                break;
        }
    }
}
