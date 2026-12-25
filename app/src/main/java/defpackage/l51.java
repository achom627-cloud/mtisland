package defpackage;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class l51 implements u13 {
    public final /* synthetic */ int U;
    public final /* synthetic */ u13 V;
    public final /* synthetic */ p51 W;

    public /* synthetic */ l51(u13 u13Var, p51 p51Var, int i) {
        this.U = i;
        this.V = u13Var;
        this.W = p51Var;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0076  */
    /* JADX WARN: Code duplicated, block: B:9:0x0024  */
    @Override // defpackage.u13
    public final Object b(Object obj, rp1 rp1Var) {
        k51 k51Var;
        o51 o51Var;
        int i = this.U;
        mm7 mm7Var = mm7.a;
        p51 p51Var = this.W;
        u13 u13Var = this.V;
        hr1 hr1Var = hr1.U;
        switch (i) {
            case 0:
                if (rp1Var instanceof k51) {
                    k51Var = (k51) rp1Var;
                    int i2 = k51Var.Y;
                    if ((i2 & Integer.MIN_VALUE) != 0) {
                        k51Var.Y = i2 - Integer.MIN_VALUE;
                    } else {
                        k51Var = new k51(this, rp1Var);
                    }
                } else {
                    k51Var = new k51(this, rp1Var);
                }
                Object obj2 = k51Var.X;
                int i3 = k51Var.Y;
                if (i3 != 0) {
                    if (i3 == 1) {
                        fy9.e(obj2);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj2);
                List list = (List) obj;
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    p51Var.b.b(((y31) it.next()).b);
                }
                List listM0 = df1.m0(list);
                k51Var.Y = 1;
                return u13Var.b(listM0, k51Var) == hr1Var ? hr1Var : mm7Var;
            default:
                if (rp1Var instanceof o51) {
                    o51Var = (o51) rp1Var;
                    int i4 = o51Var.Y;
                    if ((i4 & Integer.MIN_VALUE) != 0) {
                        o51Var.Y = i4 - Integer.MIN_VALUE;
                    } else {
                        o51Var = new o51(this, rp1Var);
                    }
                } else {
                    o51Var = new o51(this, rp1Var);
                }
                Object obj3 = o51Var.X;
                int i5 = o51Var.Y;
                if (i5 != 0) {
                    if (i5 == 1) {
                        fy9.e(obj3);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj3);
                List list2 = (List) obj;
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    p51Var.b.b(((y31) it2.next()).b);
                }
                List listM1 = df1.m0(list2);
                o51Var.Y = 1;
                return u13Var.b(listM1, o51Var) == hr1Var ? hr1Var : mm7Var;
        }
    }
}
