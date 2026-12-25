package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class on2 implements z83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ tn2 V;

    public /* synthetic */ on2(tn2 tn2Var, int i) {
        this.U = i;
        this.V = tn2Var;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        tn2 tn2Var = this.V;
        switch (i) {
            case 0:
                xq7.I(tn2Var, new sn2(tn2Var, ((Float) obj).floatValue(), null, 2));
                break;
            case 1:
                vr4 vr4Var = (vr4) obj;
                vr4Var.getClass();
                xq7.I(tn2Var, new jn2(tn2Var, vr4Var, (rp1) null, 1));
                break;
            case 2:
                xq7.I(tn2Var, new sn2(tn2Var, ((Float) obj).floatValue(), null, 3));
                break;
            case 3:
                xq7.I(tn2Var, new sn2(tn2Var, ((Float) obj).floatValue(), null, 1));
                break;
            case 4:
                bx2 bx2Var = (bx2) obj;
                bx2Var.getClass();
                xq7.I(tn2Var, new jn2(tn2Var, bx2Var, (rp1) null, 3));
                break;
            case 5:
                xq7.I(tn2Var, new sn2(tn2Var, ((Float) obj).floatValue(), null, 4));
                break;
            case 6:
                xq7.I(tn2Var, new c6(tn2Var, ((Boolean) obj).booleanValue(), null, 7));
                break;
            case 7:
                xq7.I(tn2Var, new sn2(tn2Var, ((Float) obj).floatValue(), null, 0));
                break;
            default:
                mt0 mt0Var = (mt0) obj;
                mt0Var.getClass();
                xq7.I(tn2Var, new jn2(tn2Var, mt0Var, (rp1) null, 2));
                break;
        }
        return mm7Var;
    }
}
