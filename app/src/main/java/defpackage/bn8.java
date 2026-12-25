package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class bn8 implements Runnable {
    public final /* synthetic */ int U;
    public final /* synthetic */ i58 V;

    public /* synthetic */ bn8(i58 i58Var, int i) {
        this.U = i;
        this.V = i58Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.U;
        i58 i58Var = this.V;
        switch (i) {
            case 0:
                dk8 dk8Var = (dk8) i58Var.V;
                dk8Var.t0 = true;
                uu4 uu4Var = dk8Var.m0;
                dk8Var.o0.m((pe8) uu4Var.V, (oh8) uu4Var.W, (od8) uu4Var.X);
                break;
            default:
                dk8 dk8Var2 = (dk8) i58Var.V;
                if (!dk8Var2.t0) {
                    dk8Var2.o0.c();
                }
                break;
        }
    }
}
