package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h8 implements z83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ l8 V;

    public /* synthetic */ h8(l8 l8Var, int i) {
        this.U = i;
        this.V = l8Var;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        int i = this.U;
        rg1 rg1Var = rg1.a0;
        rg1 rg1Var2 = rg1.Z;
        mm7 mm7Var = mm7.a;
        l8 l8Var = this.V;
        switch (i) {
            case 0:
                l8Var.w(((Boolean) obj).booleanValue());
                break;
            case 1:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                l8Var.getClass();
                xq7.I(l8Var, new o5(l8Var, zBooleanValue, null, 5));
                break;
            case 2:
                l8Var.i(rg1Var, ((Long) obj).longValue());
                break;
            case 3:
                l8Var.g(rg1Var, ((Long) obj).longValue());
                break;
            case 4:
                l8Var.i(rg1Var2, ((Long) obj).longValue());
                break;
            case 5:
                l8Var.g(rg1Var2, ((Long) obj).longValue());
                break;
            case 6:
                l8Var.v(((Integer) obj).intValue());
                break;
            default:
                j94 j94Var = (j94) obj;
                j94Var.getClass();
                j94.g(j94Var, null, new ij1(-101911863, true, new g8(0, l8Var)), 3);
                break;
        }
        return mm7Var;
    }
}
