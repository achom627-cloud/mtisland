package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class hi8 implements Runnable {
    public final /* synthetic */ int U;
    public final /* synthetic */ ei8 V;

    public /* synthetic */ hi8(ei8 ei8Var, int i) {
        this.U = i;
        this.V = ei8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.U) {
            case 0:
                this.V.X.o();
                break;
            case 1:
                this.V.b();
                break;
            case 2:
                this.V.X.g();
                break;
            default:
                this.V.X.d();
                break;
        }
    }
}
