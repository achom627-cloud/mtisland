package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class lc5 extends ld5 {
    public static final lc5 c = new lc5(0, 2, 1);

    @Override // defpackage.ld5
    public final void a(vz vzVar, yr yrVar, mv6 mv6Var, ev1 ev1Var, md5 md5Var) {
        int i;
        qx3 qx3Var = (qx3) vzVar.f(0);
        int iC = mv6Var.c((ma3) vzVar.f(1));
        if (mv6Var.t >= iC) {
            al1.a("Check failed");
        }
        s79.d(mv6Var, yrVar, iC);
        int i2 = mv6Var.t;
        int iE = mv6Var.v;
        while (iE >= 0 && !mv6Var.y(iE)) {
            iE = mv6Var.E(mv6Var.b, iE);
        }
        int iU = iE + 1;
        int iL = 0;
        while (iU < i2) {
            if (mv6Var.v(i2, iU)) {
                if (mv6Var.y(iU)) {
                    iL = 0;
                }
                iU++;
            } else {
                iL += mv6Var.y(iU) ? 1 : mv6Var.b[(mv6Var.r(iU) * 5) + 1] & 67108863;
                iU += mv6Var.u(iU);
            }
        }
        while (true) {
            i = mv6Var.t;
            if (i >= iC) {
                break;
            }
            if (mv6Var.v(iC, i)) {
                int i3 = mv6Var.t;
                if (i3 < mv6Var.u && (mv6Var.b[(mv6Var.r(i3) * 5) + 1] & 1073741824) != 0) {
                    yrVar.d(mv6Var.D(mv6Var.t));
                    iL = 0;
                }
                mv6Var.P();
            } else {
                iL += mv6Var.L();
            }
        }
        if (i != iC) {
            al1.a("Check failed");
        }
        qx3Var.a = iL;
    }
}
