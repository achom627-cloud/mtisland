package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class hc5 extends ld5 {
    public static final hc5 c = new hc5(0, 2, 1);

    @Override // defpackage.ld5
    public final void a(vz vzVar, yr yrVar, mv6 mv6Var, ev1 ev1Var, md5 md5Var) {
        qx3 qx3Var = (qx3) vzVar.f(1);
        int i = qx3Var != null ? qx3Var.a : 0;
        l81 l81Var = (l81) vzVar.f(0);
        if (i > 0) {
            y30 y30Var = new y30();
            y30Var.W = yrVar;
            y30Var.U = i;
            yrVar = y30Var;
        }
        l81Var.c(yrVar, mv6Var, ev1Var, md5Var != null ? new ds1(27, md5Var, mv6Var) : null);
    }
}
