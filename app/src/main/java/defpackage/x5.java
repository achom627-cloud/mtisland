package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class x5 implements z83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ e6 V;

    public /* synthetic */ x5(e6 e6Var, int i) {
        this.U = i;
        this.V = e6Var;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        int i = this.U;
        rg1 rg1Var = rg1.X;
        mm7 mm7Var = mm7.a;
        e6 e6Var = this.V;
        switch (i) {
            case 0:
                xq7.I(e6Var, new c6(((Boolean) obj).booleanValue(), e6Var, (rp1) null));
                break;
            case 1:
                h00 h00Var = (h00) obj;
                h00Var.getClass();
                xq7.I(e6Var, new p5(e6Var, h00Var, null, 2));
                break;
            case 2:
                xq7.I(e6Var, new b6(e6Var, ((Boolean) obj).booleanValue(), null, 1));
                break;
            case 3:
                e6Var.i(rg1Var, ((Long) obj).longValue());
                break;
            case 4:
                e6Var.t = ((Long) obj).longValue();
                e6Var.s = rg1Var;
                e6Var.h();
                break;
            case 5:
                e6Var.v(((Integer) obj).intValue());
                break;
            case 6:
                String str = (String) obj;
                str.getClass();
                xq7.I(e6Var, new d6(e6Var, str, null, 0));
                break;
            default:
                String str2 = (String) obj;
                str2.getClass();
                xq7.I(e6Var, new d6(e6Var, str2, null, 1));
                break;
        }
        return mm7Var;
    }
}
