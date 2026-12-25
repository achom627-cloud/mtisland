package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class g01 implements p93 {
    public final /* synthetic */ List U;
    public final /* synthetic */ List V;
    public final /* synthetic */ h01 W;
    public final /* synthetic */ int X;

    public g01(List list, List list2, h01 h01Var, int i) {
        this.U = list;
        this.V = list2;
        this.W = h01Var;
        this.X = i;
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
            oq3 oq3Var = (oq3) this.U.get(iIntValue);
            ra3Var.a0(-2063193330);
            List list = this.V;
            if (list.size() == 1) {
                sq1Var = sq1.Y;
            } else if (iIntValue == 0) {
                sq1Var = sq1.V;
            } else {
                sq1Var = iIntValue == list.size() - 1 ? sq1.X : sq1.W;
            }
            sq1 sq1Var2 = sq1Var;
            boolean zF = ra3Var.f(oq3Var.b);
            Object objO = ra3Var.O();
            lo8 lo8Var = wk1.a;
            if (zF || objO == lo8Var) {
                objO = new ye(oq3Var.b(this.X));
                ra3Var.k0(objO);
            }
            ye yeVar = (ye) objO;
            lu4 lu4VarF = nt6.f(nt6.c(ze9.m(iu4.b, 16.0f, iIntValue == 0 ? 14.0f : 2.0f, 16.0f, 0.0f, 8), 1.0f), st6.f, Float.NaN);
            String str = oq3Var.a;
            String str2 = oq3Var.b;
            boolean z = oq3Var.e;
            h01 h01Var = this.W;
            boolean zH = ra3Var.h(h01Var) | ra3Var.h(oq3Var);
            Object objO2 = ra3Var.O();
            if (zH || objO2 == lo8Var) {
                objO2 = new i5(7, h01Var, oq3Var);
                ra3Var.k0(objO2);
            }
            m2a.b(lu4VarF, yeVar, str, str2, sq1Var2, z, (z83) objO2, ra3Var, 0);
            ra3Var.p(false);
        } else {
            ra3Var.U();
        }
        return mm7.a;
    }
}
