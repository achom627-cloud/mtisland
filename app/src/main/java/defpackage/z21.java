package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class z21 implements z83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ x6 V;
    public final /* synthetic */ oy4 W;

    public /* synthetic */ z21(x6 x6Var, oy4 oy4Var, int i) {
        this.U = i;
        this.V = x6Var;
        this.W = oy4Var;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        rp1 rp1Var = null;
        oy4 oy4Var = this.W;
        x6 x6Var = this.V;
        switch (i) {
            case 0:
                pr1 pr1Var = (pr1) obj;
                pr1Var.getClass();
                if (pr1Var != pr1.U && ((y31) oy4Var.getValue()).a.M == er3.U) {
                    x6Var.t(o58.o().M);
                }
                x6Var.getClass();
                xq7.I(x6Var, new p5(x6Var, pr1Var, rp1Var, 7));
                break;
            default:
                ((Boolean) obj).getClass();
                boolean z = !((y31) oy4Var.getValue()).a.A;
                x6Var.getClass();
                xq7.I(x6Var, new u6(x6Var, z, rp1Var, 5));
                break;
        }
        return mm7Var;
    }
}
