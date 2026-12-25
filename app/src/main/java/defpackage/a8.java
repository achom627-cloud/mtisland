package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a8 implements n93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ b8 V;

    public /* synthetic */ a8(b8 b8Var, int i) {
        this.U = i;
        this.V = b8Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        b8 b8Var = this.V;
        mm7 mm7Var = mm7.a;
        switch (i) {
            case 0:
                ra3 ra3Var = (ra3) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!ra3Var.R(iIntValue & 1, (iIntValue & 3) != 2)) {
                    ra3Var.U();
                } else {
                    q58.a(b8Var, ra3Var, 8);
                }
                break;
            case 1:
                ra3 ra3Var2 = (ra3) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (!ra3Var2.R(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    ra3Var2.U();
                } else {
                    pb9.b(b8Var, ra3Var2, 8);
                }
                break;
            case 2:
                ra3 ra3Var3 = (ra3) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                if (!ra3Var3.R(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    ra3Var3.U();
                } else {
                    pe9.a(b8Var, ra3Var3, 8);
                }
                break;
            case 3:
                long jLongValue = ((Long) obj).longValue();
                ((Boolean) obj2).getClass();
                b8 b8Var2 = this.V;
                b8Var2.getClass();
                xq7.I(b8Var2, new i6(b8Var2, jLongValue, null, 4));
                break;
            case 4:
                b8Var.f(rg1.Z, ((Long) obj).longValue(), ((Boolean) obj2).booleanValue());
                break;
            case 5:
                b8Var.f(rg1.a0, ((Long) obj).longValue(), ((Boolean) obj2).booleanValue());
                break;
            case 6:
                ((Integer) obj2).getClass();
                q58.a(b8Var, (ra3) obj, hv9.j(9));
                break;
            case 7:
                ra3 ra3Var4 = (ra3) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                if (!ra3Var4.R(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    ra3Var4.U();
                } else {
                    no8.c(b8Var, ra3Var4, 8);
                }
                break;
            case 8:
                ra3 ra3Var5 = (ra3) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                if (!ra3Var5.R(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    ra3Var5.U();
                } else {
                    ln8.d(b8Var, ra3Var5, 8);
                }
                break;
            case 9:
                ((Integer) obj2).getClass();
                pb9.b(b8Var, (ra3) obj, hv9.j(9));
                break;
            default:
                ((Integer) obj2).getClass();
                pe9.a(b8Var, (ra3) obj, hv9.j(9));
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ a8(b8 b8Var, int i, int i2) {
        this.U = i2;
        this.V = b8Var;
    }
}
