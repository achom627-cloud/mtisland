package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j31 implements z83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ z6 V;

    public /* synthetic */ j31(z6 z6Var, int i) {
        this.U = i;
        this.V = z6Var;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        int i = this.U;
        int i2 = 10;
        int i3 = 3;
        rp1 rp1Var = null;
        z6 z6Var = this.V;
        mm7 mm7Var = mm7.a;
        switch (i) {
            case 0:
                h21 h21Var = (h21) obj;
                h21Var.getClass();
                z6Var.getClass();
                xq7.I(z6Var, new p5(z6Var, h21Var, rp1Var, 9));
                break;
            case 1:
                ow5 ow5Var = (ow5) obj;
                ow5Var.getClass();
                int iOrdinal = ow5Var.ordinal();
                z6Var.getClass();
                xq7.I(z6Var, new r3(z6Var, iOrdinal, rp1Var, 2));
                break;
            case 2:
                z6Var.v(((Integer) obj).intValue());
                break;
            case 3:
                er3 er3Var = (er3) obj;
                er3Var.getClass();
                z6Var.getClass();
                xq7.I(z6Var, new p5(z6Var, er3Var, rp1Var, i2));
                break;
            case 4:
                er3 er3Var2 = (er3) obj;
                er3Var2.getClass();
                z6Var.getClass();
                xq7.I(z6Var, new p5(z6Var, er3Var2, rp1Var, i2));
                break;
            case 5:
                long jLongValue = ((Long) obj).longValue();
                z6 z6Var2 = this.V;
                z6Var2.getClass();
                xq7.I(z6Var2, new i6(z6Var2, jLongValue, null, 6));
                break;
            case 6:
                p11 p11Var = (p11) obj;
                p11Var.getClass();
                z6Var.getClass();
                xq7.I(z6Var, new p5(z6Var, p11Var, rp1Var, 8));
                break;
            case 7:
                j94 j94Var = (j94) obj;
                j94Var.getClass();
                j94.g(j94Var, null, new ij1(941584504, true, new g8(17, z6Var)), 3);
                break;
            case 8:
                z6Var.w(((Boolean) obj).booleanValue());
                break;
            default:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                z6Var.getClass();
                xq7.I(z6Var, new o5(z6Var, zBooleanValue, rp1Var, i3));
                break;
        }
        return mm7Var;
    }
}
