package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class bh4 extends sl5 {
    public final /* synthetic */ int V;
    public final Object W;

    public /* synthetic */ bh4(int i, Object obj) {
        this.V = i;
        this.W = obj;
    }

    @Override // defpackage.dc2
    public final float b() {
        int i = this.V;
        Object obj = this.W;
        switch (i) {
            case 0:
                return ((ah4) obj).b();
            default:
                return ((uc) obj).getDensity().b();
        }
    }

    @Override // defpackage.sl5
    public float c(gl3 gl3Var) {
        z83 z83Var;
        int iC;
        qf5 snapshotObserver;
        int iC2;
        switch (this.V) {
            case 0:
                n93 n93Var = gl3Var.a;
                if (n93Var != null) {
                    return ((Number) n93Var.k(this, Float.valueOf(Float.NaN))).floatValue();
                }
                ah4 ah4Var = (ah4) this.W;
                if (ah4Var.i0) {
                    return Float.NaN;
                }
                j26 j26Var = new j26();
                j26Var.U = ah4Var;
                while (true) {
                    xn xnVar = ((ah4) j26Var.U).k0;
                    float f = (xnVar == null || (iC2 = bt.C((gl3[]) xnVar.b, gl3Var)) < 0) ? Float.NaN : ((float[]) xnVar.c)[iC2];
                    boolean zIsNaN = Float.isNaN(f);
                    Object obj = j26Var.U;
                    if (!zIsNaN) {
                        ((ah4) obj).v0(ah4Var.L0(), gl3Var);
                        return gl3Var.a(f, ((ah4) j26Var.U).C0(), ah4Var.C0());
                    }
                    ah4 ah4Var2 = (ah4) obj;
                    n93 n93Var2 = ah4Var2.b0;
                    if (n93Var2 != null && (z83Var = ah4Var2.c0) != null && ((Boolean) z83Var.n(gl3Var)).booleanValue()) {
                        ah4 ah4Var3 = (ah4) j26Var.U;
                        hy4 hy4Var = ah4Var3.e0;
                        if (hy4Var == null) {
                            long[] jArr = rb6.a;
                            hy4Var = new hy4();
                            ah4Var3.e0 = hy4Var;
                        }
                        Object objG = hy4Var.g(gl3Var);
                        if (objG == null) {
                            objG = new vl5(ah4Var3.M0(), ah4Var3, gl3Var);
                            hy4Var.m(gl3Var, objG);
                        }
                        vl5 vl5Var = (vl5) objG;
                        vl5Var.U = ah4Var3.M0();
                        of5 of5Var = ah4Var.L0().h0;
                        if (of5Var != null && (snapshotObserver = ((uc) of5Var).getSnapshotObserver()) != null) {
                            snapshotObserver.a.d(vl5Var, ah4.n0, new e5(21, n93Var2, j26Var, gl3Var));
                        }
                        ((ah4) j26Var.U).v0(ah4Var.L0(), gl3Var);
                        xn xnVar2 = ((ah4) j26Var.U).k0;
                        float f2 = (xnVar2 == null || (iC = bt.C((gl3[]) xnVar2.b, gl3Var)) < 0) ? Float.NaN : ((float[]) xnVar2.c)[iC];
                        if (!Float.isNaN(f2)) {
                            return gl3Var.a(f2, ((ah4) j26Var.U).C0(), ah4Var.C0());
                        }
                    }
                    ah4 ah4VarN0 = ((ah4) j26Var.U).N0();
                    if (ah4VarN0 == null) {
                        ((ah4) j26Var.U).v0(ah4Var.L0(), gl3Var);
                        return Float.NaN;
                    }
                    j26Var.U = ah4VarN0;
                }
                break;
            default:
                return super.c(gl3Var);
        }
    }

    @Override // defpackage.sl5
    public final d64 e() {
        int i = this.V;
        Object obj = this.W;
        switch (i) {
            case 0:
                return ((ah4) obj).getLayoutDirection();
            default:
                return ((uc) obj).getLayoutDirection();
        }
    }

    @Override // defpackage.sl5
    public final int g() {
        int i = this.V;
        Object obj = this.W;
        switch (i) {
            case 0:
                return ((ah4) obj).l0();
            default:
                return ((uc) obj).getRoot().A0.p.U;
        }
    }

    @Override // defpackage.dc2
    public final float o() {
        int i = this.V;
        Object obj = this.W;
        switch (i) {
            case 0:
                return ((ah4) obj).o();
            default:
                return ((uc) obj).getDensity().o();
        }
    }
}
