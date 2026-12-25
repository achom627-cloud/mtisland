package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public class t81 extends s81 {
    public final n93 X;

    public t81(n93 n93Var, xq1 xq1Var, int i, f90 f90Var) {
        super(xq1Var, i, f90Var);
        this.X = n93Var;
    }

    @Override // defpackage.s81
    public Object f(cv5 cv5Var, rp1 rp1Var) {
        Object objK = this.X.k(cv5Var, rp1Var);
        return objK == hr1.U ? objK : mm7.a;
    }

    @Override // defpackage.s81
    public s81 g(xq1 xq1Var, int i, f90 f90Var) {
        return new t81(this.X, xq1Var, i, f90Var);
    }

    @Override // defpackage.s81
    public final String toString() {
        return "block[" + this.X + "] -> " + super.toString();
    }
}
