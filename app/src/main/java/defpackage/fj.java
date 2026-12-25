package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class fj implements u13 {
    public final /* synthetic */ int U;
    public final /* synthetic */ dt7 V;

    public /* synthetic */ fj(dt7 dt7Var, int i) {
        this.U = i;
        this.V = dt7Var;
    }

    @Override // defpackage.u13
    public final Object b(Object obj, rp1 rp1Var) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        dt7 dt7Var = this.V;
        switch (i) {
            case 0:
                float fFloatValue = ((Number) obj).floatValue();
                if (fFloatValue == 0.3f || fFloatValue == 1.0f) {
                    dt7Var.d();
                } else {
                    dt7Var.j(fFloatValue / 1.3f);
                }
                break;
            case 1:
                int iIntValue = ((Number) obj).intValue();
                if (iIntValue == 5 || iIntValue == 100) {
                    dt7Var.d();
                } else {
                    dt7Var.j(iIntValue / 100.0f);
                }
                break;
            default:
                qy3 qy3Var = (qy3) obj;
                if (qy3Var instanceof us5) {
                    dt7Var.d();
                } else if (qy3Var instanceof vs5) {
                    dt7Var.e();
                }
                break;
        }
        return mm7Var;
    }
}
