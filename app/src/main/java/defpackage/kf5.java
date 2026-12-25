package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class kf5 {
    public static final ql1 a = new ql1(new p75(8));

    public static final lu4 a(lu4 lu4Var) {
        return lu4Var.c(new lf5());
    }

    public static final ie b(ra3 ra3Var) {
        ra3Var.a0(282942128);
        je jeVar = (je) ra3Var.j(a);
        if (jeVar == null) {
            ra3Var.p(false);
            return null;
        }
        boolean zF = ra3Var.f(jeVar);
        Object objO = ra3Var.O();
        if (zF || objO == wk1.a) {
            objO = new ie(jeVar.a, jeVar.b, jeVar.c);
            ra3Var.k0(objO);
        }
        ie ieVar = (ie) objO;
        ra3Var.p(false);
        return ieVar;
    }
}
