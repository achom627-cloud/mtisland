package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class in6 implements p93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ List V;

    public /* synthetic */ in6(int i, List list) {
        this.U = i;
        this.V = list;
    }

    @Override // defpackage.p93
    public final Object s(Object obj, Object obj2, Object obj3, Object obj4) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        List list = this.V;
        lk lkVar = (lk) obj;
        int iIntValue = ((Integer) obj2).intValue();
        ra3 ra3Var = (ra3) obj3;
        int iIntValue2 = ((Integer) obj4).intValue();
        switch (i) {
            case 0:
                lkVar.getClass();
                if ((iIntValue2 & 48) == 0) {
                    iIntValue2 |= ra3Var.d(iIntValue) ? 32 : 16;
                }
                if (!ra3Var.R(iIntValue2 & 1, (iIntValue2 & 145) != 144)) {
                    ra3Var.U();
                } else {
                    ((tl2) list.get(iIntValue)).b.k(ra3Var, 0);
                }
                break;
            default:
                lkVar.getClass();
                if ((iIntValue2 & 48) == 0) {
                    iIntValue2 |= ra3Var.d(iIntValue) ? 32 : 16;
                }
                if (!ra3Var.R(iIntValue2 & 1, (iIntValue2 & 145) != 144)) {
                    ra3Var.U();
                } else {
                    ((tl2) list.get(iIntValue)).b.k(ra3Var, 0);
                }
                break;
        }
        return mm7Var;
    }
}
