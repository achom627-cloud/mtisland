package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public interface z93 extends t13 {
    static /* synthetic */ t13 d(z93 z93Var, xq1 xq1Var, int i, f90 f90Var, int i2) {
        if ((i2 & 1) != 0) {
            xq1Var = gr2.U;
        }
        if ((i2 & 2) != 0) {
            i = -3;
        }
        if ((i2 & 4) != 0) {
            f90Var = f90.U;
        }
        return z93Var.c(xq1Var, i, f90Var);
    }

    t13 c(xq1 xq1Var, int i, f90 f90Var);
}
