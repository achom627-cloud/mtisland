package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class yg6 implements p93 {
    public final /* synthetic */ List U;
    public final /* synthetic */ vw6 V;

    public yg6(List list, vw6 vw6Var) {
        this.U = list;
        this.V = vw6Var;
    }

    @Override // defpackage.p93
    public final Object s(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        sq1 sq1Var;
        q74 q74Var = (q74) obj;
        int iIntValue = ((Number) obj2).intValue();
        ra3 ra3Var = (ra3) obj3;
        int iIntValue2 = ((Number) obj4).intValue();
        if ((iIntValue2 & 6) == 0) {
            i = (ra3Var.f(q74Var) ? 4 : 2) | iIntValue2;
        } else {
            i = iIntValue2;
        }
        if ((iIntValue2 & 48) == 0) {
            i |= ra3Var.d(iIntValue) ? 32 : 16;
        }
        if (ra3Var.R(i & 1, (i & 147) != 146)) {
            rv2 rv2Var = (rv2) this.U.get(iIntValue);
            ra3Var.a0(-817930874);
            vw6 vw6Var = this.V;
            boolean zD = oz3.d(vw6Var.get(rv2Var), Boolean.TRUE);
            if (iIntValue == 0 && vw6Var.size() == 1) {
                sq1Var = sq1.Y;
            } else if (iIntValue == 0) {
                sq1Var = sq1.V;
            } else {
                sq1Var = iIntValue == vw6Var.size() - 1 ? sq1.X : sq1.W;
            }
            sq1 sq1Var2 = sq1Var;
            lu4 lu4VarC = nt6.c(ze9.m(iu4.b, 0.0f, (sq1Var2 == sq1.W || sq1Var2 == sq1.X) ? 2.0f : 0.0f, 0.0f, 0.0f, 13), 1.0f);
            boolean zD2 = ra3Var.d(rv2Var.ordinal());
            Object objO = ra3Var.O();
            if (zD2 || objO == wk1.a) {
                objO = new i5(26, vw6Var, rv2Var);
                ra3Var.k0(objO);
            }
            e1a.a(lu4VarC, rv2Var, zD, sq1Var2, (z83) objO, ra3Var, 0);
            ra3Var.p(false);
        } else {
            ra3Var.U();
        }
        return mm7.a;
    }
}
