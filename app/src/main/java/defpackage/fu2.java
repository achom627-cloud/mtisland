package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class fu2 implements z83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ av2 V;

    public /* synthetic */ fu2(av2 av2Var, int i) {
        this.U = i;
        this.V = av2Var;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        Object value;
        Object value2;
        Object value3;
        ru2 ru2Var;
        Integer num;
        int i = this.U;
        int i2 = 0;
        int i3 = 1;
        int i4 = 10;
        rp1 rp1Var = null;
        mm7 mm7Var = mm7.a;
        av2 av2Var = this.V;
        switch (i) {
            case 0:
                int iIntValue = ((Integer) obj).intValue();
                tz6 tz6Var = av2Var.o;
                do {
                    value = tz6Var.getValue();
                } while (!tz6Var.j(value, ru2.a((ru2) value, false, iIntValue, 0, null, 5)));
                break;
            case 1:
                int iIntValue2 = ((Integer) obj).intValue();
                tz6 tz6Var2 = av2Var.o;
                do {
                    value2 = tz6Var2.getValue();
                } while (!tz6Var2.j(value2, ru2.a((ru2) value2, false, 0, iIntValue2, null, 3)));
                break;
            case 2:
                Integer num2 = (Integer) obj;
                int iIntValue3 = num2.intValue();
                tz6 tz6Var3 = av2Var.o;
                do {
                    value3 = tz6Var3.getValue();
                    ru2Var = (ru2) value3;
                    num = ru2Var.d;
                } while (!tz6Var3.j(value3, ru2.a(ru2Var, false, 0, 0, (num != null && num.intValue() == iIntValue3) ? null : num2, 7)));
                break;
            case 3:
                ff1 ff1Var = (ff1) obj;
                ff1Var.getClass();
                xq7.I(av2Var, new jn2(av2Var, ff1Var, rp1Var, i4));
                break;
            case 4:
                gr3 gr3Var = (gr3) obj;
                gr3Var.getClass();
                xq7.I(av2Var, new yu2(av2Var, gr3Var, rp1Var, i2));
                break;
            case 5:
                er3 er3Var = (er3) obj;
                er3Var.getClass();
                xq7.I(av2Var, new zu2(av2Var, er3Var, rp1Var, i2));
                break;
            case 6:
                gr3 gr3Var2 = (gr3) obj;
                gr3Var2.getClass();
                xq7.I(av2Var, new yu2(av2Var, gr3Var2, rp1Var, i3));
                break;
            case 7:
                er3 er3Var2 = (er3) obj;
                er3Var2.getClass();
                xq7.I(av2Var, new zu2(av2Var, er3Var2, rp1Var, i3));
                break;
            case 8:
                xr0 xr0Var = (xr0) xr0.g0.get(((Integer) obj).intValue());
                xr0Var.getClass();
                xq7.I(av2Var, new jn2(av2Var, xr0Var, rp1Var, 8));
                break;
            case 9:
                xq7.I(av2Var, new vu2(av2Var, ((Boolean) obj).booleanValue(), null));
                break;
            case 10:
                xq7.I(av2Var, new tu2(av2Var, ((Integer) obj).intValue(), rp1Var, 2));
                break;
            case 11:
                ur0 ur0Var = (ur0) obj;
                ur0Var.getClass();
                xq7.I(av2Var, new jn2(av2Var, ur0Var, rp1Var, 9));
                break;
            case 12:
                ff1 ff1Var2 = (ff1) obj;
                ff1Var2.getClass();
                xq7.I(av2Var, new jn2(av2Var, ff1Var2, rp1Var, i4));
                break;
            default:
                ((Integer) obj).getClass();
                av2Var.e();
                break;
        }
        return mm7Var;
    }
}
