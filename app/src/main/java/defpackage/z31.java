package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class z31 implements x83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ qc3 V;
    public final /* synthetic */ y31 W;

    public /* synthetic */ z31(qc3 qc3Var, y31 y31Var, int i) {
        this.U = i;
        this.V = qc3Var;
        this.W = y31Var;
    }

    @Override // defpackage.x83
    public final Object c() {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        y31 y31Var = this.W;
        qc3 qc3Var = this.V;
        switch (i) {
            case 0:
                y31Var.getClass();
                xq7.I(qc3Var, new jc3(qc3Var, y31Var, null, 1));
                break;
            case 1:
                y31Var.getClass();
                xq7.I(qc3Var, new jc3(qc3Var, y31Var, null, 0));
                break;
            case 2:
                xq7.I(qc3Var, new ic3(qc3Var, y31Var, null, 1));
                break;
            case 3:
                xq7.I(qc3Var, new ic3(qc3Var, y31Var, null, 2));
                break;
            default:
                xq7.I(qc3Var, new ic3(qc3Var, y31Var, null, 0));
                break;
        }
        return mm7Var;
    }
}
