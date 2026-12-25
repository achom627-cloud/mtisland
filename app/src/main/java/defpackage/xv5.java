package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class xv5 extends e67 implements q93 {
    public /* synthetic */ vd6 Y;
    public /* synthetic */ sd6 Z;
    public /* synthetic */ cp0 a0;
    public /* synthetic */ List b0;

    @Override // defpackage.q93
    public final Object o(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        xv5 xv5Var = new xv5(5, (rp1) obj5);
        xv5Var.Y = (vd6) obj;
        xv5Var.Z = (sd6) obj2;
        xv5Var.a0 = (cp0) obj3;
        xv5Var.b0 = (List) obj4;
        return xv5Var.x(mm7.a);
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        vd6 vd6VarA = this.Y;
        sd6 sd6Var = this.Z;
        cp0 cp0Var = this.a0;
        List list = this.b0;
        fy9.e(obj);
        if (vd6VarA == null || sd6Var == null) {
            return null;
        }
        if (sd6Var.a(vd6VarA.a) && sd6Var.n != de6.W) {
            vd6VarA = v7a.a(vd6VarA, v7a.d(list, vd6VarA), sd6Var.d);
        }
        return new ie3(vd6VarA, sd6Var, cp0Var);
    }
}
