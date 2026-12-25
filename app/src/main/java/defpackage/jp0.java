package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class jp0 extends ku4 implements kj2 {
    public x83 i0;

    @Override // defpackage.kj2
    public final void T(w64 w64Var) {
        rs1 rs1Var = (rs1) this.i0.c();
        if (pt0.e(rs1Var)) {
            zf zfVarA = rs1Var.a();
            ic1 ic1Var = w64Var.U.V;
            long jY = ic1Var.y();
            ic1Var.q().m();
            try {
                ((i36) ic1Var.V).E(zfVarA, 1);
                w64Var.a();
            } finally {
                uq1.r(ic1Var, jY);
            }
        }
    }
}
