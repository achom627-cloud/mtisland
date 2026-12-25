package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class vc0 implements n93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ cg5 V;
    public final /* synthetic */ uu4 W;

    public /* synthetic */ vc0(cg5 cg5Var, uu4 uu4Var, int i) {
        this.U = i;
        this.V = cg5Var;
        this.W = uu4Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        uu4 uu4Var = this.W;
        cg5 cg5Var = this.V;
        int iIntValue = ((Integer) obj).intValue();
        int iIntValue2 = ((Integer) obj2).intValue();
        switch (i) {
            case 0:
                cg5Var.b(uu4Var, iIntValue, iIntValue2);
                break;
            default:
                cg5Var.b(uu4Var, iIntValue, iIntValue2);
                break;
        }
        return mm7Var;
    }
}
