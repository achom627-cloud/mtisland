package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class rg4 implements x83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ ka7 V;

    public /* synthetic */ rg4(ka7 ka7Var, int i) {
        this.U = i;
        this.V = ka7Var;
    }

    @Override // defpackage.x83
    public final Object c() {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        ka7 ka7Var = this.V;
        switch (i) {
            case 0:
                ka7Var.a();
                break;
            default:
                ka7Var.onCancel();
                break;
        }
        return mm7Var;
    }
}
