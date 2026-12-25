package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class t03 implements n93 {
    public final /* synthetic */ int U = 1;
    public final /* synthetic */ float V;
    public final /* synthetic */ a01 W;
    public final /* synthetic */ ht0 X;

    public /* synthetic */ t03(float f, a01 a01Var, ht0 ht0Var) {
        this.V = f;
        this.W = a01Var;
        this.X = ht0Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        switch (i) {
            case 0:
                ra3 ra3Var = (ra3) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!ra3Var.R(iIntValue & 1, (iIntValue & 3) != 2)) {
                    ra3Var.U();
                } else {
                    a01 a01Var = this.W;
                    int iOrdinal = a01Var.a.ordinal();
                    ht0 ht0Var = this.X;
                    if (iOrdinal == 0) {
                        ra3Var.a0(423422615);
                        x89.a(ht0Var.e, a01Var, null, null, ra3Var, 0, 12);
                        ra3Var.p(false);
                    } else if (iOrdinal == 2) {
                        ra3Var.a0(423427554);
                        za9.a(this.V, a01Var.g, ht0Var.e, a01Var, null, 0.0f, ra3Var, 0, 48);
                        ra3Var.p(false);
                    } else {
                        ra3Var.a0(241542318);
                        ra3Var.p(false);
                    }
                }
                break;
            default:
                ra3 ra3Var2 = (ra3) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (!ra3Var2.R(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    ra3Var2.U();
                } else {
                    us9.a(this.V, this.W, this.X, false, ra3Var2, 0, 8);
                }
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ t03(a01 a01Var, ht0 ht0Var, float f) {
        this.W = a01Var;
        this.X = ht0Var;
        this.V = f;
    }
}
