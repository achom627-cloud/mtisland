package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class yi5 implements jm1 {
    public final m96 U;
    public final String V;
    public final n93 W;
    public final g77 X = new g77(new fa5(4, this));

    public yi5(m96 m96Var, String str, n93 n93Var) {
        this.U = m96Var;
        this.V = str;
        this.W = n93Var;
    }

    @Override // defpackage.jm1
    public final Object H(boolean z, n93 n93Var, sp1 sp1Var) {
        wi5 wi5Var = (wi5) sp1Var.i().Q(wi5.V);
        rp1 rp1Var = null;
        vi5 vi5Var = wi5Var != null ? wi5Var.U : null;
        if (vi5Var != null) {
            return n93Var.k(vi5Var, sp1Var);
        }
        vi5 vi5Var2 = new vi5(this.W, (l96) this.X.getValue());
        return t7a.g(new wi5(vi5Var2), new xi5(n93Var, vi5Var2, rp1Var, 0), sp1Var);
    }

    @Override // java.lang.AutoCloseable
    public final void close() throws Exception {
        g77 g77Var = this.X;
        if (g77Var.e()) {
            ((l96) g77Var.getValue()).close();
        }
    }
}
