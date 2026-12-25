package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class u31 implements z83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ b8 V;

    public /* synthetic */ u31(b8 b8Var, int i) {
        this.U = i;
        this.V = b8Var;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        int i = this.U;
        rg1 rg1Var = rg1.Z;
        rg1 rg1Var2 = rg1.a0;
        rp1 rp1Var = null;
        mm7 mm7Var = mm7.a;
        b8 b8Var = this.V;
        switch (i) {
            case 0:
                b8Var.i(rg1Var, ((Long) obj).longValue());
                break;
            case 1:
                b8Var.g(rg1Var, ((Long) obj).longValue());
                break;
            case 2:
                b8Var.i(rg1Var2, ((Long) obj).longValue());
                break;
            case 3:
                b8Var.g(rg1Var2, ((Long) obj).longValue());
                break;
            case 4:
                p11 p11Var = (p11) obj;
                p11Var.getClass();
                b8Var.getClass();
                xq7.I(b8Var, new p5(b8Var, p11Var, rp1Var, 18));
                break;
            case 5:
                b8Var.v(((Integer) obj).intValue());
                break;
            case 6:
                j94 j94Var = (j94) obj;
                j94Var.getClass();
                j94.g(j94Var, null, new ij1(-1940958231, true, new g8(19, b8Var)), 3);
                break;
            case 7:
                b8Var.w(((Boolean) obj).booleanValue());
                break;
            default:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                b8Var.getClass();
                xq7.I(b8Var, new o5(b8Var, zBooleanValue, rp1Var, 4));
                break;
        }
        return mm7Var;
    }
}
