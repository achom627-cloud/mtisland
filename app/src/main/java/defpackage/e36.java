package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class e36 extends f0 implements ar1 {
    public final /* synthetic */ gl1 V;
    public final /* synthetic */ f36 W;

    /* JADX WARN: Illegal instructions before constructor call */
    public e36(gl1 gl1Var, f36 f36Var) {
        g68 g68Var = g68.X;
        this.V = gl1Var;
        this.W = f36Var;
        super(g68Var);
    }

    @Override // defpackage.ar1
    public final void R(xq1 xq1Var, Throwable th) throws Throwable {
        gl1 gl1Var = this.V;
        f36 f36Var = this.W;
        t29.c(th, new up0(13, gl1Var, f36Var));
        ar1 ar1Var = (ar1) f36Var.U.Q(g68.X);
        if (ar1Var == null) {
            throw th;
        }
        ar1Var.R(xq1Var, th);
    }
}
