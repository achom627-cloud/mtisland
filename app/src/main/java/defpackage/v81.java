package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class v81 extends s81 {
    public final t13 X;

    public v81(int i, f90 f90Var, xq1 xq1Var, t13 t13Var) {
        super(xq1Var, i, f90Var);
        this.X = t13Var;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x006f  */
    /* JADX WARN: Code duplicated, block: B:26:0x0075 A[RETURN] */
    @Override // defpackage.s81, defpackage.t13
    public final Object a(u13 u13Var, rp1 rp1Var) throws Throwable {
        Object objA;
        int i = this.V;
        hr1 hr1Var = hr1.U;
        if (i == -3) {
            xq1 xq1VarI = rp1Var.i();
            Boolean bool = Boolean.FALSE;
            xj1 xj1Var = new xj1(10, (byte) 0);
            xq1 xq1Var = this.U;
            xq1 xq1VarF = !((Boolean) xq1Var.V(xj1Var, bool)).booleanValue() ? xq1VarI.F(xq1Var) : g69.c(xq1VarI, xq1Var, false);
            if (oz3.d(xq1VarF, xq1VarI)) {
                Object objJ = j(u13Var, rp1Var);
                if (objJ == hr1Var) {
                    return objJ;
                }
            } else {
                sv4 sv4Var = sv4.W;
                if (oz3.d(xq1VarF.Q(sv4Var), xq1VarI.Q(sv4Var))) {
                    xq1 xq1VarI2 = rp1Var.i();
                    if (!(u13Var instanceof kl6) && !(u13Var instanceof o45)) {
                        u13Var = new hl(u13Var, xq1VarI2);
                    }
                    Object objI = b58.i(xq1VarF, u13Var, bu9.d(xq1VarF), new ou0(this, (rp1) null, 9), rp1Var);
                    if (objI == hr1Var) {
                        return objI;
                    }
                } else {
                    objA = super.a(u13Var, rp1Var);
                    if (objA == hr1Var) {
                        return objA;
                    }
                }
            }
        } else {
            objA = super.a(u13Var, rp1Var);
            if (objA == hr1Var) {
                return objA;
            }
        }
        return mm7.a;
    }

    @Override // defpackage.s81
    public final Object f(cv5 cv5Var, rp1 rp1Var) {
        Object objJ = j(new kl6(cv5Var), rp1Var);
        return objJ == hr1.U ? objJ : mm7.a;
    }

    public abstract Object j(u13 u13Var, rp1 rp1Var);

    @Override // defpackage.s81
    public final String toString() {
        return this.X + " -> " + super.toString();
    }
}
