package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class y6 implements n93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ z6 V;

    public /* synthetic */ y6(z6 z6Var, int i) {
        this.U = i;
        this.V = z6Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        z6 z6Var = this.V;
        ra3 ra3Var = (ra3) obj;
        Integer num = (Integer) obj2;
        switch (i) {
            case 0:
                int iIntValue = num.intValue();
                if (!ra3Var.R(iIntValue & 1, (iIntValue & 3) != 2)) {
                    ra3Var.U();
                } else {
                    m31.a(z6Var, ra3Var, 8);
                }
                break;
            case 1:
                int iIntValue2 = num.intValue();
                if (!ra3Var.R(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    ra3Var.U();
                } else {
                    jb9.a(z6Var, ra3Var, 8);
                }
                break;
            case 2:
                int iIntValue3 = num.intValue();
                if (!ra3Var.R(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    ra3Var.U();
                } else {
                    ie9.a(z6Var, ra3Var, 8);
                }
                break;
            case 3:
                num.getClass();
                m31.a(z6Var, ra3Var, hv9.j(9));
                break;
            case 4:
                int iIntValue4 = num.intValue();
                if (!ra3Var.R(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    ra3Var.U();
                } else {
                    no8.c(z6Var, ra3Var, 8);
                }
                break;
            case 5:
                int iIntValue5 = num.intValue();
                if (!ra3Var.R(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    ra3Var.U();
                } else {
                    ln8.d(z6Var, ra3Var, 8);
                }
                break;
            case 6:
                num.getClass();
                jb9.a(z6Var, ra3Var, hv9.j(9));
                break;
            default:
                num.getClass();
                ie9.a(z6Var, ra3Var, hv9.j(9));
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ y6(z6 z6Var, int i, int i2) {
        this.U = i2;
        this.V = z6Var;
    }
}
