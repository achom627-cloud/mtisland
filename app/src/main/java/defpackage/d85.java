package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d85 implements n93 {
    public final /* synthetic */ int U = 0;
    public final /* synthetic */ List V;
    public final /* synthetic */ m85 W;
    public final /* synthetic */ q05 X;

    public /* synthetic */ d85(List list, m85 m85Var, q05 q05Var) {
        this.V = list;
        this.W = m85Var;
        this.X = q05Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        q05 q05Var = this.X;
        m85 m85Var = this.W;
        List list = this.V;
        ra3 ra3Var = (ra3) obj;
        Integer num = (Integer) obj2;
        switch (i) {
            case 0:
                int iIntValue = num.intValue();
                if (!ra3Var.R(iIntValue & 1, (iIntValue & 3) != 2)) {
                    ra3Var.U();
                } else {
                    cs9.c(list, m85Var, q05Var, ra3Var, 518);
                }
                break;
            default:
                num.getClass();
                cs9.c(list, m85Var, q05Var, ra3Var, hv9.j(519));
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ d85(List list, m85 m85Var, q05 q05Var, int i) {
        this.V = list;
        this.W = m85Var;
        this.X = q05Var;
    }
}
