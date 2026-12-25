package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class k6 implements n93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ n6 V;

    public /* synthetic */ k6(n6 n6Var, int i) {
        this.U = i;
        this.V = n6Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        n6 n6Var = this.V;
        mm7 mm7Var = mm7.a;
        switch (i) {
            case 0:
                ra3 ra3Var = (ra3) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!ra3Var.R(iIntValue & 1, (iIntValue & 3) != 2)) {
                    ra3Var.U();
                } else {
                    l58.a(n6Var, ra3Var, 8);
                }
                break;
            case 1:
                ra3 ra3Var2 = (ra3) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (!ra3Var2.R(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    ra3Var2.U();
                } else {
                    fb9.a(n6Var, ra3Var2, 8);
                }
                break;
            case 2:
                ra3 ra3Var3 = (ra3) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                if (!ra3Var3.R(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    ra3Var3.U();
                } else {
                    ud9.c(n6Var, ra3Var3, 8);
                }
                break;
            case 3:
                long jLongValue = ((Long) obj).longValue();
                ((Boolean) obj2).getClass();
                n6 n6Var2 = this.V;
                xq7.I(n6Var2, new l6(n6Var2, jLongValue, null, 0));
                break;
            case 4:
                long jLongValue2 = ((Long) obj).longValue();
                ((Boolean) obj2).getClass();
                n6 n6Var3 = this.V;
                xq7.I(n6Var3, new l6(n6Var3, jLongValue2, null, 1));
                break;
            case 5:
                ((Integer) obj2).getClass();
                l58.a(n6Var, (ra3) obj, hv9.j(9));
                break;
            case 6:
                ra3 ra3Var4 = (ra3) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                if (!ra3Var4.R(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    ra3Var4.U();
                } else {
                    no8.c(n6Var, ra3Var4, 8);
                }
                break;
            case 7:
                ra3 ra3Var5 = (ra3) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                if (!ra3Var5.R(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    ra3Var5.U();
                } else {
                    ln8.d(n6Var, ra3Var5, 8);
                }
                break;
            case 8:
                ((Integer) obj2).getClass();
                fb9.a(n6Var, (ra3) obj, hv9.j(9));
                break;
            default:
                ((Integer) obj2).getClass();
                ud9.c(n6Var, (ra3) obj, hv9.j(9));
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ k6(n6 n6Var, int i, int i2) {
        this.U = i2;
        this.V = n6Var;
    }
}
