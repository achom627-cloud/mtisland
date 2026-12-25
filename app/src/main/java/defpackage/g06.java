package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class g06 implements rz6, t13, z93 {
    public final /* synthetic */ rz6 U;
    private final t04 job;

    public g06(py4 py4Var, t04 t04Var) {
        this.U = py4Var;
        this.job = t04Var;
    }

    @Override // defpackage.t13
    public final Object a(u13 u13Var, rp1 rp1Var) {
        return this.U.a(u13Var, rp1Var);
    }

    @Override // defpackage.z93
    public final t13 c(xq1 xq1Var, int i, f90 f90Var) {
        return (((i < 0 || i >= 2) && i != -2) || f90Var != f90.V) ? es9.e(this, xq1Var, i, f90Var) : this;
    }

    @Override // defpackage.rz6
    public final Object getValue() {
        return this.U.getValue();
    }
}
