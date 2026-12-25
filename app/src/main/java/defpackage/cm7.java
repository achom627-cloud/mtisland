package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class cm7 extends cc6 {
    public final ThreadLocal a0;
    private volatile boolean threadLocalIsSet;

    /* JADX WARN: Illegal instructions before constructor call */
    public cm7(rp1 rp1Var, xq1 xq1Var) {
        zl0 zl0Var = zl0.X;
        super(rp1Var, xq1Var.Q(zl0Var) == null ? xq1Var.F(zl0Var) : xq1Var);
        this.a0 = new ThreadLocal();
        if (rp1Var.i().Q(sv4.W) instanceof zq1) {
            return;
        }
        Object objE = bu9.e(xq1Var, null);
        bu9.c(xq1Var, objE);
        E0(xq1Var, objE);
    }

    @Override // defpackage.cc6
    public final void B0() {
        D0();
    }

    public final boolean C0() {
        boolean z = this.threadLocalIsSet && this.a0.get() == null;
        this.a0.remove();
        return !z;
    }

    public final void D0() {
        if (this.threadLocalIsSet) {
            ch5 ch5Var = (ch5) this.a0.get();
            if (ch5Var != null) {
                bu9.c((xq1) ch5Var.U, ch5Var.V);
            }
            this.a0.remove();
        }
    }

    public final void E0(xq1 xq1Var, Object obj) {
        this.threadLocalIsSet = true;
        this.a0.set(new ch5(xq1Var, obj));
    }

    @Override // defpackage.cc6, defpackage.f14
    public final void e(Object obj) {
        D0();
        Object objD = d29.d(obj);
        rp1 rp1Var = this.Z;
        xq1 xq1VarI = rp1Var.i();
        Object objE = bu9.e(xq1VarI, null);
        cm7 cm7VarF = objE != bu9.a ? g69.f(rp1Var, xq1VarI, objE) : null;
        try {
            rp1Var.j(objD);
        } finally {
            if (cm7VarF == null || cm7VarF.C0()) {
                bu9.c(xq1VarI, objE);
            }
        }
    }
}
