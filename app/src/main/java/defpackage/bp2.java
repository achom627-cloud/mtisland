package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class bp2 implements z83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ ln2 V;

    public /* synthetic */ bp2(ln2 ln2Var, int i) {
        this.U = i;
        this.V = ln2Var;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        Object value;
        Object value2;
        ru2 ru2Var;
        Integer num;
        Object value3;
        int i = this.U;
        int i2 = 10;
        rp1 rp1Var = null;
        mm7 mm7Var = mm7.a;
        ln2 ln2Var = this.V;
        switch (i) {
            case 0:
                nv2 nv2Var = (nv2) obj;
                nv2Var.getClass();
                tz6 tz6Var = ln2Var.j;
                tz6Var.getClass();
                tz6Var.l(null, nv2Var);
                break;
            case 1:
                ((Boolean) obj).getClass();
                xq7.I(ln2Var, new i7(ln2Var, rp1Var, i2));
                break;
            case 2:
                int iIntValue = ((Integer) obj).intValue();
                tz6 tz6Var2 = ln2Var.h;
                do {
                    value = tz6Var2.getValue();
                } while (!tz6Var2.j(value, ru2.a((ru2) value, false, 0, iIntValue, null, 3)));
                break;
            case 3:
                Integer num2 = (Integer) obj;
                int iIntValue2 = num2.intValue();
                tz6 tz6Var3 = ln2Var.h;
                do {
                    value2 = tz6Var3.getValue();
                    ru2Var = (ru2) value2;
                    num = ru2Var.d;
                } while (!tz6Var3.j(value2, ru2.a(ru2Var, false, 0, 0, (num != null && num.intValue() == iIntValue2) ? null : num2, 7)));
                break;
            case 4:
                int iIntValue3 = ((Integer) obj).intValue();
                tz6 tz6Var4 = ln2Var.h;
                do {
                    value3 = tz6Var4.getValue();
                } while (!tz6Var4.j(value3, ru2.a((ru2) value3, false, iIntValue3, 0, null, 5)));
                break;
            case 5:
                xr0 xr0Var = (xr0) xr0.g0.get(((Integer) obj).intValue());
                xr0Var.getClass();
                xq7.I(ln2Var, new bb1(ln2Var, xr0Var, rp1Var, 9));
                break;
            case 6:
                ff1 ff1Var = (ff1) obj;
                ff1Var.getClass();
                xq7.I(ln2Var, new jn2(ln2Var, ff1Var, (rp1) null, 0));
                break;
            case 7:
                ur0 ur0Var = (ur0) obj;
                ur0Var.getClass();
                xq7.I(ln2Var, new bb1(ln2Var, ur0Var, rp1Var, i2));
                break;
            default:
                ff1 ff1Var2 = (ff1) obj;
                ff1Var2.getClass();
                xq7.I(ln2Var, new jn2(ln2Var, ff1Var2, (rp1) null, 0));
                break;
        }
        return mm7Var;
    }
}
