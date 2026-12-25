package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class or0 implements z83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ z83 V;
    public final /* synthetic */ List W;

    public /* synthetic */ or0(z83 z83Var, List list, int i) {
        this.U = i;
        this.V = z83Var;
        this.W = list;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        List list = this.W;
        z83 z83Var = this.V;
        int iIntValue = ((Integer) obj).intValue();
        switch (i) {
            case 0:
                z83Var.n(Integer.valueOf((int) ((dm1) list.get(iIntValue)).a));
                break;
            case 1:
                z83Var.n(list.get(iIntValue));
                break;
            case 2:
                w76 w76Var = (w76) df1.I(iIntValue, list);
                if (w76Var != null) {
                    z83Var.n(w76Var);
                }
                break;
            case 3:
                z83Var.n(list.get(iIntValue));
                break;
            case 4:
                z83Var.n(list.get(iIntValue));
                break;
            case 5:
                z83Var.n(list.get(iIntValue));
                break;
            case 6:
                hf1 hf1Var = (hf1) df1.I(iIntValue, list);
                if (hf1Var != null) {
                    z83Var.n(Long.valueOf(hf1Var.a));
                }
                break;
            case 7:
                z83Var.n(list.get(iIntValue));
                break;
            default:
                z83Var.n(Integer.valueOf(((dh6) list.get(iIntValue)).a));
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ or0(List list, z83 z83Var, int i) {
        this.U = i;
        this.W = list;
        this.V = z83Var;
    }
}
