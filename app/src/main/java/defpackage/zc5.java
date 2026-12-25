package defpackage;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class zc5 extends ld5 {
    public static final zc5 c = new zc5(0, 1, 1);

    @Override // defpackage.ld5
    public final void a(vz vzVar, yr yrVar, mv6 mv6Var, ev1 ev1Var, md5 md5Var) {
        m16 m16Var = (m16) vzVar.f(0);
        Set set = (Set) ev1Var.a;
        if (set == null) {
            return;
        }
        gk5 gk5Var = new gk5(set);
        hy4 hy4Var = (hy4) ev1Var.i;
        if (hy4Var == null) {
            long[] jArr = rb6.a;
            hy4Var = new hy4();
            ev1Var.i = hy4Var;
        }
        hy4Var.m(m16Var, gk5Var);
        ((ty4) ev1Var.e).c(new va3(gk5Var, -1));
    }
}
