package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class rr1 implements x83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ xr1 V;

    public /* synthetic */ rr1(xr1 xr1Var, int i) {
        this.U = i;
        this.V = xr1Var;
    }

    @Override // defpackage.x83
    public final Object c() {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        xr1 xr1Var = this.V;
        switch (i) {
            case 0:
                xq7.I(xr1Var, new vr1(xr1Var, null, 1));
                break;
            case 1:
                xq7.I(xr1Var, new vr1(xr1Var, null, 0));
                break;
            case 2:
                xq7.I(xr1Var, new vr1(xr1Var, null, 2));
                break;
            default:
                xq7.I(xr1Var, new vr1(xr1Var, null, 3));
                break;
        }
        return mm7Var;
    }
}
