package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class zd0 implements z83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ j6 V;

    public /* synthetic */ zd0(j6 j6Var, int i) {
        this.U = i;
        this.V = j6Var;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        int i = this.U;
        rg1 rg1Var = rg1.Z;
        rg1 rg1Var2 = rg1.a0;
        int i2 = 3;
        mm7 mm7Var = mm7.a;
        j6 j6Var = this.V;
        switch (i) {
            case 0:
                j6Var.w(((Boolean) obj).booleanValue());
                break;
            case 1:
                p11 p11Var = (p11) obj;
                p11Var.getClass();
                j6Var.getClass();
                xq7.I(j6Var, new p5(j6Var, p11Var, null, 3));
                break;
            case 2:
                j6Var.v(((Integer) obj).intValue());
                break;
            case 3:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                j6Var.getClass();
                xq7.I(j6Var, new o5(j6Var, zBooleanValue, null, 1));
                break;
            case 4:
                j6Var.i(rg1Var, ((Long) obj).longValue());
                break;
            case 5:
                j6Var.g(rg1Var, ((Long) obj).longValue());
                break;
            case 6:
                j6Var.i(rg1Var2, ((Long) obj).longValue());
                break;
            case 7:
                j6Var.g(rg1Var2, ((Long) obj).longValue());
                break;
            default:
                j94 j94Var = (j94) obj;
                j94Var.getClass();
                j94.g(j94Var, null, new ij1(125962920, true, new g8(i2, j6Var)), 3);
                break;
        }
        return mm7Var;
    }
}
