package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class no2 implements z83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ zo2 V;

    public /* synthetic */ no2(zo2 zo2Var, int i) {
        this.U = i;
        this.V = zo2Var;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        Object value;
        Object value2;
        int i = this.U;
        mm7 mm7Var = mm7.a;
        zo2 zo2Var = this.V;
        switch (i) {
            case 0:
                ((Boolean) obj).getClass();
                zo2Var.f();
                break;
            case 1:
                int iIntValue = ((Integer) obj).intValue();
                tz6 tz6Var = zo2Var.h;
                do {
                    value = tz6Var.getValue();
                } while (!tz6Var.j(value, ru2.a((ru2) value, false, iIntValue, 0, null, 5)));
                break;
            case 2:
                int iIntValue2 = ((Integer) obj).intValue();
                tz6 tz6Var2 = zo2Var.h;
                do {
                    value2 = tz6Var2.getValue();
                } while (!tz6Var2.j(value2, ru2.a((ru2) value2, false, 0, iIntValue2, null, 3)));
                break;
            case 3:
                k21 k21Var = (k21) obj;
                k21Var.getClass();
                tz6 tz6Var3 = zo2Var.j;
                tz6Var3.getClass();
                tz6Var3.l(null, k21Var);
                break;
            default:
                ff1 ff1Var = (ff1) obj;
                ff1Var.getClass();
                xq7.I(zo2Var, new jn2(zo2Var, ff1Var, (rp1) null, 5));
                break;
        }
        return mm7Var;
    }
}
