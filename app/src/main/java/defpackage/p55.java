package defpackage;

import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class p55 implements o93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ qz6 V;
    public final /* synthetic */ oy4 W;

    public /* synthetic */ p55(qz6 qz6Var, oy4 oy4Var, int i) {
        this.U = i;
        this.V = qz6Var;
        this.W = oy4Var;
    }

    @Override // defpackage.o93
    public final Object h(Object obj, Object obj2, Object obj3) {
        Locale locale;
        int i = this.U;
        mm7 mm7Var = mm7.a;
        lo8 lo8Var = wk1.a;
        oy4 oy4Var = this.W;
        qz6 qz6Var = this.V;
        switch (i) {
            case 0:
                ra3 ra3Var = (ra3) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((nl) obj).getClass();
                if (!ra3Var.R(iIntValue & 1, (iIntValue & 17) != 16)) {
                    ra3Var.U();
                } else {
                    List list = (List) qz6Var.getValue();
                    if (list == null) {
                        list = kr2.U;
                    }
                    Object objO = ra3Var.O();
                    if (objO == lo8Var) {
                        objO = new sh(oy4Var, 17);
                        ra3Var.k0(objO);
                    }
                    d55.b(list, (z83) objO, ra3Var, 390);
                }
                break;
            default:
                ra3 ra3Var2 = (ra3) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((nl) obj).getClass();
                if (!ra3Var2.R(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    ra3Var2.U();
                } else {
                    lu4 lu4VarM = ze9.m(iu4.b, 0.0f, 0.0f, 14.0f, 0.0f, 11);
                    mv7 mv7Var = (mv7) qz6Var.getValue();
                    String strT = (mv7Var == null || (locale = mv7Var.a) == null) ? null : rc9.t(locale);
                    if (strT == null) {
                        strT = "";
                    }
                    Object objO2 = ra3Var2.O();
                    if (objO2 == lo8Var) {
                        objO2 = new l84(oy4Var, 12);
                        ra3Var2.k0(objO2);
                    }
                    rc9.q(lu4VarM, strT, (x83) objO2, ra3Var2, 384);
                }
                break;
        }
        return mm7Var;
    }
}
