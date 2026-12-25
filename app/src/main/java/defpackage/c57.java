package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c57 implements Runnable {
    public final /* synthetic */ int U;
    public final /* synthetic */ db2 V;

    public /* synthetic */ c57(db2 db2Var, int i) {
        this.U = i;
        this.V = db2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.U;
        db2 db2Var = this.V;
        switch (i) {
            case 0:
                db2Var.a();
                break;
            default:
                db2Var.b();
                break;
        }
    }
}
