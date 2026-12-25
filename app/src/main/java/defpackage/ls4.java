package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ls4 implements x83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ u10 V;

    public /* synthetic */ ls4(u10 u10Var, int i) {
        this.U = i;
        this.V = u10Var;
    }

    @Override // defpackage.x83
    public final Object c() {
        int i = this.U;
        rp1 rp1Var = null;
        mm7 mm7Var = mm7.a;
        u10 u10Var = this.V;
        switch (i) {
            case 0:
                u10Var.r();
                break;
            case 1:
                u10Var.getClass();
                xq7.I(u10Var, new j10(u10Var, rp1Var, 5));
                break;
            case 2:
                u10Var.getClass();
                int i2 = 0;
                xq7.I(u10Var, new j10(u10Var, i2, rp1Var, i2));
                break;
            case 3:
                u10Var.e();
                break;
            default:
                u10Var.j();
                break;
        }
        return mm7Var;
    }
}
