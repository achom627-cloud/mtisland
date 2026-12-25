package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class nh6 implements z83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ List V;
    public final /* synthetic */ List W;
    public final /* synthetic */ n93 X;

    public /* synthetic */ nh6(List list, List list2, n93 n93Var, int i) {
        this.U = i;
        this.V = list;
        this.W = list2;
        this.X = n93Var;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        ch5 ch5Var = null;
        n93 n93Var = this.X;
        List list = this.W;
        List list2 = this.V;
        int iIntValue = ((Integer) obj).intValue();
        switch (i) {
            case 0:
                if (iIntValue < list2.size()) {
                    ch5Var = new ch5(list2.get(iIntValue), Boolean.TRUE);
                } else {
                    ff1 ff1Var = (ff1) df1.I(iIntValue - list2.size(), list);
                    if (ff1Var != null) {
                        ch5Var = new ch5(ff1Var, Boolean.FALSE);
                    }
                }
                if (ch5Var != null) {
                    ff1 ff1Var2 = (ff1) ch5Var.U;
                    Boolean bool = (Boolean) ch5Var.V;
                    bool.booleanValue();
                    n93Var.k(Long.valueOf(ff1Var2.a), bool);
                }
                break;
            case 1:
                if (iIntValue < list2.size()) {
                    gf1 gf1Var = (gf1) df1.I(iIntValue, list2);
                    if (gf1Var != null) {
                        ch5Var = new ch5(gf1Var, Boolean.TRUE);
                    }
                } else {
                    gf1 gf1Var2 = (gf1) df1.I(iIntValue - list2.size(), list);
                    if (gf1Var2 != null) {
                        ch5Var = new ch5(gf1Var2, Boolean.FALSE);
                    }
                }
                if (ch5Var != null) {
                    n93Var.k(Long.valueOf(((gf1) ch5Var.U).a), Boolean.TRUE);
                }
                break;
            default:
                if (iIntValue < list2.size()) {
                    if1 if1Var = (if1) df1.I(iIntValue, list2);
                    if (if1Var != null) {
                        ch5Var = new ch5(if1Var, Boolean.TRUE);
                    }
                } else {
                    if1 if1Var2 = (if1) df1.I(iIntValue - list2.size(), list);
                    if (if1Var2 != null) {
                        ch5Var = new ch5(if1Var2, Boolean.FALSE);
                    }
                }
                if (ch5Var != null) {
                    if1 if1Var3 = (if1) ch5Var.U;
                    Boolean bool2 = (Boolean) ch5Var.V;
                    bool2.booleanValue();
                    n93Var.k(Long.valueOf(if1Var3.a), bool2);
                }
                break;
        }
        return mm7Var;
    }
}
