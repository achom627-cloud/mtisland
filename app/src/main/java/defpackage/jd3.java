package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class jd3 implements z83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ dt7 V;
    public final /* synthetic */ oy4 W;

    public /* synthetic */ jd3(dt7 dt7Var, oy4 oy4Var, int i) {
        this.U = i;
        this.V = dt7Var;
        this.W = oy4Var;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        oy4 oy4Var = this.W;
        dt7 dt7Var = this.V;
        switch (i) {
            case 0:
                oy4Var.setValue(Boolean.TRUE);
                dt7Var.d();
                break;
            default:
                j94 j94Var = (j94) obj;
                j94Var.getClass();
                j94.g(j94Var, null, new ij1(365775631, true, new dw5(4, dt7Var, oy4Var)), 3);
                break;
        }
        return mm7Var;
    }
}
