package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ci2 implements z83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ n93 V;

    public /* synthetic */ ci2(int i, n93 n93Var) {
        this.U = i;
        this.V = n93Var;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        n93 n93Var = this.V;
        switch (i) {
            case 0:
                lq5 lq5Var = (lq5) obj;
                n93Var.k(lq5Var, new p95(ag9.i(lq5Var, false)));
                lq5Var.a();
                break;
            case 1:
                lq5 lq5Var2 = (lq5) obj;
                n93Var.k(lq5Var2, Float.valueOf(Float.intBitsToFloat((int) (ag9.i(lq5Var2, false) >> 32))));
                lq5Var2.a();
                break;
            default:
                wl wlVar = (wl) obj;
                n93Var.k(wlVar.e.getValue(), hv9.a.b.n(wlVar.f));
                break;
        }
        return mm7Var;
    }
}
