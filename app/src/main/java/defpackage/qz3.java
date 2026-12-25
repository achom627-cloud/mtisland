package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class qz3 extends e66 {
    public int V;
    public final /* synthetic */ n93 W;
    public final /* synthetic */ rp1 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qz3(rp1 rp1Var, rp1 rp1Var2, n93 n93Var) {
        super(rp1Var);
        this.W = n93Var;
        this.X = rp1Var2;
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.V;
        if (i != 0) {
            if (i != 1) {
                ev2.r("This coroutine had already completed");
                return null;
            }
            this.V = 2;
            fy9.e(obj);
            return obj;
        }
        this.V = 1;
        fy9.e(obj);
        n93 n93Var = this.W;
        n93Var.getClass();
        qj7.f(2, n93Var);
        return n93Var.k(this.X, this);
    }
}
