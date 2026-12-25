package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class rz3 extends sp1 {
    public int X;
    public final /* synthetic */ n93 Y;
    public final /* synthetic */ rp1 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rz3(rp1 rp1Var, xq1 xq1Var, n93 n93Var, rp1 rp1Var2) {
        super(rp1Var, xq1Var);
        this.Y = n93Var;
        this.Z = rp1Var2;
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.X;
        if (i != 0) {
            if (i != 1) {
                ev2.r("This coroutine had already completed");
                return null;
            }
            this.X = 2;
            fy9.e(obj);
            return obj;
        }
        this.X = 1;
        fy9.e(obj);
        n93 n93Var = this.Y;
        n93Var.getClass();
        qj7.f(2, n93Var);
        return n93Var.k(this.Z, this);
    }
}
