package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class qg4 implements z83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ ka7 V;

    public /* synthetic */ qg4(ka7 ka7Var, int i) {
        this.U = i;
        this.V = ka7Var;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        ka7 ka7Var = this.V;
        switch (i) {
            case 0:
                ka7Var.d(((p95) obj).a, ro3.q0);
                break;
            case 1:
                lq5 lq5Var = (lq5) obj;
                ka7Var.e(ag9.i(lq5Var, false));
                lq5Var.a();
                break;
            default:
                lq5 lq5Var2 = (lq5) obj;
                ka7Var.e(ag9.i(lq5Var2, false));
                lq5Var2.a();
                break;
        }
        return mm7Var;
    }
}
