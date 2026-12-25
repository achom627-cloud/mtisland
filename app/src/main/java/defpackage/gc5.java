package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class gc5 extends ld5 {
    public static final gc5 c = new gc5(0, 2, 1);

    @Override // defpackage.ld5
    public final void a(vz vzVar, yr yrVar, mv6 mv6Var, ev1 ev1Var, md5 md5Var) {
        ma3 ma3Var = (ma3) vzVar.f(0);
        Object objF = vzVar.f(1);
        if (objF instanceof va3) {
            va3 va3Var = (va3) objF;
            ((ty4) ev1Var.e).c(va3Var);
            ((iy4) ev1Var.d).a(va3Var);
        }
        if (mv6Var.n != 0) {
            al1.a("Can only append a slot if not current inserting");
        }
        int i = mv6Var.i;
        int i2 = mv6Var.j;
        int iC = mv6Var.c(ma3Var);
        int iG = mv6Var.g(mv6Var.b, mv6Var.r(iC + 1));
        mv6Var.i = iG;
        mv6Var.j = iG;
        mv6Var.x(1, iC);
        if (i >= iG) {
            i++;
            i2++;
        }
        mv6Var.c[iG] = objF;
        mv6Var.i = i;
        mv6Var.j = i2;
    }
}
