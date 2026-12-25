package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class u61 implements n93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ qz6 V;
    public final /* synthetic */ qz6 W;
    public final /* synthetic */ qz6 X;

    public /* synthetic */ u61(qz6 qz6Var, qz6 qz6Var2, qz6 qz6Var3, int i) {
        this.U = i;
        this.V = qz6Var;
        this.W = qz6Var2;
        this.X = qz6Var3;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        qz6 qz6Var = this.X;
        qz6 qz6Var2 = this.W;
        qz6 qz6Var3 = this.V;
        ra3 ra3Var = (ra3) obj;
        int iIntValue = ((Integer) obj2).intValue();
        switch (i) {
            case 0:
                if (!ra3Var.R(iIntValue & 1, (iIntValue & 3) != 2)) {
                    ra3Var.U();
                } else {
                    mr6 mr6Var = (mr6) qz6Var3.getValue();
                    k21 k21Var = (k21) qz6Var2.getValue();
                    y61 y61Var = (y61) qz6Var.getValue();
                    g77 g77Var = k21.h1;
                    r48.a(mr6Var, k21Var, y61Var, ra3Var, 584);
                }
                break;
            default:
                if (!ra3Var.R(iIntValue & 1, (iIntValue & 3) != 2)) {
                    ra3Var.U();
                } else {
                    mr6 mr6Var2 = (mr6) qz6Var3.getValue();
                    k21 k21Var2 = (k21) qz6Var2.getValue();
                    y61 y61Var2 = (y61) qz6Var.getValue();
                    g77 g77Var2 = k21.h1;
                    z69.a(mr6Var2, k21Var2, y61Var2, ra3Var, 584);
                }
                break;
        }
        return mm7Var;
    }
}
