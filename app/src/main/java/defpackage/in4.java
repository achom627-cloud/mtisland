package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class in4 implements n93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ ck7 V;
    public final /* synthetic */ ij1 W;

    public /* synthetic */ in4(ck7 ck7Var, ij1 ij1Var, int i) {
        this.U = i;
        this.V = ck7Var;
        this.W = ij1Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        ij1 ij1Var = this.W;
        ck7 ck7Var = this.V;
        int i2 = 1;
        ra3 ra3Var = (ra3) obj;
        int iIntValue = ((Integer) obj2).intValue();
        switch (i) {
            case 0:
                if (!ra3Var.R(iIntValue & 1, (iIntValue & 3) != 2)) {
                    ra3Var.U();
                } else {
                    tr5.a(i29.c(-241536773, new in4(ck7Var, ij1Var, i2), ra3Var), ra3Var, 6);
                }
                break;
            default:
                if (!ra3Var.R(iIntValue & 1, (iIntValue & 3) != 2)) {
                    ra3Var.U();
                } else {
                    nc7.a(ck7Var.j, ij1Var, ra3Var, 0);
                }
                break;
        }
        return mm7Var;
    }
}
