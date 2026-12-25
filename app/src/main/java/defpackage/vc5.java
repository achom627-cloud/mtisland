package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class vc5 extends ld5 {
    public static final vc5 c = new vc5(0, 3, 1);

    @Override // defpackage.ld5
    public final void a(vz vzVar, yr yrVar, mv6 mv6Var, ev1 ev1Var, md5 md5Var) {
        ds1 ds1Var;
        jv6 jv6Var = (jv6) vzVar.f(1);
        ma3 ma3Var = (ma3) vzVar.f(0);
        i03 i03Var = (i03) vzVar.f(2);
        mv6 mv6VarH = jv6Var.h();
        if (md5Var != null) {
            try {
                ds1Var = new ds1(27, md5Var, mv6Var);
            } catch (Throwable th) {
                mv6VarH.e(false);
                throw th;
            }
        } else {
            ds1Var = null;
        }
        if (!i03Var.c.e()) {
            al1.a("FixupList has pending fixup operations that were not realized. Were there mismatched insertNode() and endNodeInsert() calls?");
        }
        i03Var.b.d(yrVar, mv6VarH, ev1Var, ds1Var);
        mv6VarH.e(true);
        mv6Var.d();
        ma3Var.getClass();
        mv6Var.A(jv6Var, jv6Var.b(ma3Var));
        mv6Var.k();
    }
}
