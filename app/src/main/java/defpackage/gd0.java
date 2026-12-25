package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class gd0 implements n93 {
    public final /* synthetic */ int U = 1;
    public final /* synthetic */ a01 V;
    public final /* synthetic */ ht0 W;
    public final /* synthetic */ hs4 X;

    public /* synthetic */ gd0(a01 a01Var, ht0 ht0Var, hs4 hs4Var) {
        this.V = a01Var;
        this.W = ht0Var;
        this.X = hs4Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        ht0 ht0Var = this.W;
        switch (i) {
            case 0:
                ra3 ra3Var = (ra3) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!ra3Var.R(1 & iIntValue, (iIntValue & 3) != 2)) {
                    ra3Var.U();
                } else {
                    w8a.b(0, this.V, ra3Var, this.X, ht0Var.e);
                }
                break;
            default:
                ra3 ra3Var2 = (ra3) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (!ra3Var2.R(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    ra3Var2.U();
                } else {
                    a01 a01Var = this.V;
                    int iOrdinal = a01Var.a.ordinal();
                    if (iOrdinal == 0) {
                        ra3Var2.a0(1258356567);
                        x89.a(ht0Var.e, a01Var, null, null, ra3Var2, 0, 12);
                        ra3Var2.p(false);
                    } else {
                        hs4 hs4Var = this.X;
                        if (iOrdinal == 5) {
                            ra3Var2.a0(1258361162);
                            r48.b(hs4Var, ht0Var.e, a01Var, null, ra3Var2, 0, 8);
                            ra3Var2.p(false);
                        } else if (iOrdinal == 36) {
                            ra3Var2.a0(1258369790);
                            f9a.e(ht0Var.g, a01Var, ht0Var.i, ht0Var.j, ht0Var.c, ht0Var.k, null, null, null, hs4Var, null, false, ra3Var2, 0, 0, 3520);
                            ra3Var2.p(false);
                        } else {
                            ra3Var2.a0(354975758);
                            ra3Var2.p(false);
                        }
                    }
                }
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ gd0(hs4 hs4Var, ht0 ht0Var, a01 a01Var) {
        this.X = hs4Var;
        this.W = ht0Var;
        this.V = a01Var;
    }
}
