package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ry5 implements z83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ dt7 V;
    public final /* synthetic */ qc3 W;

    public /* synthetic */ ry5(dt7 dt7Var, qc3 qc3Var, int i) {
        this.U = i;
        this.V = dt7Var;
        this.W = qc3Var;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        qc3 qc3Var = this.W;
        dt7 dt7Var = this.V;
        float fFloatValue = ((Float) obj).floatValue();
        switch (i) {
            case 0:
                dt7Var.d();
                xq7.I(qc3Var, new gc3(qc3Var, ln4.i(fFloatValue), null, 3));
                break;
            case 1:
                dt7Var.d();
                xq7.I(qc3Var, new gc3(qc3Var, ln4.i(fFloatValue), null, 8));
                break;
            default:
                dt7Var.d();
                xq7.I(qc3Var, new gc3(qc3Var, ln4.i(fFloatValue), null, 7));
                break;
        }
        return mm7Var;
    }
}
