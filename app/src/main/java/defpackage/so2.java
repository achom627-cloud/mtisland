package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class so2 implements p93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ pg1 V;

    public /* synthetic */ so2(pg1 pg1Var, int i) {
        this.U = i;
        this.V = pg1Var;
    }

    @Override // defpackage.p93
    public final Object s(Object obj, Object obj2, Object obj3, Object obj4) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        lo8 lo8Var = wk1.a;
        pg1 pg1Var = this.V;
        switch (i) {
            case 0:
                k21 k21Var = (k21) obj;
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                ra3 ra3Var = (ra3) obj3;
                int iIntValue = ((Integer) obj4).intValue();
                k21Var.getClass();
                int i2 = (iIntValue & 6) == 0 ? ((iIntValue & 8) == 0 ? ra3Var.f(k21Var) : ra3Var.h(k21Var) ? 4 : 2) | iIntValue : iIntValue;
                if ((iIntValue & 48) == 0) {
                    i2 |= ra3Var.g(zBooleanValue) ? 32 : 16;
                }
                if (!ra3Var.R(i2 & 1, (i2 & 147) != 146)) {
                    ra3Var.U();
                } else {
                    List list = zk2.a;
                    List list2 = zk2.b;
                    ch5 ch5Var = (ch5) list2.get((Integer.MAX_VALUE & k21Var.hashCode()) % list2.size());
                    Object objO = ra3Var.O();
                    if (objO == lo8Var) {
                        objO = new sd2(12);
                        ra3Var.k0(objO);
                    }
                    oj9.a(zBooleanValue, 0, (z83) objO, ((Number) ch5Var.U).intValue(), ((Number) ch5Var.V).intValue(), uo2.c(k21Var, pg1Var, true, zBooleanValue), uo2.c(k21Var, pg1Var, false, zBooleanValue), k21Var.F0, k21Var.G0, k21Var.H0, k21Var.I0, k21Var.U0, k21Var.V0, null, null, null, null, false, ra3Var, ((i2 >> 3) & 14) | 432, 12582912, 122880);
                }
                break;
            default:
                nv2 nv2Var = (nv2) obj;
                boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
                ra3 ra3Var2 = (ra3) obj3;
                int iIntValue2 = ((Integer) obj4).intValue();
                nv2Var.getClass();
                int i3 = (iIntValue2 & 6) == 0 ? ((iIntValue2 & 8) == 0 ? ra3Var2.f(nv2Var) : ra3Var2.h(nv2Var) ? 4 : 2) | iIntValue2 : iIntValue2;
                if ((iIntValue2 & 48) == 0) {
                    i3 |= ra3Var2.g(zBooleanValue2) ? 32 : 16;
                }
                if (!ra3Var2.R(i3 & 1, (i3 & 147) != 146)) {
                    ra3Var2.U();
                } else {
                    List list3 = zk2.a;
                    List list4 = zk2.b;
                    ch5 ch5Var2 = (ch5) list4.get((Integer.MAX_VALUE & nv2Var.hashCode()) % list4.size());
                    Object objO2 = ra3Var2.O();
                    if (objO2 == lo8Var) {
                        objO2 = new sd2(13);
                        ra3Var2.k0(objO2);
                    }
                    oj9.a(zBooleanValue2, 0, (z83) objO2, ((Number) ch5Var2.U).intValue(), ((Number) ch5Var2.V).intValue(), nv2Var.b(zBooleanValue2, pg1Var), nv2Var.c(zBooleanValue2, pg1Var), nv2Var.s, nv2Var.t, nv2Var.c, nv2Var.d, nv2Var.e, nv2Var.f, null, null, null, null, false, ra3Var2, ((i3 >> 3) & 14) | 432, 12582912, 122880);
                }
                break;
        }
        return mm7Var;
    }
}
