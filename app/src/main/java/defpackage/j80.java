package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class j80 extends ku4 implements b80, a64 {
    public jo1 i0;
    public boolean j0;

    public static final x16 X0(j80 j80Var, z35 z35Var, p3 p3Var) {
        x16 x16Var;
        if (j80Var.h0 && j80Var.j0) {
            z35 z35VarG = x99.g(j80Var);
            if (!z35Var.f1().h0) {
                z35Var = null;
            }
            if (z35Var != null && (x16Var = (x16) p3Var.c()) != null) {
                return x16Var.j(z35VarG.Q(z35Var, false).e());
            }
        }
        return null;
    }

    @Override // defpackage.b80
    public final Object C0(z35 z35Var, p3 p3Var, sp1 sp1Var) {
        Object objD = l69.d(new i80(this, z35Var, p3Var, new e5(5, this, z35Var, p3Var), null), sp1Var);
        return objD == hr1.U ? objD : mm7.a;
    }

    @Override // defpackage.ku4
    public final boolean M0() {
        return false;
    }

    @Override // defpackage.a64
    public final void s(c64 c64Var) {
        this.j0 = true;
    }
}
