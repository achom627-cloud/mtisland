package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class f43 implements u13 {
    public final /* synthetic */ int U;
    public final /* synthetic */ ArrayList V;
    public final /* synthetic */ oy4 W;

    public /* synthetic */ f43(ArrayList arrayList, oy4 oy4Var, int i) {
        this.U = i;
        this.V = arrayList;
        this.W = oy4Var;
    }

    @Override // defpackage.u13
    public final Object b(Object obj, rp1 rp1Var) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        oy4 oy4Var = this.W;
        ArrayList arrayList = this.V;
        switch (i) {
            case 0:
                qy3 qy3Var = (qy3) obj;
                if (qy3Var instanceof c43) {
                    arrayList.add(qy3Var);
                } else if (qy3Var instanceof d43) {
                    arrayList.remove(((d43) qy3Var).a);
                }
                oy4Var.setValue(Boolean.valueOf(!arrayList.isEmpty()));
                break;
            default:
                qy3 qy3Var2 = (qy3) obj;
                if (qy3Var2 instanceof us5) {
                    arrayList.add(qy3Var2);
                } else if (qy3Var2 instanceof vs5) {
                    arrayList.remove(((vs5) qy3Var2).a);
                } else if (qy3Var2 instanceof ts5) {
                    arrayList.remove(((ts5) qy3Var2).a);
                }
                oy4Var.setValue(Boolean.valueOf(!arrayList.isEmpty()));
                break;
        }
        return mm7Var;
    }
}
