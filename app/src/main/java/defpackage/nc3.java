package defpackage;

import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class nc3 implements u13 {
    public final /* synthetic */ int U;
    public final /* synthetic */ u13 V;
    public final /* synthetic */ qc3 W;

    public /* synthetic */ nc3(u13 u13Var, qc3 qc3Var, int i) {
        this.U = i;
        this.V = u13Var;
        this.W = qc3Var;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0079  */
    /* JADX WARN: Code duplicated, block: B:9:0x0024  */
    @Override // defpackage.u13
    public final Object b(Object obj, rp1 rp1Var) {
        mc3 mc3Var;
        pc3 pc3Var;
        int i = this.U;
        mm7 mm7Var = mm7.a;
        qc3 qc3Var = this.W;
        u13 u13Var = this.V;
        hr1 hr1Var = hr1.U;
        List listM0 = null;
        switch (i) {
            case 0:
                if (rp1Var instanceof mc3) {
                    mc3Var = (mc3) rp1Var;
                    int i2 = mc3Var.Y;
                    if ((i2 & Integer.MIN_VALUE) != 0) {
                        mc3Var.Y = i2 - Integer.MIN_VALUE;
                    } else {
                        mc3Var = new mc3(this, rp1Var);
                    }
                } else {
                    mc3Var = new mc3(this, rp1Var);
                }
                Object obj2 = mc3Var.X;
                int i3 = mc3Var.Y;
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
                if (list != null) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        qc3Var.e.b(((y31) it.next()).b);
                    }
                    listM0 = df1.m0(list);
                }
                mc3Var.Y = 1;
                return u13Var.b(listM0, mc3Var) == hr1Var ? hr1Var : mm7Var;
            default:
                if (rp1Var instanceof pc3) {
                    pc3Var = (pc3) rp1Var;
                    int i4 = pc3Var.Y;
                    if ((i4 & Integer.MIN_VALUE) != 0) {
                        pc3Var.Y = i4 - Integer.MIN_VALUE;
                    } else {
                        pc3Var = new pc3(this, rp1Var);
                    }
                } else {
                    pc3Var = new pc3(this, rp1Var);
                }
                Object obj3 = pc3Var.X;
                int i5 = pc3Var.Y;
                if (i5 != 0) {
                    if (i5 == 1) {
                        fy9.e(obj3);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj3);
                es esVar = qc3Var.e;
                String str = ((xc3) obj).d;
                if (str.length() == 0) {
                    str = "com.pryshedko.mtisland";
                }
                esVar.getClass();
                oq3 oq3Var = (oq3) ((Map) esVar.e.U.getValue()).get(str);
                pc3Var.Y = 1;
                return u13Var.b(oq3Var, pc3Var) == hr1Var ? hr1Var : mm7Var;
        }
    }
}
