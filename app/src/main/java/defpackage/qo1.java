package defpackage;

import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class qo1 extends e67 implements q93 {
    public int Y;
    public /* synthetic */ no3 Z;
    public /* synthetic */ Object a0;
    public final /* synthetic */ List b0;
    public final /* synthetic */ hc1 c0;
    public final /* synthetic */ Set d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qo1(hc1 hc1Var, rp1 rp1Var, List list, Set set) {
        super(5, rp1Var);
        this.b0 = list;
        this.c0 = hc1Var;
        this.d0 = set;
    }

    @Override // defpackage.q93
    public final Object o(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        qo1 qo1Var = new qo1(this.c0, (rp1) obj5, this.b0, this.d0);
        qo1Var.Z = (no3) obj2;
        qo1Var.a0 = obj3;
        return qo1Var.x(mm7.a);
    }

    @Override // defpackage.u00
    public final Object x(Object obj) throws k30 {
        no3 no3Var = this.Z;
        Object obj2 = this.a0;
        int i = this.Y;
        if (i != 0) {
            if (i == 1) {
                fy9.e(obj);
                return obj;
            }
            ev2.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        fy9.e(obj);
        this.Z = null;
        this.a0 = null;
        this.Y = 1;
        Object objA = uo1.a(this.b0, this.c0, this.d0, no3Var, obj2, this);
        hr1 hr1Var = hr1.U;
        return objA == hr1Var ? hr1Var : objA;
    }
}
