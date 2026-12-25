package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class gh1 {
    public static final hh1 a = new hh1(i18.c, ro3.h0);

    public static final hh1 a(ms msVar, z20 z20Var, ra3 ra3Var, int i) {
        if (msVar.equals(i18.c) && z20Var.equals(ro3.h0)) {
            ra3Var.a0(-1446604504);
            ra3Var.p(false);
            return a;
        }
        ra3Var.a0(-1446550657);
        boolean z = true;
        boolean z2 = (((i & 14) ^ 6) > 4 && ra3Var.f(msVar)) || (i & 6) == 4;
        if ((((i & 112) ^ 48) <= 32 || !ra3Var.f(z20Var)) && (i & 48) != 32) {
            z = false;
        }
        boolean z3 = z2 | z;
        Object objO = ra3Var.O();
        if (z3 || objO == wk1.a) {
            objO = new hh1(msVar, z20Var);
            ra3Var.k0(objO);
        }
        hh1 hh1Var = (hh1) objO;
        ra3Var.p(false);
        return hh1Var;
    }
}
