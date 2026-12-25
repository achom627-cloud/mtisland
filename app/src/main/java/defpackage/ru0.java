package defpackage;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ru0 implements u13 {
    public final /* synthetic */ int U;
    public final /* synthetic */ u13 V;
    public final /* synthetic */ qx0 W;

    public /* synthetic */ ru0(u13 u13Var, qx0 qx0Var, int i) {
        this.U = i;
        this.V = u13Var;
        this.W = qx0Var;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x007c  */
    /* JADX WARN: Code duplicated, block: B:9:0x001e  */
    @Override // defpackage.u13
    public final Object b(Object obj, rp1 rp1Var) {
        qu0 qu0Var;
        ix0 ix0Var;
        List list = null;
        switch (this.U) {
            case 0:
                if (rp1Var instanceof qu0) {
                    qu0Var = (qu0) rp1Var;
                    int i = qu0Var.Y;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        qu0Var.Y = i - Integer.MIN_VALUE;
                    } else {
                        qu0Var = new qu0(this, rp1Var);
                    }
                } else {
                    qu0Var = new qu0(this, rp1Var);
                }
                Object obj2 = qu0Var.X;
                hr1 hr1Var = hr1.U;
                int i2 = qu0Var.Y;
                if (i2 == 0) {
                    fy9.e(obj2);
                    u13 u13Var = this.V;
                    List list2 = (List) obj;
                    if (list2 != null) {
                        Iterator it = list2.iterator();
                        while (it.hasNext()) {
                            this.W.i.b(((y31) it.next()).b);
                        }
                        list = list2;
                    }
                    qu0Var.Y = 1;
                    if (u13Var.b(list, qu0Var) == hr1Var) {
                        return hr1Var;
                    }
                } else {
                    if (i2 != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fy9.e(obj2);
                }
                return mm7.a;
            default:
                mm7 mm7Var = mm7.a;
                if (rp1Var instanceof ix0) {
                    ix0Var = (ix0) rp1Var;
                    int i3 = ix0Var.Y;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        ix0Var.Y = i3 - Integer.MIN_VALUE;
                    } else {
                        ix0Var = new ix0(this, rp1Var);
                    }
                } else {
                    ix0Var = new ix0(this, rp1Var);
                }
                Object obj3 = ix0Var.X;
                hr1 hr1Var2 = hr1.U;
                int i4 = ix0Var.Y;
                if (i4 == 0) {
                    fy9.e(obj3);
                    u13 u13Var2 = this.V;
                    er0 er0Var = (er0) obj;
                    if (!(this.W.I.U.getValue() instanceof xz0)) {
                        qx0 qx0Var = this.W;
                        tz6 tz6Var = qx0Var.H;
                        Object obj4 = (er0Var == null || qx0Var.r) ? wz0.a : yz0.a;
                        tz6Var.getClass();
                        tz6Var.l(null, obj4);
                    }
                    ix0Var.Y = 1;
                    if (u13Var2.b(mm7Var, ix0Var) == hr1Var2) {
                        return hr1Var2;
                    }
                } else {
                    if (i4 != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fy9.e(obj3);
                }
                return mm7Var;
        }
    }
}
