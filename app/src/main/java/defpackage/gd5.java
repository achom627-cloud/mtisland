package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class gd5 extends ld5 {
    public static final gd5 c = new gd5(1, 0, 2);

    @Override // defpackage.ld5
    public final void a(vz vzVar, yr yrVar, mv6 mv6Var, ev1 ev1Var, md5 md5Var) {
        int iE = vzVar.e(0);
        int i = mv6Var.v;
        int iN = mv6Var.N(mv6Var.b, mv6Var.r(i));
        int iG = mv6Var.g(mv6Var.b, mv6Var.r(i + 1));
        for (int iMax = Math.max(iN, iG - iE); iMax < iG; iMax++) {
            Object obj = mv6Var.c[mv6Var.h(iMax)];
            if (obj instanceof va3) {
                ev1Var.e((va3) obj);
            } else if (obj instanceof m16) {
                ((m16) obj).c();
            }
        }
        if (iE <= 0) {
            al1.a("Check failed");
        }
        int i2 = mv6Var.v;
        int iN2 = mv6Var.N(mv6Var.b, mv6Var.r(i2));
        int iG2 = mv6Var.g(mv6Var.b, mv6Var.r(i2 + 1)) - iE;
        if (iG2 < iN2) {
            al1.a("Check failed");
        }
        mv6Var.J(iG2, iE, i2);
        int i3 = mv6Var.i;
        if (i3 >= iN2) {
            mv6Var.i = i3 - iE;
        }
    }
}
