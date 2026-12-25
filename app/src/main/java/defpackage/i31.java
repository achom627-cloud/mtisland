package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i31 implements x83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ z6 V;

    public /* synthetic */ i31(z6 z6Var, int i) {
        this.U = i;
        this.V = z6Var;
    }

    @Override // defpackage.x83
    public final Object c() {
        int i = this.U;
        rp1 rp1Var = null;
        mm7 mm7Var = mm7.a;
        z6 z6Var = this.V;
        switch (i) {
            case 0:
                z6Var.e();
                break;
            case 1:
                z6Var.q();
                break;
            case 2:
                z6Var.e();
                break;
            case 3:
                z6Var.getClass();
                xq7.I(z6Var, new j10(z6Var, rp1Var, 4));
                break;
            default:
                z6Var.getClass();
                xq7.I(z6Var, new o5(z6Var, true, rp1Var, 3));
                break;
        }
        return mm7Var;
    }
}
