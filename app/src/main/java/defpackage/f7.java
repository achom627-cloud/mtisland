package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f7 implements z83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ j7 V;

    public /* synthetic */ f7(j7 j7Var, int i) {
        this.U = i;
        this.V = j7Var;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        int i = this.U;
        rg1 rg1Var = rg1.U;
        mm7 mm7Var = mm7.a;
        j7 j7Var = this.V;
        switch (i) {
            case 0:
                j7Var.i(rg1Var, ((Long) obj).longValue());
                break;
            case 1:
                j7Var.t = ((Long) obj).longValue();
                j7Var.s = rg1Var;
                j7Var.h();
                break;
            case 2:
                jr3 jr3Var = (jr3) obj;
                jr3Var.getClass();
                xq7.I(j7Var, new p5(j7Var, jr3Var, null, 12));
                break;
            case 3:
                pq3 pq3Var = (pq3) pq3.f0.get(((Integer) obj).intValue());
                pq3Var.getClass();
                xq7.I(j7Var, new p5(j7Var, pq3Var, null, 11));
                break;
            case 4:
                er3 er3Var = (er3) obj;
                er3Var.getClass();
                xq7.I(j7Var, new p5(j7Var, er3Var, null, 13));
                break;
            case 5:
                er3 er3Var2 = (er3) obj;
                er3Var2.getClass();
                xq7.I(j7Var, new p5(j7Var, er3Var2, null, 13));
                break;
            case 6:
                xq7.I(j7Var, new h7(j7Var, ((Boolean) obj).booleanValue(), null, 2));
                break;
            default:
                xq7.I(j7Var, new h7(j7Var, ((Boolean) obj).booleanValue(), null, 1));
                break;
        }
        return mm7Var;
    }
}
