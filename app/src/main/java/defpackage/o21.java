package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class o21 implements z83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ q6 V;

    public /* synthetic */ o21(q6 q6Var, int i) {
        this.U = i;
        this.V = q6Var;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        q6 q6Var = this.V;
        switch (i) {
            case 0:
                q6Var.v(((Integer) obj).intValue());
                break;
            case 1:
                j94 j94Var = (j94) obj;
                j94Var.getClass();
                j94.g(j94Var, null, new ij1(1053118268, true, new g8(15, q6Var)), 3);
                break;
            case 2:
                q6Var.w(((Boolean) obj).booleanValue());
                break;
            case 3:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                q6Var.getClass();
                xq7.I(q6Var, new o5(q6Var, zBooleanValue, null, 2));
                break;
            default:
                int iIntValue = ((Integer) obj).intValue();
                q6Var.getClass();
                xq7.I(q6Var, new r3(q6Var, iIntValue, null, 1));
                break;
        }
        return mm7Var;
    }
}
