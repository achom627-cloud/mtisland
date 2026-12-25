package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class td {
    public static final float a = (25.0f * 2.0f) / 2.4142137f;

    public static final void a(u95 u95Var, lu4 lu4Var, long j, ra3 ra3Var, int i) {
        int i2;
        ra3Var.c0(1776202187);
        int i3 = (ra3Var.f(u95Var) ? 4 : 2) | i | (ra3Var.f(lu4Var) ? 32 : 16) | 128;
        if (ra3Var.R(i3 & 1, (i3 & 147) != 146)) {
            ra3Var.W();
            if ((i & 1) == 0 || ra3Var.A()) {
                i2 = i3 & (-897);
                j = 9205357640488583168L;
            } else {
                ra3Var.U();
                i2 = i3 & (-897);
            }
            ra3Var.q();
            int i4 = i2 & 14;
            boolean z = i4 == 4;
            Object objO = ra3Var.O();
            if (z || objO == wk1.a) {
                objO = new x(9, u95Var);
                ra3Var.k0(objO);
            }
            l2a.a(u95Var, ro3.W, i29.c(-1653527038, new pd(j, pk6.b(lu4Var, false, (z83) objO)), ra3Var), ra3Var, i4 | 432);
        } else {
            ra3Var.U();
        }
        long j2 = j;
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new qd(u95Var, lu4Var, j2, i, 0);
        }
    }

    public static final void b(int i, int i2, ra3 ra3Var, lu4 lu4Var) {
        int i3;
        ra3Var.c0(694251107);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else {
            i3 = (ra3Var.f(lu4Var) ? 4 : 2) | i;
        }
        if (ra3Var.R(i3 & 1, (i3 & 3) != 2)) {
            if (i4 != 0) {
                lu4Var = iu4.b;
            }
            h5a.b(ra3Var, d79.c(nt6.k(lu4Var, a, 25.0f), new v5(1, ((bd7) ra3Var.j(cd7.a)).a)));
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new rd(lu4Var, i, i2, 0);
        }
    }
}
