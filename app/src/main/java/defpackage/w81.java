package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class w81 extends v81 {
    public w81(t13 t13Var, xq1 xq1Var, int i, f90 f90Var, int i2) {
        super((i2 & 4) != 0 ? -3 : i, (i2 & 8) != 0 ? f90.U : f90Var, (i2 & 2) != 0 ? gr2.U : xq1Var, t13Var);
    }

    @Override // defpackage.s81
    public final s81 g(xq1 xq1Var, int i, f90 f90Var) {
        return new w81(i, f90Var, xq1Var, this.X);
    }

    @Override // defpackage.s81
    public final t13 h() {
        return this.X;
    }

    @Override // defpackage.v81
    public final Object j(u13 u13Var, rp1 rp1Var) {
        Object objA = this.X.a(u13Var, rp1Var);
        return objA == hr1.U ? objA : mm7.a;
    }
}
