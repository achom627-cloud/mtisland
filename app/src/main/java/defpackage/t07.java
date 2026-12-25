package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class t07 implements x83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ c17 V;

    public /* synthetic */ t07(c17 c17Var, int i) {
        this.U = i;
        this.V = c17Var;
    }

    @Override // defpackage.x83
    public final Object c() {
        int i = this.U;
        rp1 rp1Var = null;
        mm7 mm7Var = mm7.a;
        c17 c17Var = this.V;
        switch (i) {
            case 0:
                xq7.I(c17Var, new b17(c17Var, rp1Var, 1));
                break;
            case 1:
                c17Var.c.e();
                break;
            case 2:
                xq7.I(c17Var, new b17(c17Var, rp1Var, 0));
                break;
            default:
                c17Var.c.f();
                break;
        }
        return mm7Var;
    }
}
