package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class tf1 implements z83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ pq5 V;
    public final /* synthetic */ oy4 W;

    public /* synthetic */ tf1(pq5 pq5Var, oy4 oy4Var, int i) {
        this.U = i;
        this.V = pq5Var;
        this.W = oy4Var;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        oy4 oy4Var = this.W;
        pq5 pq5Var = this.V;
        switch (i) {
            case 0:
                lq5 lq5Var = (lq5) obj;
                ot0.a(pq5Var, oy4Var, lq5Var.c);
                lq5Var.a();
                break;
            default:
                oy4Var.setValue(Float.valueOf(xu9.b(Float.intBitsToFloat((int) (((p95) obj).a >> 32)) / ((int) (((l67) pq5Var).s0 >> 32)), 0.0f, 1.0f)));
                break;
        }
        return mm7Var;
    }
}
