package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class li1 implements Runnable {
    public final /* synthetic */ int U;
    public final /* synthetic */ ui1 V;

    public /* synthetic */ li1(ui1 ui1Var, int i) {
        this.U = i;
        this.V = ui1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.U;
        ui1 ui1Var = this.V;
        switch (i) {
            case 0:
                ui1.j(ui1Var);
                break;
            default:
                ui1Var.invalidateOptionsMenu();
                break;
        }
    }
}
