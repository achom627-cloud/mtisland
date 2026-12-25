package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g31 implements z83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ gi5 V;

    public /* synthetic */ g31(gi5 gi5Var, int i) {
        this.U = i;
        this.V = gi5Var;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        gi5 gi5Var = this.V;
        switch (i) {
            case 0:
                int iIntValue = ((Integer) obj).intValue();
                gi5Var.getClass();
                gi5Var.i(iIntValue);
                break;
            case 1:
                gi5Var.i(((Integer) obj).intValue());
                break;
            case 2:
                c64 c64Var = (c64) obj;
                c64Var.getClass();
                gi5Var.i((int) (c64Var.S() & 4294967295L));
                break;
            case 3:
                gi5Var.i((int) (((tx3) obj).a >> 32));
                break;
            case 4:
                gi5Var.i(((Integer) obj).intValue());
                break;
            default:
                gi5Var.i(((Integer) obj).intValue());
                break;
        }
        return mm7Var;
    }
}
