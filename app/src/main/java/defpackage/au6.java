package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class au6 implements n93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ xt6 V;
    public final /* synthetic */ boolean W;

    public /* synthetic */ au6(xt6 xt6Var, boolean z, int i) {
        this.U = i;
        switch (i) {
            case 1:
                hu6 hu6Var = hu6.a;
                break;
        }
        this.V = xt6Var;
        this.W = z;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        boolean z = this.W;
        xt6 xt6Var = this.V;
        switch (i) {
            case 0:
                hu6 hu6Var = hu6.a;
                hu6.h((lj2) obj, ((p95) obj2).a, xt6Var.a(z, true));
                break;
            default:
                hu6 hu6Var2 = hu6.a;
                lj2 lj2Var = (lj2) obj;
                lj2Var.getClass();
                hu6.h(lj2Var, ((p95) obj2).a, xt6Var.a(z, true));
                break;
        }
        return mm7Var;
    }
}
