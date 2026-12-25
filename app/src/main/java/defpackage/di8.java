package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class di8 implements Runnable {
    public final /* synthetic */ int U;
    public final /* synthetic */ bl8 V;

    public /* synthetic */ di8(fi8 fi8Var, bl8 bl8Var, int i) {
        this.U = i;
        this.V = bl8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.U) {
            case 0:
                this.V.o(true);
                break;
            case 1:
                this.V.o(false);
                break;
            default:
                this.V.d();
                break;
        }
    }
}
