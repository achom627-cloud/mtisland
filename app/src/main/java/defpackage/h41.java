package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h41 implements z83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ t41 V;
    public final /* synthetic */ k21 W;

    public /* synthetic */ h41(t41 t41Var, k21 k21Var, int i) {
        this.U = i;
        this.V = t41Var;
        this.W = k21Var;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        int i = this.U;
        k21 k21Var = this.W;
        t41 t41Var = this.V;
        l96 l96Var = (l96) obj;
        switch (i) {
            case 0:
                l96Var.getClass();
                t41Var.c.e(l96Var, k21Var);
                return mm7.a;
            default:
                l96Var.getClass();
                return Long.valueOf(t41Var.b.f(l96Var, k21Var));
        }
    }
}
